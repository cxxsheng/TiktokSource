package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.router.MaydayCampaignUri;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1148300fsX extends XCoreBridgeMethod implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return "campaign.open";
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        boolean z;
        ITaskParser taskParser;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null && (taskParser = iTaskServiceLJJII.getTaskParser()) != null && ITaskParser.DefaultImpls.parseTask$default(taskParser, params, null, null, 6, null)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALog.i("CampaignOpenMethod", "is task schema");
            XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            return;
        }
        String strOptString = XCollectionsKt.optString(params, "schema", "");
        try {
            Uri uri = Uri.parse(strOptString);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            MaydayCampaignUri maydayCampaignUri = new MaydayCampaignUri(uri);
            if (maydayCampaignUri.LJ()) {
                Uri.Builder builderBuildUpon = Uri.parse(strOptString).buildUpon();
                builderBuildUpon.authority("flower");
                MaydayCampaignUri.Companion.EngineType engineType = maydayCampaignUri.LIZIZ;
                MaydayCampaignUri.Companion.EngineType engineType2 = MaydayCampaignUri.Companion.EngineType.LYNX;
                if (engineType == engineType2 && maydayCampaignUri.LIZIZ()) {
                    builderBuildUpon.path("lynxview");
                } else if (maydayCampaignUri.LIZIZ == engineType2 && maydayCampaignUri.LIZJ()) {
                    builderBuildUpon.path("lynxview_popup");
                } else if (maydayCampaignUri.LIZLLL() && maydayCampaignUri.LIZIZ()) {
                    builderBuildUpon.path("webview");
                } else if (maydayCampaignUri.LIZLLL() && maydayCampaignUri.LIZJ()) {
                    builderBuildUpon.path("webview_popup");
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("convert success, flower schema is ");
                sb.append(string);
                campaignLogger.d("CampaignOpenMethod", StringBuilderCache.release(sb));
                strOptString = string;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.cam18", "con1tflo2sc", "java/lang/Exception", ProfileManager.VERSION);
        }
        final boolean zOptBoolean = XCollectionsKt.optBoolean(params, "replace", false);
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "Context not provided in host", null, 8, null);
            CampaignLogger.INSTANCE.e("CampaignOpenMethod", "context == null, open fail.");
            return;
        }
        final String strLIZ = C602102Gi.LIZ(strOptString);
        ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("snssdk");
        sb2.append(AppContextManager.INSTANCE.getAppId());
        if (iLuckyBaseServiceLIZ.isLuckySchema(strLIZ, StringBuilderCache.release(sb2))) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("is lucky dog schema");
            sb3.append(strOptString);
            campaignLogger2.i("CampaignOpenMethod", StringBuilderCache.release(sb3));
            C1157360g79.LIZ().openSchema(context, strLIZ, new IOpenSchemaCallback() { // from class: X.0fsY
                @Override // com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback
                public final void onSuccess() {
                    String str;
                    if (zOptBoolean) {
                        C1148300fsX c1148300fsX = this;
                        String str2 = strLIZ;
                        c1148300fsX.getClass();
                        CampaignLogger.INSTANCE.w("CampaignOpenMethod", "closeCurrentInterface");
                        Context context2 = (Context) c1148300fsX.provideContext(Context.class);
                        try {
                            List<String> pathSegments = Uri.parse(str2).getPathSegments();
                            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
                            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) pathSegments);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cam2.bri.cam18", "clocuint10", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.i("CampaignOpenMethod", "exception when parse schema: " + e2);
                            str = null;
                        }
                        if ((Intrinsics.areEqual(str, "lynxview") || Intrinsics.areEqual(str, "webview")) && (context2 instanceof Activity)) {
                            Activity activity = (Activity) context2;
                            if (!activity.isFinishing() && !(context2 instanceof AppMonitor.IHomeActivity)) {
                                activity.finish();
                            }
                        }
                    }
                    XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                }

                @Override // com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback
                public final void onFail(String str) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "open flower failed.", null, 8, null);
                }
            });
            return;
        }
        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("host schema, use SmartRouter open it ");
        sb4.append(strOptString);
        campaignLogger3.i("CampaignOpenMethod", StringBuilderCache.release(sb4));
        SmartRouter.buildRoute(context, strLIZ).open();
        XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
    }
}
