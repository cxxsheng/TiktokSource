package X;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Random;

/* renamed from: X.0zVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902780zVR {
    public static Random LIZ;

    public static void LIZ(LottieAnimationView lottieAnimationView, LottieDrawable lottieDrawable, Object obj) {
        Integer numValueOf;
        if (C2368421Hgj.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("traceLottieViewSetAnimation  {value=");
            sb.append(obj);
            sb.append("  view=");
            sb.append(lottieAnimationView.hashCode());
            sb.append(" visibility:");
            sb.append(lottieAnimationView.getVisibility());
            sb.append(" drawable=");
            if (lottieDrawable != null) {
                numValueOf = Integer.valueOf(lottieDrawable.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" visible:");
            sb.append(lottieAnimationView.isShown());
            sb.append("}");
            StringBuilderCache.release(sb);
        }
    }
}
