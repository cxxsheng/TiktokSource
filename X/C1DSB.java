package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DSB {
    public static final String LIZ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static final void LIZIZ(MusicEditMobParams params, String tabName) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", params.LJ.invoke());
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("shoot_way", params.LIZJ);
        map.put("tab_name", tabName);
        c1dqsLJIIJ.onEventV3("enter_music_tab", map);
    }

    public static final void LIZJ(MusicEditMobParams params, String tabName) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", params.LJ.invoke());
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("shoot_way", params.LIZJ);
        map.put("tab_name", tabName);
        if (Intrinsics.areEqual(params.LIZLLL, "multi_photo")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_multi_content", str);
        c1dqsLJIIJ.onEventV3("click_music_tab", map);
    }

    public static final void LIZLLL(MusicEditMobParams params, String exitMethod) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", params.LJ.invoke());
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("shoot_way", params.LIZJ);
        map.put("enter_method", "music_panel");
        map.put("exit_method", exitMethod);
        map.put("is_teen_mode", params.LJIIIZ);
        c1dqsLJIIJ.onEventV3("exit_music_panel", map);
    }

    public static final void LJ(MusicEditMobParams params, long j, boolean z, boolean z2, String musicId, String url) {
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", params.LJ.invoke());
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("shoot_way", params.LIZJ);
        map.put("music_id", musicId);
        map.put("url", url);
        String str = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("status", obj);
        if (z2) {
            str = ProfileManager.VERSION;
        }
        map.put("is_stream", str);
        if (j > -1) {
            map.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
        }
        c1dqsLJIIJ.onEventV3("music_panel_download_music", map);
    }

    public static final void LJFF(MusicEditMobParams params, long j, boolean z, String musicId, String url, boolean z2) {
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", params.LJ.invoke());
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("shoot_way", params.LIZJ);
        map.put("music_id", musicId);
        map.put("url", url);
        String str = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("status", obj);
        map.put("is_stream", ProfileManager.VERSION);
        if (j > -1) {
            map.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
        }
        if (z2) {
            str = ProfileManager.VERSION;
        }
        map.put("use_cache", str);
        c1dqsLJIIJ.onEventV3("music_panel_download_music_stream", map);
    }

    public static final void LJIIIIZZ(MusicEditMobParams params, String musicId, int i, String tabName, int i2, Boolean bool, Boolean bool2, Boolean bool3) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("is_multi_content", String.valueOf(params.LJIIJ));
        map.put("shoot_way", params.LIZJ);
        map.put("enter_from", params.LJ.invoke());
        map.put("music_id", musicId);
        if (i > -1) {
            map.put("music_rec_type", String.valueOf(i));
        }
        map.put("tab_name", tabName);
        map.put("music_show_rank", String.valueOf(i2));
        map.put("mix_type", params.LJFF);
        if (Intrinsics.areEqual(bool3, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_similar_music", str);
        if (!TextUtils.isEmpty(params.LJII)) {
            map.put("photo_source", params.LJII);
        }
        if (bool != null) {
            map.put("is_merge_show", LIZ(bool.booleanValue()));
        }
        if (bool2 != null) {
            map.put("merge_status", LIZ(bool2.booleanValue()));
        }
        map.put("is_teen_mode", params.LJIIIZ);
        if (StringExtKt.isNotNullOrEmpty(params.LJIIJJI)) {
            map.put("zip_uri", params.LJIIJJI);
        }
        map.put("from_group_id", C1289670jYY.LIZIZ());
        String str2 = params.LJIIZILJ;
        if (str2 != null) {
            map.put("from_clip_id", str2);
        }
        String str3 = params.LJIJ;
        if (str3 != null) {
            map.put("from_material_id", str3);
        }
        c1dqsLJIIJ.onEventV3("music_show", map);
    }

    public static final void LJII(MusicEditMobParams params, String str, int i, int i2, String tabName, String selectFrom, boolean z, Double d, Boolean bool) {
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(selectFrom, "selectFrom");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("is_multi_content", String.valueOf(params.LJIIJ));
        map.put("shoot_way", params.LIZJ);
        map.put("enter_from", params.LJ.invoke());
        map.put("music_id", String.valueOf(str));
        map.put("music_rec_type", String.valueOf(i));
        map.put("tab_name", tabName);
        map.put("prop_id", params.LJIIIIZZ.invoke());
        map.put("music_show_rank", String.valueOf(i2 + 1));
        map.put("music_selected_from", selectFrom);
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_chorus", obj);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str2 = "0";
        }
        map.put("is_similar_music", str2);
        if (z) {
            map.put("chorus_start_prob", String.valueOf(d));
        }
        if (!TextUtils.isEmpty(params.LJII)) {
            map.put("photo_source", params.LJII);
        }
        map.put("is_teen_mode", params.LJIIIZ);
        c1dqsLJIIJ.onEventV3("select_music", map);
    }

    public static void LJI(MusicEditMobParams params, String str, int i, int i2, String tabName, boolean z, String selectFrom, boolean z2, Double d, Boolean bool) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(selectFrom, "selectFrom");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("shoot_way", params.LIZJ);
        map.put("enter_from", params.LJ.invoke());
        map.put("music_id", str);
        map.put("music_rec_type", String.valueOf(i));
        map.put("tab_name", tabName);
        map.put("prop_id", params.LJIIIIZZ.invoke());
        map.put("music_show_rank", String.valueOf(i2 + 1));
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_preload", obj);
        map.put("music_selected_from", selectFrom);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_chorus", obj2);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str2 = "0";
        }
        map.put("is_similar_music", str2);
        if (z2) {
            map.put("chorus_start_prob", String.valueOf(d));
        }
        if (!TextUtils.isEmpty(params.LJII)) {
            map.put("photo_source", params.LJII);
        }
        map.put("is_teen_mode", params.LJIIIZ);
        c1dqsLJIIJ.onEventV3("music_click", map);
    }
}
