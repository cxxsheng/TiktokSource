package X;

import com.bytedance.im.core.proto.ImActionInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v1D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730280v1D implements State {
    public final ImActionInfo a;
    public final String b;
    public final Boolean c;
    public final Boolean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1730280v1D)) {
            return false;
        }
        C1730280v1D c1730280v1D = (C1730280v1D) obj;
        return Intrinsics.areEqual(this.a, c1730280v1D.a) && Intrinsics.areEqual(this.b, c1730280v1D.b) && Intrinsics.areEqual(this.c, c1730280v1D.c) && Intrinsics.areEqual(this.d, c1730280v1D.d);
    }

    public final int hashCode() {
        ImActionInfo imActionInfo = this.a;
        int iHashCode = (imActionInfo == null ? 0 : imActionInfo.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.d;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionInfo:");
        sb.append(this.a);
        sb.append(", \nvisible: ");
        sb.append(this.c);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1730280v1D(ImActionInfo imActionInfo, String str) {
        this(imActionInfo, str, null, Boolean.FALSE);
    }

    public C1730280v1D(ImActionInfo imActionInfo, String str, Boolean bool, Boolean bool2) {
        this.a = imActionInfo;
        this.b = str;
        this.c = bool;
        this.d = bool2;
    }
}
