package X;

import com.bytedance.keva.Keva;

/* renamed from: X.05lU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1488905lU {
    public static boolean LIZ = Keva.getRepo("video_quality_notification").getBoolean("has_show_video_quality_notification", false);
    public static boolean LIZIZ;
    public static Integer LIZJ;

    static {
        Integer numValueOf = Integer.valueOf(Keva.getRepo("video_quality_keva").getInt("video_quality_type", 1));
        if (numValueOf != null) {
            C01VX.LIZ().setBitrateQuality(numValueOf.intValue());
        } else {
            numValueOf = null;
        }
        LIZJ = numValueOf;
    }
}
