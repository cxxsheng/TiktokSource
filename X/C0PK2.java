package X;

import com.bytedance.android.livesdk.ktvapi.model.PanelType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PK2, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PK2 {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;

    public C0PK2() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PK2)) {
            return false;
        }
        C0PK2 c0pk2 = (C0PK2) obj;
        return Intrinsics.areEqual(this.LIZ, c0pk2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0pk2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0pk2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0pk2.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPanelEvent(panelType=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", topTab=");
        sb.append(this.LIZJ);
        sb.append(", labelName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0PK2(String panelType, int i) {
        String enterFrom;
        panelType = (i & 1) != 0 ? PanelType.UNKNOWN.getValue() : panelType;
        if ((i & 2) != 0) {
            enterFrom = "";
        } else {
            enterFrom = null;
        }
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = panelType;
        this.LIZIZ = enterFrom;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
