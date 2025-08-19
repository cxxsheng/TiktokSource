package X;

import Y.AObserverS263S0100000_33;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1662590tG2 extends C1662350tFe {
    public final C1662730tGG C;
    public final AObserverS263S0100000_33 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1662590tG2(C1662890tGW vhContext) {
        super(vhContext, 1000L);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        ViewModel viewModel = new ViewModelProvider(this.q).get((Class<ViewModel>) C1662730tGG.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(this).get(VM::class.java)");
        this.C = (C1662730tGG) viewModel;
        this.D = new AObserverS263S0100000_33(this, 18);
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ(i, (HorizonStruct) obj);
    }

    @Override // X.AbstractC1662360tFf
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(i, data);
        this.C.b.LIZ(this.q, this.D, true, AFLambdaS377S0000000_19.get$arr$(33));
    }
}
