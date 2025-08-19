package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthErrorCode;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthMode;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthSuccessCode;
import com.bytedance.sdk.xbridge.cn.auth.bean.FeAuthConfigSource;
import com.bytedance.sdk.xbridge.cn.auth.bean.TokenAuthMode;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520960pZb {
    public boolean LIZ;
    public final boolean LIZIZ;
    public String LIZJ;
    public AuthErrorCode LIZLLL;
    public AuthSuccessCode LJ;
    public boolean LJFF;
    public int LJI;
    public AuthBridgeAccess LJII;
    public FeAuthConfigSource LJIIIIZZ;
    public AuthBridgeAccess LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public AuthMode LJIIL;
    public TokenAuthMode LJIILIIL;
    public JSONObject LJIILJJIL;
    public Boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1520960pZb)) {
            return false;
        }
        C1520960pZb c1520960pZb = (C1520960pZb) obj;
        return this.LIZ == c1520960pZb.LIZ && this.LIZIZ == c1520960pZb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1520960pZb.LIZJ) && this.LIZLLL == c1520960pZb.LIZLLL && this.LJ == c1520960pZb.LJ && this.LJFF == c1520960pZb.LJFF;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        AuthErrorCode authErrorCode = this.LIZLLL;
        int iHashCode2 = (iHashCode + (authErrorCode == null ? 0 : authErrorCode.hashCode())) * 31;
        AuthSuccessCode authSuccessCode = this.LJ;
        return ((iHashCode2 + (authSuccessCode != null ? authSuccessCode.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthResult(passed=");
        sb.append(this.LIZ);
        sb.append(", interrupt=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(", successCode=");
        sb.append(this.LJ);
        sb.append(", needReport=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        AuthErrorCode authErrorCode = this.LIZLLL;
        if (authErrorCode != null) {
            return authErrorCode.getCode();
        }
        AuthSuccessCode authSuccessCode = this.LJ;
        if (authSuccessCode == null) {
            authSuccessCode = AuthSuccessCode.UN_SET;
        }
        return authSuccessCode.getCode();
    }

    public final String LIZIZ() {
        String msg;
        String msg2;
        String str = this.LIZJ;
        AuthErrorCode authErrorCode = this.LIZLLL;
        AuthSuccessCode authSuccessCode = this.LJ;
        if (str == null) {
            if (authErrorCode == null || (msg2 = authErrorCode.getMsg()) == null) {
                if (authSuccessCode == null || (msg = authSuccessCode.getMsg()) == null) {
                    return "";
                }
                return msg;
            }
            return msg2;
        }
        return str;
    }

    public C1520960pZb(boolean z, boolean z2, String str, AuthErrorCode authErrorCode, AuthSuccessCode authSuccessCode, int i) {
        z2 = (i & 2) != 0 ? false : z2;
        str = (i & 4) != 0 ? null : str;
        authErrorCode = (i & 8) != 0 ? null : authErrorCode;
        authSuccessCode = (i & 16) != 0 ? null : authSuccessCode;
        boolean z3 = (i & 32) != 0;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = authErrorCode;
        this.LJ = authSuccessCode;
        this.LJFF = z3;
        this.LJI = -1;
        this.LJIIIIZZ = FeAuthConfigSource.UN_KNOWN;
        this.LJIILIIL = TokenAuthMode.UNSET;
    }
}
