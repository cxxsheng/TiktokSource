package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747060TCb extends C747210TCq {
    public final int c;
    public final CommonItemView d;
    public final View e;

    public final void j2(C746740TAv publishSettingModel) {
        Intrinsics.checkNotNullParameter(publishSettingModel, "publishSettingModel");
        boolean z = !publishSettingModel.LJ;
        publishSettingModel.LJ = z;
        this.d.setChecked(z);
        publishSettingModel.LJFF.invoke(Boolean.valueOf(publishSettingModel.LJ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C747060TCb(View view, int i, C747180TCn settingPanelModel) {
        super(view, settingPanelModel);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(settingPanelModel, "settingPanelModel");
        this.c = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.eco);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f_b_res_0x7f0a2c68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
