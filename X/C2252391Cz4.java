package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;

/* renamed from: X.1Cz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2252391Cz4 extends AbstractC1417180msD {
    public C2252391Cz4(Activity activity) {
        super(activity);
    }

    @Override // X.AbstractC1417180msD
    public final void LIZ(Activity activity) {
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", !PrivacyPolicyDialog.isHotsoon);
        String basicServiceProtocol = ComplianceBusinessServiceImpl.LIZ().getBasicServiceProtocol();
        if (basicServiceProtocol == null) {
            basicServiceProtocol = "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/3fc2fcc3-2b61-4a81-9933-c4974753a306.html?hide_nav_bar=1";
        }
        intent.setData(Uri.parse(basicServiceProtocol));
        AppBaseUtils.LIZJ(activity, intent);
        boolean z = JankDataManager.LJFF;
        C819780Vz3.LIZ().getClass();
        C997103oM.LIZ.LJ = false;
        WarmBootLogger.LIZ = false;
        C1289400jY7.LIZ();
    }
}
