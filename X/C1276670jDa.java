package X;

import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0jDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276670jDa extends AbstractC1268480j0N implements NetworkStateManager.NetworkStateChangeListener {
    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "NetworkScenario";
    }

    @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
    public final void onChange(NetworkUtils.NetworkType networkType) {
        if (networkType != null) {
            int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
            LJJJIL().LJFF(Integer.valueOf(effectiveConnectionType), "conn_type");
            LJJJIL().LJFF(networkType, "network_type");
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("network_type", networkType), TuplesKt.to("network_type_name", networkType.name()), TuplesKt.to("is_wifi", Boolean.valueOf(networkType.isWifi())), TuplesKt.to("is_4G", Boolean.valueOf(networkType.is4GOrHigher())), TuplesKt.to("conn_type", Integer.valueOf(effectiveConnectionType)));
            LJJJIL().LJ("on_network_change", mapMapOf);
            onEvent("NetworkScenario", 0, "network_change", mapMapOf);
        }
    }
}
