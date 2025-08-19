package X;

import com.bytedance.android.ug.Log;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ad.feed.bottombar.clientAI.SmartWordsEnable;
import com.ss.android.ugc.aweme.ad.feed.bottombar.clientAI.SmartWordsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SuggestWordsData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951380akv {
    public static final SmartWordsServiceImpl LIZ = new SmartWordsServiceImpl();
    public static final C914680Znj LIZIZ = new InterfaceC951640alL() { // from class: X.0Znj
        @Override // X.InterfaceC951640alL
        public final void LIZ() {
        }

        @Override // X.InterfaceC951640alL
        public final void LIZIZ(AwemeRawAd awemeRawAd, C951600alH callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC951640alL
        public final void LIZJ(AwemeRawAd awemeRawAd) {
        }

        @Override // X.InterfaceC951640alL
        public final void LIZLLL(AwemeRawAd awemeRawAd) {
        }
    };

    public static InterfaceC951640alL LIZIZ() {
        if (((Boolean) SmartWordsEnable.LIZ.getValue()).booleanValue()) {
            return LIZ;
        }
        Log.i("SmartWordsService", "init smartWordsServiceNoOP");
        return LIZIZ;
    }

    public static Unit LIZ(boolean z, AwemeRawAd awemeRawAd, Boolean bool, Boolean bool2, int i, String str) {
        String str2;
        String string;
        SuggestWordsData suggestWordsData;
        Boolean newReq = null;
        if (awemeRawAd == null) {
            return null;
        }
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        if (z) {
            str2 = "feed_search_bar_extra_show_success";
        } else {
            str2 = "feed_search_bar_extra_show_fail";
        }
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        if (creativeIdStr == null) {
            creativeIdStr = "";
        }
        String logExtra = awemeRawAd.getLogExtra();
        Long groupId = awemeRawAd.getGroupId();
        if (groupId == null || (string = groupId.toString()) == null) {
            string = "";
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("draw_ad", str2, creativeIdStr, logExtra, string, null);
        SearchData searchAdData = awemeRawAd.getSearchAdData();
        if (searchAdData != null && (suggestWordsData = searchAdData.getSuggestWordsData()) != null) {
            newReq = suggestWordsData.getNewReq();
        }
        c19818112ZcLIZ.LIZJ(newReq, "is_new_req");
        c19818112ZcLIZ.LIZJ(Integer.valueOf(awemeRawAd.getSearchWordsSugSeconds()), "suggest_words_second");
        c19818112ZcLIZ.LIZJ(bool, "has_request_after_see");
        c19818112ZcLIZ.LIZJ(bool2, "has_feed_bar_words");
        c19818112ZcLIZ.LIZJ(str, "message");
        c19818112ZcLIZ.LIZJ(Integer.valueOf(i), Scene.SCENE_SERVICE);
        c19818112ZcLIZ.LJIIIZ();
        return Unit.INSTANCE;
    }
}
