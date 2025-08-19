package X;

import Y.AObjectS168S0100000_31;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573160qvn {
    public final Fragment LIZ;
    public final Function1<Boolean, Unit> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public C1572910qvO LIZLLL;
    public C1567820qnB LJ;
    public final AObjectS168S0100000_31 LJFF;
    public final AObjectS168S0100000_31 LJI;
    public final AObjectS168S0100000_31 LJII;
    public boolean LJIIIIZZ;

    public final void LIZ() {
        C1572910qvO c1572910qvO;
        QArchLiveData<Object> qArchLiveData;
        if (this.LJIIIIZZ && this.LIZJ.invoke().booleanValue() && (c1572910qvO = this.LIZLLL) != null && (qArchLiveData = c1572910qvO.u) != null) {
            qArchLiveData.setValue(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1573160qvn(Fragment fragment, Function1<? super Boolean, Unit> changeVisibility, Function0<Boolean> getRealVisible) {
        Intrinsics.checkNotNullParameter(changeVisibility, "changeVisibility");
        Intrinsics.checkNotNullParameter(getRealVisible, "getRealVisible");
        this.LIZ = fragment;
        this.LIZIZ = changeVisibility;
        this.LIZJ = getRealVisible;
        this.LJFF = new AObjectS168S0100000_31(this, 86);
        this.LJI = new AObjectS168S0100000_31(this, 85);
        this.LJII = new AObjectS168S0100000_31(this, 87);
    }
}
