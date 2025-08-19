package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058930dYO {
    public final InterfaceC1052840dOZ LIZ;
    public final OnShowHeightChangeListener LIZIZ;
    public final InterfaceC2209508eQ LIZJ;
    public final InterfaceC1058130dX6 LIZLLL;
    public final InterfaceC1058140dX7 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1058930dYO)) {
            return false;
        }
        C1058930dYO c1058930dYO = (C1058930dYO) obj;
        return Intrinsics.areEqual(this.LIZ, c1058930dYO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1058930dYO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1058930dYO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1058930dYO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1058930dYO.LJ);
    }

    public final int hashCode() {
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.LIZ;
        int iHashCode = (interfaceC1052840dOZ == null ? 0 : interfaceC1052840dOZ.hashCode()) * 31;
        OnShowHeightChangeListener onShowHeightChangeListener = this.LIZIZ;
        int iHashCode2 = (iHashCode + (onShowHeightChangeListener == null ? 0 : onShowHeightChangeListener.hashCode())) * 31;
        InterfaceC2209508eQ interfaceC2209508eQ = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (interfaceC2209508eQ == null ? 0 : interfaceC2209508eQ.hashCode())) * 31;
        InterfaceC1058130dX6 interfaceC1058130dX6 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (interfaceC1058130dX6 == null ? 0 : interfaceC1058130dX6.hashCode())) * 31;
        InterfaceC1058140dX7 interfaceC1058140dX7 = this.LJ;
        return iHashCode4 + (interfaceC1058140dX7 != null ? interfaceC1058140dX7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentCompatInterfaces(commentHostAwemePlayerDelegate=");
        sb.append(this.LIZ);
        sb.append(", onShowHeightChangeListener=");
        sb.append(this.LIZIZ);
        sb.append(", onCommentTransYStartListener=");
        sb.append(this.LIZJ);
        sb.append(", onPanelHeightChangeListener=");
        sb.append(this.LIZLLL);
        sb.append(", onPanelTransYStartListener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1058930dYO() {
        this(null, null, null, null, null);
    }

    public C1058930dYO(InterfaceC1052840dOZ interfaceC1052840dOZ, OnShowHeightChangeListener onShowHeightChangeListener, InterfaceC2209508eQ interfaceC2209508eQ, InterfaceC1058130dX6 interfaceC1058130dX6, InterfaceC1058140dX7 interfaceC1058140dX7) {
        this.LIZ = interfaceC1052840dOZ;
        this.LIZIZ = onShowHeightChangeListener;
        this.LIZJ = interfaceC2209508eQ;
        this.LIZLLL = interfaceC1058130dX6;
        this.LJ = interfaceC1058140dX7;
    }
}
