package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081910e9S {
    public final IMContact LIZ;
    public final C970203k1 LIZIZ;
    public final C1081920e9T LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1081910e9S() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1081910e9S)) {
            return false;
        }
        C1081910e9S c1081910e9S = (C1081910e9S) obj;
        return Intrinsics.areEqual(this.LIZ, c1081910e9S.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1081910e9S.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1081910e9S.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1081910e9S.LIZLLL);
    }

    public final int hashCode() {
        IMContact iMContact = this.LIZ;
        int iHashCode = (iMContact == null ? 0 : iMContact.hashCode()) * 31;
        C970203k1 c970203k1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c970203k1 == null ? 0 : c970203k1.hashCode())) * 31;
        C1081920e9T c1081920e9T = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1081920e9T == null ? 0 : c1081920e9T.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePanelPopoverConfig(contact=");
        sb.append(this.LIZ);
        sb.append(", viewConfig=");
        sb.append(this.LIZIZ);
        sb.append(", popoverConfig=");
        sb.append(this.LIZJ);
        sb.append(", panelSource=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1081910e9S(IMContact iMContact, C970203k1 c970203k1, C1081920e9T c1081920e9T, String str) {
        this.LIZ = iMContact;
        this.LIZIZ = c970203k1;
        this.LIZJ = c1081920e9T;
        this.LIZLLL = str;
    }

    public /* synthetic */ C1081910e9S(IMContact iMContact, C970203k1 c970203k1, C1081920e9T c1081920e9T, String str, int i) {
        this((i & 1) != 0 ? null : iMContact, (i & 2) != 0 ? null : c970203k1, (i & 4) != 0 ? null : c1081920e9T, (i & 8) != 0 ? null : str);
    }
}
