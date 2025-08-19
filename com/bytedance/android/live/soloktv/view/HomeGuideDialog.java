package com.bytedance.android.live.soloktv.view;

import X.C1927107Zy;
import X.C668970Q5s;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS704S0100000_15;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.livesdk.config.SoloUiKtvConfig;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class HomeGuideDialog extends BaseKtvDialogFragment {
    public Function0<Unit> comfirmFunc;
    public final SoloUiKtvConfig soloUiConfig;
    public final String titleImageUrl;

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "HomeGuideDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0b86;
    }

    public final Function0<Unit> getComfirmFunc() {
        return this.comfirmFunc;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        setOnDismissListener(new ADListenerS704S0100000_15(this, 1));
    }

    public HomeGuideDialog() {
        SoloUiKtvConfig soloUiKtvConfigLJJJZ = C668970Q5s.LJJJZ();
        this.soloUiConfig = soloUiKtvConfigLJJJZ;
        String guideImg = soloUiKtvConfigLJJJZ.getGuideImg();
        this.titleImageUrl = guideImg == null ? C1927107Zy.LIZ((String) C668970Q5s.LJIL.getValue(null, C668970Q5s.LIZ[21])) : guideImg;
    }

    public final void setComfirmFunc(Function0<Unit> function0) {
        this.comfirmFunc = function0;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (view instanceof ViewGroup) {
            setCancelable(false);
            ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 363);
            String guideTip1 = this.soloUiConfig.getGuideTip1();
            if (guideTip1 != null && guideTip1.length() > 0) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
                if (textView != null) {
                    textView.setText(guideTip1);
                }
                textView.setVisibility(0);
            }
            String guideTip2 = this.soloUiConfig.getGuideTip2();
            if (guideTip2 != null && guideTip2.length() > 0) {
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.des);
                if (textView2 != null) {
                    textView2.setText(guideTip2);
                }
                textView2.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d9v);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(aLambdaS899S0100000_15, (Function1<? super View, Unit>) 515));
            }
            ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.muz), ImageModel.genBy(this.titleImageUrl), R.color.__res_0x7f062295);
        }
    }
}
