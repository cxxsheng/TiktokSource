package X;

import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.share.command.CommandTransChallenge;
import com.ss.android.ugc.aweme.share.command.CommandTransVsProStruct;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1351010l9U {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Schema result, String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(result, "result");
        CommandTransVsProStruct vsPro = null;
        CommandTransChallenge transChallenge = null;
        String musicTitle = null;
        String nickName = null;
        String liveUserName = null;
        String authorUserName = null;
        String poiRankName = null;
        switch (result.getSchemaType()) {
            case 1:
                return UGCMonitor.TYPE_VIDEO;
            case 2:
                SchemaDetail schemeDetail = result.getSchemeDetail();
                if (schemeDetail != null) {
                    transChallenge = schemeDetail.getTransChallenge();
                }
                if (transChallenge != null) {
                    return "tag";
                }
                return "";
            case 3:
                SchemaDetail schemeDetail2 = result.getSchemeDetail();
                if (schemeDetail2 != null) {
                    musicTitle = schemeDetail2.getMusicTitle();
                }
                if (musicTitle != null) {
                    return "music";
                }
                return "";
            case 4:
                SchemaDetail schemeDetail3 = result.getSchemeDetail();
                if (schemeDetail3 != null) {
                    nickName = schemeDetail3.getNickName();
                }
                if (nickName != null) {
                    return "person";
                }
                return "";
            case 5:
            case 31:
                SchemaDetail schemeDetail4 = result.getSchemeDetail();
                if (schemeDetail4 != null) {
                    liveUserName = schemeDetail4.getLiveUserName();
                }
                if (liveUserName != null) {
                    return "live";
                }
                return "";
            case 6:
            case 8:
            case 9:
            case 12:
            case 13:
            case 14:
            case 15:
            case 18:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case 26:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 28:
            case 29:
            case 30:
            case 32:
            case 40:
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
            case 55:
            case 57:
            case 58:
            case 61:
            case BaseNotice.CREATOR /* 62 */:
            case 68:
            case 69:
            default:
                return String.valueOf(result.getSchemaType());
            case 7:
                return "poi";
            case 10:
                String strLIZIZ = C022H.LIZIZ(result.getSchema(), "type");
                if (strLIZIZ != null) {
                    try {
                        int i = Integer.parseInt(strLIZIZ);
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            return "hot_search_star_board";
                                        }
                                        return "";
                                    }
                                    return "hot_search_positive_energy_board";
                                }
                                return "hot_search_music_board";
                            }
                            return "hot_search_video_board";
                        }
                        return "hot_search_board";
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ut.con67", "gtoktybsc", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        StringBuilder sb = new StringBuilder("服务端返回schema错误 ");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        sb.append(Unit.INSTANCE);
                        CrashlyticsWrapper.log(sb.toString());
                        return "";
                    }
                }
                return "";
            case 11:
                return "webview";
            case 16:
                return "invite";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "sticker_detail";
            case 19:
                SchemaDetail schemeDetail5 = result.getSchemeDetail();
                if (schemeDetail5 != null) {
                    authorUserName = schemeDetail5.getAuthorUserName();
                }
                if (authorUserName != null) {
                    return "forward";
                }
                return "";
            case 20:
                return "goods";
            case 21:
                return "shop_window";
            case MotionEventCompat.AXIS_GAS /* 22 */:
                if (result.getSchemeDetail() != null) {
                    return "poi_coupon";
                }
                return "";
            case 24:
                return "mix";
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                SchemaDetail schemeDetail6 = result.getSchemeDetail();
                if (schemeDetail6 != null) {
                    poiRankName = schemeDetail6.getPoiRankName();
                }
                if (!TextUtils.isEmpty(poiRankName)) {
                    return "poi_rank";
                }
                return "";
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(result.getSchema());
                if (schemaInfo != null) {
                    int i2 = C0J21.LIZ[schemaInfo.getHost().ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            return "micro_game";
                        }
                        return "";
                    }
                    return "micro_app";
                }
                return "";
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                SchemaDetail schemeDetail7 = result.getSchemeDetail();
                if (schemeDetail7 != null) {
                    vsPro = schemeDetail7.getVsPro();
                }
                if (vsPro != null) {
                    return "vs_live";
                }
                return "";
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return "live_together";
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return "multi_photo";
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return "shop_window_v3";
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return "share_coupon";
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return "circle";
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return "playlet";
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return "collection_folder";
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return "poi_goods";
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                if (!Intrinsics.areEqual(str, "pic")) {
                    if (Intrinsics.areEqual(str, "token")) {
                        return "close_friends";
                    }
                    return "";
                }
                return "close_friends_moments";
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return UGCMonitor.EVENT_COMMENT;
            case 48:
                return "hotspot";
            case 49:
                return "live";
            case 50:
                return "emoji_resource";
            case 51:
                return "video_together";
            case 52:
                return "close_friends_moments";
            case 53:
                return "lvideo";
            case 54:
                return "book";
            case 56:
                return "red_packet";
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return "incentive_chat";
            case 60:
                return "ecom_activity";
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return "cloud_game";
            case 64:
                return "trends";
            case 65:
                return "hot_search_page";
            case 66:
                return "ai_search";
            case 67:
                return "chapter";
            case 70:
                return "long_article";
            case 71:
                return "template_detail";
        }
    }
}
