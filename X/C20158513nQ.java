package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20158513nQ {
    public static final /* synthetic */ int LJIIJJI = 0;
    public boolean LIZ;
    public boolean LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final Map<String, C20158713nS> LJIIJ = new LinkedHashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerMonitorConfig:{processName:");
        sb.append(this.LIZJ);
        sb.append(", enableCollect:");
        sb.append(this.LIZLLL);
        sb.append(", enableCollectByScene=");
        sb.append(this.LJ);
        sb.append(",enableALog=");
        sb.append(this.LJFF);
        sb.append(", enableAppLog=");
        sb.append(this.LJI);
        sb.append(", enableAbnormalCpu=");
        sb.append(this.LJII);
        sb.append(",enableAbnormalThermal=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableAbnormalCurrent=");
        sb.append(this.LJIIIZ);
        sb.append(",sceneConfigMap:");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20158513nQ(String str) {
        this.LIZJ = "";
        this.LIZJ = str == null ? "" : str;
    }

    public final C20158713nS LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C20158713nS c20158713nS = (C20158713nS) ((LinkedHashMap) this.LJIIJ).get(scene);
        if (c20158713nS == null) {
            return (C20158713nS) ((LinkedHashMap) this.LJIIJ).get("default");
        }
        return c20158713nS;
    }
}
