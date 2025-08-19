package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEY {
    public final AbstractC746970TBs LIZ;
    public final C0TEZ LIZIZ;
    public final C0TEZ LIZJ;
    public final AbstractC747590TEc LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TEY)) {
            return false;
        }
        C0TEY c0tey = (C0TEY) obj;
        return Intrinsics.areEqual(this.LIZ, c0tey.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0tey.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0tey.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0tey.LIZLLL) && this.LJ == c0tey.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0TEZ c0tez = this.LIZJ;
        return ((((iHashCode + (c0tez == null ? 0 : c0tez.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Style(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", hint=");
        sb.append(this.LIZJ);
        sb.append(", contentDescription=");
        sb.append(this.LIZLLL);
        sb.append(", isEnable=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0TEY(AbstractC746970TBs abstractC746970TBs, C0TEZ c0tez, C0TEZ c0tez2, AbstractC747590TEc abstractC747590TEc) {
        this(abstractC746970TBs, c0tez, c0tez2, abstractC747590TEc, true);
    }

    public C0TEY(AbstractC746970TBs icon, C0TEZ title, C0TEZ c0tez, AbstractC747590TEc contentDescription, boolean z) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.LIZ = icon;
        this.LIZIZ = title;
        this.LIZJ = c0tez;
        this.LIZLLL = contentDescription;
        this.LJ = z;
    }
}
