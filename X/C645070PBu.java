package X;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645070PBu {
    public static final /* synthetic */ int LIZJ = 0;
    public final C641740OzZ LIZ;
    public final IAnchorLinkUserBridge LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C645070PBu)) {
            return false;
        }
        C645070PBu c645070PBu = (C645070PBu) obj;
        return Intrinsics.areEqual(this.LIZ, c645070PBu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c645070PBu.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IAnchorLinkUserBridge iAnchorLinkUserBridge = this.LIZIZ;
        return iHashCode + (iAnchorLinkUserBridge == null ? 0 : iAnchorLinkUserBridge.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RegionWrapper(region=");
        sb.append(this.LIZ);
        sb.append(", linkUser=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C645070PBu(C641740OzZ region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.LIZ = region;
        this.LIZIZ = null;
    }
}
