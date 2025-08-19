package X;

import android.media.MediaFormat;
import android.os.Build;

/* renamed from: X.0wQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784620wQr {
    public static int LIZ(MediaFormat mediaFormat, String str, int i) {
        return Build.VERSION.SDK_INT >= 29 ? mediaFormat.getInteger(str, i) : mediaFormat.containsKey(str) ? mediaFormat.getInteger("height") : i;
    }

    public static boolean LIZIZ(MediaFormat mediaFormat) {
        return LIZ(mediaFormat, "color-transfer", -1) == 7;
    }

    public static boolean LIZJ(MediaFormat mediaFormat) {
        return (mediaFormat == null || mediaFormat.getString("mime") == null || !mediaFormat.getString("mime").startsWith("video/")) ? false : true;
    }
}
