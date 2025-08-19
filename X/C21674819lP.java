package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19lP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21674819lP {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21674819lP) {
            return CheckNpe.checkEqual(((C21674819lP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageHolder$PageInfo:%s,%s,%s", LIZIZ());
    }

    public final String LIZJ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pid", this.LIZ);
        jSONObject.put("pName", this.LIZIZ);
        jSONObject.put("sdkPageId", this.LIZJ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void LIZ(JSONObject target) {
        Intrinsics.checkNotNullParameter(target, "target");
        target.putOpt("__pid", this.LIZ);
        target.putOpt("__pname", this.LIZIZ);
        target.putOpt("__sdk_pid", this.LIZJ);
    }

    public C21674819lP(String pid, String pName, String sdkPageId) {
        Intrinsics.checkNotNullParameter(pid, "pid");
        Intrinsics.checkNotNullParameter(pName, "pName");
        Intrinsics.checkNotNullParameter(sdkPageId, "sdkPageId");
        this.LIZ = pid;
        this.LIZIZ = pName;
        this.LIZJ = sdkPageId;
    }
}
