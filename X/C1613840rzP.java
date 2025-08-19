package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613840rzP {
    public static final C1613880rzT LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof C1613880rzT) {
            return (C1613880rzT) layoutParams;
        }
        return null;
    }

    public static final InterfaceC1613350ryc LIZIZ(View view) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "<this>");
        C1613880rzT c1613880rzTLIZ = LIZ(view);
        if (c1613880rzTLIZ != null) {
            obj = c1613880rzTLIZ.LIZIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof InterfaceC1613350ryc)) {
            return null;
        }
        return (InterfaceC1613350ryc) obj;
    }

    public static final InterfaceC1613350ryc LIZJ(InterfaceC1613920rzX interfaceC1613920rzX) {
        Object obj;
        Intrinsics.checkNotNullParameter(interfaceC1613920rzX, "<this>");
        C1613880rzT c1613880rzTLIZ = LIZ(interfaceC1613920rzX.getItemView());
        if (c1613880rzTLIZ != null) {
            obj = c1613880rzTLIZ.LIZIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof InterfaceC1613350ryc)) {
            return null;
        }
        return (InterfaceC1613350ryc) obj;
    }

    public static final Object LIZLLL(int i, List list) {
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static final void LJ(InterfaceC1613920rzX interfaceC1613920rzX, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(interfaceC1613920rzX, "<this>");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(interfaceC1613920rzX.getItemView(), R.id._10d_res_0x7f0ab5e8);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
