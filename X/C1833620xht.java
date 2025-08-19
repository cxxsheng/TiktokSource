package X;

import android.media.AudioManager;

/* renamed from: X.0xht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833620xht {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Boolean bool, AudioManager audioManager, Integer num) {
        boolean z;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(bool, "audio_focus");
        if (audioManager != null) {
            z = true;
        } else {
            z = false;
        }
        c1849320y7D.LJI(Boolean.valueOf(z), "init_audio_manager_success");
        c1849320y7D.LJI(num, "request_result");
        C1866710yZG.LJFF("obtain_audio_focus_failed", c1849320y7D.builder());
    }
}
