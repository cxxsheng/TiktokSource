package X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECDetailParamsCheckHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardLiveLink;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardLiveStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Cwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334380Cwz extends FrameLayout implements InterfaceC2163308Su {
    public static final C0CS9 l = new Object() { // from class: X.0CS9
    };
    public Map<Integer, View> a;
    public Disposable b;
    public C332620Cu9 c;
    public String d;
    public InterfaceC324990Chq e;
    public String f;
    public String g;
    public Long h;
    public boolean i;
    public boolean j;
    public int k;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.anc103", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeLiveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C334380Cwz(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0cb4, this, true);
        View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: X.0548
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, AnonymousClass0548.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(AnonymousClass0548 anonymousClass0548, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(anonymousClass0548.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3GuessULikeLiveView$initViews$longClickListener$1", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeLiveView$initViews$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C334380Cwz c334380Cwz = anonymousClass0548.a;
                c334380Cwz.d = "long_press";
                ((AnchorV3GuessULikeFeedbackView) c334380Cwz.LIZ(R.id.apn)).H1(anonymousClass0548.a, null, true);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(LIZ(R.id.aps), onLongClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(LIZ(R.id.apv), onLongClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(LIZ(R.id.apm), onLongClickListener);
        AbstractViewOnClickListenerC324150CgU abstractViewOnClickListenerC324150CgU = new AbstractViewOnClickListenerC324150CgU() { // from class: X.0Cx2
            {
                super(null, null, 3);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) throws JSONException {
                ItemCardLiveStruct itemCardLiveStructLIZIZ;
                ItemCardLiveLink link;
                String liveSchema;
                AdInfoStruct adInfoStructLIZ;
                String promotionId;
                ItemCardProductStruct itemCardProductStructLJFF;
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.g.LIZ(R.id.apn).getVisibility() == 0) {
                    ((AnchorV3GuessULikeFeedbackView) this.g.LIZ(R.id.apn)).H1(this.g, ProfileManager.VERSION, false);
                    return;
                }
                InterfaceC324990Chq interfaceC324990Chq = this.g.e;
                AdInfoStruct adInfoStructLIZ2 = null;
                if (interfaceC324990Chq != null) {
                    interfaceC324990Chq.LIZ("click_ecom_card", null, null, true);
                }
                C334380Cwz c334380Cwz = this.g;
                InterfaceC324990Chq interfaceC324990Chq2 = c334380Cwz.e;
                if (interfaceC324990Chq2 != null) {
                    interfaceC324990Chq2.LJFF(c334380Cwz.c, "blank");
                }
                C332620Cu9 c332620Cu9 = this.g.c;
                if (c332620Cu9 != null && (itemCardLiveStructLIZIZ = c332620Cu9.LIZIZ()) != null && (link = itemCardLiveStructLIZIZ.getLink()) != null && (liveSchema = link.getLiveSchema()) != null) {
                    C334380Cwz c334380Cwz2 = this.g;
                    ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                    String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(eCUrlUtil.replaceOrAppend(liveSchema, "enter_method", "native"), "enter_from_merge", "guessyoulike_product_detail");
                    String str = c334380Cwz2.f;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String strReplaceOrAppend2 = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "request_id", str);
                    C332620Cu9 c332620Cu92 = c334380Cwz2.c;
                    if (c332620Cu92 != null) {
                        adInfoStructLIZ = c332620Cu92.LIZ();
                    } else {
                        adInfoStructLIZ = null;
                    }
                    String strLIZIZ = C334380Cwz.LIZIZ(strReplaceOrAppend2, adInfoStructLIZ, c334380Cwz2.k);
                    ECRouterService.INSTANCE.openSchema(c334380Cwz2.getContext(), strLIZIZ);
                    ECDetailParamsCheckHelper eCDetailParamsCheckHelper = ECDetailParamsCheckHelper.INSTANCE;
                    C332620Cu9 c332620Cu93 = c334380Cwz2.c;
                    if (c332620Cu93 == null || (itemCardProductStructLJFF = c332620Cu93.LJFF()) == null || (promotionId = itemCardProductStructLJFF.getPromotionId()) == null) {
                        promotionId = "";
                    }
                    String str3 = c334380Cwz2.g;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = c334380Cwz2.f;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    eCDetailParamsCheckHelper.checkLiveParams(strLIZIZ, promotionId, "enter_live", str3, str2);
                }
                C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
                C334380Cwz c334380Cwz3 = this.g;
                C332620Cu9 c332620Cu94 = c334380Cwz3.c;
                Long l2 = c334380Cwz3.h;
                c334460Cx7.getClass();
                C334460Cx7.LIZIZ("click", c332620Cu94, l2, UGCMonitor.TYPE_VIDEO);
                C332620Cu9 c332620Cu95 = this.g.c;
                if (c332620Cu95 != null) {
                    adInfoStructLIZ2 = c332620Cu95.LIZ();
                }
                C334460Cx7.LIZJ("click", adInfoStructLIZ2);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.aps), abstractViewOnClickListenerC324150CgU);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.apm), abstractViewOnClickListenerC324150CgU);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.apv), new AbstractViewOnClickListenerC324150CgU() { // from class: X.0Cx1
            {
                super(null, null, 3);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) throws JSONException {
                ItemCardLiveStruct itemCardLiveStructLIZIZ;
                ItemCardLiveLink link;
                String productSchema;
                AdInfoStruct adInfoStructLIZ;
                Intrinsics.checkNotNullParameter(v, "v");
                AdInfoStruct adInfoStructLIZ2 = null;
                if (this.g.LIZ(R.id.apn).getVisibility() == 0) {
                    ((AnchorV3GuessULikeFeedbackView) this.g.LIZ(R.id.apn)).H1(this.g, null, false);
                    return;
                }
                InterfaceC324990Chq interfaceC324990Chq = this.g.e;
                if (interfaceC324990Chq != null) {
                    interfaceC324990Chq.LIZ("click_ecom_card", null, null, true);
                }
                C334380Cwz c334380Cwz = this.g;
                InterfaceC324990Chq interfaceC324990Chq2 = c334380Cwz.e;
                if (interfaceC324990Chq2 != null) {
                    interfaceC324990Chq2.LJFF(c334380Cwz.c, "product");
                }
                C332620Cu9 c332620Cu9 = this.g.c;
                if (c332620Cu9 != null && (itemCardLiveStructLIZIZ = c332620Cu9.LIZIZ()) != null && (link = itemCardLiveStructLIZIZ.getLink()) != null && (productSchema = link.getProductSchema()) != null) {
                    C334380Cwz c334380Cwz2 = this.g;
                    ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                    String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(eCUrlUtil.replaceOrAppend(productSchema, "enter_method", "native"), "enter_from_merge", "guessyoulike_product_detail");
                    String str = c334380Cwz2.f;
                    if (str == null) {
                        str = "";
                    }
                    String strReplaceOrAppend2 = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "request_id", str);
                    C332620Cu9 c332620Cu92 = c334380Cwz2.c;
                    if (c332620Cu92 != null) {
                        adInfoStructLIZ = c332620Cu92.LIZ();
                    } else {
                        adInfoStructLIZ = null;
                    }
                    String strLIZIZ = C334380Cwz.LIZIZ(strReplaceOrAppend2, adInfoStructLIZ, c334380Cwz2.k);
                    ECRouterService.INSTANCE.openSchema(c334380Cwz2.getContext(), strLIZIZ);
                    ECDetailParamsCheckHelper eCDetailParamsCheckHelper = ECDetailParamsCheckHelper.INSTANCE;
                    Uri uri = Uri.parse(strLIZIZ);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    eCDetailParamsCheckHelper.checkDetailParams(uri, "enter_product_detail");
                }
                C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
                C334380Cwz c334380Cwz3 = this.g;
                C332620Cu9 c332620Cu93 = c334380Cwz3.c;
                Long l2 = c334380Cwz3.h;
                c334460Cx7.getClass();
                C334460Cx7.LIZIZ("click", c332620Cu93, l2, "card");
                C332620Cu9 c332620Cu94 = this.g.c;
                if (c332620Cu94 != null) {
                    adInfoStructLIZ2 = c332620Cu94.LIZ();
                }
                C334460Cx7.LIZJ("click", adInfoStructLIZ2);
            }
        });
        this.d = "";
        this.h = 0L;
        SystemClock.elapsedRealtime();
        this.i = true;
    }

    public static String LIZIZ(String str, AdInfoStruct adInfoStruct, int i) {
        String rawData;
        JSONObject jSONObjectLJIJI;
        JSONObject jSONObjectOptJSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (adInfoStruct == null) {
            rawData = null;
        } else {
            try {
                rawData = adInfoStruct.getRawData();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.v.anc103", "apadp", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
                return str;
            }
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(rawData);
        if (strTakeIfNotEmpty != null && (jSONObjectLJIJI = C337620D5h.LJIJI(strTakeIfNotEmpty)) != null && (jSONObjectOptJSONObject = jSONObjectLJIJI.optJSONObject("raw_ad_data")) != null) {
            ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
            String strOptString = jSONObjectOptJSONObject.optString("creative_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(str, "creative_id", strOptString);
            String strOptString2 = jSONObjectOptJSONObject.optString("log_extra");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strReplaceOrAppend2 = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "log_extra", strOptString2);
            String strOptString3 = jSONObjectOptJSONObject.optString("ad_id");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strReplaceOrAppend3 = eCUrlUtil.replaceOrAppend(eCUrlUtil.replaceOrAppend(eCUrlUtil.replaceOrAppend(strReplaceOrAppend2, "ad_id", strOptString3), "is_other_channel", "effective_ad"), "outflow_order", String.valueOf(i));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creative_id", jSONObjectOptJSONObject.optString("creative_id"));
            jSONObject.put("log_extra", jSONObjectOptJSONObject.optString("log_extra"));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            String strReplaceOrAppend4 = eCUrlUtil.replaceOrAppend(strReplaceOrAppend3, "IESLiveEffectAdTrackExtraServiceKey", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("creative_id", jSONObjectOptJSONObject.optString("creative_id"));
            jSONObject2.put("log_extra", jSONObjectOptJSONObject.optString("log_extra"));
            jSONObject2.put("is_other_channel", "effective_ad");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
            String strReplaceOrAppend5 = eCUrlUtil.replaceOrAppend(strReplaceOrAppend4, "extra_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
            jSONObject2.put("outflow_order", String.valueOf(i));
            JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(Uri.parse(strReplaceOrAppend5).getQueryParameter("ecom_live_params"));
            if (jSONObjectLJIJI2 != null) {
                jSONObjectLJIJI2.put("pass_through_log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI2);
            }
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            str = eCUrlUtil.replaceOrAppend(strReplaceOrAppend5, "ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return str;
        }
        return str;
    }
}
