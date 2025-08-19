package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764020TrJ {
    public final LiveData<InfiniPackData> LIZ;
    public final Function0<InfiniPackData> LIZIZ;
    public final Function1<InfiniPackData, Unit> LIZJ;
    public final C764030TrK LIZLLL;

    public final void LIZ(C764100TrR flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        flow.LIZ(InfiniPackData.class, this.LIZ, this.LIZIZ, this.LIZJ);
        C764030TrK c764030TrK = this.LIZLLL;
        c764030TrK.getClass();
        flow.LIZ(InfiniFilterData.class, c764030TrK.LIZ, c764030TrK.LIZIZ, c764030TrK.LIZJ);
    }

    public C764020TrJ(MutableLiveData liveData, Function0 getter, Function1 setter) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(getter, "getter");
        Intrinsics.checkNotNullParameter(setter, "setter");
        this.LIZ = liveData;
        this.LIZIZ = getter;
        this.LIZJ = setter;
        this.LIZLLL = new C764030TrK(Transformations.map(liveData, AFLambdaS375S0000000_18.get$arr$(62)), new ALambdaS849S0100000_18(this, 87), new ALambdaS902S0100000_18(this, 135));
    }
}
