package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GIJ {
    public static final Keva LIZ = Keva.getRepo("ai_lora_model");

    public static void LIZ(String uid, String modelId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        LIZ.storeString(uid, modelId);
    }
}
