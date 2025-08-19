package X;

import com.bytedance.android.formatapi.typer.TyperScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279021E2f {
    public static TyperScene LIZ() {
        for (TyperScene typerScene : TyperScene.values()) {
            if (Intrinsics.areEqual("im_format", typerScene.getScene())) {
                return typerScene;
            }
        }
        return TyperScene.DEFAULT;
    }
}
