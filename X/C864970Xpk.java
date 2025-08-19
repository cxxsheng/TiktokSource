package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864970Xpk {
    public static String LIZ(Aweme aweme) {
        return C0YYD.LIZ(aweme);
    }

    public static void LIZIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }
}
