package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.SceneGlobalConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1DsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273611DsC {
    public static final C2273591DsA LJI = new C2273591DsA();
    public final C2273611DsC LIZ;
    public final String LIZIZ;
    public final Class<? extends Scene> LIZJ;
    public final Map<String, C2273611DsC> LIZLLL = new HashMap();
    public final Map<Object, Object> LJ = new HashMap();
    public final boolean LJFF = SceneGlobalConfig.LIZ;

    static {
        new AtomicInteger(0);
    }

    public static String LIZ(Scene scene) {
        if (scene == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scene_");
            sb.append(UUID.randomUUID());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(scene.getClass().getName());
        sb2.append("_");
        sb2.append(UUID.randomUUID());
        return StringBuilderCache.release(sb2);
    }

    public C2273611DsC(C2273611DsC c2273611DsC, Class<? extends Scene> cls, String str) {
        this.LIZ = c2273611DsC;
        this.LIZJ = cls;
        this.LIZIZ = str;
    }
}
