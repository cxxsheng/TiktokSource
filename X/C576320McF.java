package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576320McF extends ExViewStub {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d19d7;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void setVisibility(int i) {
        super.setVisibility(i);
    }

    public final <T> T LIZJ(int i) {
        View parentView = getParentView();
        if (parentView != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, i);
        }
        return null;
    }

    public C576320McF(ViewStub viewStub, ViewGroup viewGroup) {
        super(viewStub);
        this.a = viewGroup;
    }
}
