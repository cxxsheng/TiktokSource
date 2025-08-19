package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324751FsU extends AbstractC2294651El2<C2325391FtW, C2324801FsZ> {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2324841Fsd LIZIZ;
    public final Set<String> LIZJ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 1;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 1;
    }

    @Override // X.AbstractC2294651El2
    public final C2324801FsZ LIZJ(ViewGroup parent) {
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
        return new C2324801FsZ(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d078c, context2, parent));
    }

    public C2324751FsU(ShoppingGuideViewModel shoppingGuideViewModel, C2325131Ft6 handle) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = handle;
        this.LIZJ = new LinkedHashSet();
    }
}
