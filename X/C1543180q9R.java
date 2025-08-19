package X;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543180q9R {
    public static C1543060q9F LIZ(long j, String uri, boolean z, String str, String strategy, boolean z2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1543060q9F c1543060q9F = new C1543060q9F(string, j, uri, strategy, str, z, z2);
        c1543060q9F.LIZIZ("init");
        return c1543060q9F;
    }
}
