package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.arch.ECStoreActivity;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetFragment;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599920NYd {
    public static Bundle LIZ(ECStoreParam eCStoreParam, Uri uri) {
        TabKitRouterParams tabKitRouterParams = new TabKitRouterParams();
        if (eCStoreParam.isCroppedStyle()) {
            tabKitRouterParams.getParamsMap().put("page_modal", ProfileManager.VERSION);
            tabKitRouterParams.getParamsMap().put("init_screen_status", "3");
        } else {
            tabKitRouterParams.getParamsMap().put("page_modal", "0");
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("store_param", eCStoreParam);
        bundle.putSerializable("entrance_info", eCStoreParam.getEntranceInfo());
        bundle.putSerializable("schema", String.valueOf(uri));
        bundle.putSerializable("tabkit_router_params", tabKitRouterParams);
        return bundle;
    }

    public static void LIZIZ(ECStoreParam storeParam, Context context, Uri uri) {
        TabKitRouterParams tabKitRouterParams;
        Integer pageModal;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        C599400NWd c599400NWd;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Bundle bundleLIZ = LIZ(storeParam, uri);
        bundleLIZ.putBoolean("is_store", true);
        ECStorePerfMonitor eCStorePerfMonitorLIZ = C599520NWp.LIZ(Long.valueOf(storeParam.getLifecycleMonitorId()));
        if (eCStorePerfMonitorLIZ != null && (c599400NWd = eCStorePerfMonitorLIZ.LJIIJ) != null) {
            c599400NWd.LIZJ(2, null);
        }
        Serializable serializable = bundleLIZ.getSerializable("tabkit_router_params");
        if ((serializable instanceof TabKitRouterParams) && (tabKitRouterParams = (TabKitRouterParams) serializable) != null && (pageModal = tabKitRouterParams.getPageModal()) != null && pageModal.intValue() == 1) {
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                try {
                    TabKitBottomSheetFragment.Companion.getClass();
                    C599950NYg.LIZ(C0NYC.class, bundleLIZ).show(supportFragmentManager, "tabkit_bottom_sheet_fragment");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.ECStoreTabKitFragment$Companion", "opuns1", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ECStoreActivity.class);
        intent.putExtra("tabkit_fragment_clazz", C0NYC.class);
        intent.putExtra("biz_arguments", bundleLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
