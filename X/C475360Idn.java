package X;

import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Idn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475360Idn implements ErrorCode {
    public final SensitiveErrorCode a;
    public final String b;
    public final List<String> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C475360Idn)) {
            return false;
        }
        C475360Idn c475360Idn = (C475360Idn) obj;
        return this.a == c475360Idn.a && Intrinsics.areEqual(this.b, c475360Idn.b) && Intrinsics.areEqual(this.c, c475360Idn.c);
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final int getLoadErrorCode() {
        return -1;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getLoadFailedTypeName() {
        return "";
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final int getMonitorStatus() {
        return -1;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getCode() {
        return this.a.toString();
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getDesc() {
        return this.a.name();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SensitiveError: {");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C475360Idn(SensitiveErrorCode code, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.a = code;
        this.b = str;
        this.c = list;
    }
}
