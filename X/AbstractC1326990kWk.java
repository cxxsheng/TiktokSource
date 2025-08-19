package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0kWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1326990kWk {
    public int LIZ;

    public abstract Aweme LIZ();

    public int LIZIZ() {
        return 0;
    }

    public abstract Rect LIZJ();

    public abstract void LIZLLL();

    public abstract void LJ();

    public final void LJFF(int i) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStatus  ");
        sb.append(LIZIZ());
        sb.append(' ');
        Aweme awemeLIZ = LIZ();
        if (awemeLIZ != null) {
            numValueOf = Integer.valueOf(awemeLIZ.getAwemeType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(this.LIZ);
        sb.append(" new ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.LIZ = i;
    }
}
