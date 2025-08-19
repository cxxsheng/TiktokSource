package X;

import android.view.ViewConfiguration;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;

/* renamed from: X.11zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19723711zU {
    public static final float LIZ = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final float LIZIZ = ViewConfiguration.getScrollFriction();
    public static final float LIZJ = ((ApplicationHolder.getResources().getDisplayMetrics().density * 160.0f) * 386.0878f) * 0.84f;

    public static int LIZ(int i) {
        return (int) (Math.exp(Math.log((Math.abs(i) * 0.35f) / (LIZIZ * LIZJ)) / (LIZ - 1.0d)) * 1000.0d);
    }
}
