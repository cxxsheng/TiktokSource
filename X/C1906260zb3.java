package X;

import android.content.Context;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906260zb3 implements InterfaceC1906290zb6 {
    public final Function2<Context, C1910330zhc, BaseDitoView<?>> LIZ;
    public final Function2<DitoViewModel, C1910330zhc, BaseDitoModel<?>> LIZIZ;

    @Override // X.InterfaceC1906290zb6
    public final Function2<Context, C1910330zhc, BaseDitoView<?>> LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1906290zb6
    public final Function2<DitoViewModel, C1910330zhc, BaseDitoModel<?>> LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1906260zb3(Function2<? super Context, ? super C1910330zhc, ? extends BaseDitoView<?>> createView, Function2<? super DitoViewModel, ? super C1910330zhc, ? extends BaseDitoModel<?>> createModel) {
        Intrinsics.checkNotNullParameter(createView, "createView");
        Intrinsics.checkNotNullParameter(createModel, "createModel");
        this.LIZ = createView;
        this.LIZIZ = createModel;
    }
}
