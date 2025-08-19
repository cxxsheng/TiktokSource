package X;

import android.os.CountDownTimer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21563119Kg {
    public final Function0<Unit> LIZ;
    public CountDownTimer LIZIZ;
    public final long LIZJ;
    public long LIZLLL;
    public TransmitHandler LJ;

    public final void LIZ() {
        CountDownTimer countDownTimer = this.LIZIZ;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.LIZIZ = null;
        TransmitHandler transmitHandler = this.LJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.LJ = null;
    }

    public C21563119Kg(Function0 track) {
        Float fValueOf = Float.valueOf(3.0f);
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ = track;
        long jFloatValue = (long) ((fValueOf != null ? fValueOf.floatValue() : 3.0f) * 1000);
        this.LIZJ = jFloatValue;
        this.LIZLLL = jFloatValue;
    }
}
