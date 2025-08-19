package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Hga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451610Hga {
    public static float LIZ;

    public static int LIZ(Context context, float f) {
        if (LIZ == 0.0f) {
            LIZ = context.getResources().getDisplayMetrics().density;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dp2px: mScale is ");
        sb.append(LIZ);
        C0HZA.LIZIZ("DpUtils", StringBuilderCache.release(sb));
        return (int) ((f * LIZ) + 0.5f);
    }
}
