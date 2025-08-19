package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fs7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324521Fs7 extends AbstractC2294651El2<C2324491Fs4, C2324501Fs5> {
    public final ShoppingGuideViewModel LIZ;
    public final C0QPL LIZIZ;
    public final Set<Integer> LIZJ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 205;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 205;
    }

    @Override // X.AbstractC2294651El2
    public final C2324501Fs5 LIZJ(ViewGroup parent) {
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
        return new C2324501Fs5(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d078a, context2, parent));
    }

    public C2324521Fs7(ShoppingGuideViewModel shoppingGuideViewModel, C2324551FsA handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = handler;
        this.LIZJ = new LinkedHashSet();
    }
}
