package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.BaseFreeRideApiSelector;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.03Rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C886903Rw extends BaseFreeRideApiSelector {
    public final Map<String, List<FreeRideConfig>> LIZIZ = new LinkedHashMap();
    public final Map<String, FreeRideApiConfig> LIZJ = new LinkedHashMap();

    @Override // X.InterfaceC887203Rz
    public final Map<String, FreeRideApiConfig> LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC887203Rz
    public final Map<String, List<FreeRideConfig>> LIZIZ() {
        return this.LIZIZ;
    }
}
