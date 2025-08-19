package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425550Gfe extends AbstractC425590Gfi {
    public static final C425550Gfe LIZIZ = new C425550Gfe();

    public final void LIZLLL(FragmentActivity activity, String bubbleText, View icon) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.LIZ();
        }
        C1386130m48 c1386130m48 = new C1386130m48();
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LIZLLL = true;
        c1386110m46.LJJII = false;
        c1386110m46.LJIIZILJ = true;
        c1386110m46.LJ = false;
        c1386110m46.LIZIZ = 2000L;
        c1386130m48.LIZ(-1);
        c1386130m48.LIZ.LJIIL = bubbleText;
        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse));
        c1386130m48.LIZ.LJFF = true;
        int i = -((int) UIUtils.dip2Px(activity, 4.0f));
        C1386110m46 c1386110m462 = c1386130m48.LIZ;
        c1386110m462.LJI = i;
        c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0Gfd
            @Override // X.InterfaceC1386190m4E
            public final void bubbleDismiss() {
                C425550Gfe.LIZIZ.LIZ = null;
            }
        };
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1035, c1386130m48);
        interfaceC1386040m3zLIZ.LJIILIIL(icon, 3, true);
        this.LIZ = interfaceC1386040m3zLIZ;
    }
}
