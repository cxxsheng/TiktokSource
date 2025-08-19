package X;

import android.os.CountDownTimer;
import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854440XXb extends C0XXJ {
    public CountDownTimerC854430XXa f;

    @Override // X.AbstractC854350XWs
    public final void LJ() {
    }

    @Override // X.AbstractC854350XWs
    public final boolean LIZ() {
        return C2399211IpI.LIZIZ.LJIL();
    }

    @Override // X.AbstractC854350XWs, com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIIZ() {
        CountDownTimerC854430XXa countDownTimerC854430XXa = this.f;
        if (countDownTimerC854430XXa != null) {
            countDownTimerC854430XXa.cancel();
        }
        this.f = null;
    }

    @Override // X.AbstractC854350XWs, com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIJJI() {
        CountDownTimerC854430XXa countDownTimerC854430XXa = this.f;
        if (countDownTimerC854430XXa != null) {
            countDownTimerC854430XXa.cancel();
        }
        this.f = null;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0XXa, android.os.CountDownTimer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0XXa, android.os.CountDownTimer, java.lang.Object] */
    @Override // X.AbstractC854350XWs, com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIJ() {
        if (PortraitSupportTimingCloseExp.LIZ()) {
            C1318380kIr c1318380kIrLJIJI = C2399211IpI.LIZIZ.LJIJI();
            if (c1318380kIrLJIJI.LIZJ) {
                if (c1318380kIrLJIJI.LIZLLL == TimingCloseType.PLAY_OVER) {
                    C854460XXd.LIZIZ.LIZLLL(this.e, true, "播完当前");
                    return;
                }
                final long j = c1318380kIrLJIJI.LIZIZ * 1000;
                ?? r0 = new CountDownTimer(j) { // from class: X.0XXa
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j2) {
                        String str;
                        C854460XXd c854460XXd = C854460XXd.LIZIZ;
                        C854440XXb c854440XXb = this;
                        C0XXG<C0XX8> c0xxg = c854440XXb.e;
                        long jLJJIJLIJ = C2399211IpI.LIZIZ.LJJIJLIJ();
                        c854440XXb.getClass();
                        long j3 = 60;
                        long j4 = jLJJIJLIJ % j3;
                        long j5 = jLJJIJLIJ / j3;
                        long j6 = j5 % j3;
                        long j7 = j5 / j3;
                        if (j7 >= 1) {
                            str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(j6), Long.valueOf(j4)}, 3));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(j4)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        }
                        c854460XXd.LIZLLL(c0xxg, true, str);
                    }
                };
                this.f = r0;
                CallbackContextCarrier.captureAndSet(r0);
                r0.start();
                return;
            }
            C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
            return;
        }
        C2399211IpI c2399211IpI = C2399211IpI.LIZIZ;
        if (c2399211IpI.LJJIIJZLJL()) {
            final long jLJJIJLIJ = c2399211IpI.LJJIJLIJ() * 1000;
            ?? r02 = new CountDownTimer(jLJJIJLIJ) { // from class: X.0XXa
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    String str;
                    C854460XXd c854460XXd = C854460XXd.LIZIZ;
                    C854440XXb c854440XXb = this;
                    C0XXG<C0XX8> c0xxg = c854440XXb.e;
                    long jLJJIJLIJ2 = C2399211IpI.LIZIZ.LJJIJLIJ();
                    c854440XXb.getClass();
                    long j3 = 60;
                    long j4 = jLJJIJLIJ2 % j3;
                    long j5 = jLJJIJLIJ2 / j3;
                    long j6 = j5 % j3;
                    long j7 = j5 / j3;
                    if (j7 >= 1) {
                        str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(j6), Long.valueOf(j4)}, 3));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(j4)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    }
                    c854460XXd.LIZLLL(c0xxg, true, str);
                }
            };
            this.f = r02;
            CallbackContextCarrier.captureAndSet(r02);
            r02.start();
            return;
        }
        C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C854440XXb(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    @Override // X.C0XXJ
    public final void LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJI(view);
        C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
        if (mPFHomePageControllerAbility != null) {
            mPFHomePageControllerAbility.ck1(this.a.LIZJ);
        }
    }
}
