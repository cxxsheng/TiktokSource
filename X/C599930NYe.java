package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetFragment;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599930NYe {
    public static Bundle LIZIZ(ECStoreParam eCStoreParam, Uri uri) {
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

    public static AbstractC603220NeX LIZ(ECStoreParam storeParam, Uri uri, Class tabKitFragmentClass) throws NoSuchMethodException, SecurityException {
        AbstractC603220NeX abstractC603220NeX;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(tabKitFragmentClass, "tabKitFragmentClass");
        Constructor declaredConstructor = tabKitFragmentClass.getDeclaredConstructor(new Class[0]);
        if (declaredConstructor != null && (abstractC603220NeX = (AbstractC603220NeX) declaredConstructor.newInstance(new Object[0])) != null) {
            abstractC603220NeX.setArguments(LIZIZ(storeParam, uri));
            return abstractC603220NeX;
        }
        return null;
    }

    public static void LIZJ(Context context, ECStoreParam storeParam, Uri uri, Class tabKitFragmentClass) {
        TabKitRouterParams tabKitRouterParams;
        Integer pageModal;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(tabKitFragmentClass, "tabKitFragmentClass");
        Bundle bundleLIZIZ = LIZIZ(storeParam, uri);
        Serializable serializable = bundleLIZIZ.getSerializable("tabkit_router_params");
        if ((serializable instanceof TabKitRouterParams) && (tabKitRouterParams = (TabKitRouterParams) serializable) != null && (pageModal = tabKitRouterParams.getPageModal()) != null && pageModal.intValue() == 1) {
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                try {
                    TabKitBottomSheetFragment.Companion.getClass();
                    C599950NYg.LIZ(tabKitFragmentClass, bundleLIZIZ).show(supportFragmentManager, "tabkit_bottom_sheet_fragment");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.tab52", "opuns1", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        C603200NeV.LIZ(context, tabKitFragmentClass, bundleLIZIZ);
    }
}
