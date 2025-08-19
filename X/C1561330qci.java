package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.gecko.ECGeckoRegister;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.geckox.GeckoGlobalManager;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561330qci<T> implements SingleOnSubscribe {
    public static final C1561330qci<T> LIZ = new C1561330qci<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<Unit> it) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(it, "it");
        GeckoGlobalManager.inst().registerGecko(new ECGeckoRegister());
        if (ECAppInfoService.INSTANCE.isLegou()) {
            Object hostSettings = 0;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == 0 || (value2 = iShoppingPerfOptService.getValue("mall_gecko_lock_opt", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("mall_gecko_lock_opt", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != 0 && (value = iShoppingPerfOptService2.getValue("mall_gecko_lock_opt", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            if (((Number) hostSettings).intValue() == 2) {
                GeckoGlobalManager.inst().getGlobalSettings();
            }
        }
    }
}
