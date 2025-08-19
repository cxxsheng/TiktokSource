package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16p5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20933216p5 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final MultiChannelInfo LIZLLL;

    public C20933216p5() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20933216p5)) {
            return false;
        }
        C20933216p5 c20933216p5 = (C20933216p5) obj;
        return this.LIZ == c20933216p5.LIZ && this.LIZIZ == c20933216p5.LIZIZ && this.LIZJ == c20933216p5.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20933216p5.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        MultiChannelInfo multiChannelInfo = this.LIZLLL;
        return i + (multiChannelInfo == null ? 0 : multiChannelInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartEngineParams(needPushStream=");
        sb.append(this.LIZ);
        sb.append(", enableAllRemoteRender=");
        sb.append(this.LIZIZ);
        sb.append(", startForwardStream=");
        sb.append(this.LIZJ);
        sb.append(", multiChannelInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20933216p5(MultiChannelInfo multiChannelInfo, int i) {
        boolean z;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = (i & 4) != 0;
        multiChannelInfo = (i & 8) != 0 ? null : multiChannelInfo;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = multiChannelInfo;
    }
}
