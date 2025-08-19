package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Clc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327330Clc {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View] */
    public static void LIZ(boolean z, RecyclerView recyclerView, boolean z2, AnchorV4VM anchorV4VM) {
        int iLIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C331740Csj c331740Csj;
        ?? LIZ;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (C335350CyY.LIZ()) {
            z = true;
        }
        C335180CyH.LIZ.getClass();
        if (z != C335180CyH.LIZIZ()) {
            if (z2) {
                iLIZ = C332600Cu7.LIZ();
            } else {
                iLIZ = 0;
            }
            PdContext pdContext = anchorV4VM.L;
            if (pdContext != null && (c331740Csj = pdContext.LJFF) != null && (LIZ = c331740Csj.LIZ()) != 0) {
                recyclerView = LIZ;
            } else {
                if (recyclerView != null) {
                }
                C335180CyH.LJ = z;
            }
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (!z) {
                    iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4);
                }
                marginLayoutParams.topMargin = iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
            }
            C335180CyH.LJ = z;
        }
    }
}
