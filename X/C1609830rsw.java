package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609830rsw {
    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(DegradeSceneLevel degradeSceneLevel) {
        if (degradeSceneLevel instanceof Enum) {
            return ((Enum) degradeSceneLevel).name();
        }
        String simpleName = degradeSceneLevel.getClass().getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return simpleName;
    }
}
