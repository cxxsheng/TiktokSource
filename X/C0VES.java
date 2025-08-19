package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VES, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VES {
    public final String LIZ = "account_login_loading_lottie.json";
    public final Integer LIZIZ = null;
    public final boolean LIZJ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VES)) {
            return false;
        }
        C0VES c0ves = (C0VES) obj;
        return Intrinsics.areEqual(this.LIZ, c0ves.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ves.LIZIZ) && this.LIZJ == c0ves.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginCustomUIResources(loginBtnLoadingLottieFileName=");
        sb.append(this.LIZ);
        sb.append(", loginBtnBgAnimStyle=");
        sb.append(this.LIZIZ);
        sb.append(", needCustomLoginBtnOnDialog=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
