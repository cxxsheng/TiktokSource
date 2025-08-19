package X;

import android.graphics.PointF;
import com.airbnb.lottie.animation.content.KeyPathElementContent;
import com.airbnb.lottie.model.KeyPath;
import java.util.List;

/* renamed from: X.1Hdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366561Hdj {
    public static final C2366931HeK LIZ = new ThreadLocal<PointF>() { // from class: X.1HeK
        @Override // java.lang.ThreadLocal
        public final PointF initialValue() {
            return new PointF();
        }
    };

    public static PointF LIZ(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static int LIZJ(float f, float f2) {
        boolean z;
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        if ((i ^ i2) >= 0) {
            z = true;
        } else {
            z = false;
        }
        int i4 = i % i2;
        if (!z && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static float LIZIZ(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void LIZLLL(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2, KeyPathElementContent keyPathElementContent) {
        if (keyPath.fullyResolvesTo(keyPathElementContent.getName(), i)) {
            list.add(keyPath2.addKey(keyPathElementContent.getName()).resolve(keyPathElementContent));
        }
    }
}
