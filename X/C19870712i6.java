package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19870712i6 {
    public static final <T> T LIZ(Function0<? extends T> debugBlock, Function0<? extends T> releaseBlock) {
        Intrinsics.checkNotNullParameter(debugBlock, "debugBlock");
        Intrinsics.checkNotNullParameter(releaseBlock, "releaseBlock");
        return releaseBlock.invoke();
    }
}
