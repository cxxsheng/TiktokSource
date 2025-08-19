package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.RelatedSearchViewStruct;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.comment.mob.event.TrendingMusicClickEvent;
import com.ss.android.ugc.aweme.search.comment.mob.event.TrendingMusicShowEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.SuggestOneWord;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e1E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076810e1E {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(RelatedSearchViewStruct relatedSearchViewStruct) {
        String strOptString;
        Object objCreateFailure;
        String strLJII = relatedSearchViewStruct.LJII();
        if (strLJII == null) {
            return "";
        }
        try {
            strOptString = new JSONObject(strLJII).optString("meta_song_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        } catch (Throwable th) {
            th = th;
            strOptString = "";
        }
        try {
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com4.mob.rel17", "getMusicMetaSongId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1865boximpl(objCreateFailure);
            return strOptString;
        }
        Result.m1865boximpl(objCreateFailure);
        return strOptString;
    }

    public static String LJIIIIZZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSearchWordType() == 1) {
            return "ad_comment_related_search_zhongcao";
        }
        if (C03OB.LIZ(aweme)) {
            return "comment_related_search_qishui";
        }
        return "comment_related_search";
    }

    public static String LIZ(RelatedSearchViewStruct relatedSearchViewStruct) {
        C21578819Qh c21578819Qh;
        C21578819Qh c21578819Qh2;
        String strLJ;
        String strLJII = relatedSearchViewStruct.LJII();
        if (strLJII != null && strLJII.length() != 0 && 0 == 0 && strLJII != null && (c21578819Qh = (C21578819Qh) GsonUtil.fromJson(strLJII, C21578819Qh.class)) != null && Intrinsics.areEqual(c21578819Qh.LJFF(), "visual")) {
            String strLJII2 = relatedSearchViewStruct.LJII();
            String strLIZIZ = relatedSearchViewStruct.LIZIZ();
            if (strLJII2 != null && strLJII2.length() != 0 && (c21578819Qh2 = (C21578819Qh) GsonUtil.fromJson(strLJII2, C21578819Qh.class)) != null && (strLJ = c21578819Qh2.LJ()) != null) {
                return strLJ;
            }
            return strLIZIZ;
        }
        return relatedSearchViewStruct.LIZIZ();
    }

    public static String LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            String strOptString = new JSONObject(str).optString("special_type");
            if (strOptString != null) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != -1240445790) {
                    if (iHashCode != -1240115882) {
                        if (iHashCode == 199396429 && strOptString.equals("comment_top_sub_goods")) {
                            return "marketing_tag";
                        }
                    } else if (strOptString.equals("comment_top_sub_text")) {
                        return "marketing_tag";
                    }
                } else if (strOptString.equals("comment_top_sub_icon")) {
                    return "marketing_tag";
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com4.mob.rel17", "gtagty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static String LIZLLL(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            String strOptString = new JSONObject(str).optString("exper_query_tag");
            if (strOptString != null) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 69621547) {
                    if (iHashCode != 1447785396) {
                        if (iHashCode == 1713497344 && strOptString.equals("comment_top_sub_icon_exp")) {
                            return "marketing_tag";
                        }
                    } else if (strOptString.equals("comment_top_sub_text_exp")) {
                        return "marketing_tag";
                    }
                } else if (strOptString.equals("comment_top_sub_goods_exp")) {
                    return "marketing_tag";
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com4.mob.rel17", "gtagvirty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static void LJ(Aweme aweme, RelatedSearchViewStruct struct, View view) {
        String str;
        String groupIdForMob;
        Music music;
        String mid;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (!C03OB.LIZ(aweme)) {
            return;
        }
        if (DspBaseHelper.LJIIJ().LJFF(false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        TrendingMusicShowEvent trendingMusicShowEvent = new TrendingMusicShowEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingMusicShowEvent.LJJIIZ(btmSDK.createReportParams("a1128.b3565.c88666.d0686621", pageFinderVia));
        String str2 = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        trendingMusicShowEvent.LJJI("group_id", groupIdForMob);
        if (aweme != null && (music = aweme.getMusic()) != null && (mid = music.getMid()) != null) {
            str2 = mid;
        }
        trendingMusicShowEvent.LJJI("music_id", str2);
        trendingMusicShowEvent.LJJI("is_install_luna", str);
        trendingMusicShowEvent.LJJI("meta_song_id", LIZIZ(struct));
        trendingMusicShowEvent.LJJI("is_related_bar", ProfileManager.VERSION);
        trendingMusicShowEvent.post();
    }

    public static void LJII(Aweme aweme, RelatedSearchViewStruct struct, boolean z) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (aweme.isAd()) {
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            if (z) {
                str = "otherclick";
            } else {
                str = "othershow";
            }
            C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLIZIZ.onAdEventWithRefer("draw_ad", str, AwemeRawAdExtensions.LIZIZ(aweme), "comments_top_search");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
                i = 1;
            } else {
                i = 0;
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(i ^ 1), "aweme_dou_plus");
            c19818112ZcOnAdEventWithRefer.LIZJ(struct.LIZIZ(), "keyword");
            c19818112ZcOnAdEventWithRefer.LJIIIZ();
        }
    }

    public static void LJFF(Aweme aweme, RelatedSearchViewStruct struct, String eventType, int i, Map map, View view) {
        int size;
        String str;
        String mid;
        SuggestOneWord suggestOneWord;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String strLJIJJLI = struct.LJIJJLI();
        List<SuggestOneWord> listLJIILLIIL = struct.LJIILLIIL();
        if (listLJIILLIIL != null) {
            size = listLJIILLIIL.size();
        } else {
            size = 0;
        }
        if (size > i) {
            List<SuggestOneWord> listLJIILLIIL2 = struct.LJIILLIIL();
            if (listLJIILLIIL2 != null && (suggestOneWord = listLJIILLIIL2.get(i)) != null) {
                strLJIJJLI = suggestOneWord.wordId;
            } else {
                strLJIJJLI = null;
            }
        }
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingWordsClickMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b3565.c88666.d0686621", pageFinderVia));
        trendingWordsClickMobEvent.LLIIL(LJIIIIZZ(aweme));
        trendingWordsClickMobEvent.LLIIIZ(LIZ(struct));
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsClickMobEvent.LJJIJIL(strLJIJJLI);
        trendingWordsClickMobEvent.LJZI(eventType);
        trendingWordsClickMobEvent.LJJIJIIJIL(aweme.getAid());
        trendingWordsClickMobEvent.LLFZ(LIZJ(struct.LJII()));
        trendingWordsClickMobEvent.LLI(LIZLLL(struct.LJII()));
        trendingWordsClickMobEvent.appendExtraParams(map);
        TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
        trendingWordsClickMobEvent2.LJLJLJ();
        trendingWordsClickMobEvent2.post();
        if (C03OB.LIZ(aweme)) {
            if (DspBaseHelper.LJIIJ().LJFF(false)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            TrendingMusicClickEvent trendingMusicClickEvent = new TrendingMusicClickEvent();
            PageFinder pageFinderVia2 = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            trendingMusicClickEvent.LJJIIZ(btmSDK.createReportParams("a1128.b3565.c88666.d0686621", pageFinderVia2));
            String groupIdForMob = aweme.getGroupIdForMob();
            String str2 = "";
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            trendingMusicClickEvent.LJJI("group_id", groupIdForMob);
            Music music = aweme.getMusic();
            if (music != null && (mid = music.getMid()) != null) {
                str2 = mid;
            }
            trendingMusicClickEvent.LJJI("music_id", str2);
            trendingMusicClickEvent.LJJI("is_install_luna", str);
            trendingMusicClickEvent.LJJI("meta_song_id", LIZIZ(struct));
            trendingMusicClickEvent.LJJI("is_related_bar", ProfileManager.VERSION);
            trendingMusicClickEvent.post();
        }
    }

    public static void LJI(Aweme aweme, RelatedSearchViewStruct struct, String eventType, int i, Map map, View view) {
        int size;
        SuggestOneWord suggestOneWord;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String strLJIJJLI = struct.LJIJJLI();
        List<SuggestOneWord> listLJIILLIIL = struct.LJIILLIIL();
        if (listLJIILLIIL != null) {
            size = listLJIILLIIL.size();
        } else {
            size = 0;
        }
        if (size > i) {
            List<SuggestOneWord> listLJIILLIIL2 = struct.LJIILLIIL();
            if (listLJIILLIIL2 != null && (suggestOneWord = listLJIILLIIL2.get(i)) != null) {
                strLJIJJLI = suggestOneWord.wordId;
            } else {
                strLJIJJLI = null;
            }
        }
        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingWordsShowMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b3565.c88666.d0686621", pageFinderVia));
        trendingWordsShowMobEvent.LLIIL(LJIIIIZZ(aweme));
        trendingWordsShowMobEvent.LLIIIZ(LIZ(struct));
        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsShowMobEvent.LJJIJIL(strLJIJJLI);
        trendingWordsShowMobEvent.LJZI(eventType);
        trendingWordsShowMobEvent.LJJIJIIJIL(aweme.getAid());
        trendingWordsShowMobEvent.LLFZ(LIZJ(struct.LJII()));
        trendingWordsShowMobEvent.LLI(LIZLLL(struct.LJII()));
        trendingWordsShowMobEvent.appendExtraParams(map);
        TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
        trendingWordsShowMobEvent2.LJLJLJ();
        trendingWordsShowMobEvent2.post();
        LJ(aweme, struct, view);
    }
}
