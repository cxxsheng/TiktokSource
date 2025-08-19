package X;

import Y.ACallableS137S0200000_44;
import android.os.CountDownTimer;
import bolts.Task;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21595219Wp implements InterfaceC545810LMa {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public long LJFF;
    public CountDownTimerC21595019Wn LJI;
    public String LJII;

    @Override // X.InterfaceC545810LMa
    public final void LIZ() {
        CountDownTimerC21595019Wn countDownTimerC21595019Wn = this.LJI;
        if (countDownTimerC21595019Wn != null) {
            countDownTimerC21595019Wn.cancel();
        }
        this.LJI = null;
    }

    @Override // X.InterfaceC545810LMa
    public final void LIZJ() {
        CountDownTimerC21595019Wn countDownTimerC21595019Wn = this.LJI;
        if (countDownTimerC21595019Wn != null) {
            CallbackContextCarrier.captureAndSet(countDownTimerC21595019Wn);
            countDownTimerC21595019Wn.start();
        }
    }

    @Override // X.InterfaceC545810LMa
    public final void LIZIZ() {
        Boolean boolValueOf;
        ISimPlayer.IPlayState playState;
        ISimPlayer iSimPlayerLLIIJLIL = ((IPlayerManager) this.LIZLLL.getValue()).LLIIJLIL();
        if (iSimPlayerLLIIJLIL != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null) {
            boolValueOf = Boolean.valueOf(playState.isPaused());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            CountDownTimerC21595019Wn countDownTimerC21595019Wn = this.LJI;
            if (countDownTimerC21595019Wn != null) {
                countDownTimerC21595019Wn.cancel();
            }
            this.LJI = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.19Wn, android.os.CountDownTimer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.19Wn, android.os.CountDownTimer, java.lang.Object] */
    @Override // X.InterfaceC545810LMa
    public final void LIZLLL(String str) {
        if (Intrinsics.areEqual(this.LJII, str)) {
            if (!this.LJ) {
                CountDownTimerC21595019Wn countDownTimerC21595019Wn = this.LJI;
                if (countDownTimerC21595019Wn != null) {
                    countDownTimerC21595019Wn.cancel();
                }
                this.LJI = null;
                final long j = this.LJFF;
                if (!this.LJ) {
                    ?? r0 = new CountDownTimer(j) { // from class: X.19Wn
                        public AsyncContext _async_context;

                        @Override // android.os.CountDownTimer
                        public final void onFinish() {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LIZ();
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public final void LIZ() {
                            String str2;
                            String str3;
                            Integer num;
                            Integer numValueOf;
                            C21595219Wp c21595219Wp = this;
                            c21595219Wp.LJ = true;
                            c21595219Wp.LJFF = c21595219Wp.LIZJ;
                            C1801670wsM c1801670wsMLIZIZ = C21595419Wr.LIZIZ();
                            LightMissionNetApi.LightMissionApi lightMissionApi = C19D4.LIZ;
                            C21596019Wx c21596019Wx = C21595419Wr.LIZ;
                            if (c21596019Wx != null) {
                                str2 = c21596019Wx.LIZ;
                            } else {
                                str2 = null;
                            }
                            if (c1801670wsMLIZIZ != null) {
                                str3 = c1801670wsMLIZIZ.LIZIZ;
                            } else {
                                str3 = null;
                            }
                            String str4 = c21595219Wp.LIZIZ;
                            String str5 = c21595219Wp.LJII;
                            String str6 = c21595219Wp.LIZ;
                            if (Intrinsics.areEqual(str6, "profile")) {
                                num = 1;
                            } else if (Intrinsics.areEqual(str6, MiPushMessage.KEY_TOPIC)) {
                                num = 2;
                            } else {
                                num = null;
                            }
                            if (c1801670wsMLIZIZ != null) {
                                numValueOf = Integer.valueOf(c1801670wsMLIZIZ.LIZJ);
                            } else {
                                numValueOf = null;
                            }
                            Task.callInBackground(new ACallableS137S0200000_44(new C19E4(str2, str3, str4, str5, num, numValueOf), null, 9));
                        }

                        @Override // android.os.CountDownTimer
                        public final void onTick(long j2) {
                            this.LJFF = j2;
                        }
                    };
                    this.LJI = r0;
                    CallbackContextCarrier.captureAndSet(r0);
                    r0.start();
                }
            }
        } else {
            this.LJ = false;
            this.LJFF = this.LIZJ;
            CountDownTimerC21595019Wn countDownTimerC21595019Wn2 = this.LJI;
            if (countDownTimerC21595019Wn2 != null) {
                countDownTimerC21595019Wn2.cancel();
            }
            this.LJI = null;
            final long j2 = this.LJFF;
            if (!this.LJ) {
                ?? r02 = new CountDownTimer(j2) { // from class: X.19Wn
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ();
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ() {
                        String str2;
                        String str3;
                        Integer num;
                        Integer numValueOf;
                        C21595219Wp c21595219Wp = this;
                        c21595219Wp.LJ = true;
                        c21595219Wp.LJFF = c21595219Wp.LIZJ;
                        C1801670wsM c1801670wsMLIZIZ = C21595419Wr.LIZIZ();
                        LightMissionNetApi.LightMissionApi lightMissionApi = C19D4.LIZ;
                        C21596019Wx c21596019Wx = C21595419Wr.LIZ;
                        if (c21596019Wx != null) {
                            str2 = c21596019Wx.LIZ;
                        } else {
                            str2 = null;
                        }
                        if (c1801670wsMLIZIZ != null) {
                            str3 = c1801670wsMLIZIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        String str4 = c21595219Wp.LIZIZ;
                        String str5 = c21595219Wp.LJII;
                        String str6 = c21595219Wp.LIZ;
                        if (Intrinsics.areEqual(str6, "profile")) {
                            num = 1;
                        } else if (Intrinsics.areEqual(str6, MiPushMessage.KEY_TOPIC)) {
                            num = 2;
                        } else {
                            num = null;
                        }
                        if (c1801670wsMLIZIZ != null) {
                            numValueOf = Integer.valueOf(c1801670wsMLIZIZ.LIZJ);
                        } else {
                            numValueOf = null;
                        }
                        Task.callInBackground(new ACallableS137S0200000_44(new C19E4(str2, str3, str4, str5, num, numValueOf), null, 9));
                    }

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j22) {
                        this.LJFF = j22;
                    }
                };
                this.LJI = r02;
                CallbackContextCarrier.captureAndSet(r02);
                r02.start();
            }
        }
        this.LJII = str;
    }

    public C21595219Wp(String pageType, String businessId) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = pageType;
        this.LIZIZ = businessId;
        this.LIZJ = PageSessionHandleDelay.DEFAULT;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(430));
        this.LJFF = PageSessionHandleDelay.DEFAULT;
    }
}
