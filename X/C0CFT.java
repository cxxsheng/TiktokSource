package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamic.MultiLinkInfoType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFT {
    public final Map<MultiLinkInfoType, C0CCY> LIZ = new LinkedHashMap();
    public final List<C0CFU> LIZIZ;

    public C0CFT() {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        arrayList.add(new C0CFU() { // from class: X.0CFV
            public final MultiLinkInfoType LIZ = MultiLinkInfoType.KTV_COMPONENT;

            @Override // X.C0CFU
            public final void LIZ() {
            }

            @Override // X.C0CFU
            public final void LIZIZ() {
            }

            @Override // X.C0CFU
            public final MultiLinkInfoType getType() {
                return this.LIZ;
            }
        });
    }

    public final void LIZIZ(Client client) {
        if (((ArrayList) this.LIZIZ).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((C0CFU) it.next()).LIZIZ();
        }
    }

    public final void LIZJ(MultiLinkInfoType type, C0CCY data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.put(type, data);
    }

    public final void LIZ(Client client, C0CL3 c0cl3) {
        InterfaceC912590ZkM featureManager;
        if (((ArrayList) this.LIZIZ).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C0CFU c0cfu = (C0CFU) it.next();
            c0cfu.LIZ();
            C0CCY c0ccy = (C0CCY) ((LinkedHashMap) this.LIZ).get(c0cfu.getType());
            if (c0ccy != null && c0ccy.LIZ != null) {
                if (client != null) {
                    client.updateSdkParams(c0ccy.LIZ);
                }
                if (c0cl3 != null) {
                    String str = c0ccy.LIZ;
                    if (C0CL3.LIZJ()) {
                        InterfaceC639450Ovs interfaceC639450Ovs = c0cl3.LIZ;
                        if (interfaceC639450Ovs != null) {
                            interfaceC639450Ovs.A(str);
                        }
                    } else {
                        LiveCore liveCore = c0cl3.LIZIZ;
                        if (liveCore != null) {
                            liveCore.updateSdkParams(str);
                        }
                    }
                }
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    featureManager.LJIILL("is_strategy_support_scene", Boolean.FALSE, FeatureType.MONITOR);
                    return;
                }
                return;
            }
        }
    }
}
