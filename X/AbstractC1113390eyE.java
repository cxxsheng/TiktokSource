package X;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.RemoteViews;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.imc.IMCForDesktopApp;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1113390eyE extends BaseDesktopWidgetAction {
    public boolean f;

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public long LJIJJLI() {
        return 1800000L;
    }

    public static boolean LJJIZ() {
        if (!TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        return true;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public void LJJI(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.LJJI(context, uri);
        IMCForDesktopApp iMCForDesktopApp = IMCForDesktopApp.LIZ;
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("enable_desktop_app_icon_config_for_imc", true);
        } catch (Throwable unused) {
        }
        if (booleanValue) {
            try {
                String queryParameter = uri.getQueryParameter("resource_id");
                String queryParameter2 = uri.getQueryParameter("asset_id");
                if (queryParameter != null && queryParameter2 != null) {
                    C1EJT.LIZ(queryParameter, queryParameter2);
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadIMCClickEventIfNeed: ");
                sb.append(e);
                ALog.e("IMCForDesktopApp", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public PendingIntent LJIILLIIL(int i, Context context, AppWidgetKey key, String schema, String clickTarget, String launchMode, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        return super.LJIILLIIL(i, context, key, schema, clickTarget, "desktop_widget11", str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.RemoteViews LJJIJL(android.content.Context r26, com.example.ug.explore.api.widget.AppWidgetKey r27, android.graphics.Bitmap r28, java.lang.String r29, int r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, X.C463000Hyx r36) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1113390eyE.LJJIJL(android.content.Context, com.example.ug.explore.api.widget.AppWidgetKey, android.graphics.Bitmap, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, X.0Hyx):android.widget.RemoteViews");
    }

    public static RemoteViews LJJIL(AbstractC1113390eyE abstractC1113390eyE, Context context, AppWidgetKey key, Bitmap bitmap, String widgetName, int i, String schema, String str, String str2, String str3, String str4, int i2) {
        String str5 = str3;
        String str6 = str2;
        String redBadgeStr = str;
        if ((i2 & 64) != 0) {
            redBadgeStr = "";
        }
        String str7 = null;
        if ((i2 & 128) != 0) {
            str6 = null;
        }
        if ((i2 & 256) != 0) {
            str5 = null;
        }
        if ((i2 & 512) == 0) {
            str7 = str4;
        }
        abstractC1113390eyE.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(redBadgeStr, "redBadgeStr");
        return abstractC1113390eyE.LJJIJL(context, key, bitmap, widgetName, i, schema, redBadgeStr, str6, str5, str7, null);
    }
}
