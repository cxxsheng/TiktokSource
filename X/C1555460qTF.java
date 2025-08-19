package X;

import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qTF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555460qTF extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "sendAdLog";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        Aweme awemeLIZJ;
        AwemeRawAd awemeRawAdLIZIZ;
        Fragment fragmentLIZLLL;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("label");
        if (strOptString != null && strOptString.length() != 0) {
            String strOptString2 = params.optString("tag");
            String strOptString3 = params.optString("category");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("extParam");
            boolean zOptBoolean = params.optBoolean("has_ad_info", false);
            String strOptString4 = params.optString("refer");
            Fragment fragmentLIZLLL2 = null;
            Unit unit = null;
            if (zOptBoolean) {
                String strOptString5 = params.optString("creative_id");
                String strOptString6 = params.optString("log_extra");
                String strOptString7 = params.optString("group_id");
                if (strOptString5 != null && strOptString5.length() != 0) {
                    if (strOptString6 != null && strOptString6.length() != 0) {
                        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                        Intrinsics.checkNotNull(strOptString2);
                        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(strOptString2, strOptString, strOptString5, strOptString6, strOptString7, strOptString3);
                        Intrinsics.checkNotNull(strOptString4);
                        if (strOptString4.length() <= 0) {
                            strOptString4 = null;
                        }
                        c19818112ZcLIZ.LIZLLL(strOptString4, "refer");
                        c19818112ZcLIZ.LIZJ(Boolean.TRUE, "is_loki");
                        c19818112ZcLIZ.LIZJ(1, "is_from_component");
                        c19818112ZcLIZ.LIZJ(component.LJIIIZ().getComponentId(), "loki_component_id");
                        C1567810qnA c1567810qnA = this.LIZ;
                        if (c1567810qnA != null) {
                            fragmentLIZLLL = c1567810qnA.LIZLLL();
                        } else {
                            fragmentLIZLLL = null;
                        }
                        C1673830tYA c1673830tYALIZ = C1572980qvV.LIZ(fragmentLIZLLL);
                        if (c1673830tYALIZ != null) {
                            c19818112ZcLIZ.LIZJ(Boolean.valueOf(SlideBackExperiment.LIZ((C146D) c1673830tYALIZ.getValue(), true)), "is_scroll_back");
                            c19818112ZcLIZ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ((C146D) c1673830tYALIZ.getValue(), true)), "is_direct_show");
                        }
                        c19818112ZcLIZ.LJIIJ(jSONObjectOptJSONObject);
                        c19818112ZcLIZ.LJIIIZ();
                        try {
                            JSONArray jSONArrayOptJSONArray = params.optJSONArray("track_url_list");
                            if (jSONArrayOptJSONArray != null) {
                                if (jSONArrayOptJSONArray.length() > 0) {
                                    ISendTrackService.LIZ.getClass();
                                    C930390aD4.LIZ().track("click", IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray), StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString5), strOptString6);
                                }
                                unit = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.lok11", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        iReturn.onSuccess("success");
                        return;
                    }
                    iReturn.onFailed(0, "log_extra is null");
                    return;
                }
                iReturn.onFailed(0, "creative_id is null");
                return;
            }
            IAdLogService iAdLogServiceLJI2 = AdLogService.LJI();
            Intrinsics.checkNotNull(strOptString2);
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI2.LJ(strOptString2, AwemeRawAdExtensions.LIZIZ(LIZJ()), strOptString, strOptString3);
            Intrinsics.checkNotNull(strOptString4);
            if (strOptString4.length() <= 0) {
                strOptString4 = null;
            }
            c19818112ZcLJ.LIZLLL(strOptString4, "refer");
            c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_loki");
            c19818112ZcLJ.LIZJ(1, "is_from_component");
            c19818112ZcLJ.LIZJ(component.LJIIIZ().getComponentId(), "loki_component_id");
            C1567810qnA c1567810qnA2 = this.LIZ;
            if (c1567810qnA2 != null) {
                fragmentLIZLLL2 = c1567810qnA2.LIZLLL();
            }
            C1673830tYA c1673830tYALIZ2 = C1572980qvV.LIZ(fragmentLIZLLL2);
            if (c1673830tYALIZ2 != null) {
                c19818112ZcLJ.LIZJ(Boolean.valueOf(SlideBackExperiment.LIZ((C146D) c1673830tYALIZ2.getValue(), true)), "is_scroll_back");
                c19818112ZcLJ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ((C146D) c1673830tYALIZ2.getValue(), true)), "is_direct_show");
            }
            c19818112ZcLJ.LJIIJ(jSONObjectOptJSONObject);
            c19818112ZcLJ.LJIIIZ();
            if (Intrinsics.areEqual(strOptString2, "draw_ad") && Intrinsics.areEqual(strOptString, "click") && (awemeLIZJ = LIZJ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZJ)) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            }
            iReturn.onSuccess("success");
            return;
        }
        iReturn.onFailed(0, "label is null");
    }
}
