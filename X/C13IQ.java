package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13IQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13IQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadGoodDetailInfo(spuId=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", isPreloaded=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final synchronized void LIZ() {
        this.LIZLLL = true;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZJ.hashCode();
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
        if (!Intrinsics.areEqual(cls, C13IQ.class)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadGoodDetailInfo");
        C13IQ c13iq = (C13IQ) obj;
        if (Intrinsics.areEqual(this.LIZ, c13iq.LIZ) && Intrinsics.areEqual(this.LIZJ, c13iq.LIZJ)) {
            return true;
        }
        return false;
    }

    public C13IQ(String spuId, String schema, String scene) {
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = spuId;
        this.LIZIZ = schema;
        this.LIZJ = scene;
        this.LIZLLL = false;
    }
}
