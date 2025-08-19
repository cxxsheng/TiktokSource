package X;

import android.content.Context;
import com.ss.android.ugc.aweme.services.NitaOptAB;

/* renamed from: X.0Ysb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC892220Ysb {
    public final int LIZ;
    public int LIZIZ;
    public float LIZJ;

    public AbstractC892220Ysb() {
        this(0, 0, NitaOptAB.OPEN_ALL);
    }

    public abstract int LIZ(Context context);

    public abstract float LIZIZ(int i, Context context, Integer num);

    public abstract int LIZJ(Context context);

    public int LIZLLL() {
        return this.LIZ;
    }

    public AbstractC892220Ysb(int i, int i2, int i3) {
        i = (i3 & 8) != 0 ? 0 : i;
        i2 = (i3 & 32) != 0 ? 0 : i2;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = 0.0f;
    }
}
