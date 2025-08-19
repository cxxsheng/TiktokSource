package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONObject;

/* renamed from: X.16ZJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZJ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Aweme aweme) {
        Integer type;
        AnchorInfo anchorInfo;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        int type2 = AnchorBusinessType.POI.getTYPE();
        if (type != null && type.intValue() == type2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        Integer type;
        AnchorInfo anchorInfo;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        int type2 = AnchorBusinessType.MUSIC_PLAYLIST.getTYPE();
        if (type == null || type.intValue() != type2) {
            int type3 = AnchorBusinessType.LUNA_MUSIC.getTYPE();
            if (type != null && type.intValue() == type3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static JSONObject LIZ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject != null) {
            jSONObject2 = jSONObject;
        } else {
            try {
                jSONObject2 = new JSONObject();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.ut.dpp1", "poianccusp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return jSONObject;
            }
        }
        return jSONObject2.put("anchor_style_typeface", 0).put("anchor_style_space_middle", 2).put("left_margin", 0).put("right_margin", 0).put("show_suffix", 0).put("large_font_height", 23);
    }

    public static boolean LIZJ(Aweme aweme) {
        AnchorInfo anchorInfo;
        Integer type;
        AnchorInfo anchorInfo2;
        if (C1700380uEz.LIZ(aweme) || C1080410e72.LIZ(aweme)) {
            return false;
        }
        Integer type2 = null;
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).isDPPAddMusicAnchor()) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(AnchorBusinessType.OPEN_PLATFORM_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.LUNA_MUSIC.getTYPE())});
            if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
                type = anchorInfo2.getType();
            } else {
                type = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listListOf, type)) {
                return true;
            }
        }
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            type2 = anchorInfo.getType();
        }
        int type3 = AnchorBusinessType.BEAUTY_ME_ANCHOR.getTYPE();
        if (type2 != null && type2.intValue() == type3) {
            return false;
        }
        int type4 = AnchorBusinessType.KESONG_ANCHOR.getTYPE();
        if (type2 != null && type2.intValue() == type4) {
            return false;
        }
        int type5 = AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR.getTYPE();
        if (type2 != null && type2.intValue() == type5) {
            return false;
        }
        int type6 = AnchorBusinessType.SHOP.getTYPE();
        if (type2 == null || type2.intValue() != type6) {
            int type7 = AnchorBusinessType.STICKER.getTYPE();
            if (type2 == null || type2.intValue() != type7) {
                int type8 = AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE();
                if (type2 == null || type2.intValue() != type8) {
                    int type9 = AnchorBusinessType.OPEN_PLATFORM_ANCHOR.getTYPE();
                    if (type2 == null || type2.intValue() != type9) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
