package X;

import android.content.Context;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;

/* renamed from: X.1CAT, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CAT implements C1CAW {
    public C1CAS a;

    @Override // X.C1CAW
    public boolean LIZ(C1CAU c1cau) {
        return false;
    }

    public int LJ() {
        return -1;
    }

    public C1CAS LIZJ() {
        return this.a;
    }

    public VideoGestureSupportViewGroup LIZLLL() {
        C1CAS c1casLIZJ = LIZJ();
        if (c1casLIZJ != null) {
            return c1casLIZJ.getPluginMainContainer();
        }
        return null;
    }

    public Context LIZIZ() {
        if (LIZJ() != null) {
            return LIZJ().getContext();
        }
        return null;
    }

    public boolean LJFF() {
        VideoGestureSupportViewGroup videoGestureSupportViewGroupLIZLLL = LIZLLL();
        if (videoGestureSupportViewGroupLIZLLL != null) {
            if (videoGestureSupportViewGroupLIZLLL.getWidth() <= 0 || videoGestureSupportViewGroupLIZLLL.getWidth() >= C492840JEh.LIZ(LIZIZ(), 250.0f)) {
                if (videoGestureSupportViewGroupLIZLLL.getHeight() > 0 && videoGestureSupportViewGroupLIZLLL.getHeight() < C492840JEh.LIZ(LIZIZ(), 140.0f)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public void LJI(C1CAS c1cas) {
        LJIIIIZZ(c1cas);
    }

    public void LJIIIIZZ(C1CAS c1cas) {
        this.a = c1cas;
    }

    public void LJII(C1CAS c1cas) {
        LJIIIIZZ(null);
    }
}
