package X;

import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.AnimUpdateType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q23, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q23 {
    public final AnimUpdateType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C0Q2S LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q23)) {
            return false;
        }
        C0Q23 c0q23 = (C0Q23) obj;
        return this.LIZ == c0q23.LIZ && Intrinsics.areEqual(this.LIZIZ, c0q23.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0q23.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0q23.LIZLLL) && Intrinsics.areEqual(this.LJ, c0q23.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C0Q2S c0q2s = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c0q2s == null ? 0 : c0q2s.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimExtraObject(type=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", webpUrl=");
        sb.append(this.LIZJ);
        sb.append(", frame=");
        sb.append(this.LIZLLL);
        sb.append(", uid=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Q23(AnimUpdateType type, String itemId, String webpUrl, C0Q2S c0q2s, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(webpUrl, "webpUrl");
        this.LIZ = type;
        this.LIZIZ = itemId;
        this.LIZJ = webpUrl;
        this.LIZLLL = c0q2s;
        this.LJ = str;
    }
}
