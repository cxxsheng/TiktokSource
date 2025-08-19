package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.depend.log.IPigeonLogger;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ede, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100630ede implements C0LTK {
    public final /* synthetic */ C1100620edd<IConversationModel> LIZ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onQueryConversation(Map<String, IMProxyConversation> map) {
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onQueryConversationPage(Map<String, IMProxyConversation> map, boolean z) {
    }

    public C1100630ede(C1100620edd<IConversationModel> c1100620edd) {
        this.LIZ = c1100620edd;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onCreateConversation(IMProxyConversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!this.LIZ.LJFF(conversation)) {
            return;
        }
        this.LIZ.LJI(conversation, null, true);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onDissolveConversation(IMProxyConversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!this.LIZ.LJFF(conversation)) {
            return;
        }
        this.LIZ.LJI(conversation, 10001, true);
    }

    /* JADX WARN: Finally extract failed */
    @Override // X.C0LTK
    public final void LIZ(List<? extends IMProxyConversation> list) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(list, "list");
        C1100620edd<IConversationModel> c1100620edd = this.LIZ;
        ReentrantReadWriteLock reentrantReadWriteLock = c1100620edd.LJ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                c1100620edd.LJI((IMProxyConversation) it.next(), null, false);
            }
            Collection allConversation = c1100620edd.getAllConversation();
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            Iterator it2 = this.LIZ.LIZJ.iterator();
            while (it2.hasNext()) {
                try {
                    ((IConvListObserver) it2.next()).onLoadConversationList(allConversation);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore$observerForIMCloud$1", "onQueryConversation", "java/lang/Exception", ProfileManager.VERSION);
                    PigeonLogger.ee("ConvStore#onLoadConversationList", e);
                }
            }
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onDeleteConversation(IMProxyConversation conversation) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!this.LIZ.LJFF(conversation)) {
            return;
        }
        C1100620edd<IConversationModel> c1100620edd = this.LIZ;
        ReentrantReadWriteLock reentrantReadWriteLock = c1100620edd.LJ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Map map = (Map) ((LinkedHashMap) c1100620edd.LIZLLL).get(Integer.valueOf(conversation.getInboxType()));
            if (map != null) {
                IConversationModel iConversationModel = (IConversationModel) map.remove(conversation.getConversationId());
                if (iConversationModel == null) {
                    String content = O.C("removed not existed conv: ", conversation.getConversationId());
                    Intrinsics.checkNotNullParameter(content, "content");
                    IPigeonLogger iPigeonLogger = PigeonLogger.LIZIZ;
                    if (iPigeonLogger != null) {
                        iPigeonLogger.w("pigeon_imsdk", "ConvStore#onDeleteConversation", content);
                        return;
                    }
                    return;
                }
                Iterator it = this.LIZ.LIZJ.iterator();
                while (it.hasNext()) {
                    try {
                        ((IConvListObserver) it.next()).onDeleteConversation(iConversationModel);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore$observerForIMCloud$1", "onDeleteConversation", "java/lang/Exception", ProfileManager.VERSION);
                        PigeonLogger.ee("ConversationServiceImpl#onDeleteConversation", e);
                    }
                }
                return;
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onUpdateConversation(IMProxyConversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!this.LIZ.LJFF(conversation)) {
            return;
        }
        this.LIZ.LJI(conversation, Integer.valueOf(i), true);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onAddMembers(IMProxyConversation conversation, List<? extends IMProxyMember> members) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(members, "members");
        if (!this.LIZ.LJFF(conversation)) {
            return;
        }
        Iterator it = this.LIZ.LIZJ.iterator();
        while (it.hasNext()) {
            IConvListObserver iConvListObserver = (IConvListObserver) it.next();
            try {
                IConversationModel iConversationModelMapConversation = this.LIZ.LIZ.mapConversation(conversation);
                if (iConversationModelMapConversation != null) {
                    iConvListObserver.onAddMembers(iConversationModelMapConversation, C1100240ed1.LIZ(members));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore$observerForIMCloud$1", "onAddMembers", "java/lang/Exception", ProfileManager.VERSION);
                PigeonLogger.ee("ConvStore#onAddMembers", e);
            }
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver
    public final void onRemoveMembers(IMProxyConversation conversation, List<? extends IMProxyMember> members) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(members, "members");
        if (!this.LIZ.LJFF(conversation)) {
            return;
        }
        Iterator it = this.LIZ.LIZJ.iterator();
        while (it.hasNext()) {
            IConvListObserver iConvListObserver = (IConvListObserver) it.next();
            try {
                IConversationModel iConversationModelMapConversation = this.LIZ.LIZ.mapConversation(conversation);
                if (iConversationModelMapConversation != null) {
                    iConvListObserver.onRemoveMembers(iConversationModelMapConversation, C1100240ed1.LIZ(members));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore$observerForIMCloud$1", "onRemoveMembers", "java/lang/Exception", ProfileManager.VERSION);
                PigeonLogger.ee("ConvStore#onRemoveMembers", e);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // X.C0LTK
    public final void LIZIZ(List<? extends IMProxyConversation> list, boolean z) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(list, "list");
        C1100620edd<IConversationModel> c1100620edd = this.LIZ;
        ReentrantReadWriteLock reentrantReadWriteLock = c1100620edd.LJ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                c1100620edd.LJI((IMProxyConversation) it.next(), null, false);
            }
            Collection allConversation = c1100620edd.getAllConversation();
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            Iterator it2 = this.LIZ.LIZJ.iterator();
            while (it2.hasNext()) {
                try {
                    ((IConvListObserver) it2.next()).onLoadConversationListPage(allConversation, z);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore$observerForIMCloud$1", "onQueryConversationPage", "java/lang/Exception", ProfileManager.VERSION);
                    PigeonLogger.ee("ConvStore#onLoadConversationListPage", e);
                }
            }
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}
