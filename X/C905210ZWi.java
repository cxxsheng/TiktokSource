package X;

import Y.AObserverS252S0100000_22;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905210ZWi implements C0ZWO {
    public static final C905200ZWh LIZLLL = new InterfaceC905240ZWl() { // from class: X.0ZWh
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C905210ZWi();
        }
    };
    public WeakReference<ILivePlayerClient> LIZ;
    public final Map<String, Object> LIZIZ = MapsKt__MapsKt.emptyMap();
    public final AObserverS252S0100000_22 LIZJ = new AObserverS252S0100000_22(this, 38);

    @Override // X.C0ZWO
    public final void LIZ(C0ZWK params, C0ZWQ result) {
        LiveData factor$default;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = new WeakReference<>(params.LIZ);
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "audio_stereo_play_params", this.LIZIZ, false, false, 12, null)) != null) {
            factor$default.removeObserver(this.LIZJ);
            factor$default.observe(params.LIZ.getLifecycleOwner(), this.LIZJ);
            Map<String, ? extends Object> map = (Map) factor$default.getValue();
            if (map != null) {
                this.LIZJ.LIZ$0(map);
            }
        }
    }
}
