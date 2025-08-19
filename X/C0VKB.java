package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VKB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKB {
    public int LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final List<String> LJ;
    public final Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VKB)) {
            return false;
        }
        C0VKB c0vkb = (C0VKB) obj;
        return this.LIZ == c0vkb.LIZ && Intrinsics.areEqual(this.LIZIZ, c0vkb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vkb.LIZJ) && this.LIZLLL == c0vkb.LIZLLL && Intrinsics.areEqual(this.LJ, c0vkb.LJ) && Intrinsics.areEqual(this.LJFF, c0vkb.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31;
        Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> function2 = this.LJFF;
        return iHashCode + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateSubAccountConfig(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", showMultiTrustUsersPage=");
        sb.append(this.LIZLLL);
        sb.append(", trustUserList=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VKB(String enterFrom, boolean z, List trustUserList, Function2 function2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(trustUserList, "trustUserList");
        this.LIZ = 0;
        this.LIZIZ = "";
        this.LIZJ = enterFrom;
        this.LIZLLL = z;
        this.LJ = trustUserList;
        this.LJFF = function2;
    }
}
