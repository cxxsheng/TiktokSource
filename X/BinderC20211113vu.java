package X;

import android.os.Binder;
import com.ss.android.ugc.aweme.back_ground_play.notification.MediaSessionController;
import com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;

/* renamed from: X.13vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class BinderC20211113vu extends Binder {
    public final /* synthetic */ KeepBgPlayService a;

    public BinderC20211113vu(KeepBgPlayService keepBgPlayService) {
        this.a = keepBgPlayService;
    }

    public final void LIZ(int i) {
        boolean z;
        C2201481Az9 c2201481Az9 = this.a.c;
        if (c2201481Az9 != null) {
            if (i == 3) {
                z = true;
            } else {
                z = false;
            }
            if (c2201481Az9.LIZ.LIZ()) {
                c2201481Az9.LJFF.j = z;
                c2201481Az9.LIZIZ();
            }
        }
    }

    public final void LIZIZ(int i, long j) {
        MediaSessionController mediaSessionController;
        this.a.j = j;
        if (RomUtils.isOppoRom() && i == 2 && (mediaSessionController = this.a.d) != null) {
            mediaSessionController.LIZ(3, j);
        }
        MediaSessionController mediaSessionController2 = this.a.d;
        if (mediaSessionController2 != null) {
            mediaSessionController2.LIZ(i, j);
        }
    }
}
