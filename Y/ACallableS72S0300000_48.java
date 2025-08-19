package Y;

import X.C1544500qBZ;
import X.C1743890vNA;
import X.C1D9V;
import X.C1D9W;
import X.C2246261CpB;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.ad.AwemeMarketInfo;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ACallableS72S0300000_48 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final Object call$1(ACallableS72S0300000_48 aCallableS72S0300000_48) {
        ((C2246261CpB) aCallableS72S0300000_48.l0).LIZIZ((Message) aCallableS72S0300000_48.l1, (C1743890vNA) aCallableS72S0300000_48.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS72S0300000_48 aCallableS72S0300000_48) {
        String str = C1D9V.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("basic params: ");
        sb.append((C1D9W) aCallableS72S0300000_48.l0);
        Log.d(str, StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        C1D9W c1d9w = (C1D9W) aCallableS72S0300000_48.l0;
        try {
            jSONObject.put("rit", c1d9w.LIZJ);
            jSONObject.put("feed_mode", c1d9w.LJFF);
            jSONObject.put("index", c1d9w.LIZIZ);
            jSONObject.put("pull_type", c1d9w.LIZLLL);
            jSONObject.put("req_id", c1d9w.LJ);
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.uti.mar11", "abas3i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        int i = C1D9V.LIZ;
        AwemeMarketInfo awemeMarketInfo = (AwemeMarketInfo) aCallableS72S0300000_48.l1;
        try {
            if (awemeMarketInfo.isHardAd()) {
                jSONObject.put("is_hard_ad", true);
            }
            if (awemeMarketInfo.isSoftAd()) {
                jSONObject.put("is_native_ad", true);
            }
            if (awemeMarketInfo.isHighLevelCommerce()) {
                jSONObject.put("is_high_commerce_level_ad", true);
            }
            if (awemeMarketInfo.isQianchuanAd()) {
                jSONObject.put("is_system_origin_12", true);
            }
            if (awemeMarketInfo.isLocalAd()) {
                jSONObject.put("is_system_origin_72", true);
            }
            if (awemeMarketInfo.isSystemOriginOther()) {
                jSONObject.put("is_system_origin_other", true);
            }
            if (awemeMarketInfo.isAdSSCard()) {
                jSONObject.put("is_ad_sscard", true);
            }
            if (awemeMarketInfo.isClueAd()) {
                jSONObject.put("is_landing_type_1", true);
            }
            if (awemeMarketInfo.isDownloadAd()) {
                jSONObject.put("is_landing_type_3", true);
            }
            if (awemeMarketInfo.isLandingTypeOther()) {
                jSONObject.put("is_landing_type_other", true);
            }
            if (awemeMarketInfo.isLiveAd()) {
                jSONObject.put("is_image_mode_166", true);
            }
            if (awemeMarketInfo.isImageModeOther()) {
                jSONObject.put("is_image_mode_other", true);
            }
            if (awemeMarketInfo.isAdSSCard()) {
                jSONObject.put("is_ad_sscard", true);
            }
            if (awemeMarketInfo.isWeakLevelCommerce()) {
                jSONObject.put("is_weak_commerce_level_ad", true);
            }
            if (awemeMarketInfo.isEcomM1()) {
                jSONObject.put("is_ecom_m1", true);
            }
            if (awemeMarketInfo.isEcomM2()) {
                jSONObject.put("is_ecom_m2", true);
            }
            if (awemeMarketInfo.isLocalM1()) {
                jSONObject.put("is_local_m1", true);
            }
            if (awemeMarketInfo.isLocalM2()) {
                jSONObject.put("is_local_m2", true);
            }
            if (awemeMarketInfo.isOtherM2()) {
                jSONObject.put("is_other_m2", true);
            }
            if (awemeMarketInfo.isRecLive()) {
                jSONObject.put("is_rec_live", true);
            }
            if (awemeMarketInfo.isRecSSCard()) {
                jSONObject.put("is_rec_sscard", true);
            }
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.uti.mar11", "aty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        int i2 = C1D9V.LIZ;
        AwemeMarketInfo awemeMarketInfo2 = (AwemeMarketInfo) aCallableS72S0300000_48.l1;
        C1D9W c1d9w2 = (C1D9W) aCallableS72S0300000_48.l0;
        Set set = (Set) aCallableS72S0300000_48.l2;
        try {
            jSONObject.put("cur_item_hard_ad_gap", String.valueOf(C1D9V.LIZ("hard_ad", awemeMarketInfo2.isHardAd(), c1d9w2, set)));
            jSONObject.put("cur_item_native_ad_gap", String.valueOf(C1D9V.LIZ("native_ad", awemeMarketInfo2.isSoftAd(), c1d9w2, set)));
            jSONObject.put("cur_item_high_commerce_level_gap", String.valueOf(C1D9V.LIZ("high_commerce_level", awemeMarketInfo2.isHighLevelCommerce(), c1d9w2, set)));
            jSONObject.put("cur_item_system_origin_12_gap", String.valueOf(C1D9V.LIZ("system_origin_12", awemeMarketInfo2.isQianchuanAd(), c1d9w2, set)));
            jSONObject.put("cur_item_system_origin_other_gap", String.valueOf(C1D9V.LIZ("system_origin_other", awemeMarketInfo2.isSystemOriginOther(), c1d9w2, set)));
            jSONObject.put("cur_item_landing_type_1_gap", String.valueOf(C1D9V.LIZ("landing_type_1", awemeMarketInfo2.isClueAd(), c1d9w2, set)));
            jSONObject.put("cur_item_landing_type_3_gap", String.valueOf(C1D9V.LIZ("landing_type_3", awemeMarketInfo2.isDownloadAd(), c1d9w2, set)));
            jSONObject.put("cur_item_landing_type_other_gap", String.valueOf(C1D9V.LIZ("landing_type_other", awemeMarketInfo2.isLandingTypeOther(), c1d9w2, set)));
            jSONObject.put("cur_item_image_mode_166_gap", String.valueOf(C1D9V.LIZ("image_mode_166", awemeMarketInfo2.isLiveAd(), c1d9w2, set)));
            jSONObject.put("cur_item_image_mode_other_gap", String.valueOf(C1D9V.LIZ("image_mode_other", awemeMarketInfo2.isImageModeOther(), c1d9w2, set)));
            jSONObject.put("cur_item_ad_sscard_gap", String.valueOf(C1D9V.LIZ("ad_sscard", awemeMarketInfo2.isAdSSCard(), c1d9w2, set)));
            jSONObject.put("cur_item_weak_commerce_level_gap", String.valueOf(C1D9V.LIZ("weak_commerce_level", awemeMarketInfo2.isWeakLevelCommerce(), c1d9w2, set)));
            jSONObject.put("cur_item_system_origin_72_gap", String.valueOf(C1D9V.LIZ("system_origin_72", awemeMarketInfo2.isLocalAd(), c1d9w2, set)));
            jSONObject.put("cur_item_ecom_m1_gap", String.valueOf(C1D9V.LIZ("ecom_m1", awemeMarketInfo2.isEcomM1(), c1d9w2, set)));
            jSONObject.put("cur_item_ecom_m2_gap", String.valueOf(C1D9V.LIZ("ecom_m2", awemeMarketInfo2.isEcomM2(), c1d9w2, set)));
            jSONObject.put("cur_item_local_m1_gap", String.valueOf(C1D9V.LIZ("local_m1", awemeMarketInfo2.isLocalM1(), c1d9w2, set)));
            jSONObject.put("cur_item_local_m2_gap", String.valueOf(C1D9V.LIZ("local_m2", awemeMarketInfo2.isLocalM2(), c1d9w2, set)));
            jSONObject.put("cur_item_other_m2_gap", String.valueOf(C1D9V.LIZ("other_m2", awemeMarketInfo2.isOtherM2(), c1d9w2, set)));
            jSONObject.put("cur_item_rec_live_gap", String.valueOf(C1D9V.LIZ("rec_live", awemeMarketInfo2.isRecLive(), c1d9w2, set)));
            jSONObject.put("cur_item_rec_sscard_gap", String.valueOf(C1D9V.LIZ("rec_sscard", awemeMarketInfo2.isRecSSCard(), c1d9w2, set)));
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.com1.uti.mar11", "agap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json("marketing_gap_info", jSONObject);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS72S0300000_48(Object obj, C1D9W c1d9w, AwemeMarketInfo awemeMarketInfo, Set<String> set) {
        this.$t = set;
        this.l0 = obj;
        this.l1 = c1d9w;
        this.l2 = awemeMarketInfo;
    }
}
