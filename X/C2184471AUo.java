package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184471AUo {
    public final AbstractC2184481AUp LIZ;
    public final View LIZIZ;
    public final View LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2184471AUo)) {
            return false;
        }
        C2184471AUo c2184471AUo = (C2184471AUo) obj;
        return Intrinsics.areEqual(this.LIZ, c2184471AUo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2184471AUo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2184471AUo.LIZJ);
    }

    public final int hashCode() {
        AbstractC2184481AUp abstractC2184481AUp = this.LIZ;
        return ((((abstractC2184481AUp == null ? 0 : abstractC2184481AUp.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailPanelInfo(panel=");
        sb.append(this.LIZ);
        sb.append(", container=");
        sb.append(this.LIZIZ);
        sb.append(", headerIv=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2184471AUo(AbstractC2184481AUp abstractC2184481AUp, View container, View headerIv) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(headerIv, "headerIv");
        this.LIZ = abstractC2184481AUp;
        this.LIZIZ = container;
        this.LIZJ = headerIv;
    }
}
