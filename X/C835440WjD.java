package X;

import android.graphics.Path;

/* renamed from: X.0WjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835440WjD {
    public static Path LIZ(float[] fArr, boolean z) {
        Path path = new Path();
        if (fArr != null) {
            if (fArr.length >= 2) {
                path.moveTo(fArr[0], fArr[1]);
                for (int i = 2; i < fArr.length; i += 2) {
                    path.lineTo(fArr[i], fArr[i + 1]);
                }
                if (z) {
                    path.close();
                }
            }
        }
        return path;
    }
}
