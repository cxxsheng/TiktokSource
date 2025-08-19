package X;

import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0zWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903630zWo implements InterfaceC2321971Fo0 {
    public final C1903610zWm LIZ;
    public final Function2<SsResponse<?>, String, Unit> LIZIZ;

    @Override // X.InterfaceC2321971Fo0
    public final String getScene() {
        return "poi_detail";
    }

    @Override // X.InterfaceC2321971Fo0
    public final Function2<SsResponse<?>, String, Unit> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2321971Fo0
    public final Map<String, String> getExtParams() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC2321971Fo0
    public final String LIZJ() {
        C1903620zWn c1903620zWn;
        String str;
        C1903610zWm c1903610zWm = this.LIZ;
        if (c1903610zWm == null || (c1903620zWn = c1903610zWm.LIZJ) == null || (str = c1903620zWn.LIZIZ) == null) {
            return "default";
        }
        return str;
    }

    @Override // X.InterfaceC2321971Fo0
    public final String LIZLLL() {
        C1903620zWn c1903620zWn;
        String str;
        C1903610zWm c1903610zWm = this.LIZ;
        if (c1903610zWm == null || (c1903620zWn = c1903610zWm.LIZJ) == null || (str = c1903620zWn.LIZ) == null) {
            return "default";
        }
        return str;
    }

    @Override // X.InterfaceC2321971Fo0
    public final boolean LJ() {
        if (getCacheValidTime() >= 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2321971Fo0
    public final PrefetchType getPrefetchType() {
        PrefetchType prefetchType;
        C1903610zWm c1903610zWm = this.LIZ;
        if (c1903610zWm == null || (prefetchType = c1903610zWm.LIZIZ) == null) {
            return PrefetchType.INTERCEPTOR_PREFETCH;
        }
        return prefetchType;
    }

    @Override // X.InterfaceC2321971Fo0
    public final long getCacheValidTime() {
        C1903620zWn c1903620zWn;
        C1903610zWm c1903610zWm = this.LIZ;
        if (c1903610zWm != null && (c1903620zWn = c1903610zWm.LIZJ) != null) {
            return c1903620zWn.LIZJ;
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012 A[PHI: r1
      0x0012: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:9:0x0010, B:7:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[PHI: r1
      0x001a: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String), (r1v3 java.lang.String) binds: [B:9:0x0010, B:11:0x0014, B:13:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2321971Fo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1903640zWp LIZIZ() {
        /*
            r4 = this;
            X.0zWp r3 = new X.0zWp
            X.0zWm r2 = r4.LIZ
            if (r2 == 0) goto Le
            X.0zWn r0 = r2.LIZJ
            if (r0 == 0) goto Le
            java.lang.String r1 = r0.LIZLLL
            if (r1 != 0) goto L12
        Le:
            java.lang.String r1 = "PERFECT_MATCH"
            if (r2 == 0) goto L1a
        L12:
            X.0zWn r0 = r2.LIZJ
            if (r0 == 0) goto L1a
            java.util.Set<java.lang.String> r0 = r0.LJ
            if (r0 != 0) goto L1e
        L1a:
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
        L1e:
            r3.<init>(r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1903630zWo.LIZIZ():X.0zWp");
    }

    public C1903630zWo(C1903610zWm c1903610zWm) {
        this.LIZ = c1903610zWm;
        Function2<SsResponse<?>, String, Unit> function2 = c1903610zWm.LJFF;
        this.LIZIZ = function2 == null ? C1903650zWq.LIZ() : function2;
    }
}
