package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.0gGR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163120gGR {
    public CountDownTimerC1166620gM5 LIZ;
    public final MutableLiveData<Integer> LIZIZ = new MutableLiveData<>(-2);

    public final void LIZ() {
        CountDownTimerC1166620gM5 countDownTimerC1166620gM5 = this.LIZ;
        if (countDownTimerC1166620gM5 != null) {
            countDownTimerC1166620gM5.cancel();
        }
        this.LIZIZ.setValue(-2);
    }
}
