package X;

import Y.ACallableS431S0100000_44;
import android.os.CountDownTimer;
import bolts.Task;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.19Wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class CountDownTimerC21595119Wo extends CountDownTimer {
    public final /* synthetic */ C21596119Wy LIZ;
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
        String str;
        String str2;
        C21596119Wy c21596119Wy = this.LIZ;
        c21596119Wy.LIZ = true;
        c21596119Wy.LIZIZ = 100L;
        c21596119Wy.getClass();
        C1801670wsM c1801670wsMLIZIZ = C21595419Wr.LIZIZ();
        LightMissionNetApi.LightMissionApi lightMissionApi = C19D4.LIZ;
        C21596019Wx c21596019Wx = C21595419Wr.LIZ;
        Integer numValueOf = null;
        if (c21596019Wx != null) {
            str = c21596019Wx.LIZ;
        } else {
            str = null;
        }
        if (c1801670wsMLIZIZ != null) {
            str2 = c1801670wsMLIZIZ.LIZIZ;
            numValueOf = Integer.valueOf(c1801670wsMLIZIZ.LIZJ);
        } else {
            str2 = null;
        }
        Task.callInBackground(new ACallableS431S0100000_44(new C19E3(str, str2, numValueOf, c21596119Wy.LIZLLL), 7));
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        this.LIZ.LIZIZ = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC21595119Wo(long j, C21596119Wy c21596119Wy) {
        super(j, 50L);
        this.LIZ = c21596119Wy;
    }
}
