package X;

import com.bytedance.nita.Nita;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679490QeG {
    public static final boolean LIZ(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        Nita nita = Nita.INSTANCE;
        String string = C695920RBj.class.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return nita.hasNitaView(string);
    }
}
