package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906280zb5 implements InterfaceC10706040n {
    public final Function2<Context, C1910320zhb, BaseDitoView<?>> LIZ;
    public final Function2<DitoViewModel, C1910320zhb, BaseDitoModel<?>> LIZIZ;

    @Override // X.InterfaceC10706040n
    public final Function2<Context, C1910320zhb, BaseDitoView<?>> LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC10706040n
    public final Function2<DitoViewModel, C1910320zhb, BaseDitoModel<?>> LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1906280zb5(Function2<? super Context, ? super C1910320zhb, ? extends BaseDitoView<?>> createView, Function2<? super DitoViewModel, ? super C1910320zhb, ? extends BaseDitoModel<?>> createModel) {
        Intrinsics.checkNotNullParameter(createView, "createView");
        Intrinsics.checkNotNullParameter(createModel, "createModel");
        this.LIZ = createView;
        this.LIZIZ = createModel;
    }
}
