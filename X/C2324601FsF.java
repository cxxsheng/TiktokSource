package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324601FsF extends AbstractC2294651El2<C2324591FsE, C2324581FsD> {
    public final ShoppingGuideViewModel LIZ;
    public final C0QPN LIZIZ;
    public final Set<Integer> LIZJ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 202;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 202;
    }

    @Override // X.AbstractC2294651El2
    public final C2324581FsD LIZJ(ViewGroup parent) {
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
        return new C2324581FsD(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d078a, context2, parent));
    }

    public C2324601FsF(ShoppingGuideViewModel shoppingGuideViewModel, C2324571FsC handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = handler;
        this.LIZJ = new LinkedHashSet();
    }
}
