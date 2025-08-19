package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566280qkh {
    public final C1572920qvP LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1566280qkh)) {
            return false;
        }
        C1566280qkh c1566280qkh = (C1566280qkh) obj;
        return Intrinsics.areEqual(this.LIZ, c1566280qkh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1566280qkh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1566280qkh.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdLynxCardTraceModel(baseTrackModel=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", rit=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1566280qkh(C1572920qvP baseTrackModel, String scene, Integer num) {
        Intrinsics.checkNotNullParameter(baseTrackModel, "baseTrackModel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = baseTrackModel;
        this.LIZIZ = scene;
        this.LIZJ = num;
    }
}
