package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13IL, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13IL {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadBatchInfo(poiId=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", method=");
        sb.append(this.LIZLLL);
        sb.append(", isPreloaded=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final synchronized void LIZ() {
        this.LJ = true;
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final synchronized void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZIZ = schema;
        this.LJ = false;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls, C13IL.class)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadInfo");
        C13IM c13im = (C13IM) obj;
        if (Intrinsics.areEqual(this.LIZ, c13im.LIZ) && Intrinsics.areEqual(this.LIZJ, c13im.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c13im.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C13IL(String poiId, String schema, String scene, String method) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = poiId;
        this.LIZIZ = schema;
        this.LIZJ = scene;
        this.LIZLLL = method;
        this.LJ = false;
    }
}
