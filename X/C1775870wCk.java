package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$VideoInfo;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775870wCk {
    public static final ConcurrentHashMap<Integer, AlbumInfoSet$MediaInfo> LIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(AlbumInfoSet$VideoInfo videoInfo) {
        String path;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        try {
            Uri videoPath = videoInfo.getVideoPath();
            if (videoPath != null && (path = videoPath.getPath()) != null) {
                int[] iArr = new int[11];
                if (C0LW6.LIZ() != null && VEUtils.getVideoFileInfo(path, iArr) == 0) {
                    videoInfo.setRotation(iArr[2]);
                    videoInfo.setBitrate(iArr[6]);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(videoInfo.getWidth());
                    sb.append('x');
                    sb.append(videoInfo.getHeight());
                    videoInfo.setResolution(StringBuilderCache.release(sb));
                    videoInfo.setSize(new File(path).length());
                    videoInfo.setFps(iArr[7]);
                    if (videoInfo.getRotation() != 90 && videoInfo.getRotation() != 270) {
                        videoInfo.setWidth(iArr[0]);
                        videoInfo.setHeight(iArr[1]);
                        return true;
                    }
                    videoInfo.setWidth(iArr[1]);
                    videoInfo.setHeight(iArr[0]);
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
