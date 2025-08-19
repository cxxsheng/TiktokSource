package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323531FqW implements InterfaceC2383809Fp {
    public final LynxInfo a;
    public final C2322951Fpa b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2323531FqW)) {
            return false;
        }
        C2323531FqW c2323531FqW = (C2323531FqW) obj;
        return Intrinsics.areEqual(this.a, c2323531FqW.a) && Intrinsics.areEqual(this.b, c2323531FqW.b);
    }

    public final int hashCode() {
        LynxInfo lynxInfo = this.a;
        int iHashCode = (lynxInfo == null ? 0 : lynxInfo.hashCode()) * 31;
        C2322951Fpa c2322951Fpa = this.b;
        return iHashCode + (c2322951Fpa != null ? c2322951Fpa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendAnnieXInfo(lynxInfo=");
        sb.append(this.a);
        sb.append(", preserveData=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2323531FqW(LynxInfo lynxInfo) {
        this.a = lynxInfo;
    }
}
