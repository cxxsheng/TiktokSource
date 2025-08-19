package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.1AoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194691AoC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJFF(PlayMode playMode) {
        int i;
        if (playMode != null && (i = C1363580lTl.LIZ[playMode.ordinal()]) != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "random";
                }
                return "loop";
            }
            return "single";
        }
        return "loop";
    }

    public static String LIZ(Music music) {
        Integer numValueOf;
        if ((music instanceof MDMusic) && music != null && (numValueOf = Integer.valueOf(music.pgcMusicType)) != null) {
            if (numValueOf.intValue() == 1) {
                return "full_song";
            }
            if (numValueOf.intValue() == 2) {
                return "clip";
            }
            return "";
        }
        return "";
    }

    public static void LIZIZ(String requestResult) {
        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("dsp_audio_focus_request_result", requestResult);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_audio_focus_request_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "logAudioFocusResult", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(C2195081Aop lyricError) {
        Intrinsics.checkNotNullParameter(lyricError, "lyricError");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("music_id", lyricError.LIZ);
        eventMapBuilder.appendParam("url", lyricError.LIZIZ);
        eventMapBuilder.appendParam("type", lyricError.LIZJ);
        eventMapBuilder.appendParam("preview_start_time", lyricError.LIZLLL);
        eventMapBuilder.appendParam("preview_end_time", lyricError.LJ);
        eventMapBuilder.appendParam("error_code", lyricError.LJFF);
        eventMapBuilder.appendParam("error_msg", lyricError.LJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_request_lyrics", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "logLyricError", "(Lcom/ss/android/ugc/aweme/dsp/playerservice/lyric/LyricError;)V", "0");
    }

    public static void LIZJ(String str, String page, String str2, String str3, String str4, Long l, String guideVersion, CollectDiversion collectDiversion) {
        String str5;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(guideVersion, "guideVersion");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Object objValueOf = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("page", page);
        eventMapBuilderNewBuilder.appendParam("guide_version", guideVersion);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        eventMapBuilderNewBuilder.appendParam("is_musician", str4);
        eventMapBuilderNewBuilder.appendParam("relation_tag", str3);
        Object obj = l;
        if (l == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("collect_music_num", obj);
        if (collectDiversion != null) {
            objValueOf = Long.valueOf(collectDiversion.getDiversionCount());
        }
        eventMapBuilderNewBuilder.appendParam("luna_music_num", objValueOf);
        if (!GuideUseLunaUtils.LJIL(false)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str5);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        ((IDspPluginGlueService) ServiceManagerExt.getOrDefault((KClass<C2194201AnP>) Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class), C2194201AnP.LIZ)).LIZIZ(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_enter_mini", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_to_luna_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "logCollectionToLunaShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/CollectDiversion;)V", "0");
    }

    public static void LJ(String page, String enterFrom, String enterMethod, String musicId, String groupId, String metaSongId, String mvId, String mediaType, String authorId, String audioType, String groupType, Integer num, Long l, String str, String guideVersion, GuideUseLunaDialogScene guideDialogScene, int i, String str2, HashMap map, String str3) {
        String str4;
        String str5;
        String str6 = str2;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(guideVersion, "guideVersion");
        Intrinsics.checkNotNullParameter(guideDialogScene, "guideDialogScene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page", page);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("music_id", musicId);
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", metaSongId);
        eventMapBuilderNewBuilder.appendParam("mv_id", mvId);
        eventMapBuilderNewBuilder.appendParam("media_type", mediaType);
        eventMapBuilderNewBuilder.appendParam("author_id", authorId);
        eventMapBuilderNewBuilder.appendParam("audio_type", audioType);
        eventMapBuilderNewBuilder.appendParam("direct_type", DirectToLunaType.POPUP.getValue());
        if (GuideUseLunaUtils.LJIL(false)) {
            str4 = "full_version";
        } else {
            str4 = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str4);
        eventMapBuilderNewBuilder.appendParam("group_type", groupType);
        eventMapBuilderNewBuilder.appendParam("guide_version", guideVersion);
        boolean zLJIL = GuideUseLunaUtils.LJIL(false);
        String str7 = ProfileManager.VERSION;
        if (!zLJIL) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str5);
        if (!GuideUseLunaUtils.LJIJJLI()) {
            str7 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_downloaded_luna", str7);
        eventMapBuilderNewBuilder.appendParam("pop_style", i);
        eventMapBuilderNewBuilder.appendParam("active_pop_status", C2197561Asp.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("pop_scene", guideDialogScene.getValue());
        String str8 = "";
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("process_id", str6);
        if (str3 != null) {
            str8 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("dsp_type", str8);
        eventMapBuilderNewBuilder.appendParam("video_type", str);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        ((IDspPluginGlueService) ServiceManagerExt.getOrDefault((KClass<C2194201AnP>) Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class), C2194201AnP.LIZ)).LIZIZ(eventMapBuilderNewBuilder);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        C1339440kqp.LIZIZ(eventMapBuilderNewBuilder, num);
        C1339440kqp.LIZJ(eventMapBuilderNewBuilder, l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "logTrackLunaGuideDialogShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/settings/GuideUseLunaDialogScene;ILjava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V", "0");
        GuideUseLunaUtils.LIZ.LJJ();
    }
}
