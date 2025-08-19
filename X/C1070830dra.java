package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070830dra {
    public final BaseNotice LIZ;
    public final C2242301Cin LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1070830dra)) {
            return false;
        }
        C1070830dra c1070830dra = (C1070830dra) obj;
        return Intrinsics.areEqual(this.LIZ, c1070830dra.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1070830dra.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1070830dra.LIZJ);
    }

    public final int hashCode() {
        BaseNotice baseNotice = this.LIZ;
        int iHashCode = (baseNotice == null ? 0 : baseNotice.hashCode()) * 31;
        C2242301Cin c2242301Cin = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2242301Cin == null ? 0 : c2242301Cin.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggImagePublishParam(notice=");
        sb.append(this.LIZ);
        sb.append(", generalNotice=");
        sb.append(this.LIZIZ);
        sb.append(", nidList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1070830dra(BaseNotice baseNotice, C2242301Cin c2242301Cin, List<String> list) {
        this.LIZ = baseNotice;
        this.LIZIZ = c2242301Cin;
        this.LIZJ = list;
    }
}
