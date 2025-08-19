package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewConfiguration;

/* renamed from: X.1GEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333261GEv {
    public final int LIZ;
    public boolean LIZIZ;
    public PointF LIZJ;

    public C2333261GEv(Context context) {
        int scaledTouchSlop;
        if (context != null) {
            scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        } else {
            scaledTouchSlop = 8;
        }
        this.LIZ = scaledTouchSlop;
    }
}
