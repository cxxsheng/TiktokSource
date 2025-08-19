package X;

import android.os.SystemClock;
import com.facebook.imagepipeline.common.ResizeOptions;
import java.util.Map;

/* renamed from: X.0mBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1390720mBX {
    public Long LIZ;
    public Long LIZIZ;
    public ResizeOptions LIZJ;
    public Map<String, String> LIZLLL;

    public abstract boolean LIZ();

    public final void LIZIZ() {
        this.LIZIZ = Long.valueOf(SystemClock.elapsedRealtime());
    }

    public final void LIZJ() {
        this.LIZ = Long.valueOf(SystemClock.elapsedRealtime());
    }
}
