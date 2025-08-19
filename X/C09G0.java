package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.model.TopicCardAppointStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09G0, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09G0 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LJ(Aweme aweme) {
        if (aweme == null) {
            return -1;
        }
        if (C1693080u3D.LJIIIZ(aweme)) {
            return 3;
        }
        if (C1693090u3E.LJII(aweme)) {
            return 1;
        }
        if (C1693090u3E.LJIIJ(aweme)) {
            return 2;
        }
        return 0;
    }

    public static int LJFF(EntItemStruct entItemStruct) {
        EpisodeInfoStructNew episodeInfoStructNew;
        LVideoBriefStruct lVideoBriefStruct = entItemStruct.getLVideoBriefStruct();
        AlbumInfoStruct albumInfoStruct = null;
        if (lVideoBriefStruct != null) {
            episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
        } else {
            episodeInfoStructNew = null;
        }
        LVideoBriefStruct lVideoBriefStruct2 = entItemStruct.getLVideoBriefStruct();
        if (lVideoBriefStruct2 != null) {
            albumInfoStruct = lVideoBriefStruct2.albumInfo;
        }
        if (episodeInfoStructNew != null) {
            ContentChargeStruct contentChargeStruct = episodeInfoStructNew.chargeInfo;
            if (contentChargeStruct == null) {
                return 0;
            }
            if (contentChargeStruct.isChargeContent && (contentChargeStruct == null || !contentChargeStruct.hasPaid)) {
                return 1;
            }
            if (contentChargeStruct == null || !contentChargeStruct.isChargeContent || contentChargeStruct == null || !contentChargeStruct.hasPaid) {
                return 0;
            }
            return 2;
        }
        if (albumInfoStruct != null) {
            ContentChargeStruct contentChargeStruct2 = albumInfoStruct.chargeInfo;
            if (contentChargeStruct2 == null) {
                return 0;
            }
            if (contentChargeStruct2.isChargeContent && (contentChargeStruct2 == null || !contentChargeStruct2.hasPaid)) {
                return 1;
            }
            if (contentChargeStruct2 == null || !contentChargeStruct2.isChargeContent || contentChargeStruct2 == null || !contentChargeStruct2.hasPaid) {
                return 0;
            }
            return 2;
        }
        return LJ(entItemStruct.getAweme());
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, EntItemStruct entItemStruct) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (LiveOuterService.LLLLLLIL().isLiveAvailable() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
            iLiveOuterServiceLLLLLLIL.LJZL();
            eventMapBuilder.appendParam(C941360aUl.LIZ(entItemStruct));
        }
    }

    public static void LIZJ(EventMapBuilder eventMapBuilder, C2383509Fm c2383509Fm) {
        TopicCardAppointStruct topicCardAppointStruct;
        LVideoMetaAppointmentInfo appointmentInfo;
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (c2383509Fm != null && (topicCardAppointStruct = c2383509Fm.c) != null && (appointmentInfo = topicCardAppointStruct.getAppointmentInfo()) != null) {
            try {
                String strLIZJ = appointmentInfo.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                eventMapBuilder.appendParam("appointment_id", strLIZJ);
                eventMapBuilder.appendParam("button_type", "more_exciting_card");
                eventMapBuilder.appendParam("is_landscape_status", 0);
                eventMapBuilder.appendParam("enter_method", "more_exciting");
                eventMapBuilder.appendParam("payment_type", C1693090u3E.LJI(c2383509Fm.b) ? 1 : 0);
                if (Intrinsics.areEqual(appointmentInfo.LJFF(), Boolean.TRUE)) {
                    str = "appointment";
                } else {
                    str = "appointmented";
                }
                eventMapBuilder.appendParam("button_name", str);
                eventMapBuilder.appendParam("log_pb", GsonUtil.toJson(c2383509Fm.d));
                Result.m1866constructorimpl(eventMapBuilder);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.ut.Mob", "appendRecommendAppointParams", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, C2383509Fm c2383509Fm) {
        Integer numValueOf;
        String str;
        Long lValueOf;
        String str2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct2;
        LVideoHighLight lVideoHighLight;
        LVideoBriefStruct lVideoBriefStruct3;
        EpisodeInfoStructNew episodeInfoStructNew;
        LVideoBriefStruct lVideoBriefStruct4;
        EpisodeInfoStructNew episodeInfoStructNew2;
        LVideoBriefStruct lVideoBriefStruct5;
        AlbumInfoStruct albumInfoStruct2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (c2383509Fm != null) {
            try {
                Aweme aweme = c2383509Fm.b;
                String str3 = null;
                if (aweme != null && (lVideoBriefStruct5 = aweme.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct5.albumInfo) != null) {
                    numValueOf = Integer.valueOf(albumInfoStruct2.groupSource);
                } else {
                    numValueOf = null;
                }
                eventMapBuilder.appendParam("group_source", numValueOf);
                Aweme aweme2 = c2383509Fm.b;
                if (aweme2 != null && (lVideoBriefStruct4 = aweme2.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct4.episodeInfo) != null) {
                    str = episodeInfoStructNew2.episodeId;
                } else {
                    str = null;
                }
                eventMapBuilder.appendParam("episode_id", str);
                Aweme aweme3 = c2383509Fm.b;
                if (aweme3 != null && (lVideoBriefStruct3 = aweme3.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct3.episodeInfo) != null) {
                    lValueOf = Long.valueOf(episodeInfoStructNew.episodeType);
                } else {
                    lValueOf = null;
                }
                eventMapBuilder.appendParam("episode_type", lValueOf);
                Lazy lazy = RecommendFeedAwemeModelKt.LIZ;
                Aweme aweme4 = c2383509Fm.b;
                if (aweme4 == null || (lVideoBriefStruct2 = aweme4.lvideoBrief) == null || (lVideoHighLight = lVideoBriefStruct2.highLightInfo) == null) {
                    str2 = null;
                } else {
                    str2 = lVideoHighLight.highlightEpisodeId;
                }
                eventMapBuilder.appendParam("highlight_id", str2);
                Aweme aweme5 = c2383509Fm.b;
                if (aweme5 != null && (lVideoBriefStruct = aweme5.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                    str3 = albumInfoStruct.albumId;
                }
                eventMapBuilder.appendParam("album_id", str3);
                Result.m1866constructorimpl(eventMapBuilder);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.ut.Mob", "appendLVideoCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002e A[Catch: all -> 0x008e, TryCatch #0 {all -> 0x008e, blocks: (B:4:0x0007, B:14:0x003c, B:16:0x0045, B:17:0x0049, B:23:0x0082, B:25:0x0086, B:27:0x008a, B:7:0x002e, B:9:0x0032, B:11:0x0036, B:13:0x003a), top: B:32:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.app.event.EventMapBuilder r4, X.C2383509Fm r5, java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r5 == 0) goto La1
            java.lang.String r1 = "module"
            com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils$Module r0 = com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils.Module.MAIN_RECOMMEND_V2     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = r0.getValue()     // Catch: java.lang.Throwable -> L8e
            r4.appendParam(r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "spu_type"
            com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType r0 = r5.a     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = r0.getMobMsg()     // Catch: java.lang.Throwable -> L8e
            r4.appendParam(r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r3 = "spu_id"
            com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType r0 = r5.a     // Catch: java.lang.Throwable -> L8e
            int[] r1 = X.C2383409Fl.LIZ     // Catch: java.lang.Throwable -> L8e
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L8e
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L8e
            r0 = 1
            r2 = 0
            if (r1 == r0) goto L2e
            goto L7a
        L2e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.b     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L80
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L80
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.albumId     // Catch: java.lang.Throwable -> L8e
        L3c:
            r4.appendParam(r3, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "group_id"
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.b     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L49
            java.lang.String r2 = r0.getAid()     // Catch: java.lang.Throwable -> L8e
        L49:
            r4.appendParam(r1, r2)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "enter_from"
            r4.appendParam(r0, r6)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "previous_page"
            r4.appendParam(r0, r7)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "rank"
            int r0 = r5.g     // Catch: java.lang.Throwable -> L8e
            r4.appendParam(r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "payment_status"
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.b     // Catch: java.lang.Throwable -> L8e
            int r0 = LJ(r0)     // Catch: java.lang.Throwable -> L8e
            r4.appendParam(r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "is_trailer"
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.b     // Catch: java.lang.Throwable -> L8e
            boolean r0 = X.C1695730u7U.LJJIJIIJI(r0)     // Catch: java.lang.Throwable -> L8e
            r4.appendParam(r1, r0)     // Catch: java.lang.Throwable -> L8e
            LIZ(r4, r5)     // Catch: java.lang.Throwable -> L8e
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L8e
            goto L8d
        L7a:
            r0 = 2
            if (r1 == r0) goto L82
            r0 = 3
            if (r1 == r0) goto L2e
        L80:
            r0 = r2
            goto L3c
        L82:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.b     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L80
            com.ss.ugc.aweme.SeriesStructV2 r0 = r0.seriesInfo     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.seriesId     // Catch: java.lang.Throwable -> L8e
            goto L3c
        L8d:
            return
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.lv.th.new5.ut.Mob"
            java.lang.String r2 = "appendRecommendCommonParams"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09G0.LIZLLL(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.09Fm, java.lang.String, java.lang.String):void");
    }
}
