package X;

import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthConfigType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522340pbp {
    public final String LIZ;
    public final AuthBridgeAccess LIZIZ;
    public final JSONObject LIZJ;
    public String LIZLLL;
    public AuthConfigType LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522340pbp) {
            return CheckNpe.checkEqual(((C1522340pbp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BridgeInfo:%s,%s,%s", LIZ());
    }

    public C1522340pbp(String bridgeName, AuthBridgeAccess auth, JSONObject params) {
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = bridgeName;
        this.LIZIZ = auth;
        this.LIZJ = params;
        this.LJ = AuthConfigType.UNKNOWN;
    }
}
