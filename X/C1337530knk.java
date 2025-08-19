package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0knk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337530knk {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(Music music) {
        MusicDiversion musicDiversion;
        Integer hitStrategy;
        if (music != null && (musicDiversion = music.musicDiversion) != null && (hitStrategy = musicDiversion.getHitStrategy()) != null) {
            return hitStrategy.intValue();
        }
        return 0;
    }

    @JvmStatic
    public static final long LIZIZ(Music music) {
        MusicDiversion musicDiversion;
        Long hitStrategyV2;
        if (music != null && (musicDiversion = music.musicDiversion) != null && (hitStrategyV2 = musicDiversion.getHitStrategyV2()) != null) {
            return hitStrategyV2.longValue();
        }
        return 0L;
    }

    public static void LIZLLL(Long l, boolean z, boolean z2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("load_time", l);
        eventMapBuilderNewBuilder.appendParam("load_result", C427220GiL.LIZ(z));
        eventMapBuilderNewBuilder.appendParam("error_msg", (String) null);
        eventMapBuilderNewBuilder.appendParam("is_luna_cover", C427220GiL.LIZ(z2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_detail_header_cover_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "logMusicDetailHeaderCoverLoadResult", "(Ljava/lang/Long;ZLjava/lang/String;Z)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038 A[PHI: r13
      0x0038: PHI (r13v5 java.lang.String) = (r13v0 java.lang.String), (r13v6 java.lang.String) binds: [B:18:0x0036, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042 A[PHI: r13
      0x0042: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v5 java.lang.String), (r13v5 java.lang.String) binds: [B:18:0x0036, B:20:0x003a, B:22:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046 A[PHI: r11 r13
      0x0046: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:24:0x0044, B:22:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r13v4 java.lang.String) = (r13v1 java.lang.String), (r13v5 java.lang.String) binds: [B:24:0x0044, B:22:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050 A[PHI: r11 r13
      0x0050: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String), (r11v3 java.lang.String) binds: [B:24:0x0044, B:26:0x0048, B:28:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0050: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v4 java.lang.String), (r13v4 java.lang.String) binds: [B:24:0x0044, B:26:0x0048, B:28:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.music.model.Music r25, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r26, java.lang.String r27, java.lang.String r28, java.lang.Integer r29, int r30) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1337530knk.LIZJ(com.ss.android.ugc.aweme.music.model.Music, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData, java.lang.String, java.lang.String, java.lang.Integer, int):void");
    }

    public static void LJ(Music music, MusicDetailFragmentData pageData, String str, String str2, Integer num, int i) {
        String logMetaSongId;
        String mVId;
        String mediaType;
        String authorUid;
        boolean z;
        String str3;
        String str4;
        String str5;
        Integer num2 = num;
        String str6 = str2;
        String page = str;
        if ((i & 4) != 0) {
            page = "single_song";
        }
        if ((i & 8) != 0) {
            str6 = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(page, "page");
        long id = music.getId();
        MusicDiversion musicDiversion = music.musicDiversion;
        String str7 = "";
        if (musicDiversion == null || (logMetaSongId = musicDiversion.getLogMetaSongId()) == null) {
            logMetaSongId = "";
        }
        MusicDiversion musicDiversion2 = music.musicDiversion;
        if (musicDiversion2 == null || (mVId = musicDiversion2.getMVId()) == null) {
            mVId = "";
        }
        MusicDiversion musicDiversion3 = music.musicDiversion;
        if (musicDiversion3 == null || (mediaType = musicDiversion3.getMediaType()) == null) {
            mediaType = "";
        }
        String from = pageData.getFrom();
        if (from == null) {
            from = "";
        }
        String groupId = pageData.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        Integer numValueOf = Integer.valueOf(LIZ(music));
        Long lValueOf = Long.valueOf(LIZIZ(music));
        boolean zIsAutoPlay = pageData.isAutoPlay();
        Aweme aweme = pageData.getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        String videoType = pageData.getVideoType();
        if (music.getMatchedPGCSoundInfo() != null) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsPgc = music.isPgc();
        Long lValueOf2 = Long.valueOf(music.clipMaterialId);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page", page);
        eventMapBuilderNewBuilder.appendParam("enter_from", from);
        eventMapBuilderNewBuilder.appendParam("music_id", id);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", logMetaSongId);
        eventMapBuilderNewBuilder.appendParam("mv_id", mVId);
        eventMapBuilderNewBuilder.appendParam("media_type", mediaType);
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("is_auto_play", zIsAutoPlay ? 1 : 0);
        if (videoType == null) {
            videoType = "";
        }
        eventMapBuilderNewBuilder.appendParam("video_type", videoType);
        if (authorUid != null) {
            str7 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str7);
        eventMapBuilderNewBuilder.appendParam("is_install_luna", DspBaseHelper.LJIIJ().LJFF(false) ? 1 : 0);
        boolean zLIZ = DspBaseHelper.LJIIJ().LIZ();
        String str8 = ProfileManager.VERSION;
        if (!zLIZ) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_downloaded_luna", str3);
        if (!z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_merge", str4);
        if (!zIsPgc) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_pgc_music_detail", str5);
        eventMapBuilderNewBuilder.appendParam("is_enter_mini", "0");
        eventMapBuilderNewBuilder.appendParamIfNotNull("button_name", str6);
        DuxWindowAdaptManager.INSTANCE.getClass();
        if (!DuxWindowAdaptManager.LJIILL()) {
            str8 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_window", str8);
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        eventMapBuilderNewBuilder.appendParam("screen_width_dp", topActivity.getResources().getConfiguration().screenWidthDp);
        C1339440kqp.LIZIZ(eventMapBuilderNewBuilder, numValueOf);
        C1339440kqp.LIZJ(eventMapBuilderNewBuilder, lValueOf);
        C781850Uey.LIZ(eventMapBuilderNewBuilder, "material_id", lValueOf2);
        eventMapBuilderNewBuilder.appendParam("show_rank", num2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_listen_in_luna", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "logShowListenInLuna", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ZLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)V", "0");
    }
}
