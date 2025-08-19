package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.main.privacydialog.service.DefaultPrivacyDialogUIService;

/* renamed from: X.1Cz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2252411Cz6 extends AbstractC1417180msD {
    public C2252411Cz6(Activity activity) {
        super(activity);
    }

    @Override // X.AbstractC1417180msD
    public final void LIZ(Activity activity) {
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", !PrivacyPolicyDialog.isHotsoon);
        if (ComplianceBusinessServiceImpl.LIZ().getUserAgreementProtocol() != null) {
            intent.setData(Uri.parse(ComplianceBusinessServiceImpl.LIZ().getUserAgreementProtocol()));
        } else {
            intent.setData(Uri.parse(DefaultPrivacyDialogUIService.LIZ().getAppProtocolLink()));
        }
        AppBaseUtils.LIZJ(activity, intent);
    }
}
