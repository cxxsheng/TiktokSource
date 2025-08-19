package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AdPlayerTaskOptAB;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.19Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class HandlerC21568019Md extends TransmitHandler {
    public final C21567919Mc r;
    public long s;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    static {
        new Object() { // from class: X.19Mg
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC21568019Md(C21567919Mc playTaskManager) {
        super(C21567919Mc.LJFF);
        Intrinsics.checkNotNullParameter(playTaskManager, "playTaskManager");
        TransmitHandler transmitHandler = C21567919Mc.LJ;
        this.r = playTaskManager;
        this.s = 1000L;
    }

    public final void LJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1) {
            Lazy lazy = AdPlayerTaskOptAB.LIZ;
            if (((Number) lazy.getValue()).intValue() == 0) {
                C21567919Mc c21567919Mc = this.r;
                c21567919Mc.LIZ(c21567919Mc.LIZLLL.LIZ());
                sendEmptyMessageDelayed(1, this.s);
            } else {
                if (!(!this.r.LIZ.isEmpty())) {
                    return;
                }
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = this.r.LIZLLL.LIZ();
                if (((Number) lazy.getValue()).intValue() == 2) {
                    C21567919Mc.LJ.post(new Runnable() { // from class: X.19Mf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                this.a.r.LIZ(longRef.element);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.vi.VideoPlayTaskManager$PlayerHandler$handleMessage$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                } else {
                    this.r.LIZ(longRef.element);
                }
                sendEmptyMessageDelayed(1, this.s);
            }
        }
    }
}
