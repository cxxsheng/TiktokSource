package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7U, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7U {
    public static final int LIZ() {
        PhotoPermissionChecker.newInstance().getClass();
        if (PhotoPermissionChecker.LJ()) {
            if (C683590Qks.LIZIZ(C1740710vI2.LIZJ())) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    public static final void LIZIZ(C0M7V c0m7v, String from) {
        String str;
        String str2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Map<String, Integer> map;
        String str3;
        Intrinsics.checkNotNullParameter(c0m7v, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        boolean z = c0m7v.LIZ;
        long j = c0m7v.LIZIZ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, from);
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("from_cache", str);
        if (!c0m7v.LJ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_first_load", str2);
        c1849320y7D.LJIJJLI(c0m7v.LJFF, "first_query_cost");
        c1849320y7D.LJIJJLI(j, "all_query_cost");
        c1849320y7D.LJIL(c0m7v.LJI, "all_count");
        c1849320y7D.LJIL(c0m7v.LJII, "image_count");
        c1849320y7D.LJIL(c0m7v.LJIIIIZZ, "video_count");
        c1849320y7D.LJIL(c0m7v.LJIIIZ, "album_count");
        c1849320y7D.LJJIFFI("user_dir", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        c1849320y7D.LJIL(LIZ(), "permission");
        c1849320y7D.LJIL(c0m7v.LJIIL, "query_type");
        if (!c0m7v.LJIILJJIL) {
            str4 = "0";
        }
        c1849320y7D.LJJIFFI("is_destroy", str4);
        c1849320y7D.LJIL(c0m7v.LJIILIIL, "album_scene");
        c1849320y7D.LJIL(c0m7v.LJIIJJI, "query_status");
        if (!z) {
            ConcurrentHashMap<MediaType, Integer> concurrentHashMap = c0m7v.LJIJ;
            MediaType mediaType = MediaType.IMAGE;
            Integer num = concurrentHashMap.get(mediaType);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            ConcurrentHashMap<MediaType, Integer> concurrentHashMap2 = c0m7v.LJIJ;
            MediaType mediaType2 = MediaType.VIDEO;
            Integer num2 = concurrentHashMap2.get(mediaType2);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer num3 = c0m7v.LJIJI.get(mediaType);
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 0;
            }
            Integer num4 = c0m7v.LJIJI.get(mediaType2);
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            } else {
                iIntValue4 = 0;
            }
            c1849320y7D.LJIL(iIntValue, "query_img_cnt");
            c1849320y7D.LJIL(iIntValue2, "query_video_cnt");
            c1849320y7D.LJIL(iIntValue3, "parse_image_cnt");
            c1849320y7D.LJIL(iIntValue4, "parse_video_cnt");
            c1849320y7D.LJIL(iIntValue - iIntValue3, "filter_image_cnt");
            c1849320y7D.LJIL(iIntValue2 - iIntValue4, "filter_video_cnt");
            c1849320y7D.LJJIFFI("query_all_media_trace", c0m7v.LJIIZILJ);
            c1849320y7D.LJIL(c0m7v.LJIILL, "query_all_media_cnt");
            c1849320y7D.LJIL(c0m7v.LIZLLL, "combine_fetch_count");
            if (!c0m7v.LJIJJ.isEmpty()) {
                for (Map.Entry<Pair<MediaType, Integer>, Integer> entry : c0m7v.LJIJJ.entrySet()) {
                    MediaType first = entry.getKey().getFirst();
                    Intrinsics.checkNotNullParameter(first, "<this>");
                    if (first == MediaType.VIDEO) {
                        str3 = "skip_video_cnt";
                    } else {
                        str3 = "skip_image_cnt";
                    }
                    c1849320y7D.LJIL(entry.getKey().getSecond().intValue(), str3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str3);
                    sb.append("_reason");
                    c1849320y7D.LJIL(entry.getValue().intValue(), StringBuilderCache.release(sb));
                }
            }
            if (c0m7v.LJIILLIIL != null && (!r0.isEmpty()) && (map = c0m7v.LJIILLIIL) != null) {
                for (Map.Entry<String, Integer> entry2 : map.entrySet()) {
                    c1849320y7D.LJIL(entry2.getValue().intValue(), String.valueOf(entry2.getKey()));
                }
            }
        }
        C1866710yZG.LJFF("im_album_data_query", c1849320y7D.builder());
    }

    public static final void LIZJ(String from, QueryMediaType queryType, int i, int i2, int i3, int i4, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "cache_all_media_size");
        c1849320y7D.LJIL(i2, "query_all_media_size");
        c1849320y7D.LJIL(i3, "folder_list");
        c1849320y7D.LJJIFFI("from", from);
        c1849320y7D.LJIL(i4, "query_all_album_size");
        c1849320y7D.LJJIFFI("error_log", str);
        c1849320y7D.LJIL(queryType.ordinal(), "queryType");
        C1866710yZG.LJFF("im_album_list_error", c1849320y7D.builder());
    }
}
