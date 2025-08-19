package X;

import android.view.View;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680520Qfv {
    public static final Scene LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Scene sceneLIZ = C680410Qfk.LIZ(view);
        if (sceneLIZ != null) {
            return sceneLIZ;
        }
        throw new IllegalStateException("Scene not found");
    }
}
