package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LNJ {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LNJ)) {
            return false;
        }
        C0LNJ c0lnj = (C0LNJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0lnj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lnj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lnj.LIZJ) && this.LIZLLL == c0lnj.LIZLLL;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteLivePreviewEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", deleteType=");
        sb.append(this.LIZJ);
        sb.append(", toastTextId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LNJ(String str, int i, Aweme aweme, String deleteType) {
        Intrinsics.checkNotNullParameter(deleteType, "deleteType");
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = deleteType;
        this.LIZLLL = i;
    }
}
