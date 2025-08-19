package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxConfig;
import com.lynx.tasm.LynxViewBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19831912bq {
    public final LynxViewBuilder LIZ;
    public final C19831712bo LIZIZ;
    public final boolean LIZJ;
    public final JSONObject LIZLLL;
    public final boolean LJ;

    public C19831912bq() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19831912bq)) {
            return false;
        }
        C19831912bq c19831912bq = (C19831912bq) obj;
        return Intrinsics.areEqual(this.LIZ, c19831912bq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19831912bq.LIZIZ) && Intrinsics.areEqual((Object) null, (Object) null) && this.LIZJ == c19831912bq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19831912bq.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31 * 31;
        boolean z = this.LIZJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((iHashCode + i) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLynxInitParams(lynxViewBuilder=");
        sb.append(this.LIZ);
        sb.append(", bdLynxInfo=");
        sb.append(this.LIZIZ);
        sb.append(", resLoader=");
        sb.append((Object) null);
        sb.append(", useDefaultClient=");
        sb.append(this.LIZJ);
        sb.append(", globalProps=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19831912bq(int i) {
        LynxViewBuilder lynxViewBuilder = new LynxViewBuilder();
        C19831712bo c19831712bo = new C19831712bo(0);
        JSONObject jSONObject = new JSONObject();
        this.LIZ = lynxViewBuilder;
        this.LIZIZ = c19831712bo;
        this.LIZJ = true;
        this.LIZLLL = jSONObject;
        this.LJ = ((InterfaceC19830812bf) BDLynxConfig.LIZ.getValue()).LJ();
    }
}
