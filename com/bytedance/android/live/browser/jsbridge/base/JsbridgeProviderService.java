package com.bytedance.android.live.browser.jsbridge.base;

import X.AbstractC1419370mvk;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class JsbridgeProviderService implements IJsbridgeProviderService {
    @Override // com.bytedance.android.live.browser.jsbridge.base.IJsbridgeProviderService
    public AbstractC1419370mvk provideRoomJsbridgeFactory() {
        return new AbstractC1419370mvk() { // from class: X.0mzN
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJI() {
                return MapsKt__MapsKt.mapOf(TuplesKt.to("showManagePoiDialog", new C298050BfU()), TuplesKt.to("apiParam", new C1418410muC()));
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LIZLLL() {
                return MapsKt__MapsKt.mapOf(TuplesKt.to("reportALog", new BaseStatefulMethod.Provider() { // from class: X.0Bst
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C306350Bss();
                    }
                }), TuplesKt.to("uploadFullLinkMonitor", new BaseStatefulMethod.Provider() { // from class: X.0mxy
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420740mxx();
                    }
                }), TuplesKt.to("fetchClipBoard", new BaseStatefulMethod.Provider() { // from class: X.0mzO
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0WW5();
                    }
                }), TuplesKt.to("reportLiveTrace", new BaseStatefulMethod.Provider() { // from class: X.0aSH
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C939770aSC();
                    }
                }), TuplesKt.to("updateUserInfo", new BaseStatefulMethod.Provider() { // from class: X.07Aa
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C07AZ();
                    }
                }), TuplesKt.to("endLiveLocationModule", new BaseStatefulMethod.Provider() { // from class: X.0Blp
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C300100Bin();
                    }
                }), TuplesKt.to("baseInfo", new BaseStatefulMethod.Provider() { // from class: X.0mzP
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1IED();
                    }
                }), TuplesKt.to("getUserInfo", new BaseStatefulMethod.Provider() { // from class: X.0mzQ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C2351641Gul();
                    }
                }));
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, IJavaMethod> LIZJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("copyToClipboard", new C1427120n8F(new WeakReference(manager.getActivity()))));
            }
        };
    }
}
