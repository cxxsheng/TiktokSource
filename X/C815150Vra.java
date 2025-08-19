package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS5S1300000_19;
import Y.ARunnableS75S0300000_2;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import t.TimonTransmit;

/* renamed from: X.0Vra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815150Vra {
    public static void LJ(LinearLayout linearLayout) {
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ngi);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._269_res_0x7f0abd47);
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f060097));
            textView.setMaxLines(2);
        }
        if (simpleDraweeView != null) {
            ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            layoutParams.width = UnitUtils.dp2px(13.0d);
            layoutParams.height = UnitUtils.dp2px(13.0d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.rightMargin = UnitUtils.dp2px(0.0d);
            marginLayoutParams.leftMargin = UnitUtils.dp2px(0.0d);
            simpleDraweeView.setImageResource(R.drawable.__res_0x7f081413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        }
    }

    public static void LIZ(AwemeRiskModel awemeRiskModel, LinearLayout linearLayout) {
        if (awemeRiskModel == null) {
            return;
        }
        LIZIZ(awemeRiskModel.getIconUrl(), R.drawable.__res_0x7f081415, linearLayout);
    }

    public static void LIZJ(Aweme aweme, LinearLayout linearLayout) {
        LJI(linearLayout, aweme.getHiddenVideoInfo());
        LIZIZ(null, R.drawable.__res_0x7f08141c, linearLayout);
        linearLayout.setClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, aweme, 603));
    }

    public static void LJI(LinearLayout linearLayout, String str) {
        if (TextUtils.isEmpty(str)) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._269_res_0x7f0abd47);
        if (textView != null) {
            textView.setText(str);
            textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(linearLayout.getResources(), R.color.SDQuaternary));
        }
        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(linearLayout.getResources(), R.color.SDQuaternary));
    }

    public static void LIZIZ(String str, int i, LinearLayout linearLayout) {
        int iDp2px;
        float f;
        float f2;
        final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ngi);
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._269_res_0x7f0abd47);
        if (appCompatTextView != null) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            C815170Vrc c815170VrcLJFF = c21620319cc.LIZJ().LJFF();
            if (c815170VrcLJFF != null) {
                f2 = c815170VrcLJFF.LIZIZ;
            } else {
                if (FeedMainModuleLargeFontAdaption.LIZ()) {
                    f = c21620319cc.dataService().LJFF().LIZ;
                } else {
                    f = 1 * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                }
                f2 = f * 12.0f;
            }
            appCompatTextView.setTextSize(1, f2);
            appCompatTextView.setMaxLines(1);
        }
        if (smartImageView != null) {
            smartImageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(smartImageView.getResources(), R.color.__res_0x7f060097)));
            if (!TextUtils.isEmpty(str)) {
                Lighten.load(str).loadBitmap(new DummyImageLoadListener() { // from class: X.0VrZ
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        float height;
                        float width;
                        if (bitmap != null && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UnitUtils.dp2px(1.0d);
                            bitmap.getHeight();
                            bitmap.getWidth();
                            C815170Vrc c815170VrcLJFF2 = C21620319cc.LIZIZ.LIZJ().LJFF();
                            if (c815170VrcLJFF2 != null) {
                                width = c815170VrcLJFF2.LIZ;
                                height = width;
                            } else {
                                height = (bitmap.getHeight() * C815130VrY.LIZ()) / 3.0f;
                                width = (bitmap.getWidth() * C815130VrY.LIZ()) / 3.0f;
                            }
                            layoutParams.width = UnitUtils.dp2px(width);
                            layoutParams.height = UnitUtils.dp2px(height);
                            SmartImageView smartImageView2 = smartImageView;
                            TimonTransmit.android_view_View_post(smartImageView2, new ARunnableS75S0300000_2(smartImageView2, layoutParams, bitmap, 1));
                        }
                    }
                });
                return;
            }
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            UnitUtils.dp2px(16.0d);
            if (C21620319cc.LIZIZ.LIZJ().LJFF() != null) {
                iDp2px = UnitUtils.dp2px(r0.LIZ);
            } else {
                iDp2px = UnitUtils.dp2px(C815130VrY.LIZ() * 16.0d);
            }
            layoutParams.width = iDp2px;
            layoutParams.height = iDp2px;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = UnitUtils.dp2px(3.0d);
            smartImageView.setImageResource(i);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = UnitUtils.dp2px(-2.0d);
            marginLayoutParams.rightMargin = UnitUtils.dp2px(-2.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        }
    }

    public static void LIZLLL(View view, int i, int i2, boolean z) {
        int i3 = ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin;
        if (z) {
            if (i3 < 0) {
                C10787043q.LIZIZ(i3, 0, i2, view).start();
            }
        } else {
            if (i3 < 0) {
                return;
            }
            C10787043q.LIZIZ(i3, i, i2, view).start();
        }
    }

    public static void LJFF(Aweme aweme, String str, LinearLayout linearLayout, View.OnClickListener onClickListener) {
        AwemeRiskModel awemeRiskModel = aweme.getAwemeRiskModel();
        if (C21629519e6.LJJLL(aweme) && !StringUtils.isEmpty(awemeRiskModel.getUrl())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS5S1300000_19(onClickListener, aweme, str, awemeRiskModel, 1));
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._48i_res_0x7f0aca1d)).setVisibility(0);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._48i_res_0x7f0aca1d)).setVisibility(8);
        }
    }
}
