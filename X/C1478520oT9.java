package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478520oT9 extends C1449260nhx<C0C3F> {
    public final boolean LJIIJJI() {
        return ((C0C3F) this.LIZ).LJIILLIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478520oT9(C0C3F proxy) {
        super(proxy);
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }

    public final void LJIIL(String targetUserId) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        ((C0C3F) this.LIZ).LJJIFFI(targetUserId);
    }

    public final Pair<Boolean, Long> LJIIIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Pair<Boolean, Long> pairLJIL = ((C0C3F) this.LIZ).LJIL(userId);
        Intrinsics.checkNotNullExpressionValue(pairLJIL, "withProxy(...)");
        return pairLJIL;
    }

    public final boolean LJIIJ(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return ((C0C3F) this.LIZ).LJIIIZ(uid, z);
    }
}
