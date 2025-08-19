package X;

import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.auth.BridgeAuthFilter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Vvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817770Vvo<T> {
    public final List<BridgeAuthFilter> LIZ = new ArrayList();
    public int LIZIZ = 0;

    public final boolean LIZ(T t2, BridgeMethodInfo bridgeMethodInfo) {
        if (this.LIZIZ == ((ArrayList) this.LIZ).size()) {
            return false;
        }
        List<BridgeAuthFilter> list = this.LIZ;
        int i = this.LIZIZ;
        this.LIZIZ = i + 1;
        return ((BridgeAuthFilter) ((ArrayList) list).get(i)).doAuthFilter(t2, bridgeMethodInfo, this);
    }
}
