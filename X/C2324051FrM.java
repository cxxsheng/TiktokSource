package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324051FrM extends AbstractC2294651El2<C2301721EwR, C2324021FrJ> {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2324001FrH LIZIZ;
    public final Set<Integer> LIZJ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return this.LIZJ.contains(Integer.valueOf(i));
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei interfaceC1101290eei) {
        C2301721EwR data = (C2301721EwR) interfaceC1101290eei;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LJIIIZ + 1000;
        this.LIZJ.add(Integer.valueOf(i));
        return i;
    }

    @Override // X.AbstractC2294651El2
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final C2324021FrJ LIZJ(ViewGroup parent) {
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
        return new C2324021FrJ(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0788, context2, parent));
    }

    public C2324051FrM(ShoppingGuideViewModel viewModel, InterfaceC2324001FrH handle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = viewModel;
        this.LIZIZ = handle;
        this.LIZJ = new LinkedHashSet();
    }
}
