package X;

import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099C, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099C {
    public static final float LIZ(Context context, float f) {
        if (context != null) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
            return (f * resources.getDisplayMetrics().density) + 0.5f;
        }
        return 0.0f;
    }

    public static final void LIZIZ(byte[] from, byte[] to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (from.length != to.length) {
            return;
        }
        int length = from.length;
        for (int i = 0; i < length; i++) {
            to[i] = (byte) (from[i] | to[i]);
        }
    }

    public static final int LIZJ(byte[] oldShadowArray, byte[] newShadowArray) {
        Intrinsics.checkNotNullParameter(oldShadowArray, "oldShadowArray");
        Intrinsics.checkNotNullParameter(newShadowArray, "newShadowArray");
        int length = oldShadowArray.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (((byte) (oldShadowArray[i2] ^ newShadowArray[i2])) != 0) {
                i++;
            }
        }
        return i;
    }
}
