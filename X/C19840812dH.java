package X;

import android.hardware.display.DisplayManager;
import com.ss.ttm.player.VsyncTimeHelper;

/* renamed from: X.12dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19840812dH implements DisplayManager.DisplayListener {
    public final DisplayManager LIZ;
    public final /* synthetic */ VsyncTimeHelper LIZIZ;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.LIZIZ.LIZ();
        }
    }

    public C19840812dH(VsyncTimeHelper vsyncTimeHelper, DisplayManager displayManager) {
        this.LIZIZ = vsyncTimeHelper;
        this.LIZ = displayManager;
    }
}
