package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880090YXs extends BaseModule implements C0YZ5 {
    public LinearLayout d;

    @Override // X.C0YZ5
    public final ViewGroup U() {
        return this.d;
    }

    @Override // X.C0YZ5
    public final boolean addView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            return false;
        }
        linearLayout.addView(view);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (this.d == null) {
            LinearLayout linearLayout = new LinearLayout(moduleContext.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            this.d = linearLayout;
        }
    }
}
