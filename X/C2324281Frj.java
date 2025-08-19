package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324281Frj {
    public boolean LIZ = true;
    public boolean LIZIZ = true;

    public final void LIZ(View view, AbstractC2324341Frp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = data.LIZJ;
        this.LIZ = z;
        boolean z2 = data.LIZIZ;
        this.LIZIZ = z2;
        if (view == null) {
            return;
        }
        if (z2) {
            if (z) {
                view.setBackgroundResource(R.drawable.__res_0x7f08112c);
            } else {
                view.setBackgroundResource(R.drawable.__res_0x7f08112b);
            }
        } else if (z) {
            view.setBackgroundResource(R.drawable.__res_0x7f08112a);
        } else {
            view.setBackgroundResource(R.drawable.__res_0x7f081129);
        }
        view.setPadding(C047S.LIZ(12), data.LIZLLL, C047S.LIZ(12), data.LJ);
    }
}
