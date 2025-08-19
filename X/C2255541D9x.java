package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "PrivacyVisibilityPermissionLoggerData.build()", imports = {""}))
/* renamed from: X.1D9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255541D9x {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public int LJ;

    public C2255541D9x(int i, String nodeDesc, int i2) {
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        this.LIZ = i;
        this.LIZIZ = nodeDesc;
        this.LIZJ = i2;
    }
}
