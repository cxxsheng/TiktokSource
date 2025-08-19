package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.QAInfo;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1518505qG extends RoundedRelativeLayout implements InterfaceC2175308Xk {
    public final View b;
    public final LinearLayout c;
    public final RemoteImageView d;
    public final DmtTextView e;
    public final AppCompatImageView f;
    public final DmtTextView g;
    public final DuxImageView h;
    public PoiBundle i;
    public QAInfo j;

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.i = poiBundle;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.poi97", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiUgcRecommendEmptyLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1518505qG(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d29c1, this);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226));
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t___res_0x7f0a853d);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_8_res_0x7f0a853b);
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t___res_0x7f0a853e);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t___res_0x7f0a8540);
        this.f = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_7_res_0x7f0a853a);
        this.h = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t___res_0x7f0a853f);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.g = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setText(getContext().getResources().getString(R.string.__res_0x7f116b04));
        }
    }

    @Override // X.InterfaceC2175308Xk
    public final void LIZ(String creationId, QAInfo qAInfo) {
        boolean z;
        DmtTextView dmtTextView;
        AppCompatImageView appCompatImageView;
        String footerPromptText;
        String redirectUrl;
        List<String> urlList;
        RemoteImageView remoteImageView;
        List<String> urlList2;
        DmtTextView dmtTextView2;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (qAInfo == null) {
            return;
        }
        this.j = qAInfo;
        String headerModuleTitle = qAInfo.getHeaderModuleTitle();
        if (headerModuleTitle != null && headerModuleTitle.length() > 0 && (dmtTextView2 = this.g) != null) {
            dmtTextView2.setText(headerModuleTitle);
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS4S0300000_2(linearLayout, this, qAInfo, 138));
        }
        FrescoHelper.LJIIJJI(qAInfo.getIconUrl(), this.d);
        DmtTextView dmtTextView3 = this.e;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(qAInfo.getFooterPromptText());
        }
        UrlModel iconUrl = qAInfo.getIconUrl();
        if (iconUrl != null && (urlList2 = iconUrl.getUrlList()) != null && !urlList2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (remoteImageView = this.d) != null) {
            remoteImageView.setVisibility(8);
        }
        String footerPromptText2 = qAInfo.getFooterPromptText();
        if ((footerPromptText2 == null || footerPromptText2.length() == 0) && (dmtTextView = this.e) != null) {
            dmtTextView.setVisibility(8);
        }
        String redirectUrl2 = qAInfo.getRedirectUrl();
        if ((redirectUrl2 == null || redirectUrl2.length() == 0) && (appCompatImageView = this.f) != null) {
            appCompatImageView.setVisibility(8);
        }
        UrlModel iconUrl2 = qAInfo.getIconUrl();
        if ((iconUrl2 == null || (urlList = iconUrl2.getUrlList()) == null || urlList.isEmpty()) && (((footerPromptText = qAInfo.getFooterPromptText()) == null || footerPromptText.length() == 0) && ((redirectUrl = qAInfo.getRedirectUrl()) == null || redirectUrl.length() == 0))) {
            View view = this.b;
            if (view != null) {
                view.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        if (qAInfo.getUgcEmtpy() && qAInfo.getFolded() == 1) {
            DuxImageView duxImageView = this.h;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            DuxImageView duxImageView2 = this.h;
            if (duxImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS18S0200000_4(duxImageView2, this, 305));
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.h;
        if (duxImageView3 == null) {
            return;
        }
        duxImageView3.setVisibility(8);
    }
}
