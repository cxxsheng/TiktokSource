package X;

import android.text.TextUtils;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1HSS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HSS {
    public TTVideoEngine LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public Resolution LJI;
    public String LJII;
    public long LJIIIIZZ;

    public final boolean LIZIZ() {
        TTVideoEngine tTVideoEngine = this.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.isLooping()) {
            return true;
        }
        return false;
    }

    public final String LIZ() {
        TTVideoEngine tTVideoEngine;
        TTVideoEngine tTVideoEngine2 = this.LIZ;
        if (tTVideoEngine2 != null && !TextUtils.isEmpty(tTVideoEngine2.getCurrentQualityDesc())) {
            return this.LIZ.getCurrentQualityDesc();
        }
        if (TextUtils.isEmpty(this.LJII) && (tTVideoEngine = this.LIZ) != null && tTVideoEngine.getCurrentResolution() != null) {
            this.LJII = (String) ((ConcurrentHashMap) C469690INg.LIZ).get(this.LIZ.getCurrentResolution());
        }
        return this.LJII;
    }

    public final void LIZJ(boolean z) {
        TTVideoEngine tTVideoEngine = this.LIZ;
        if (tTVideoEngine != null) {
            int intOption = tTVideoEngine.getIntOption(83) + this.LIZ.getIntOption(84);
            this.LIZJ = this.LIZ.getWatchedDuration() - this.LIZIZ;
            this.LJ = intOption - this.LIZLLL;
            if (z) {
                if (LIZIZ()) {
                    this.LIZIZ = this.LIZ.getWatchedDuration();
                    this.LIZLLL = intOption;
                } else {
                    this.LIZIZ = 0;
                    this.LIZLLL = 0;
                }
            }
        }
    }
}
