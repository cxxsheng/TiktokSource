package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JG {
    public File LIZ;
    public int LIZIZ;
    public final Set<String> LIZJ;
    public final String LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public C13JG() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13JG)) {
            return false;
        }
        C13JG c13jg = (C13JG) obj;
        return Intrinsics.areEqual(this.LIZ, c13jg.LIZ) && this.LIZIZ == c13jg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c13jg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c13jg.LIZLLL) && Intrinsics.areEqual(this.LJ, c13jg.LJ) && this.LJFF == c13jg.LJFF && this.LJI == c13jg.LJI && this.LJII == c13jg.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c13jg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c13jg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c13jg.LJIIJ);
    }

    public final int hashCode() {
        File file = this.LIZ;
        int iHashCode = (((((file == null ? 0 : file.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((((((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "ModelParams(modelFile=" + this.LIZ + ", gpuLayer=" + this.LIZIZ + ", promptCachePaths=" + this.LIZJ + ", loraPath=" + this.LIZLLL + ", backend=" + this.LJ + ", numThread=" + this.LJFF + ", maxKvLength=" + this.LJI + ", openProfile=" + this.LJII + ", memory=" + this.LJIIIIZZ + ", priority=" + this.LJIIIZ + ", power=" + this.LJIIJ + ')';
    }

    static {
        new C13JG(null);
    }

    public final String LIZ() {
        String name;
        File file = this.LIZ;
        if (file == null || (name = file.getName()) == null) {
            return "";
        }
        return name;
    }

    public final Map<String, String> LIZIZ() {
        boolean z;
        String absolutePath;
        Set<String> set = this.LIZJ;
        if ((set instanceof Collection) && set.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (new File((String) it.next()).exists()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        Pair[] pairArr = new Pair[12];
        File file = this.LIZ;
        if (file != null) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        String str = "";
        if (absolutePath == null) {
            absolutePath = "";
        }
        pairArr[0] = TuplesKt.to("model_path", absolutePath);
        pairArr[1] = TuplesKt.to("backend", this.LJ);
        pairArr[2] = TuplesKt.to("num_thread", String.valueOf(this.LJFF));
        pairArr[3] = TuplesKt.to("gpu_layer", String.valueOf(this.LIZIZ));
        pairArr[4] = TuplesKt.to("max_kv_length", String.valueOf(this.LJI));
        String str2 = this.LIZLLL;
        if (str2 != null) {
            str = str2;
        }
        pairArr[5] = TuplesKt.to("lora_path", str);
        pairArr[6] = TuplesKt.to("is_prompt_cache", String.valueOf(z));
        pairArr[7] = TuplesKt.to("open_profiling", String.valueOf(this.LJII));
        pairArr[8] = TuplesKt.to("memory", this.LJIIIIZZ);
        pairArr[9] = TuplesKt.to("priority", this.LJIIIZ);
        pairArr[10] = TuplesKt.to("power", this.LJIIJ);
        pairArr[11] = TuplesKt.to("open_profiling", String.valueOf(this.LJII));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public C13JG(Object obj) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZ = null;
        this.LIZIZ = 0;
        this.LIZJ = linkedHashSet;
        this.LIZLLL = null;
        this.LJ = "OpenCL";
        this.LJFF = 2;
        this.LJI = 300;
        this.LJII = false;
        this.LJIIIIZZ = "high";
        this.LJIIIZ = LiveAudienceAvatarConfig.DEFAULT;
        this.LJIIJ = LiveAudienceAvatarConfig.DEFAULT;
    }
}
