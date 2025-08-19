package X;

import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751370TSq {
    public static final ImportVideoInfo LIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo, String str) {
        Intrinsics.checkNotNullParameter(vEVideoFileInfo, "<this>");
        int i = vEVideoFileInfo.width;
        int i2 = vEVideoFileInfo.height;
        int i3 = vEVideoFileInfo.fps;
        int i4 = vEVideoFileInfo.bitrate;
        int i5 = vEVideoFileInfo.codec;
        long j = vEVideoFileInfo.duration;
        return new ImportVideoInfo(i, i2, i4, i5, str, j, j, null, null, null, null, i3, 1.0f, str, null, false);
    }
}
