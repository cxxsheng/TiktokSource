package X;

import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Teb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756140Teb {
    public static C756160Ted LIZ(VEUtils.VEVideoFileInfo info) {
        int i;
        Intrinsics.checkNotNullParameter(info, "info");
        int i2 = info.width;
        int i3 = info.height;
        int i4 = info.rotation;
        if (i4 != 90) {
            if (i4 != 180) {
                if (i4 != 270) {
                    i = 1;
                } else {
                    i = 8;
                }
            } else {
                i = 3;
            }
        } else {
            i = 6;
        }
        return new C756160Ted(i2, i3, i4, i, info.duration, info.bitrate, info.fps, info.codec, info.formatName, info.bitDepth, info.bHDR, info.isSupportImport, String.valueOf(info.Color_Space));
    }
}
