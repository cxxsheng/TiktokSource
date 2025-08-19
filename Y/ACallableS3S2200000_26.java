package Y;

import X.C1168630gPK;
import X.C1217350hfu;
import X.C21689519nm;
import X.C776990UTe;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchGuessDataRequestPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.caption.CaptionInfo;
import com.ss.android.ugc.aweme.search.mob.CaptionShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ACallableS3S2200000_26 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS3S2200000_26 aCallableS3S2200000_26) {
        String aid;
        CaptionInfo.ExtraStruct extraStruct;
        CaptionShowMobEvent captionShowMobEvent = new CaptionShowMobEvent();
        captionShowMobEvent.LJJI("caption_type", "bubble");
        captionShowMobEvent.LJJI("video_source", "movie");
        Intrinsics.checkNotNull(captionShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        captionShowMobEvent.LJJIJIIJI(aCallableS3S2200000_26.s0);
        captionShowMobEvent.LJJZ(aCallableS3S2200000_26.s1);
        Aweme aweme = (Aweme) aCallableS3S2200000_26.l2;
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        captionShowMobEvent.LJJIJIL(aid);
        Aweme aweme2 = (Aweme) aCallableS3S2200000_26.l2;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        captionShowMobEvent.LJJIFFI(authorUid);
        CaptionInfo captionInfo = (CaptionInfo) aCallableS3S2200000_26.l3;
        if (captionInfo != null && (extraStruct = captionInfo.getExtraStruct()) != null) {
            long j = extraStruct.receiveTimeStamp;
            if (j > 0) {
                C1217350hfu c1217350hfu = C1217350hfu.LIZ;
                captionShowMobEvent.LJJI("time_diff_with_arrival", String.valueOf((System.currentTimeMillis() / 1000) - j));
            }
        }
        C1217350hfu c1217350hfu2 = C1217350hfu.LIZ;
        C1217350hfu.LIZ((Aweme) aCallableS3S2200000_26.l2, captionShowMobEvent);
        captionShowMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS3S2200000_26 aCallableS3S2200000_26) throws JSONException {
        NextLiveData<C776990UTe> nextLiveData = ECSearchGuessDataRequestPresenter.LIZ;
        String str = aCallableS3S2200000_26.s0;
        String enterFromSecond = ((SearchEnterParam) aCallableS3S2200000_26.l2).getEnterFromSecond();
        JSONObject jSONObject = (JSONObject) aCallableS3S2200000_26.l3;
        String str2 = aCallableS3S2200000_26.s1;
        JSONObject jSONObject2 = new JSONObject();
        if (str != null) {
            try {
                jSONObject2.put("enter_from", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mid.ecs10", "gpen2p", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (Intrinsics.areEqual(str, "search_product_detail") || Intrinsics.areEqual(str, "ecom_video_product_inner")) {
            jSONObject2.put("pre_query_ids", "");
            String strOptString = jSONObject.optString("suggest_word_gid");
            if (!Intrinsics.areEqual(strOptString, "")) {
                jSONObject2.put("recommend_tab_gid", strOptString);
            }
        }
        if (Intrinsics.areEqual(str, "search_order_center")) {
            jSONObject2.put("look_after_search", 1);
            String strOptString2 = jSONObject.optString("suggest_word_gid");
            if (!Intrinsics.areEqual(strOptString2, "")) {
                jSONObject2.put("recommend_tab_gid", strOptString2);
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("penetrate_params_passthrough");
        if (jSONObjectOptJSONObject != null) {
            ExtKt.merge(jSONObject2, jSONObjectOptJSONObject, true);
        }
        if (Intrinsics.areEqual(str, "search_order_center")) {
            String strOptString3 = jSONObject.optString("show_content");
            String strOptString4 = jSONObject.optString("show_content_gid");
            if (!Intrinsics.areEqual(strOptString3, "") && !Intrinsics.areEqual(strOptString4, "")) {
                jSONObject2.put("show_content", strOptString3);
                jSONObject2.put("show_content_gid", strOptString4);
            }
        }
        String strOptString5 = jSONObject.optString("pitaya_upload_info");
        if (!Intrinsics.areEqual(strOptString5, "")) {
            jSONObject2.put("pitaya_upload_info", strOptString5);
        }
        String strOptString6 = jSONObject.optString("need_tag_list");
        if (!Intrinsics.areEqual(strOptString6, "")) {
            jSONObject2.put("need_tag_list", strOptString6);
        }
        if (str2 != null) {
            jSONObject2.put("candidate_pool", str2);
        }
        if (enterFromSecond != null) {
            jSONObject2.put("enter_from_second", enterFromSecond);
        }
        jSONObject2.put("search_app_session", C21689519nm.LIZ.LIZ());
        String str3 = C1168630gPK.LIZ;
        if (StringExtKt.isNotNullOrEmpty(str3)) {
            jSONObject2.put("ab_params_to_service", str3);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public ACallableS3S2200000_26(String str, Object obj, Object obj2, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l2 = obj;
        this.l3 = obj2;
        this.s1 = str2;
    }
}
