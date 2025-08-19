package X;

import Y.ACallableS127S0200000_34;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743260vM9 extends AbstractC1743300vMD<CloneXEmojiRawData> {
    public final ReentrantReadWriteLock LIZIZ;

    @Override // X.AbstractC1743300vMD
    public final void LIZIZ() {
        Task.callInBackground(new ACallableS421S0100000_34(this, 1)).continueWith(new AContinuationS679S0100000_34(this, 1), Task.UI_THREAD_EXECUTOR);
    }

    public final CloneXEmojiRawData LIZJ() {
        try {
            this.LIZIZ.readLock().lock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CLONE_X_EMOJIS");
            sb.append(C1740940vIP.LIZLLL());
            return (CloneXEmojiRawData) CollectionsKt___CollectionsKt.first(C2177331A3c.LIZJ(CloneXEmojiRawData.class, StringBuilderCache.release(sb)));
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.clo4.fet.clo20", "reaffi", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZIZ.readLock().unlock();
                return null;
            } finally {
                this.LIZIZ.readLock().unlock();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1743260vM9(InterfaceC1743320vMF<CloneXEmojiRawData> dataProvider) {
        super(dataProvider);
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZIZ = new ReentrantReadWriteLock();
    }

    @Override // X.AbstractC1743300vMD
    public final void LIZ(CloneXEmojiRawData cloneXEmojiRawData) {
        CloneXEmojiRawData data = cloneXEmojiRawData;
        Intrinsics.checkNotNullParameter(data, "data");
        Task.call(new ACallableS127S0200000_34(this, data, 1), ThreadPoolHelper.getIOExecutor());
    }
}
