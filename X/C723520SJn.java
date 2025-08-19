package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723520SJn implements C0SK3 {
    public final /* synthetic */ C723400SJb a;

    public C723520SJn(C723400SJb c723400SJb) {
        this.a = c723400SJb;
    }

    @Override // X.C0SK3
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (-1 == i) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C723400SJb c723400SJb = this.a;
        if (jCurrentTimeMillis - c723400SJb.f2171m < 1000) {
            return;
        }
        c723400SJb.f2171m = System.currentTimeMillis();
        C723400SJb c723400SJb2 = this.a;
        c723400SJb2.j = true;
        c723400SJb2.LLLLL(i, true);
    }
}
