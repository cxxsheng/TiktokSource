package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.FeedbackDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324701FsP extends AbstractC2294651El2<C2324971Fsq, C2324711FsQ> {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2324851Fse LIZIZ;
    public final Set<String> LIZJ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 104;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 104;
    }

    @Override // X.AbstractC2294651El2
    public final C2324711FsQ LIZJ(ViewGroup parent) {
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
        return new C2324711FsQ(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0773, context2, parent));
    }

    public C2324701FsP(ShoppingGuideViewModel shoppingGuideViewModel, FeedbackDelegate handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = handler;
        this.LIZJ = new LinkedHashSet();
    }
}
