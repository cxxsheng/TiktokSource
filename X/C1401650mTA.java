package X;

import android.util.TypedValue;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentTopAdaptionStyle;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401650mTA extends QViewModel {
    public final QArchLiveData<Boolean> a;
    public final QArchLiveData<Boolean> b;
    public final QArchLiveData<Boolean> c;
    public final QArchLiveData<Boolean> d;
    public final QArchLiveData<Integer> e;
    public final MutableLiveData<MomentTopAdaptionStyle> f;
    public final QArchLiveData<Boolean> g;
    public final QArchLiveData<Long> h;
    public final QArchLiveData<Boolean> i;

    public C1401650mTA() {
        QArchLiveData<Boolean> qArchLiveData = new QArchLiveData<>();
        Boolean bool = Boolean.FALSE;
        qArchLiveData.setValue(bool);
        this.a = qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2 = new QArchLiveData<>();
        qArchLiveData2.setValue(bool);
        this.b = qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3 = new QArchLiveData<>();
        qArchLiveData3.setValue(bool);
        this.c = qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4 = new QArchLiveData<>();
        qArchLiveData4.setValue(bool);
        this.d = qArchLiveData4;
        this.e = new QArchLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new QArchLiveData<>();
        new MutableLiveData();
        new MutableLiveData();
        this.h = new QArchLiveData<>();
        this.i = new QArchLiveData<>();
        new QArchLiveData(Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        new QArchLiveData();
    }

    public final void Zk1(int i) {
        Integer value = this.e.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        this.e.setValue(Integer.valueOf(i));
    }

    public final void al1(boolean z) {
        if (Intrinsics.areEqual(this.a.getValue(), Boolean.valueOf(z))) {
            return;
        }
        this.a.setValue(Boolean.valueOf(z));
    }

    public final void bl1(boolean z) {
        if (Intrinsics.areEqual(this.d.getValue(), Boolean.valueOf(z))) {
            return;
        }
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void Yk1(boolean z, boolean z2, boolean z3) {
        if (Intrinsics.areEqual(this.b.getValue(), Boolean.valueOf(z)) && !z3) {
            return;
        }
        this.c.setValue(Boolean.valueOf(z2));
        this.b.setValue(Boolean.valueOf(z));
    }
}
