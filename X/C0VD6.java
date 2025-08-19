package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VD6, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VD6 implements C0V3H {
    public final C0VDR LIZ;
    public final List<IntegratedUser> LIZIZ;
    public final Pair<Integer, String> LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VD6)) {
            return false;
        }
        C0VD6 c0vd6 = (C0VD6) obj;
        return Intrinsics.areEqual(this.LIZ, c0vd6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vd6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vd6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vd6.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<IntegratedUser> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Pair<Integer, String> pair = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (pair == null ? 0 : pair.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountMultiUserUIState(multiUserViewHolderConfig=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", loginAnimState=");
        sb.append(this.LIZJ);
        sb.append(", loginBtnEnabled=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0VD6(C0VDR c0vdr, List list, int i) {
        this(c0vdr, (i & 2) != 0 ? null : list, null, null);
    }

    public C0VD6(C0VDR multiUserViewHolderConfig, List<IntegratedUser> list, Pair<Integer, String> pair, Boolean bool) {
        Intrinsics.checkNotNullParameter(multiUserViewHolderConfig, "multiUserViewHolderConfig");
        this.LIZ = multiUserViewHolderConfig;
        this.LIZIZ = list;
        this.LIZJ = pair;
        this.LIZLLL = bool;
    }

    public static C0VD6 LIZ(C0VD6 c0vd6, Pair pair, Boolean bool, int i) {
        C0VDR multiUserViewHolderConfig;
        List<IntegratedUser> list = null;
        if ((i & 1) != 0) {
            multiUserViewHolderConfig = c0vd6.LIZ;
        } else {
            multiUserViewHolderConfig = null;
        }
        if ((i & 2) != 0) {
            list = c0vd6.LIZIZ;
        }
        if ((i & 4) != 0) {
            pair = c0vd6.LIZJ;
        }
        if ((i & 8) != 0) {
            bool = c0vd6.LIZLLL;
        }
        c0vd6.getClass();
        Intrinsics.checkNotNullParameter(multiUserViewHolderConfig, "multiUserViewHolderConfig");
        return new C0VD6(multiUserViewHolderConfig, list, pair, bool);
    }
}
