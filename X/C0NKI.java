package X;

import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.api.host.IECGeckoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0NKI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKI {
    public static void LIZ() {
        Object objCreateFailure;
        String strLJIIIZ;
        IECGeckoHostService iECHostGeckoService;
        if (ECSettingKeys.getENABLE_XTAB_FOLLOW_PAGE_OPT() == 1) {
            try {
                objCreateFailure = (C0NJ8) new Gson().fromJson(ECSettingKeys.getMALL_SHOP_MOMENT_CONFIG(), new TypeToken<C0NJ8>() { // from class: X.0NKK
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.bas1.bas130", "pretem", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C0NJ8 c0nj8 = (C0NJ8) objCreateFailure;
            if (c0nj8 != null && (strLJIIIZ = c0nj8.LJIIIZ()) != null && (iECHostGeckoService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostGeckoService()) != null) {
                iECHostGeckoService.downLoadResourceByChannel(CollectionsKt__CollectionsJVMKt.listOf(strLJIIIZ));
            }
        }
    }
}
