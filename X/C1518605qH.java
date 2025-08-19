package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.QAInfo;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1518605qH extends RoundedRelativeLayout implements InterfaceC2175308Xk {
    public final PoiBundle b;
    public Map<Integer, View> c;
    public QAInfo d;
    public String e;

    public final View LIZIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedRelativeLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.poi72", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiUgcCommentEmptyLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1518605qH(Context context, PoiBundle poiBundle) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = poiBundle;
        this.c = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d29b8, this);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060226));
    }

    @Override // X.InterfaceC2175308Xk
    public final void LIZ(String creationId, QAInfo qAInfo) {
        String schemaContent;
        int i;
        String schemaContent2;
        String rateContent;
        String nextRateContent;
        int iIndexOf$default;
        UrlModel rateImg;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (qAInfo == null) {
            return;
        }
        this.e = creationId;
        this.d = qAInfo;
        String headerModuleTitle = qAInfo.getHeaderModuleTitle();
        int i2 = 0;
        if (headerModuleTitle != null && headerModuleTitle.length() > 0) {
            ((TextView) LIZIZ(R.id._2y4_res_0x7f0abbfd)).setText(headerModuleTitle);
        }
        QAInfo qAInfo2 = this.d;
        if (qAInfo2 != null && (rateImg = qAInfo2.getRateImg()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(rateImg));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.callerId("poi_ugc_empty_comment_icon");
            lightenImageRequestBuilderLoad.into((ISmartImageView) LIZIZ(R.id.nc3));
            lightenImageRequestBuilderLoad.display();
        }
        QAInfo qAInfo3 = this.d;
        if (qAInfo3 != null && (rateContent = qAInfo3.getRateContent()) != null && rateContent.length() > 0) {
            ((TextView) LIZIZ(R.id._2y1_res_0x7f0abbfa)).setText(rateContent);
            QAInfo qAInfo4 = this.d;
            if (qAInfo4 != null && (nextRateContent = qAInfo4.getNextRateContent()) != null && nextRateContent.length() > 0 && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) rateContent, nextRateContent, 0, false, 6, (Object) null)) >= 0) {
                int iMin = Math.min(nextRateContent.length() + iIndexOf$default, rateContent.length());
                TextView textView = (TextView) LIZIZ(R.id._2y1_res_0x7f0abbfa);
                String strSubstring = rateContent.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                textView.setText(strSubstring);
                TextView textView2 = (TextView) LIZIZ(R.id._2y3_res_0x7f0abbfc);
                String strSubstring2 = rateContent.substring(iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                textView2.setText(strSubstring2);
                TextView textView3 = (TextView) LIZIZ(R.id._2y2_res_0x7f0abbfb);
                String strSubstring3 = rateContent.substring(iIndexOf$default, iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                textView3.setText(strSubstring3);
                LIZIZ(R.id._2y2_res_0x7f0abbfb).setVisibility(0);
            }
        }
        View viewLIZIZ = LIZIZ(R.id.cl7);
        if (viewLIZIZ != null) {
            QAInfo qAInfo5 = this.d;
            if (qAInfo5 != null && (schemaContent2 = qAInfo5.getSchemaContent()) != null && schemaContent2.length() != 0) {
                i = 0;
            } else {
                i = 8;
            }
            viewLIZIZ.setVisibility(i);
        }
        QAInfo qAInfo6 = this.d;
        if (qAInfo6 != null && (schemaContent = qAInfo6.getSchemaContent()) != null && schemaContent.length() > 0) {
            ((TextView) LIZIZ(R.id.cl7)).setText(schemaContent);
        }
        DmtButton dmtButton = (DmtButton) LIZIZ(R.id.cl7);
        if (dmtButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS18S0200000_4(dmtButton, this, 302));
        }
        ImageView imageView = (ImageView) LIZIZ(R.id.nc4);
        if (imageView != null) {
            QAInfo qAInfo7 = this.d;
            if (qAInfo7 == null || qAInfo7.getFolded() != 1) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        DuxImageView duxImageView = (DuxImageView) LIZIZ(R.id.nc4);
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 304));
        }
    }
}
