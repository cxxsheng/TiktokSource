package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314671FcE {
    public static final C2314671FcE LIZ = new C2314671FcE();
    public static final C2314661FcD LIZIZ = new C2314661FcD();
    public static final C2316701FfV<String, C2314661FcD> LIZJ = new C2316701FfV<>(false);
    public static boolean LIZLLL;

    public final synchronized String LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZLLL) {
            return "null";
        }
        C2314661FcD c2314661FcD = LIZIZ;
        c2314661FcD.getClass();
        return c2314661FcD.LIZJ("None", scene);
    }

    public final synchronized C2314661FcD LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!LIZLLL) {
            return null;
        }
        LIZIZ.LIZ(effect);
        return LIZJ.remove(effect.getEffect_id());
    }

    public final synchronized void LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!LIZLLL) {
            return;
        }
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EffectBlock][start][");
        sb.append(effect.getName());
        sb.append("][");
        sb.append(effect.getPanel());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZLLL("JKL", strRelease);
        LIZIZ.LIZLLL(effect);
        Iterator<Map.Entry<String, C2314661FcD>> it = LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZLLL(effect);
        }
        C2314661FcD c2314661FcD = new C2314661FcD();
        C2316701FfV<String, Pair<Integer, Long>> map = LIZIZ.LIZ;
        Intrinsics.checkNotNullParameter(map, "map");
        c2314661FcD.LIZ.putAll(map);
        LIZJ.put(effect.getEffect_id(), c2314661FcD);
    }
}
