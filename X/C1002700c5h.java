package X;

import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;

/* renamed from: X.0c5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1002700c5h implements InterfaceC989330bk8 {
    @Override // X.InterfaceC989330bk8
    public final int LIZ(FragmentActivity fragmentActivity) {
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return C14HE.LJFF(fragmentActivity);
    }

    @Override // X.InterfaceC989330bk8
    public final int LIZIZ(FragmentActivity fragmentActivity) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int iLIZ;
        if (fragmentActivity == null) {
            dimensionPixelSize = C840900Ws1.LIZLLL();
            iLIZ = C996820bwD.LIZ();
        } else {
            dimensionPixelSize = fragmentActivity.getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(fragmentActivity.getResources(), "status_bar_height", "dimen", "android"));
            iLIZ = C996820bwD.LIZ();
        }
        return dimensionPixelSize + iLIZ;
    }
}
