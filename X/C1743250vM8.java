package X;

import Y.ACallableS127S0200000_34;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.File;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vM8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743250vM8 extends AbstractC1743300vMD<CloneXMultiEmojiRawData> {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZIZ;
    public final ReentrantReadWriteLock LIZJ;
    public AbstractC1743300vMD<CloneXMultiEmojiRawData> LIZLLL;

    @Override // X.AbstractC1743300vMD
    public final void LIZIZ() {
        Task.callInBackground(new ACallableS421S0100000_34(this, 3)).continueWith(new AContinuationS679S0100000_34(this, 3), Task.UI_THREAD_EXECUTOR);
    }

    public final CloneXMultiEmojiRawData LIZJ() {
        List listLIZIZ;
        try {
            this.LIZJ.readLock().lock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1741160vIl.LIZ());
            sb.append(this.LIZIZ);
            String fileName = StringBuilderCache.release(sb);
            synchronized (C2177331A3c.class) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                listLIZIZ = C2177331A3c.LIZIZ(new File(fileName), CloneXMultiEmojiRawData.class);
            }
            return (CloneXMultiEmojiRawData) CollectionsKt___CollectionsKt.first(listLIZIZ);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.clo4.fet.mul36", "reaffi", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZJ.readLock().unlock();
                return null;
            } finally {
                this.LIZJ.readLock().unlock();
            }
        }
    }

    @Override // X.AbstractC1743300vMD
    public final void LIZ(CloneXMultiEmojiRawData cloneXMultiEmojiRawData) {
        CloneXMultiEmojiRawData data = cloneXMultiEmojiRawData;
        Intrinsics.checkNotNullParameter(data, "data");
        Task.call(new ACallableS127S0200000_34(this, data, 2), ThreadPoolHelper.getIOExecutor());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1743250vM8(InterfaceC1743320vMF<CloneXMultiEmojiRawData> dataProvider, String secUid) {
        super(dataProvider);
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZIZ = secUid;
        this.LIZJ = new ReentrantReadWriteLock();
    }
}
