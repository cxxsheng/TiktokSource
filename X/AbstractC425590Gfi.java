package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC425590Gfi {
    public InterfaceC1386040m3z LIZ;

    public final void LIZ() {
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
        if (interfaceC1386040m3z != null && interfaceC1386040m3z.isShowing()) {
            InterfaceC1386040m3z interfaceC1386040m3z2 = this.LIZ;
            if (interfaceC1386040m3z2 != null) {
                interfaceC1386040m3z2.dismiss();
            }
            this.LIZ = null;
        }
    }

    public final void LIZIZ() {
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
        if (interfaceC1386040m3z != null && interfaceC1386040m3z.isShowing()) {
            InterfaceC1386040m3z interfaceC1386040m3z2 = this.LIZ;
            if (interfaceC1386040m3z2 != null) {
                interfaceC1386040m3z2.LIZ();
            }
            this.LIZ = null;
        }
    }

    public void LIZJ(FragmentActivity activity, View icon, View view, String guideText) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.LIZ();
        }
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d2132, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ek_res_0x7f0ab8c1);
        if (view != null && ViewExtensionsKt.isVisibile(view)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        int i = ((C425560Gff) this).LIZIZ;
        C1386130m48 c1386130m48 = new C1386130m48();
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LIZLLL = false;
        c1386110m46.LJJII = true;
        Intrinsics.checkNotNull(viewInflate);
        c1386130m48.LIZLLL(viewInflate);
        C1386110m46 c1386110m462 = c1386130m48.LIZ;
        c1386110m462.LJIIZILJ = false;
        c1386110m462.LJ = false;
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, i, c1386130m48);
        interfaceC1386040m3zLIZ.LJIILIIL(icon, 3, true);
        this.LIZ = interfaceC1386040m3zLIZ;
    }
}
