package X;

import com.bytedance.android.live.profit.vote.VoteScope;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21060917Nc implements C07VH, InterfaceC309410Bxo {
    public final VoteScope a;
    public final InterfaceC1605870rmY b;
    public final C17QT c;
    public final C21060717Na d;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.b.LIZJ(this.a, InterfaceC309410Bxo.class);
    }

    @Override // X.InterfaceC309410Bxo
    public final boolean Q31() {
        C17OO c17oo = (C17OO) C0PBC.LIZIZ(this.c.a);
        if (c17oo != null) {
            return C17OL.LIZ(c17oo);
        }
        return false;
    }

    @Override // X.InterfaceC309410Bxo
    public final void m61(long j, String targetUserId, Map extra) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        C21060717Na c21060717Na = this.d;
        c21060717Na.getClass();
        C17OO c17oo = (C17OO) C0PBC.LIZIZ(c21060717Na.a.a);
        if (c17oo != null) {
            VoteUtilsKt.LJII(extra, c17oo);
        }
        if (c21060717Na.c.JK0() && c17oo != null && VoteUtilsKt.LJFF(c17oo)) {
            C0AQE c0aqe = (C0AQE) CollectionsKt___CollectionsKt.getOrNull(c17oo.LIZLLL.c, 1);
            Long lValueOf2 = null;
            if (c0aqe != null) {
                lValueOf = Long.valueOf(c0aqe.LIZIZ);
            } else {
                lValueOf = null;
            }
            C0AQE c0aqe2 = (C0AQE) CollectionsKt___CollectionsKt.getOrNull(c17oo.LIZLLL.c, 0);
            if (c0aqe2 != null) {
                lValueOf2 = Long.valueOf(c0aqe2.LIZIZ);
            }
            if (lValueOf != null && j == lValueOf.longValue()) {
                extra.put("poll_gift_type", "positive");
            } else if (lValueOf2 != null && j == lValueOf2.longValue()) {
                extra.put("poll_gift_type", "negative");
            }
            VoteUtilsKt.LJI(extra);
        }
    }

    public C21060917Nc(VoteScope scope, InterfaceC1605870rmY inst, C17QT voteRepository, C21060717Na etHelper) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(voteRepository, "voteRepository");
        Intrinsics.checkNotNullParameter(etHelper, "etHelper");
        this.a = scope;
        this.b = inst;
        this.c = voteRepository;
        this.d = etHelper;
    }
}
