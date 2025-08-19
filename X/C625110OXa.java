package X;

import Y.ACallableS0S2200000_7;
import Y.ACallableS3S1100000_7;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.state.ECRoomStateKt;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECOrderParamsCheckHelper;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.core.api.IECRouterService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;

/* renamed from: X.0OXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C625110OXa {
    public static Context LIZ() {
        return ECAppInfoService.INSTANCE.getApplicationContext();
    }

    public static boolean LIZJ(Boolean bool) {
        if (C624970OWm.LJI() && EComABUtils.shouldHideSaasAnchorEntrance() && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public static void LJ(String str, Map<String, String> map) {
        String strLJFF;
        C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
        if (c625010OWq != null) {
            strLJFF = c625010OWq.LJFF();
        } else {
            strLJFF = null;
        }
        if (!TextUtils.isEmpty(strLJFF)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJFF);
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        Single.fromCallable(new ACallableS3S1100000_7(str, map, 6)).subscribeOn(Schedulers.io()).subscribe();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.18oa, java.lang.Object] */
    public static void LIZIZ(Context context, String str) {
        String strLIZIZ = str;
        C2214481Bf1.LIZ.getClass();
        C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open_schema_");
        sb.append("");
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        ?? r0 = new Object() { // from class: X.18oa

            @SerializedName("schema")
            public String LIZ;

            public final void LIZ(String str2) {
                this.LIZ = str2;
            }
        };
        r0.LIZ(strLIZIZ);
        c2214451Bey.LIZJ = r0;
        c2214471Bf0LIZ.LJ(4, c2214451Bey.LIZ());
        boolean zHandleSchemaWithLive = true;
        if (!strLIZIZ.startsWith("sslocal://webcast_lynxview") && !strLIZIZ.startsWith("sslocal://webcast_webview")) {
            ECSdk eCSdk = ECSdk.INSTANCE;
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService == null) {
                return;
            }
            IMonitorService iMonitorService = (IMonitorService) eCSdk.getService(IMonitorService.class);
            if (iMonitorService != null) {
                iMonitorService.monitorParams(context, "live", "live", strLIZIZ, ECRoomStateKt.toContextProvider(C0OV6.LJJIJIL().LJJJJZ()));
            }
            if (strLIZIZ.startsWith("sslocal://buy_now/") || strLIZIZ.startsWith("sslocal://buy_now?")) {
                strLIZIZ = ECMegaUrlDataUtils.INSTANCE.LIZIZ(strLIZIZ, "", false, false);
            }
            zHandleSchemaWithLive = iAdapterService.handleSchemaWithLive(context, Uri.parse(strLIZIZ), true, null);
        } else {
            Bundle bundle = new Bundle();
            if (ECAppInfoService.INSTANCE.isLocalTest() || ECSettingKeys.getECOM_ENABLE_VMSDK_PARAMS_VERIFY()) {
                bundle.putString("vmsdk_contextProvider", ECRoomStateKt.toContextProvider(C0OV6.LJJIJIL().LJJJJZ()));
                bundle.putString("vmsdk_scene", "live");
            }
            ECLiveHybridUtil.LIZLLL(context, strLIZIZ, bundle, false, false);
            ECOrderParamsCheckHelper.INSTANCE.checkParams(strLIZIZ);
        }
        if (ECAppInfoService.INSTANCE.isSaas() && !zHandleSchemaWithLive) {
            IECRouterService iECRouterService = (IECRouterService) ECSdk.INSTANCE.getService(IECRouterService.class);
            Uri uri = Uri.parse(strLIZIZ);
            if (iECRouterService != null && iECRouterService.match(uri, false)) {
                iECRouterService.open(context, uri, false, false);
            }
        }
    }

    public static void LIZLLL(String str, String str2, PageFinder pageFinder, Map map) {
        String strLJFF;
        String strRelease = str;
        C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
        if (c625010OWq != null) {
            strLJFF = c625010OWq.LJFF();
        } else {
            strLJFF = null;
        }
        if (!TextUtils.isEmpty(strLJFF)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJFF);
            sb.append(strRelease);
            strRelease = StringBuilderCache.release(sb);
        }
        Single.fromCallable(new ACallableS0S2200000_7(strRelease, str2, pageFinder, map, 1)).subscribeOn(Schedulers.io()).subscribe();
    }

    public static ECAlertDialog LJFF(Context context, int i, int i2, int i3, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        ECAlertDialog eCAlertDialog = new ECAlertDialog(context);
        if (i != 0) {
            eCAlertDialog.setTitle(PluginResourcesKt.string(context, i));
        }
        if (i2 != 0) {
            eCAlertDialog.setMessage(PluginResourcesKt.string(context, i2));
        }
        eCAlertDialog.setDialogCancelable(false);
        eCAlertDialog.setPositiveButton(PluginResourcesKt.string(context, i3), onClickListener);
        eCAlertDialog.setNegativeButton(PluginResourcesKt.string(context, R.string.__res_0x7f112749), onClickListener2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
        return eCAlertDialog;
    }
}
