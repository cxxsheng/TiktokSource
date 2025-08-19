package X;

import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.ALambdaS896S0100000_12;

/* renamed from: X.0Jv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C511600Jv9 {
    public final MutableLiveData<Boolean> LIZ;
    public final MutableLiveData<Boolean> LIZIZ;

    public C511600Jv9() {
        Boolean bool = Boolean.TRUE;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(bool);
        this.LIZ = mutableLiveData;
        this.LIZIZ = new MutableLiveData<>(bool);
        mutableLiveData.observeForever(new C511510Jv0(new ALambdaS896S0100000_12(this, 731)));
    }
}
