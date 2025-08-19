package X;

import com.lynx.tasm.LynxEnv;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12cG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19834512cG {
    public static final String LIZ;

    static {
        String lynxVersion = LynxEnv.inst().getLynxVersion();
        Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
        LIZ = lynxVersion;
    }
}
