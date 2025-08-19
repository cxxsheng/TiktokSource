package X;

import android.os.CountDownTimer;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0BNK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BNK extends CountDownTimer {
    public final Function0<Unit> LIZ;
    public final MutableLiveData<Long> LIZIZ;
    public final MutableLiveData LIZJ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Function0<Unit> function0 = this.LIZ;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        this.LIZIZ.postValue(Long.valueOf(j));
    }

    public C0BNK(long j, long j2, Function0<Unit> function0) {
        super(j, j2);
        this.LIZ = function0;
        MutableLiveData<Long> mutableLiveData = new MutableLiveData<>();
        this.LIZIZ = mutableLiveData;
        this.LIZJ = mutableLiveData;
        mutableLiveData.postValue(Long.valueOf(j));
    }
}
