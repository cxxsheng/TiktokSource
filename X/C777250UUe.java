package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.profile.ProfileHeaderLoggerUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777250UUe {
    public final ProfileHeaderLoggerUtil.EntranceFunctionType LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777250UUe)) {
            return false;
        }
        C777250UUe c777250UUe = (C777250UUe) obj;
        return this.LIZ == c777250UUe.LIZ && Intrinsics.areEqual(this.LIZIZ, c777250UUe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777250UUe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777250UUe.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicEntranceParams(function=");
        sb.append(this.LIZ);
        sb.append(", lunaIconShowCount=");
        sb.append(this.LIZIZ);
        sb.append(", subContent=");
        sb.append(this.LIZJ);
        sb.append(", isEnterMini=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777250UUe(ProfileHeaderLoggerUtil.EntranceFunctionType function, Integer num, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = bool;
    }
}
