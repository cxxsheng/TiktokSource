package X;

import O.O;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.imc.resource.impl.IMCResourceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EJT, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EJT {
    public static final /* synthetic */ int LIZ = 0;

    static {
        String str;
        String str2;
        try {
            C1EJU c1eju = new C1EJU();
            c1eju.LIZ.getClass();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (appContextManager.isDouyinLite()) {
                str = "82294726-019e-45b2-86db-388145389c26";
            } else if (appContextManager.isHotsoon()) {
                str = "6a970023-e2da-4d79-ab96-4a5b0b28a6a0";
            } else {
                str = "dfb1a33e-7645-4f59-ba5e-f22720dd50f3";
            }
            c1eju.LIZ.LIZJ = str;
            if (appContextManager.isDouyinLite()) {
                str2 = "9968e01d-946e-4f7c-a807-d66dee14d3a8";
            } else if (appContextManager.isHotsoon()) {
                str2 = "5cfac07b-dd97-4652-81b5-0ef249f2f25f";
            } else {
                str2 = "f43d182b-6812-4d53-81ab-ad412f06b7c4";
            }
            c1eju.LIZ.LIZLLL = str2;
            String serverDeviceId = TeaAgent.getServerDeviceId();
            C1EJV c1ejv = c1eju.LIZ;
            c1ejv.LJ = serverDeviceId;
            c1ejv.LIZ = new C1EJS() { // from class: X.1EJW
                @Override // X.C1EJS
                public final long getUid() {
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    if (curUserId != null) {
                        return Long.parseLong(curUserId);
                    }
                    return 0L;
                }
            };
            Long lValueOf = Long.valueOf(appContextManager.getAppId());
            C1EJV c1ejv2 = c1eju.LIZ;
            c1ejv2.LIZIZ = lValueOf;
            c1ejv2.LJFF = "https://aweme.snssdk.com";
            C1EJV config = c1eju.LIZ();
            Context applicationContext = appContextManager.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            Application app2 = (Application) applicationContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMCResourceSDK initResource() config:");
            sb.append(config);
            sb.append(" ,application:");
            sb.append(app2);
            ALog.i("IMCResourceSDKManager", StringBuilderCache.release(sb));
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(app2, "app");
            Application application = IMCResourceManager.LIZ;
            if (!IMCResourceManager.LJ) {
                IMCResourceManager.LIZ = app2;
                C19919412px.LIZ(app2);
                IMCResourceManager.LJ = true;
                IMCResourceManager.LIZIZ = config;
            }
            IMCResourceManager.LIZLLL = false;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMCResourceSDK initResource() error: ");
            sb2.append(e);
            ALog.e("IMCResourceSDKManager", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(String orId, String assetId) {
        Intrinsics.checkNotNullParameter(orId, "orId");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Constants.APP_ID, String.valueOf(AppContextManager.INSTANCE.getAppId())), TuplesKt.to("or_id", orId), TuplesKt.to("asset_id", assetId), TuplesKt.to("business_id", ""), TuplesKt.to(MiPushMessage.KEY_EXTRA, ""));
        ALog.i("IMCResourceSDKManager", O.C("uploadIMCClickEvent() called with: orId = ", orId, ", assetId = ", assetId, ", businessId = ", "", ", extra = ", ""));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("imc_or_click", (Map<String, String>) mapMutableMapOf, "com.example.ug.explore.api.imc.IMCResourceSDKManager", "com.example.ug.explore.api.imc.IMCResourceSDKManager", "uploadIMCClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
