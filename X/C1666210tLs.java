package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.common.product.ProductEntranceEvent;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666210tLs extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1666920tN1 abstractC1666920tN1 = new AbstractC1666920tN1(context) { // from class: X.0ta8
            public String n;

            @Override // X.AbstractC1666920tN1
            public final void LIZJ() {
            }

            @Override // X.AbstractC1666920tN1
            public final void LJ() {
            }

            @Override // X.AbstractC1666920tN1
            public String getBubbleTitle() {
                return "";
            }

            @Override // X.AbstractC1666920tN1
            public final View LIZ() {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                LinearLayout linearLayout = new LinearLayout(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                DmtTextView dmtTextView = new DmtTextView(getContext());
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse));
                dmtTextView.setTextSize(12.0f);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 4.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams2);
                dmtTextView.setMaxLines(1);
                dmtTextView.setGravity(16);
                String string = getContext().getString(R.string.__res_0x7f118ce8);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                dmtTextView.setText(string);
                TextPaint paint = dmtTextView.getPaint();
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
                AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
                autoRTLImageView.setImageResource(R.drawable.__res_0x7f085f0d);
                linearLayout.addView(dmtTextView);
                linearLayout.addView(autoRTLImageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 16));
                return linearLayout;
            }

            @Override // X.AbstractC1666920tN1
            public final void LIZIZ() throws JSONException {
                String attr;
                C1665280tKN c1665280tKN;
                String str;
                JSONObject jSONObject;
                String str2;
                JSONObject jSONObject2;
                String str3;
                Integer numValueOf;
                String extra;
                String strOptString;
                JSONObject jSONObject3;
                String strOptString2;
                String strOptString3;
                AnchorInfo anchorInfo;
                String authorUid;
                String str4;
                String secAuthorUid;
                String str5;
                String str6;
                String aid;
                Integer numValueOf2;
                String promotionId;
                Integer numValueOf3;
                String authorUid2;
                Integer numValueOf4;
                SimplePromotion promotion;
                SimplePromotion promotion2;
                InteractStickerStruct data = getData();
                if (data != null) {
                    attr = data.getAttr();
                } else {
                    attr = null;
                }
                if (getData() != null && attr != null && attr.length() != 0) {
                    InteractStickerParams interactStickerParams = getInteractStickerParams();
                    if (interactStickerParams != null) {
                        c1665280tKN = interactStickerParams.LJIJI;
                    } else {
                        c1665280tKN = null;
                    }
                    String strOptString4 = "";
                    if (c1665280tKN == null || (str = c1665280tKN.LJFF) == null) {
                        str = "";
                    }
                    try {
                        jSONObject = new JSONObject(str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.pro14.pro46", "jutvi", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    if (c1665280tKN != null) {
                        str2 = c1665280tKN.LJI;
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        if (c1665280tKN != null) {
                            strOptString4 = c1665280tKN.LJI;
                        } else {
                            strOptString4 = null;
                        }
                    } else {
                        try {
                            strOptString4 = jSONObject.optString("entrance_info");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.com.pro14.pro46", "jutvi", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (strOptString4 != null) {
                        try {
                            if (strOptString4.length() > 0) {
                                jSONObject2 = new JSONObject(strOptString4);
                            } else {
                                jSONObject2 = new JSONObject();
                            }
                            if (c1665280tKN != null) {
                                str3 = c1665280tKN.LJII;
                            } else {
                                str3 = null;
                            }
                            jSONObject2.put("previous_page", str3);
                            jSONObject2.put("source_method", "product_card");
                            jSONObject2.put("request_id", jSONObject.optString("request_id"));
                            jSONObject2.put("ecom_icon", String.valueOf(0));
                            jSONObject2.put("fast_type", C16EO.LJIILIIL(getAweme()));
                            Aweme aweme = getAweme();
                            if (aweme != null) {
                                numValueOf = Integer.valueOf(aweme.getAwemeType());
                            } else {
                                numValueOf = null;
                            }
                            jSONObject2.put("aweme_type", String.valueOf(numValueOf));
                            try {
                                Aweme aweme2 = getAweme();
                                if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
                                    extra = anchorInfo.getExtra();
                                } else {
                                    extra = null;
                                }
                                JSONArray jSONArray = new JSONArray(extra);
                                if (jSONArray.length() > 0 && (jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0)) != null && (strOptString2 = jSONObject3.optString("anchor_content")) != null && (strOptString3 = new JSONObject(strOptString2).optString("pack_info")) != null) {
                                    strOptString = new JSONObject(strOptString3).optString("anchor_source");
                                } else {
                                    strOptString = null;
                                }
                                if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                                    jSONObject2.put("share_object", "share_to_story");
                                    jSONObject2.put("share_content", "product_detail");
                                }
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.st.com.pro14.pro46", "jutvi", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                            strOptString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.st.com.pro14.pro46", "jutvi", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else {
                        strOptString4 = null;
                    }
                    if (this.n.length() != 0) {
                        C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://ec_goods_detail/");
                        Aweme aweme3 = getAweme();
                        if (aweme3 != null) {
                            authorUid = aweme3.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        c1440650nU4.LIZLLL("kol_id", authorUid);
                        if (c1665280tKN != null) {
                            str4 = c1665280tKN.LIZ;
                        } else {
                            str4 = null;
                        }
                        c1440650nU4.LIZLLL("source_page", str4);
                        c1440650nU4.LIZLLL("promotion_id", this.n);
                        c1440650nU4.LIZLLL("ecom_entrance_form", "product_card");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("entrance_info", strOptString4);
                        c1440650nU4.LIZLLL("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                        JSONObject jSONObject5 = new JSONObject();
                        Aweme aweme4 = getAweme();
                        if (aweme4 != null) {
                            secAuthorUid = aweme4.getSecAuthorUid();
                        } else {
                            secAuthorUid = null;
                        }
                        jSONObject5.put("sec_author_id", secAuthorUid);
                        c1440650nU4.LIZLLL("request_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                        String strLJ = c1440650nU4.LJ();
                        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
                        SmartRouter.buildRoute(getContext(), strLJ).open();
                        if (getContext() instanceof Activity) {
                            Context context2 = getContext();
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                            ((Activity) context2).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                        ProductEntranceEvent productEntranceEvent = new ProductEntranceEvent();
                        if (c1665280tKN != null) {
                            str5 = c1665280tKN.LIZ;
                        } else {
                            str5 = null;
                        }
                        productEntranceEvent.LJIJJ = str5;
                        if (c1665280tKN != null) {
                            str6 = c1665280tKN.LJII;
                        } else {
                            str6 = null;
                        }
                        productEntranceEvent.LJIJJLI = str6;
                        Aweme aweme5 = getAweme();
                        if (aweme5 != null) {
                            aid = aweme5.getAid();
                        } else {
                            aid = null;
                        }
                        productEntranceEvent.LJIL = aid;
                        productEntranceEvent.LJJ = this.n;
                        Aweme aweme6 = getAweme();
                        if (aweme6 != null && (promotion2 = aweme6.getPromotion()) != null) {
                            numValueOf2 = Integer.valueOf(promotion2.getPromotionSource());
                        } else {
                            numValueOf2 = null;
                        }
                        productEntranceEvent.LJJI = String.valueOf(numValueOf2);
                        Aweme aweme7 = getAweme();
                        if (aweme7 != null && (promotion = aweme7.getPromotion()) != null) {
                            promotionId = promotion.getPromotionId();
                        } else {
                            promotionId = null;
                        }
                        productEntranceEvent.LJJIFFI = promotionId;
                        Aweme aweme8 = getAweme();
                        if (aweme8 != null) {
                            numValueOf3 = Integer.valueOf(aweme8.getFollowStatus());
                        } else {
                            numValueOf3 = null;
                        }
                        productEntranceEvent.LJJII = numValueOf3;
                        Aweme aweme9 = getAweme();
                        if (aweme9 != null) {
                            authorUid2 = aweme9.getAuthorUid();
                        } else {
                            authorUid2 = null;
                        }
                        productEntranceEvent.LJJIII = authorUid2;
                        productEntranceEvent.LJJIIJ = String.valueOf(0);
                        Aweme aweme10 = getAweme();
                        if (aweme10 != null) {
                            numValueOf4 = Integer.valueOf(aweme10.getAwemeType());
                        } else {
                            numValueOf4 = null;
                        }
                        productEntranceEvent.LJJIIJZLJL = String.valueOf(numValueOf4);
                        productEntranceEvent.LJJIIZ = C16EO.LJIILIIL(getAweme());
                        productEntranceEvent.post();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.n = "";
            }

            @Override // X.AbstractC1666920tN1, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.pro14.pro46", "com_ss_android_ugc_aweme_sticker_common_product_ProductInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.AbstractC1666920tN1, X.InterfaceC1665500tKj
            public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.W9(data, interactStickerParams, interactSceneType, aweme, callback);
                String attr = data.getAttr();
                if (attr == null) {
                    attr = "";
                }
                try {
                    String strOptString = new JSONObject(attr).optString("product_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    this.n = strOptString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.pro14.pro46", "bid", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LIZJ = abstractC1666920tN1;
        return abstractC1666920tN1;
    }
}
