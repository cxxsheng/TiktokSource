package X;

import android.content.Context;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234481CQx {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(String key, C2234371CQm value, LottieAnimationView view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        String strLJFF = C2234381CQn.LJFF(key);
        switch (strLJFF.hashCode()) {
            case -1276441913:
                if (strLJFF.equals("lottie_fileName")) {
                    view.setAnimation(value.LIZ);
                    return;
                }
                break;
            case -889687148:
                if (strLJFF.equals("lottie_repeatCount")) {
                    String value2 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value2, "value");
                    view.setRepeatCount(Integer.parseInt(value2));
                    return;
                }
                break;
            case 897888803:
                if (strLJFF.equals("lottie_autoPlay") && !C2234491CQy.LIZ(value)) {
                    return;
                }
                break;
            case 1637047108:
                if (strLJFF.equals("lottie_loop")) {
                    view.loop(C2234491CQy.LIZ(value));
                    return;
                }
                break;
        }
        Context context = view.getContext();
        String simpleName = C2234481CQx.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C2234381CQn.LJI(context, simpleName, key);
        throw null;
    }
}
