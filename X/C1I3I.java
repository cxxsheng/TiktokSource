package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.DefinitionInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.xiaomi.clientreport.data.Config;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3I, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3I {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("4k 120fps", "4k 60fps", "4k 50fps", "4k", "2k 120fps", "2k 60fps", "2k 50fps", "2k", "hdr", "1080p 120fps", "1080p 60fps", "1080p 50fps", "1080p", "720p", "480p", "360p", "240p");
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"480p", "360p", "720p", "1080p"});

    @JvmStatic
    public static final String LIZLLL(float f) {
        if (f <= 1024.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) f);
            sb.append("KB/S");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append((int) (f / 1024));
        sb2.append("M/S");
        return StringBuilderCache.release(sb2);
    }

    public static String LJII(long j) {
        if (j <= 1024) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append("B/");
            return StringBuilderCache.release(sb);
        }
        if (j <= Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j / 1024);
            sb2.append("KB/");
            return StringBuilderCache.release(sb2);
        }
        if (j <= 1073741824) {
            StringBuilder sb3 = StringBuilderCache.get();
            long j2 = 1024;
            sb3.append((j / j2) / j2);
            sb3.append("M/");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        double d = 1024;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((j / d) / d) / d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb4.append(str);
        sb4.append("GB/");
        return StringBuilderCache.release(sb4);
    }

    @JvmStatic
    public static final String LJIIIIZZ(long j) {
        if (j <= 1024) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append('B');
            return StringBuilderCache.release(sb);
        }
        if (j <= Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j / 1024);
            sb2.append("KB");
            return StringBuilderCache.release(sb2);
        }
        if (j <= 1073741824) {
            StringBuilder sb3 = StringBuilderCache.get();
            long j2 = 1024;
            sb3.append((j / j2) / j2);
            sb3.append('M');
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        double d = 1024;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((j / d) / d) / d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb4.append(str);
        sb4.append("GB");
        return StringBuilderCache.release(sb4);
    }

    @JvmStatic
    public static final void LIZIZ(C1I3S info, C1I3S cloneInfo) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(cloneInfo, "cloneInfo");
        cloneInfo.LIZJ = info.LIZJ;
        cloneInfo.LIZ = info.LIZ;
        cloneInfo.LIZLLL = info.LIZLLL;
        cloneInfo.LIZIZ = info.LIZIZ;
        cloneInfo.LJ = info.LJ;
    }

    public static boolean LJI(long j, long j2) {
        if (j2 == 0 || j / (j2 * 10) == 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LJIIIZ(long j, long j2) {
        if (j2 == 0) {
            return 0;
        }
        long j3 = j / (j2 * 10);
        if (j3 > 100) {
            return 100;
        }
        return (int) j3;
    }

    @JvmStatic
    public static final long LJFF(String str, C1I3C cacheInfo) {
        VideoRef videoRef;
        List<VideoInfo> videoInfoList;
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        if (str == null || (videoRef = cacheInfo.LJIIIZ) == null || (videoInfoList = videoRef.getVideoInfoList()) == null || videoInfoList.isEmpty()) {
            return 0L;
        }
        for (VideoInfo videoInfo : videoInfoList) {
            if (Intrinsics.areEqual(str, videoInfo.mDefinition)) {
                return videoInfo.mSize;
            }
        }
        return videoInfoList.get(0).mSize;
    }

    @JvmStatic
    public static final void LIZ(C1I3C info, C1I3C cloneInfo) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(cloneInfo, "cloneInfo");
        cloneInfo.LJII = info.LJII;
        cloneInfo.LIZLLL = info.LIZLLL;
        cloneInfo.LJIIIZ = info.LJIIIZ;
        cloneInfo.LJIIJJI = info.LJIIJJI;
        cloneInfo.LJFF = info.LJFF;
        cloneInfo.LJ = info.LJ;
        cloneInfo.LIZJ = info.LIZJ;
        cloneInfo.LIZ = info.LIZ;
        cloneInfo.LJI = info.LJI;
        cloneInfo.LIZIZ = info.LIZIZ;
        cloneInfo.LJIIJ = info.LJIIJ;
        cloneInfo.LJIIL = info.LJIIL;
        cloneInfo.LJIILL = info.LJIILL;
        cloneInfo.LJIILLIIL = info.LJIILLIIL;
        cloneInfo.LJIIZILJ = info.LJIIZILJ;
        C1I3S downloadInfo = info.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(downloadInfo, "downloadInfo");
        C1I3S downloadInfo2 = cloneInfo.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(downloadInfo2, "downloadInfo");
        LIZIZ(downloadInfo, downloadInfo2);
        cloneInfo.LJIILJJIL.position = info.LJIILJJIL.position;
        List<String> listLJFF = cloneInfo.LJFF();
        String str = info.LJFF().get(0);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        listLJFF.set(0, str);
        cloneInfo.LJI().iconWidth = info.LJI().iconWidth;
        cloneInfo.LJI().landscapeMargin = info.LJI().landscapeMargin;
        cloneInfo.LJI().portraitMargin = info.LJI().portraitMargin;
        List<String> listLIZLLL = cloneInfo.LIZLLL();
        String str3 = info.LIZLLL().get(0);
        if (str3 != null) {
            str2 = str3;
        }
        listLIZLLL.set(0, str2);
        cloneInfo.LJ().iconWidth = info.LJ().iconWidth;
        cloneInfo.LJ().landscapeMargin = info.LJ().landscapeMargin;
        cloneInfo.LJ().portraitMargin = info.LJ().portraitMargin;
    }

    @JvmStatic
    public static final String LIZJ(long j, long j2) {
        if (j2 <= 1024) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII(j));
            sb.append(j2);
            sb.append('B');
            return StringBuilderCache.release(sb);
        }
        if (j2 <= Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJII(j));
            sb2.append(j2 / 1024);
            sb2.append("KB");
            return StringBuilderCache.release(sb2);
        }
        if (j2 <= 1073741824) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LJII(j));
            long j3 = 1024;
            sb3.append((j2 / j3) / j3);
            sb3.append('M');
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LJII(j));
        double d = 1024;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((j2 / d) / d) / d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb4.append(str);
        sb4.append("GB");
        return StringBuilderCache.release(sb4);
    }

    public static String LJ(DefinitionInfo definitionInfo, C1I3C cacheInfo) {
        List<VideoInfo> videoInfoList;
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        if (definitionInfo == null) {
            return null;
        }
        String key = definitionInfo.key;
        Intrinsics.checkNotNullExpressionValue(key, "key");
        VideoRef videoRef = cacheInfo.LJIIIZ;
        if (videoRef != null && (videoInfoList = videoRef.getVideoInfoList()) != null && !videoInfoList.isEmpty()) {
            Iterator<VideoInfo> it = videoInfoList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(definitionInfo.key, it.next().mDefinition)) {
                    return key;
                }
            }
            List<String> list = LIZ;
            int iIndexOf = list.indexOf(definitionInfo.key);
            int size = list.size();
            for (int i = iIndexOf + 1; i < size; i++) {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (Intrinsics.areEqual(videoInfo.mDefinition, LIZ.get(i))) {
                        return videoInfo.mDefinition;
                    }
                }
            }
            for (int i2 = iIndexOf - 1; -1 < i2; i2--) {
                for (VideoInfo videoInfo2 : videoInfoList) {
                    if (Intrinsics.areEqual(videoInfo2.mDefinition, LIZ.get(i2))) {
                        return videoInfo2.mDefinition;
                    }
                }
            }
            return key;
        }
        return key;
    }
}
