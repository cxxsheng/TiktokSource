package X;

import com.bytedance.android.xferrari.network.DomainConfig;
import com.bytedance.android.xferrari.network.IXQHostNetworkManager;
import com.bytedance.android.xferrari.network.XQHostNetwork;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xYD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1827620xYD implements IXQHostNetworkManager {
    public final Set<DomainConfig> LIZ;
    public final Map<String, XQHostNetwork> LIZIZ;

    public abstract C1844690xzk LIZJ(String str, boolean z);

    public AbstractC1827620xYD() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZ = linkedHashSet;
        this.LIZIZ = new LinkedHashMap();
        linkedHashSet.add(new DomainConfig(false, "xs.ppkankan01.com"));
    }

    @Override // com.bytedance.android.xferrari.network.IXQHostNetworkManager
    public final XQHostNetwork LIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        return (XQHostNetwork) ((LinkedHashMap) this.LIZIZ).get(domain);
    }

    @Override // com.bytedance.android.xferrari.network.IXQHostNetworkManager
    public final void LIZIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Iterator<DomainConfig> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getDomain(), domain)) {
                return;
            }
        }
        this.LIZ.add(new DomainConfig(false, domain));
        this.LIZIZ.put(domain, LIZJ(domain, false));
    }
}
