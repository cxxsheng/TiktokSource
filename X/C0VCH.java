package X;

import android.text.Spannable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VCH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCH {
    public final String LIZ;
    public final List<C0VCI> LIZIZ;

    public final Spannable LIZIZ() {
        StringBuilder sb = new StringBuilder(this.LIZ);
        for (C0VCI c0vci : this.LIZIZ) {
            if (c0vci.LIZ()) {
                sb.append(" ");
            }
            sb.append(c0vci.LIZIZ());
        }
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(sb);
        for (C0VCI c0vci2 : this.LIZIZ) {
            if (c0vci2 instanceof C0VCG) {
                C0VCG c0vcg = (C0VCG) c0vci2;
                int iIndexOf = sb.indexOf(c0vcg.b);
                spannableNewSpannable.setSpan(c0vci2, iIndexOf, c0vcg.b.length() + iIndexOf, 33);
            }
        }
        Intrinsics.checkNotNull(spannableNewSpannable);
        return spannableNewSpannable;
    }

    public final void LIZ(C0VCI spanString) {
        Intrinsics.checkNotNullParameter(spanString, "spanString");
        ((ArrayList) this.LIZIZ).add(spanString);
    }

    public C0VCH(String start) {
        Intrinsics.checkNotNullParameter(start, "start");
        this.LIZ = start;
        this.LIZIZ = new ArrayList();
    }
}
