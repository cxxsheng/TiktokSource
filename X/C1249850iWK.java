package X;

import android.util.LruCache;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0iWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249850iWK {
    public static final C1249850iWK LIZLLL = new C1249850iWK();
    public static final HashMap<BridgeCallContext.ContainerType, List<C0A9P>> LIZ = new HashMap<>();
    public static final HashMap<BridgeCallContext.ContainerType, LruCache<String, List<C0A9P>>> LIZIZ = new HashMap<>();
    public static HashMap<String, C1249940iWT> LIZJ = new HashMap<>();

    public final synchronized void LIZ(BridgeCallContext.ContainerType containerType, List<C0A9P> list) {
        LIZ.put(containerType, list);
        LIZIZ.put(containerType, new LruCache<>(100));
    }
}
