package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.main.privacydialog.service.DefaultPrivacyDialogUIService;

/* renamed from: X.1Cz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2252401Cz5 extends AbstractC1417180msD {
    public C2252401Cz5(Activity activity) {
        super(activity);
    }

    @Override // X.AbstractC1417180msD
    public final void LIZ(Activity activity) {
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", !PrivacyPolicyDialog.isHotsoon);
        String privacyPolicyProtocol = ComplianceBusinessServiceImpl.LIZ().getPrivacyPolicyProtocol();
        C156X.LIZ().LIZ();
        if (privacyPolicyProtocol == null) {
            privacyPolicyProtocol = DefaultPrivacyDialogUIService.LIZ().getPrivacyPolicyLink();
        }
        intent.setData(Uri.parse(privacyPolicyProtocol));
        AppBaseUtils.LIZJ(activity, intent);
        boolean z = JankDataManager.LJFF;
        C819780Vz3.LIZ().getClass();
        C997103oM.LIZ.LJ = false;
        WarmBootLogger.LIZ = false;
        C1289400jY7.LIZ();
    }
}
