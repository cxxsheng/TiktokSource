package X;

import android.util.SparseArray;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330570Cqq {
    public final InterfaceC330420Cqb LIZ;
    public final SparseArray<C330590Cqs> LIZIZ;

    public C330570Cqq(InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.LIZ = headAbility;
        this.LIZIZ = new SparseArray<>();
    }

    public final C330590Cqs LIZ(int i) {
        C330590Cqs c330590Cqs = this.LIZIZ.get(i);
        if (c330590Cqs == null) {
            C330590Cqs c330590Cqs2 = new C330590Cqs(i);
            this.LIZIZ.put(i, c330590Cqs2);
            return c330590Cqs2;
        }
        return c330590Cqs;
    }
}
