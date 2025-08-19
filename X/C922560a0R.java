package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922560a0R extends AbstractC922540a0P {
    public static final /* synthetic */ int u = 0;
    public final DmtTextView j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f2697m;
    public final ViewGroup n;
    public final DmtTextView o;
    public final DmtTextView p;
    public final DmtTextView q;
    public final IAdSupportService r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final ACListenerS35S0200000_22 f2698t;

    private final String getAdSpanStr() {
        return " [t]";
    }

    @Override // X.AbstractC923030a1C
    public String getTagString() {
        return "AdPlatfromExtendAreaView";
    }

    @Override // X.AbstractC923030a1C
    public PreviewExtendArea getData() {
        return getMExtendData();
    }

    @Override // X.AbstractC923030a1C
    public final void LJIIIIZZ() {
        Integer enableClickableArea;
        DmtTextView dmtTextView = this.j;
        if (dmtTextView != null) {
            dmtTextView.setText((CharSequence) null);
        }
        DmtTextView dmtTextView2 = this.k;
        if (dmtTextView2 != null) {
            dmtTextView2.setText((CharSequence) null);
        }
        DmtTextView dmtTextView3 = this.l;
        if (dmtTextView3 != null) {
            dmtTextView3.setText((CharSequence) null);
        }
        DmtTextView dmtTextView4 = this.o;
        if (dmtTextView4 != null) {
            dmtTextView4.setText((CharSequence) null);
        }
        DmtTextView dmtTextView5 = this.p;
        if (dmtTextView5 != null) {
            dmtTextView5.setText((CharSequence) null);
        }
        DmtTextView dmtTextView6 = this.q;
        if (dmtTextView6 != null) {
            dmtTextView6.setText((CharSequence) null);
        }
        DmtTextView dmtTextView7 = this.s;
        if (dmtTextView7 != null) {
            dmtTextView7.setText((CharSequence) null);
        }
        DmtTextView dmtTextView8 = this.f2697m;
        if (dmtTextView8 != null) {
            dmtTextView8.setText((CharSequence) null);
        }
        ViewGroup viewGroup = this.n;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        PreviewExtendArea mExtendData = getMExtendData();
        if (mExtendData != null && (enableClickableArea = mExtendData.getEnableClickableArea()) != null && enableClickableArea.intValue() != 0) {
            SmartImageView mPreIcon = getMPreIcon();
            if (mPreIcon != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPreIcon, null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        }
        View mExtendContainer = getMExtendContainer();
        if (mExtendContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mExtendContainer, null);
        }
    }

    @Override // X.AbstractC922540a0P, X.AbstractC923030a1C, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.LiveAdPlatformExtendAreaView", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_LiveAdPlatformExtendAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC923030a1C
    public final boolean LIZIZ(PreviewExtendArea previewExtendArea) {
        List<Part> rightPart;
        List<Part> midPart;
        List<Part> bottomPart;
        List<Part> rightPart2;
        List<Part> midPart2;
        PreviewExtendArea data = getData();
        List<Part> bottomPart2 = null;
        if (data != null) {
            rightPart = data.getRightPart();
        } else {
            rightPart = null;
        }
        String strLIZLLL = AbstractC923030a1C.LIZLLL(rightPart);
        if (data != null) {
            midPart = data.getMidPart();
        } else {
            midPart = null;
        }
        String strLIZLLL2 = AbstractC923030a1C.LIZLLL(midPart);
        if (data != null) {
            bottomPart = data.getBottomPart();
        } else {
            bottomPart = null;
        }
        String strLIZLLL3 = AbstractC923030a1C.LIZLLL(bottomPart);
        if (previewExtendArea != null) {
            rightPart2 = previewExtendArea.getRightPart();
        } else {
            rightPart2 = null;
        }
        String strLIZLLL4 = AbstractC923030a1C.LIZLLL(rightPart2);
        if (previewExtendArea != null) {
            midPart2 = previewExtendArea.getMidPart();
        } else {
            midPart2 = null;
        }
        String strLIZLLL5 = AbstractC923030a1C.LIZLLL(midPart2);
        if (previewExtendArea != null) {
            bottomPart2 = previewExtendArea.getBottomPart();
        }
        String strLIZLLL6 = AbstractC923030a1C.LIZLLL(bottomPart2);
        if (TextUtils.equals(strLIZLLL, strLIZLLL4) && TextUtils.equals(strLIZLLL2, strLIZLLL5) && TextUtils.equals(strLIZLLL3, strLIZLLL6)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC922540a0P
    public final void LJIIIZ(Room room) throws JSONException {
        String ownerUserIdString;
        Long lValueOf;
        long j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject = new JSONObject();
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        jSONObject.put("anchor_id", ownerUserIdString);
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("room_id", lValueOf);
        jSONObject.put("change_type", 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        VHPreviewContext previewContext = getPreviewContext();
        if (previewContext != null) {
            j = previewContext.T;
        } else {
            j = 0;
        }
        jSONObject.put("card_show_duration", jCurrentTimeMillis - j);
        linkedHashMap.put("ad_extra_data", jSONObject);
        linkedHashMap.put("refer", "card");
        IAdSupportService iAdSupportService = this.r;
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(mAweme);
        }
        iAdSupportService.onAdEvent("draw_ad", "othershow", awemeRawAdLIZIZ, linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C922560a0R(int i, Context context, VHPreviewContext vHPreviewContext) throws Throwable {
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        DmtTextView dmtTextView4;
        ViewGroup viewGroup;
        DmtTextView dmtTextView5;
        DmtTextView dmtTextView6;
        DmtTextView dmtTextView7;
        super(i, context, vHPreviewContext);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = LiveAdSupportService.LJIJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, true);
        setMExtendContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o5o);
        } else {
            smartImageView = null;
        }
        setMPreIcon(smartImageView);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_n_res_0x7f0a721a);
        } else {
            dmtTextView = null;
        }
        this.j = dmtTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_m_res_0x7f0a7219);
        } else {
            dmtTextView2 = null;
        }
        this.k = dmtTextView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_q_res_0x7f0a721d);
        } else {
            dmtTextView3 = null;
        }
        this.l = dmtTextView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_i_res_0x7f0a7215);
        } else {
            dmtTextView4 = null;
        }
        this.f2697m = dmtTextView4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_k_res_0x7f0a12b2);
        } else {
            viewGroup = null;
        }
        this.n = viewGroup;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_m_res_0x7f0a12b4);
        } else {
            dmtTextView5 = null;
        }
        this.o = dmtTextView5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView6 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_l_res_0x7f0a12b3);
        } else {
            dmtTextView6 = null;
        }
        this.p = dmtTextView6;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView7 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_n_res_0x7f0a12b5);
        } else {
            dmtTextView7 = null;
        }
        this.q = dmtTextView7;
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v__) : null;
        this.f2698t = new ACListenerS35S0200000_22(vHPreviewContext, this, 34);
    }

    @Override // X.AbstractC923030a1C
    public final void LIZ(PreviewExtendArea previewExtendArea, Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme mAweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeTextLabelModel label;
        super.LIZ(previewExtendArea, aweme, str);
        if (previewExtendArea == null) {
            return;
        }
        ImageModel extendIcon = previewExtendArea.getExtendIcon();
        List<String> list = null;
        if (extendIcon != null) {
            list = extendIcon.mUrls;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.into(getMPreIcon());
        lightenImageRequestBuilderLoad.display();
        List<Part> midPart = previewExtendArea.getMidPart();
        if (midPart != null && !midPart.isEmpty()) {
            LJI(this.j, this.k, this.l, midPart, false, 0);
            List<Part> bottomPart = previewExtendArea.getBottomPart();
            if (bottomPart != null && !bottomPart.isEmpty()) {
                ViewGroup viewGroup = this.n;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                LJI(this.o, this.p, this.q, bottomPart, false, 0);
            } else {
                ViewGroup viewGroup2 = this.n;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null) {
                List<Part> rightPart = previewExtendArea.getRightPart();
                if (rightPart == null) {
                    rightPart = CollectionsKt__CollectionsKt.emptyList();
                }
                dmtTextView.setText(LIZJ(rightPart, this.s, false, 0));
            }
            DmtTextView dmtTextView2 = this.f2697m;
            if (dmtTextView2 != null && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLabel() != null && (mAweme = getMAweme()) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(mAweme)) != null && (label = awemeRawAdLIZIZ2.getLabel()) != null) {
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) getAdSpanStr());
                C04BV c04bv = new C04BV(getContext(), label.getBgColor(), label.getLabelName(), label.getTextColor());
                c04bv.l = label.isAdHollowText();
                spannableStringBuilderAppend.setSpan(c04bv, 1, getAdSpanStr().length(), 17);
                dmtTextView2.setText(spannableStringBuilderAppend);
            }
            View mExtendContainer = getMExtendContainer();
            if (mExtendContainer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mExtendContainer, this.f2698t);
                return;
            }
            return;
        }
        C915890Zpg.LIZLLL(this);
    }
}
