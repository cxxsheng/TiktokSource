package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0kay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329610kay {
    public static String LIZ(String str, boolean z) {
        C1CN7 c1cn7 = C1CN9.LIZLLL;
        String strLIZLLL = new C1CAN(!z).LIZ().LIZLLL(str);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8237);
            sb.append(strLIZLLL);
            sb.append((char) 8237);
            return StringBuilderCache.release(sb);
        }
        return strLIZLLL.replaceAll("(?<!^)(#)([a-zA-Z0-9])", "\u200e$1\u200e$2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(DmtTextView dmtTextView, ViewGroup viewGroup, boolean z) {
        int i;
        boolean zLIZ = C1069280dp5.LIZ(viewGroup.getContext());
        ViewCompat.setLayoutDirection((View) dmtTextView.getParent(), !z ? 1 : 0);
        int i2 = 3;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        dmtTextView.setGravity(i);
        if (!z) {
            i2 = 2;
        }
        dmtTextView.setTextDirection(i2);
        viewGroup.setLayoutDirection(zLIZ ? 1 : 0);
    }
}
