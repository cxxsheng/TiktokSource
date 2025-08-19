package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324631FsI extends AbstractC2294651El2<C2324831Fsc, C2324641FsJ> {
    public final ShoppingGuideViewModel LIZ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 201;
    }

    public C2324631FsI(ShoppingGuideViewModel shoppingGuideViewModel) {
        this.LIZ = shoppingGuideViewModel;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 201;
    }

    @Override // X.AbstractC2294651El2
    public final C2324641FsJ LIZJ(ViewGroup parent) {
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
        return new C2324641FsJ(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0789, context2, parent));
    }
}
