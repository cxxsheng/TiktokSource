package X;

import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361151HOc {
    public static ComponentMode LIZ(String str) {
        for (ComponentMode componentMode : ComponentMode.values()) {
            if (Intrinsics.areEqual(componentMode.getValue(), str)) {
                return componentMode;
            }
        }
        return ComponentMode.UNKNOWN;
    }
}
