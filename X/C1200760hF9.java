package X;

import android.content.Context;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: X.0hF9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200760hF9 {
    public final float LIZ;
    public final C1EUO LIZIZ;
    public VelocityTracker LIZJ;
    public boolean LIZLLL;
    public float LJ;

    public C1200760hF9(Context context, C1EUO c1euo) {
        this.LIZIZ = c1euo;
        this.LIZ = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
