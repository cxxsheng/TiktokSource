package X;

import Y.ACListenerS9S1200000_23;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018540cVF extends RoundLinearLayout {
    public final C1018590cVK b;
    public final SmartImageView c;
    public final DuxTextView d;

    public final C16OB getTrackResponder() {
        InterfaceC1916910zsE interfaceC1916910zsE;
        C1018590cVK c1018590cVK = this.b;
        if (c1018590cVK != null && (interfaceC1916910zsE = c1018590cVK.LIZIZ) != null) {
            return new C16OB(interfaceC1916910zsE);
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.baseview.RoundLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.v.poi198.SuperDiscountPointView", "com_bytedance_locallife_pdp_headimage_view_point_SuperDiscountPointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVO(C968310bCE c968310bCE) {
        String strLIZ;
        String strLIZJ;
        if (c968310bCE == null || (strLIZ = c968310bCE.LIZ()) == null) {
            strLIZ = "https://lf3-static.bytednsdoc.com/obj/eden-cn/sluuhoj_nupalryht_ssht/ljhwZthlaukjlkulzlp/discounts_channel/icon.png";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ);
        lightenImageRequestBuilderLoad.into(this.c);
        lightenImageRequestBuilderLoad.display();
        if (c968310bCE == null || (strLIZJ = c968310bCE.LIZJ()) == null) {
            strLIZJ = "为何有超值团";
        }
        this.d.setText(strLIZJ);
        C16OB trackResponder = getTrackResponder();
        if (trackResponder != null) {
            trackResponder.LIZIZ("groupbuy_detail_module_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("module_type", "czt_reason_guide"), TuplesKt.to("enter_from", "project_detail_page"), TuplesKt.to("czt_reason", strLIZJ)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS9S1200000_23(this, c968310bCE, strLIZJ, 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1018540cVF(Context context, C1018590cVK c1018590cVK) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = c1018590cVK;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21a3, this, true);
        setOrientation(0);
        setGravity(16);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        setRadius(C1906080zal.LIZIZ(10));
        setPadding(C1906080zal.LIZIZ(7), 0, C1906080zal.LIZIZ(7), 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.image_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.image_view)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.content)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
