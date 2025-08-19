package X;

import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.commerce.CommerceFeatureAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.commerce.CommerceFeatureConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.02yR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C804802yR {
    public static final Set<String> LIZ;
    public static final List<C03B0> LIZIZ;

    static {
        Set<String> commerceLogMap = ((CommerceFeatureConfig) CommerceFeatureAB.LIZIZ.getValue()).getCommerceLogMap();
        LIZ = commerceLogMap;
        LIZIZ = new ArrayList();
        if (!C804902yS.LIZ) {
            C804902yS.LIZIZ = ABManager.getInstance().getBooleanValue(true, "fanta_commerce_feature_source_ab", 31744, false);
            C804902yS.LIZ = true;
        }
        if (!C804902yS.LIZIZ) {
            for (final String str : commerceLogMap) {
                ((ArrayList) LIZIZ).add(new AbstractC8318036r(str) { // from class: X.03B0
                    public final Set<String> b;
                    public final Set<String> c;
                    public final String d;
                    public final C8326036z e;
                    public final String f;

                    @Override // X.InterfaceC886503Rs
                    public final InterfaceC885603Rj LJI() {
                        return this.e;
                    }

                    @Override // X.InterfaceC886503Rs
                    public final String LJII() {
                        return this.f;
                    }

                    @Override // X.AbstractC8318036r
                    public final String LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: Type inference failed for: r0v9, types: [X.036z] */
                    {
                        Intrinsics.checkNotNullParameter(str, "eventName");
                        Lazy lazy = CommerceFeatureAB.LIZIZ;
                        Set<String> tabFilter = ((CommerceFeatureConfig) lazy.getValue()).getTabFilter();
                        this.b = tabFilter == null ? SetsKt__SetsKt.emptySet() : tabFilter;
                        Set<String> liveFilter = ((CommerceFeatureConfig) lazy.getValue()).getLiveFilter();
                        this.c = liveFilter == null ? SetsKt__SetsKt.emptySet() : liveFilter;
                        this.d = str;
                        this.e = new AbstractC8302036b() { // from class: X.036z
                        };
                        this.f = "is_commerce_consumed";
                    }

                    @Override // X.AbstractC8318036r
                    public final void LJIIJ(long j, JSONObject jSONObject) {
                        String strOptString;
                        String strOptString2;
                        String strOptString3;
                        String strOptString4;
                        String strOptString5;
                        String string;
                        if (jSONObject == null || (strOptString = jSONObject.optString("enter_from")) == null || (strOptString2 = jSONObject.optString("group_id")) == null) {
                            return;
                        }
                        int i = 0;
                        if (strOptString.length() == 0 && (strOptString = jSONObject.optString("enter_from_merge")) == null) {
                            return;
                        }
                        if (strOptString2.length() == 0 && (strOptString2 = jSONObject.optString("room_id")) == null) {
                            return;
                        }
                        C8326036z c8326036z = this.e;
                        c8326036z.LIZIZ = strOptString;
                        c8326036z.LIZJ = strOptString2;
                        String str2 = this.d;
                        if (Intrinsics.areEqual(str2, "video_play")) {
                            if (this.b.contains(strOptString)) {
                                JSONObject jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(jSONObject.optString("log_extra"));
                                if ((jSONObjectOrNull != null && (strOptString5 = jSONObjectOrNull.optString("predict_identity")) != null && (string = StringsKt__StringsKt.trim((CharSequence) strOptString5).toString()) != null && string.length() > 0) || jSONObject.optInt("static_com_level") == 1) {
                                    i = 1;
                                }
                                C842903Ay.a.getClass();
                                C842903Ay.LIZLLL(i);
                                this.a.LIZ(Integer.valueOf(i));
                                return;
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(str2, "livesdk_live_show") && Intrinsics.areEqual(jSONObject.optString("enter_method"), "live_cell") && Intrinsics.areEqual(jSONObject.optString("action_type"), "click")) {
                            if (this.c.contains(strOptString)) {
                                JSONObject jSONObjectOrNull2 = AnchorV3ParamKt.toJSONObjectOrNull(jSONObject.optString("live_recommend_info"));
                                if (jSONObjectOrNull2 != null) {
                                    strOptString3 = jSONObjectOrNull2.optString("client_targets_rec_info");
                                } else {
                                    strOptString3 = null;
                                }
                                JSONObject jSONObjectOrNull3 = AnchorV3ParamKt.toJSONObjectOrNull(strOptString3);
                                if ((jSONObjectOrNull3 != null && jSONObjectOrNull3.optInt("live_com_survey_is_com_flag") == 1) || ((strOptString4 = jSONObject.optString("is_other_channel")) != null && strOptString4.length() != 0)) {
                                    i = 1;
                                }
                                C842903Ay.a.getClass();
                                C842903Ay.LIZLLL(i);
                                this.a.LIZ(Integer.valueOf(i));
                                return;
                            }
                            if (Intrinsics.areEqual(strOptString, "ad_feedslive") || Intrinsics.areEqual(strOptString, "ad_link")) {
                                C842903Ay.a.getClass();
                                C842903Ay.LIZLLL(1);
                                this.a.LIZ(1);
                            }
                        }
                    }
                });
            }
        }
    }
}
