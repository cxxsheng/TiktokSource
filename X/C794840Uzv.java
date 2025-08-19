package X;

import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794840Uzv {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final ThirdPartyAuthInfo LIZLLL;
    public final Function1<C810080VjP, Unit> LJ;
    public final Function1<Throwable, Unit> LJFF;
    public final Function1<String, Unit> LJI;
    public final Function0<Unit> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794840Uzv)) {
            return false;
        }
        C794840Uzv c794840Uzv = (C794840Uzv) obj;
        return Intrinsics.areEqual(this.LIZ, c794840Uzv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c794840Uzv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c794840Uzv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c794840Uzv.LIZLLL) && Intrinsics.areEqual(this.LJ, c794840Uzv.LJ) && Intrinsics.areEqual(this.LJFF, c794840Uzv.LJFF) && Intrinsics.areEqual(this.LJI, c794840Uzv.LJI) && Intrinsics.areEqual(this.LJII, c794840Uzv.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        Function1<C810080VjP, Unit> function1 = this.LJ;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Throwable, Unit> function12 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<String, Unit> function13 = this.LJI;
        int iHashCode5 = (iHashCode4 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function0<Unit> function0 = this.LJII;
        return iHashCode5 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(profileKey=");
        sb.append(this.LIZ);
        sb.append(", platform=");
        sb.append(this.LIZIZ);
        sb.append(", extraInfo=");
        sb.append(this.LIZJ);
        sb.append(", info=");
        sb.append(this.LIZLLL);
        sb.append(", onLoginSuccess=");
        sb.append(this.LJ);
        sb.append(", onLoginFailure=");
        sb.append(this.LJFF);
        sb.append(", onBindError=");
        sb.append(this.LJI);
        sb.append(", onComplete=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C794840Uzv(String profileKey, String platform, Map<String, String> map, ThirdPartyAuthInfo info, Function1<? super C810080VjP, Unit> function1, Function1<? super Throwable, Unit> function12, Function1<? super String, Unit> function13, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = profileKey;
        this.LIZIZ = platform;
        this.LIZJ = map;
        this.LIZLLL = info;
        this.LJ = function1;
        this.LJFF = function12;
        this.LJI = function13;
        this.LJII = function0;
    }
}
