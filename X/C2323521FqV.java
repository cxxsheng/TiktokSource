package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323521FqV implements InterfaceC2383809Fp {
    public final LynxInfo a;
    public C2322951Fpa b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2323521FqV)) {
            return false;
        }
        C2323521FqV c2323521FqV = (C2323521FqV) obj;
        return Intrinsics.areEqual(this.a, c2323521FqV.a) && Intrinsics.areEqual(this.b, c2323521FqV.b);
    }

    public final int hashCode() {
        LynxInfo lynxInfo = this.a;
        int iHashCode = (lynxInfo == null ? 0 : lynxInfo.hashCode()) * 31;
        C2322951Fpa c2322951Fpa = this.b;
        return iHashCode + (c2322951Fpa != null ? c2322951Fpa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendHunterInfo(lynxInfo=");
        sb.append(this.a);
        sb.append(", preserveData=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2323521FqV(LynxInfo lynxInfo) {
        this.a = lynxInfo;
    }
}
