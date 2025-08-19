package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.slider.DuxSlider;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ui.csr.SettingsCsrActionButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855780Xav {
    public static final void LIZJ(SettingsCsrActionButton settingsCsrActionButton) {
        if (settingsCsrActionButton != null) {
            settingsCsrActionButton.setMIsOpened(!settingsCsrActionButton.getMIsOpened());
            settingsCsrActionButton.refreshDrawableState();
            settingsCsrActionButton.getMIsOpened();
        }
    }

    public static final void LIZLLL(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null && ViewExtensionsKt.isVisibile(view)) {
                view.setVisibility(8);
            }
        }
    }

    public static final void LIZ(CommonItemView commonItemView, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(commonItemView, "<this>");
        commonItemView.setChecked(z);
        AhaUtil.Companion.getClass();
        if (z) {
            i = R.string.__res_0x7f117bdc;
        } else {
            i = R.string.__res_0x7f117bdb;
        }
        commonItemView.setRightText(C817760Vvn.LJFF(i));
    }

    public static final void LIZIZ(int i, ViewGroup viewGroup) {
        DuxSlider duxSlider;
        if (viewGroup != null && (duxSlider = (DuxSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yka)) != null) {
            duxSlider.setProgress(i);
        }
    }
}
