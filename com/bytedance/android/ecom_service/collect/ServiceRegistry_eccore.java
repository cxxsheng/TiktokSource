package com.bytedance.android.ecom_service.collect;

import X.C0D6S;
import X.C1H0X;
import X.InterfaceC2326061Fub;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.net.IECNetMonitorService;
import com.bytedance.android.ec.core.ECBulletService;
import com.bytedance.android.ec.core.clientai.ClientAIServiceImpl;
import com.bytedance.android.ec.core.imagex.ECImageXService;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.monitor.ECNetMonitorService;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.opt.preloadclass.ClassPreloadService;
import com.bytedance.android.ec.core.utils.font.ECFontService;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.VmSdkService;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.host.api.player.ECVideoPlayState;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateListener;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.android.ec.sdk.plugin.IClassPreloadService;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentRegistry;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoService;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService;
import com.bytedance.android.shopping.ligo.context.LigoComponentRegistry;
import com.bytedance.android.shopping.ligo.context.LigoViewManager;
import com.bytedance.android.shopping.ligo.strategy.LigoStrategyServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ServiceRegistry_eccore {
    public static void inject(Map<Class, Object> map) {
        map.put(IECBulletService.class, new ECBulletService());
        map.put(C1H0X.class, new ClientAIServiceImpl());
        map.put(IVideoPlayStateUpdateService.class, new IVideoPlayStateUpdateService() { // from class: X.0Cpe
            public final List<IVideoPlayStateUpdateListener> LIZ = new ArrayList();

            @Override // com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService
            public final void addListener(IVideoPlayStateUpdateListener iVideoPlayStateUpdateListener) {
                if (iVideoPlayStateUpdateListener != null) {
                    ((ArrayList) this.LIZ).add(iVideoPlayStateUpdateListener);
                }
            }

            @Override // com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService
            public final void removeListener(IVideoPlayStateUpdateListener iVideoPlayStateUpdateListener) {
                TypeIntrinsics.asMutableCollection(this.LIZ).remove(iVideoPlayStateUpdateListener);
            }

            @Override // com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService
            public final void updateVideoPlayState(ECVideoPlayState playState) {
                Intrinsics.checkNotNullParameter(playState, "playState");
                Iterator<IVideoPlayStateUpdateListener> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onUpdate(playState);
                }
            }
        });
        map.put(IECImageXService.class, new ECImageXService());
        map.put(InterfaceC2326061Fub.class, new InterfaceC2326061Fub() { // from class: X.0OEO
            @Override // X.InterfaceC2326061Fub
            public final String create(String business) {
                Intrinsics.checkNotNullParameter(business, "business");
                return C0E5M.LIZ.create(business);
            }

            @Override // X.InterfaceC2326061Fub
            public final void report(String business) {
                Intrinsics.checkNotNullParameter(business, "business");
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(business);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.report();
                }
            }

            @Override // X.InterfaceC2326061Fub
            public final void LIZJ(String business, String key) {
                Intrinsics.checkNotNullParameter(business, "business");
                Intrinsics.checkNotNullParameter(key, "key");
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(business);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZ(key);
                }
            }

            @Override // X.InterfaceC2326061Fub
            public final void LIZ(Object value, String business, String key) {
                Intrinsics.checkNotNullParameter(business, "business");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(business);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZIZ(value, key);
                }
            }

            @Override // X.InterfaceC2326061Fub
            public final void LIZIZ(long j, String business, String key) {
                Intrinsics.checkNotNullParameter(business, "business");
                Intrinsics.checkNotNullParameter(key, "key");
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(business);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZJ(j, key);
                }
            }
        });
        map.put(IECMonitorService.class, new ECMonitorService());
        map.put(IECNetMonitorService.class, new ECNetMonitorService());
        map.put(IMonitorService.class, new C0D6S());
        map.put(IClassPreloadService.class, new ClassPreloadService());
        map.put(IECFontService.class, new ECFontService());
        map.put(ILigoService.class, new ILigoService() { // from class: X.0ONx
            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoService
            public final ILigoComponentRegistry getLigoComponentRegistry() {
                return LigoComponentRegistry.LIZIZ.getValue();
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoService
            public final ILigoContext<?> createLigoContext(ILigoContainerAbility iLigoContainerAbility) {
                if (iLigoContainerAbility != null) {
                    return new C2219541BnB(iLigoContainerAbility);
                }
                return new C2219541BnB(new ILigoContainerAbility() { // from class: X.0OO2
                });
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoService
            public final ILigoViewManager LIZ(LifecycleOwner lifecycleOwner, Map map2, ILigoContext iLigoContext, Function0 function0, Function0 function02) {
                Map map3 = map2;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                if (map3 == null) {
                    map3 = null;
                }
                return new LigoViewManager(lifecycleOwner, map3, iLigoContext, function0, function02, new C0O67() { // from class: X.0O66
                    public final String LIZ = "good_list";

                    @Override // X.C0O67
                    public final String LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.C0O67
                    public final void LIZIZ(String str, Map<String, String> map4) throws JSONException {
                        C0O65.LIZ(str, map4);
                    }
                });
            }
        });
        map.put(ILigoStrategyService.class, new LigoStrategyServiceImpl());
        map.put(IVmSdkService.class, VmSdkService.getInstance());
    }
}
