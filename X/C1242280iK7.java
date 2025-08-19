package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iK7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242280iK7 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Function0<Map<String, List<String>>> LJFF;
    public final Function0<Map<String, List<String>>> LJI;
    public final Function0<String> LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final Map<String, Object> LJIIJ;
    public final Function0<String> LJIIJJI;
    public final Function0<Map<String, List<String>>> LJIIL;
    public final Function0<String> LJIILIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkOriginInfo(clientName=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", host=");
        sb.append(this.LIZJ);
        sb.append(", path=");
        sb.append(this.LIZLLL);
        sb.append(", requestMethod=");
        sb.append(this.LJ);
        sb.append(", queryInvoker=");
        sb.append(this.LJFF);
        sb.append(", headerInvoker=");
        sb.append(this.LJI);
        sb.append(", bodyInvoker=");
        sb.append(this.LJII);
        sb.append(", statusCode=");
        sb.append(this.LJIIIIZZ);
        sb.append(", errorMessage=");
        sb.append(this.LJIIIZ);
        sb.append(", extraParams=");
        sb.append(this.LJIIJ);
        sb.append(", responseBodyInvoker=");
        sb.append(this.LJIIJJI);
        sb.append(", responseHeaderInvoker=");
        sb.append(this.LJIIL);
        sb.append(", ttnetLogInvoker=");
        sb.append(this.LJIILIIL);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZJ, this.LIZLLL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1242280iK7)) {
            return false;
        }
        C1242280iK7 c1242280iK7 = (C1242280iK7) obj;
        if (Intrinsics.areEqual(this.LIZJ, c1242280iK7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1242280iK7.LIZLLL)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1242280iK7(String str, String str2, Map map, int i) {
        String str3;
        Map map2 = map;
        if ((i & 512) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        this(null, null, str, str2, null, null, null, null, 0, str3, (i & 1024) != 0 ? null : map2, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1242280iK7(String str, String str2, String str3, String str4, String str5, Function0<? extends Map<String, ? extends List<String>>> function0, Function0<? extends Map<String, ? extends List<String>>> function02, Function0<String> function03, int i, String str6, Map<String, ? extends Object> map, Function0<String> function04, Function0<? extends Map<String, ? extends List<String>>> function05, Function0<String> function06) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = function0;
        this.LJI = function02;
        this.LJII = function03;
        this.LJIIIIZZ = i;
        this.LJIIIZ = str6;
        this.LJIIJ = map;
        this.LJIIJJI = function04;
        this.LJIIL = function05;
        this.LJIILIIL = function06;
    }
}
