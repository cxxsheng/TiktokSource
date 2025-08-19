package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.conv.store.IConvStore;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0edd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100620edd<CONV_TYPE extends IConversationModel> implements IConvStore<CONV_TYPE> {
    public final InterfaceC1100530edU<CONV_TYPE, ?> LIZ;
    public final InterfaceC1100940ee9 LIZIZ;
    public final CopyOnWriteArraySet<IConvListObserver<CONV_TYPE>> LIZJ;
    public final Map<Integer, Map<String, CONV_TYPE>> LIZLLL;
    public final ReentrantReadWriteLock LJ;
    public final C1100650edg LJFF;
    public final C1100630ede LJI;

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final int getInboxType() {
        return this.LIZ.getInboxType();
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final void onStart() {
        this.LIZIZ.LIZ(this, this.LJI);
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final List<CONV_TYPE> getAllConversation() {
        try {
            ReentrantReadWriteLock.ReadLock lock = this.LJ.readLock();
            lock.lock();
            try {
                Map<Integer, Map<String, CONV_TYPE>> map = this.LIZLLL;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((Map) ((Map.Entry) it.next()).getValue()).values());
                }
                return CollectionsKt__IterablesKt.flatten(arrayList);
            } finally {
                lock.unlock();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore", "getAllConversation", "java/lang/Exception", ProfileManager.VERSION);
            PigeonLogger.ee("ConvStore#getAllConversation", e);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final void onDestroy() {
        int readHoldCount;
        this.LIZIZ.LIZIZ(this);
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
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
            ((LinkedHashMap) this.LIZLLL).clear();
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final void LIZ(IConvListObserver<? super CONV_TYPE> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.add(observer);
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final void LIZIZ(IConvListObserver<? super CONV_TYPE> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.remove(observer);
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final void LJ(InterfaceC1099990ecc readTimeService) {
        Intrinsics.checkNotNullParameter(readTimeService, "readTimeService");
        readTimeService.LIZIZ(this.LJFF);
    }

    public final boolean LJFF(IMProxyConversation iMProxyConversation) {
        if (iMProxyConversation.getInboxType() != this.LIZ.getInboxType()) {
            return false;
        }
        return this.LIZ.isConvTypeValid(iMProxyConversation.getConversationType());
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final List<CONV_TYPE> LIZJ(int i) {
        List<CONV_TYPE> listEmptyList;
        Collection collectionValues;
        try {
            ReentrantReadWriteLock.ReadLock lock = this.LJ.readLock();
            lock.lock();
            try {
                Map map = (Map) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
                if (map == null || (collectionValues = map.values()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return listEmptyList;
            } finally {
                lock.unlock();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore", "getConversationByInbox", "java/lang/Exception", ProfileManager.VERSION);
            PigeonLogger.ee("ConvStore#getConversationByInbox", e);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final CONV_TYPE getConversation(String conversationId) {
        Object next;
        CONV_TYPE conv_type;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            ReentrantReadWriteLock.ReadLock lock = this.LJ.readLock();
            lock.lock();
            try {
                getAllConversation();
                Iterator it = ((LinkedHashMap) this.LIZLLL).values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((Map) next).containsKey(conversationId)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map map = (Map) next;
                if (map != null) {
                    conv_type = (CONV_TYPE) map.get(conversationId);
                } else {
                    conv_type = null;
                }
                return conv_type;
            } finally {
                lock.unlock();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore", "gcon3", "java/lang/Exception", ProfileManager.VERSION);
            PigeonLogger.ee("ConvStore#getConversation", e);
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.ss.android.ecom.pigeon.conv.store.IConvStore
    public final CONV_TYPE LIZLLL(IMProxyConversation proxyConv) {
        int readHoldCount;
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(proxyConv, "proxyConv");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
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
            if (this.LIZLLL.containsKey(Integer.valueOf(proxyConv.getInboxType()))) {
                linkedHashMap = (Map) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(proxyConv.getInboxType()));
            } else {
                linkedHashMap = new LinkedHashMap();
                this.LIZLLL.put(Integer.valueOf(proxyConv.getInboxType()), linkedHashMap);
            }
            Intrinsics.checkNotNull(linkedHashMap);
            CONV_TYPE conv_type = (CONV_TYPE) linkedHashMap.get(proxyConv.getConversationId());
            if (conv_type == null) {
                conv_type = (CONV_TYPE) this.LIZ.mapConversation(proxyConv);
                if (conv_type != null) {
                    linkedHashMap.put(proxyConv.getConversationId(), conv_type);
                } else {
                    while (i < readHoldCount) {
                        lock.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return null;
                }
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            return conv_type;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0edg] */
    public C1100620edd(AbsPigeonChannel channel, InterfaceC1100940ee9 overallConvStore) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(overallConvStore, "overallConvStore");
        this.LIZ = channel;
        this.LIZIZ = overallConvStore;
        this.LIZJ = new CopyOnWriteArraySet<>();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new ReentrantReadWriteLock();
        this.LJFF = new InterfaceC637040Orz(this) { // from class: X.0edg
            public final /* synthetic */ C1100620edd<IConversationModel> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC637040Orz
            public final void LIZIZ(long j, String str, String pigeonBizType) {
                Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need update read status with conversationIds ");
                sb.append(str);
                sb.append(", time: ");
                sb.append(j);
                sb.append(",pigeonBizType: ");
                sb.append(pigeonBizType);
                PigeonLogger.ii("ConvStore#readTimeListener", StringBuilderCache.release(sb));
                if (str == null) {
                    return;
                }
                IMProxyConversation conversation = this.LIZ.LIZ.getProxyClient().getConversationListModel().getConversation(str);
                if (conversation == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fail to find conversation  ");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(j);
                    sb2.append(",pigeonBizType: ");
                    sb2.append(pigeonBizType);
                    PigeonLogger.ee("IMConversationServiceBCConvImpl#readTimeListener", StringBuilderCache.release(sb2));
                    return;
                }
                this.LIZ.LJI.onUpdateConversation(conversation, 10000);
            }
        };
        this.LJI = new C1100630ede(this);
    }

    public final void LJI(IMProxyConversation iMProxyConversation, Integer num, boolean z) {
        int readHoldCount;
        Map linkedHashMap;
        boolean z2;
        int iIntValue;
        if (!LJFF(iMProxyConversation)) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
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
            if (this.LIZLLL.containsKey(Integer.valueOf(iMProxyConversation.getInboxType()))) {
                linkedHashMap = (Map) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(iMProxyConversation.getInboxType()));
                if (linkedHashMap == null) {
                    return;
                }
            } else {
                linkedHashMap = new LinkedHashMap();
                this.LIZLLL.put(Integer.valueOf(iMProxyConversation.getInboxType()), linkedHashMap);
            }
            IConversationModel iConversationModelMapConversation = (IConversationModel) linkedHashMap.get(iMProxyConversation.getConversationId());
            if (iConversationModelMapConversation == null) {
                iConversationModelMapConversation = this.LIZ.mapConversation(iMProxyConversation);
                if (iConversationModelMapConversation != null) {
                    linkedHashMap.put(iMProxyConversation.getConversationId(), iConversationModelMapConversation);
                    z2 = false;
                } else {
                    while (i < readHoldCount) {
                        lock.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return;
                }
            } else {
                iConversationModelMapConversation.reloadWithModel(iMProxyConversation);
                z2 = true;
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            if (!z) {
                return;
            }
            Iterator<IConvListObserver<CONV_TYPE>> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                IConvListObserver next = it.next();
                if (z2) {
                    if (num == null) {
                        iIntValue = -1;
                    } else {
                        try {
                            iIntValue = num.intValue();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.sto.im.ConvStore", "updateOrCreateConversation", "java/lang/Exception", ProfileManager.VERSION);
                            PigeonLogger.ee("ConversationServiceImpl#updateOrCreateConversation", "isUpdate:" + z2, e);
                        }
                    }
                    next.onUpdateConversation(iConversationModelMapConversation, iIntValue);
                } else {
                    next.onCreateConversation(iConversationModelMapConversation);
                }
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
