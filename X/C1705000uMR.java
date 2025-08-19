package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705000uMR extends ExViewStub {
    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1691;
    }

    public C1705000uMR(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        C1720800ulv.LIZIZ(getViewStub());
    }

    public final void LIZJ(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View parentView = getParentView();
        if (parentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4v)) != null) {
            if (z) {
                i = R.drawable.im_bg_back_quick_reply_icon_wallpaper;
            } else {
                i = R.drawable.im_bg_back_quick_reply_icon;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
        }
    }
}
