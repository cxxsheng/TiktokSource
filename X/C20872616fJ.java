package X;

import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20872616fJ {
    public static final long LIZ(ILinkerMessageBridge iLinkerMessageBridge) {
        Intrinsics.checkNotNullParameter(iLinkerMessageBridge, "<this>");
        return iLinkerMessageBridge.getLinkerId();
    }

    public static final long LIZIZ(ILinkerMessageBridge iLinkerMessageBridge) {
        Intrinsics.checkNotNullParameter(iLinkerMessageBridge, "<this>");
        return iLinkerMessageBridge.getScene();
    }

    public static final long LIZJ(ILinkerMessageBridge iLinkerMessageBridge) {
        Intrinsics.checkNotNullParameter(iLinkerMessageBridge, "<this>");
        return iLinkerMessageBridge.getType();
    }
}
