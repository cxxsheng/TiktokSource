package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.LandscapeSharePanelDialog;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelFragment;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.WithPadSharePanelDialog;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eMI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089870eMI {
    public static SharePanelDialog LIZ(FragmentActivity fragmentActivity, C1089860eMH shareConfig) {
        int iLJIIIIZZ;
        SharePanelDialog withPadSharePanelDialog;
        InterfaceC2256481DDn interfaceC2256481DDn;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
        if (shareConfig.LJIJJLI) {
            C1089900eML.LIZJ(C1837340xnt.LIZ(shareConfig.LIZIZ));
        }
        SharePanelFragment sharePanelFragment = new SharePanelFragment();
        shareConfig.LJIJJ = sharePanelFragment;
        if (shareConfig.LJIIIIZZ) {
            withPadSharePanelDialog = new LandscapeSharePanelDialog(sharePanelFragment, shareConfig, fragmentActivity, R.style.__res_0x7f12073f);
        } else {
            if (shareConfig.LJJIII) {
                iLJIIIIZZ = R.style.__res_0x7f120718;
            } else {
                iLJIIIIZZ = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ae9, true);
            }
            withPadSharePanelDialog = new WithPadSharePanelDialog(sharePanelFragment, shareConfig, fragmentActivity, iLJIIIIZZ);
        }
        C2256571DDw c2256571DDw = C2256571DDw.LIZIZ;
        if (withPadSharePanelDialog instanceof InterfaceC2256481DDn) {
            interfaceC2256481DDn = (InterfaceC2256481DDn) withPadSharePanelDialog;
        } else {
            interfaceC2256481DDn = null;
        }
        sharePanelFragment.setIsNeedSkipCloseByConfigChange(c2256571DDw.LJIILL(interfaceC2256481DDn));
        sharePanelFragment.setSharePanelDialog(withPadSharePanelDialog);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(sharePanelFragment, "share_panel");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C1089900eML.LIZLLL();
        return withPadSharePanelDialog;
    }
}
