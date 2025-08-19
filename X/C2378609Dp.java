package X;

import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.FormatFeedCardExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.09Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2378609Dp {
    public static final String LIZJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (str = episodeInfoStructNew.feedTitle) != null) {
            if (str.length() == 0) {
                String desc = aweme.getDesc();
                if (desc != null) {
                    return desc;
                }
            } else {
                return str;
            }
        }
        return "";
    }

    public static final String LJFF(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            return "";
        }
        return str;
    }

    public static final String LJI(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (str = episodeInfoStructNew.episodeId) == null) {
            return "";
        }
        return str;
    }

    public static final String LIZLLL(Aweme aweme) {
        String str;
        if (aweme != null && C1693080u3D.LJIIJJI(aweme)) {
            if (aweme != null) {
                String str2 = aweme.libfinsertTaskId;
                if (str2 != null && str2.length() != 0) {
                    return "force";
                }
                if (aweme != null && (str = aweme.boostHistoryId) != null && str.length() != 0) {
                    return "boost";
                }
                return "nature";
            }
            return "nature";
        }
        return "";
    }

    public static final void LIZ(Aweme aweme, CommonMetricsEvent commonMetricsEvent) {
        String strOptString;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(commonMetricsEvent, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if ((aweme.getAwemeType() == 128 && FormatFeedCardExperiment.LIZ()) || aweme.getAwemeType() == 152) {
            LIZIZ(commonMetricsEvent, aweme);
            commonMetricsEvent.LIZLLL("enter_from", "homepage_hot");
        }
        try {
            JSONObject extraInfoJson = aweme.getExtraInfoJson();
            if (extraInfoJson != null && (strOptString = extraInfoJson.optString("ug_wy_assist_info")) != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strOptString)) != null) {
                commonMetricsEvent.appendExtraParams(C400001aF.LIZ(jSONObjectOrNull));
            } else {
                commonMetricsEvent = null;
            }
            Result.m1866constructorimpl(commonMetricsEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.for21.ut.for58", "apass4fep", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.AbstractC20793016Ib r3, com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto Ld2
            int r1 = r4.getAwemeType()
            r0 = 128(0x80, float:1.794E-43)
            if (r1 != r0) goto L17
            boolean r0 = com.ss.android.ugc.aweme.experiment.FormatFeedCardExperiment.LIZ()
            if (r0 != 0) goto L1f
            if (r4 == 0) goto Ld2
        L17:
            int r1 = r4.getAwemeType()
            r0 = 152(0x98, float:2.13E-43)
            if (r1 != r0) goto Ld2
        L1f:
            java.lang.String r1 = r4.getAid()
            if (r1 != 0) goto L27
            java.lang.String r1 = ""
        L27:
            r3.getClass()
            X.039t r2 = X.InterfaceC1992507kW.LIZ
            java.lang.String r0 = "group_id"
            r3.LJ(r0, r1, r2)
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r4.lvideoBrief
            if (r0 == 0) goto Ld6
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto Ld6
            int r0 = r0.groupSource
        L3b:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "group_source"
            r3.LJ(r0, r1, r2)
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r4.lvideoBrief
            if (r0 == 0) goto Ld3
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto Ld3
            long r0 = r0.episodeType
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L52:
            long r0 = X.C0G0D.LJII(r0)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "episode_type"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = LJFF(r4)
            java.lang.String r0 = "album_id"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = LJI(r4)
            java.lang.String r0 = "episode_id"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = r4.libfinsertTaskId
            java.lang.String r0 = "insert_task_id"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = r4.boostHistoryId
            java.lang.String r0 = "boost_task_id"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = r4.getAuthorUid()
            java.lang.String r0 = "author_id"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = LIZLLL(r4)
            java.lang.String r0 = "recommend_type"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = "is_landscape_status"
            java.lang.String r0 = "0"
            r3.LJ(r1, r0, r2)
            java.lang.String r1 = X.C1695730u7U.LJIIJ(r4)
            java.lang.String r0 = "lv_payment_status"
            r3.LJ(r0, r1, r2)
            int r0 = X.C1695730u7U.LJIIJJI(r4)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "payment_type"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = X.C2379609Dz.LIZJ(r4)
            java.lang.String r0 = "free_type"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = X.C1695730u7U.LJJIJ(r4)
            java.lang.String r0 = "is_lvideo_tickets"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = X.C1695730u7U.LJIIIIZZ(r4)
            java.lang.String r0 = "highlight_id"
            r3.LJ(r0, r1, r2)
            java.lang.String r1 = X.C1695730u7U.LJIIIZ(r4)
            java.lang.String r0 = "highlight_item_id"
            r3.LIZLLL(r0, r1)
        Ld2:
            return
        Ld3:
            r0 = 0
            goto L52
        Ld6:
            r0 = -1
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378609Dp.LIZIZ(X.16Ib, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static final boolean LJ(Aweme aweme, String str, String str2) {
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            if ((Intrinsics.areEqual("others_homepage", str) || Intrinsics.areEqual("personal_homepage", str)) && Intrinsics.areEqual("like", str2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
