package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723530SJo implements C0SK3 {
    public final /* synthetic */ C723410SJc a;

    public C723530SJo(C723410SJc c723410SJc) {
        this.a = c723410SJc;
    }

    @Override // X.C0SK3
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (-1 == i) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C723410SJc c723410SJc = this.a;
        if (jCurrentTimeMillis - c723410SJc.i < 1000) {
            return;
        }
        c723410SJc.i = System.currentTimeMillis();
        C723410SJc c723410SJc2 = this.a;
        c723410SJc2.f = true;
        c723410SJc2.LLLLL(i, true);
    }
}
