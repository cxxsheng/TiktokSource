package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324061FrN extends AbstractC2294651El2<C2301701EwP, C2324011FrI> {
    public final SlcRenderContext LIZ;
    public final ShoppingGuideViewModel LIZIZ;
    public final InterfaceC2324001FrH LIZJ;
    public final Set<Integer> LIZLLL;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return this.LIZLLL.contains(Integer.valueOf(i));
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei interfaceC1101290eei) {
        C2301701EwP data = (C2301701EwP) interfaceC1101290eei;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LJIIJ + 1000;
        this.LIZLLL.add(Integer.valueOf(i));
        return i;
    }

    @Override // X.AbstractC2294651El2
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final C2324011FrI LIZJ(ViewGroup parent) {
        Activity activity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new C2324011FrI(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0788, context2, parent), this.LIZ, this.LIZIZ);
    }

    public C2324061FrN(SlcRenderContext sliceRenderContext, ShoppingGuideViewModel viewModel, InterfaceC2324001FrH handle) {
        Intrinsics.checkNotNullParameter(sliceRenderContext, "sliceRenderContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = sliceRenderContext;
        this.LIZIZ = viewModel;
        this.LIZJ = handle;
        this.LIZLLL = new LinkedHashSet();
    }
}
