package X;

import Y.AObjectS175S0100000_38;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* renamed from: X.10yD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19461010yD {
    public final LifecycleOwner LIZ;
    public final RecyclerView.Adapter<? extends RecyclerView.ViewHolder> LIZIZ;
    public final NextLiveData<C19460910yC> LIZJ = new NextLiveData<>();

    public final C19460910yC LIZ() {
        return this.LIZJ.getValue();
    }

    public final void LIZJ(Function1<? super C19460910yC, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C19460910yC value = this.LIZJ.getValue();
        if (value == null) {
            value = new C19460910yC(null);
        }
        NextLiveData<C19460910yC> nextLiveData = this.LIZJ;
        block.invoke(value);
        nextLiveData.setValue(value);
    }

    public C19461010yD(LifecycleOwner lifecycleOwner, RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter) {
        this.LIZ = lifecycleOwner;
        this.LIZIZ = adapter;
        if (lifecycleOwner != null) {
            C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 166));
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJJ(c08cqLIZ, new AObjectS175S0100000_38(this, 42));
            iUserService.LJIIZILJ(c08cqLIZ, new AObjectS175S0100000_38(this, 43));
            iUserService.LJJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 44));
            iUserService.LJ(c08cqLIZ, new AObjectS175S0100000_38(this, 45));
            iUserService.LJJIZ(c08cqLIZ, new AObjectS175S0100000_38(this, 46));
            iUserService.LJJIL(c08cqLIZ, new AObjectS175S0100000_38(this, 47));
            iUserService.LJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 48));
            C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(lifecycleOwner, "cell_message_center"), new ALambdaS922S0100000_38(this, 381));
        }
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, MutablePropertyReference1Impl prop1, Function1 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C19461310yG.LIZ(this.LIZJ, lifecycleOwner, new ALambdaS922S0100000_38((KMutableProperty1) prop1, (KMutableProperty1<C19460910yC, Object>) 382), true, AFLambdaS451S0000000_38.get$arr$(5), observer);
    }
}
