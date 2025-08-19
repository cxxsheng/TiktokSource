package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eHC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086710eHC extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f083011);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.TEMPLATE_REPORT.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f083014);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        String str;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, SharePanelScene.TEMPLATE_SHARE_PANEL.getScene());
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a87);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        String str;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, SharePanelScene.TEMPLATE_SHARE_PANEL.getScene())) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            String string = sharePackage.getExtras().getString("enter_from");
            String string2 = sharePackage.getExtras().getString("template_id", "");
            String string3 = sharePackage.getExtras().getString("template_author_id", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://aweme.snssdk.com/falcon/fe_report/report_v2/report/index.html");
            sb.append("?pipeline_id=451&object_id=");
            sb.append(string2);
            sb.append("&owner_id=");
            sb.append(string3);
            sb.append("&enter_from=");
            sb.append(string);
            sb.append("&locale=zh&isFirst=1&hide_nav_bar=1&should_full_screen=1&loader_name=forest");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://webview?locale=zh&isFirst=1&pipeline_id=451&hide_nav_bar=1&should_full_screen=1&loader_name=forest&object_id=");
            sb2.append(string2);
            sb2.append("&owner_id=");
            sb2.append(string3);
            sb2.append("&enter_from=");
            sb2.append(string);
            sb2.append("&url=");
            sb2.append(strRelease);
            SmartRouter.buildRoute(context, StringBuilderCache.release(sb2)).open();
            ComplianceServiceProvider.reportService().LJIIJJI(string, "template", string2, string3, sharePackage.getExtras().getString("from_group_id"));
            return true;
        }
        C559630LqQ.LJFF("TemplateReportFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }
}
