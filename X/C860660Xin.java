package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Xin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860660Xin extends QViewModel {
    public final QArchLiveData<C864690XpI> a = new QArchLiveData<>();
    public final QArchLiveData<C775990UPi> b = new QArchLiveData<>();
    public final QArchLiveData<Integer> c = new QArchLiveData<>();
    public final QArchLiveData<Integer> d = new QArchLiveData<>();
    public final QArchLiveData<C408760Ftf> e = new QArchLiveData<>();
    public final QArchLiveData<Integer> f = new QArchLiveData<>();
    public final QArchLiveData<C861570XkG> g = new QArchLiveData<>();
    public final QLiveData<Unit> h = C0Y5K.LIZ();
    public final QLiveData<Unit> i = C0Y5K.LIZ();
    public Function0<Boolean> j;
    public Function0<Boolean> k;

    public final void Yk1(int i, boolean z) {
        boolean z2;
        this.c.setValue(Integer.valueOf(i));
        QArchLiveData<C864690XpI> qArchLiveData = this.a;
        C864690XpI value = qArchLiveData.getValue();
        boolean z3 = true;
        if (value != null) {
            z2 = value.LIZ;
        } else {
            z2 = true;
        }
        if (z) {
            z3 = false;
        } else {
            C864690XpI value2 = this.a.getValue();
            if (value2 != null) {
                z3 = value2.LIZIZ;
            }
        }
        qArchLiveData.setValue(new C864690XpI(z2, z3, i));
    }
}
