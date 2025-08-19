package X;

import android.media.AudioAttributes;

/* renamed from: X.1BgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2215221BgD {
    public static AudioAttributes.Builder LIZIZ() {
        return new AudioAttributes.Builder();
    }

    public static AudioAttributes LIZ(AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static AudioAttributes.Builder LIZJ(AudioAttributes.Builder builder, int i) {
        return builder.setContentType(i);
    }

    public static AudioAttributes.Builder LIZLLL(AudioAttributes.Builder builder, int i) {
        return builder.setLegacyStreamType(i);
    }

    public static AudioAttributes.Builder LJ(AudioAttributes.Builder builder, int i) {
        return builder.setUsage(i);
    }
}
