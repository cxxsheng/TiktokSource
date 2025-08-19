package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0tfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1678190tfC {
    public int LIZ;

    public abstract Aweme LIZ();

    public abstract Rect LIZIZ();

    public int LIZJ() {
        return 0;
    }

    public abstract void LJ();

    public abstract void LJFF();

    public final boolean LIZLLL() {
        Aweme awemeLIZ;
        if (this.LIZ == 1 || ((awemeLIZ = LIZ()) != null && awemeLIZ.isLive())) {
            return true;
        }
        return false;
    }
}
