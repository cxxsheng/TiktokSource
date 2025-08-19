package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.service.privacy.DefaultPrivacyProtocalService;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209821BUb extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209821BUb(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        Context context = this.a.LIZ.getContext();
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", true);
        String privacyPolicyBriefProtocol = ComplianceBusinessServiceImpl.LIZ().getPrivacyPolicyBriefProtocol();
        if (privacyPolicyBriefProtocol == null) {
            privacyPolicyBriefProtocol = DefaultPrivacyProtocalService.LIZ().getConcisePrivacyPotocal(context);
        }
        intent.setData(Uri.parse(privacyPolicyBriefProtocol));
        AppBaseUtils.LIZJ(context, intent);
        boolean z = JankDataManager.LJFF;
        C819780Vz3.LIZ().getClass();
        C997103oM.LIZ.LJ = false;
        C1289400jY7.LIZ();
    }
}
