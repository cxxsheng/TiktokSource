package X;

import Y.ACListenerS4S0300000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0quZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572400quZ extends AbstractC1572370quW {
    @Override // X.AbstractC1572370quW
    public final String LIZIZ() {
        return "3349";
    }

    @Override // X.AbstractC1572370quW
    public final int LIZJ() {
        return R.layout.__res_0x7f0d1102;
    }

    public static void LJI(View view, Aweme aweme, View.OnClickListener onClickListener, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && aweme.isLive() && onClickListener != null) {
            onClickListener.onClick(view);
        } else if (!AbstractC1572370quW.LIZLLL(view.getContext(), aweme) && onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "realtime_click", null);
            c19818112ZcLJ.LIZLLL(str, "refer");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    @Override // X.AbstractC1572370quW
    public final void LJ(ViewGroup viewContainer, JSONObject componentData, Aweme aweme, View.OnClickListener onClickListener) {
        int i;
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewContainer, new ACListenerS4S0300000_2(this, aweme, onClickListener, 174));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.divide_line);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (TiktokSkinHelper.isNightMode()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewContainer.getContext(), R.color.__res_0x7f060289));
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewContainer.getContext(), R.color.__res_0x7f06028a));
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.cv4);
        if (textView != null) {
            textView.setText(componentData.optString("card_title"));
            if (TiktokSkinHelper.isNightMode()) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewContainer.getContext(), R.color.__res_0x7f060289));
            } else {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewContainer.getContext(), R.color.__res_0x7f06028a));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS4S0300000_2(this, aweme, onClickListener, 175));
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.cvz);
        if (smartImageView != null) {
            String strOptString = componentData.optString("card_icon");
            if (strOptString == null) {
                strOptString = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strOptString);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS4S0300000_2(this, aweme, onClickListener, 176));
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.cvy);
        if (simpleDraweeView != null) {
            if (TiktokSkinHelper.isNightMode()) {
                i = R.drawable.__res_0x7f080eed;
            } else {
                i = R.drawable.__res_0x7f080eec;
            }
            simpleDraweeView.setImageResource(i);
        }
    }
}
