package X;

import com.bytedance.android.ec.ab.opt.LazyOptGetSettings;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974070bLW<Config> extends LazyOptGetSettings<Config> {
    public final String d;
    public final Config e;
    public final C0GCM<Config> f;
    public final Function0<Boolean> g;
    public final Function2<Config, Continuation<? super Unit>, Object> h;
    public final boolean i;

    @Override // com.bytedance.android.ec.ab.opt.LazyOptGetSettings
    public final Config LIZIZ() {
        return this.e;
    }

    @Override // com.bytedance.android.ec.ab.opt.LazyOptGetSettings
    public final C0GCM<Config> LIZJ() {
        return this.f;
    }

    @Override // com.bytedance.android.ec.ab.opt.LazyOptGetSettings
    public final Function2<Config, Continuation<? super Unit>, Object> LIZLLL() {
        return this.h;
    }

    @Override // com.bytedance.android.ec.ab.opt.LazyOptGetSettings
    public final boolean LJFF() {
        return this.i;
    }

    @Override // com.bytedance.android.ec.ab.opt.LazyOptGetSettings
    public final Function0<Boolean> LJI() {
        return this.g;
    }

    @Override // com.bytedance.android.ec.ab.opt.LazyOptGetSettings
    public final Config LJ() {
        Config config;
        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService == null || (config = (Config) iShoppingPerfOptService.getValue(this.d, this.e, false)) == null) {
            config = this.e;
        }
        return OptSettingManager.autoAnalysisChangedConfig() ? (Config) OptSettingManager.getHostSettings(this.d, config, this.e) : config;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C974070bLW(String configKey, Object defaultConfig, C974080bLX c974080bLX, Function0 isEnable, Function2 function2) {
        boolean zBooleanValue;
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        Intrinsics.checkNotNullParameter(isEnable, "isEnable");
        this.d = configKey;
        this.e = defaultConfig;
        this.f = c974080bLX;
        this.g = isEnable;
        this.h = function2;
        try {
            Object hostSettings = Boolean.FALSE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                hostSettings = OptSettingManager.getHostSettings("ec_use_settings_default_local_config", (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_use_settings_default_local_config", hostSettings, true)) == null) ? hostSettings : value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_use_settings_default_local_config", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            zBooleanValue = ((Boolean) hostSettings).booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.op.ab.LazyOptHostSettings", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            zBooleanValue = false;
        }
        this.i = zBooleanValue;
    }
}
