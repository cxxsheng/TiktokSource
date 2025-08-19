package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceStore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03RR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03RR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SequenceStore a;
    public final /* synthetic */ Object b;

    public C03RR(SequenceStore sequenceStore, Object obj) {
        this.a = sequenceStore;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.LIZ) {
            this.a.LIZJ();
        }
        try {
            SequenceStore sequenceStore = this.a;
            Keva keva = (Keva) sequenceStore.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(keva, "access$getRepo(...)");
            sequenceStore.LIZIZ(keva, this.b);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.co.pac2.SequenceStore$asyncSaveSequence$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
