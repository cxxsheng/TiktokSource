package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255821DAz {
    public final PermissionPanelParams LIZ;
    public final C1DAR LIZIZ;
    public InterfaceC2255831DBa LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Integer LJ;
    public final List<? extends User> LJFF;
    public final List<String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2255821DAz)) {
            return false;
        }
        C2255821DAz c2255821DAz = (C2255821DAz) obj;
        return Intrinsics.areEqual(this.LIZ, c2255821DAz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2255821DAz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2255821DAz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2255821DAz.LIZLLL) && Intrinsics.areEqual(this.LJ, c2255821DAz.LJ) && Intrinsics.areEqual(this.LJFF, c2255821DAz.LJFF) && Intrinsics.areEqual(this.LJI, c2255821DAz.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC2255831DBa interfaceC2255831DBa = this.LIZJ;
        int iHashCode2 = (iHashCode + (interfaceC2255831DBa == null ? 0 : interfaceC2255831DBa.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Integer num = this.LJ;
        return ((((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptorParams(panelParams=");
        sb.append(this.LIZ);
        sb.append(", itemParams=");
        sb.append(this.LIZIZ);
        sb.append(", itemAction=");
        sb.append(this.LIZJ);
        sb.append(", itemOnClick=");
        sb.append(this.LIZLLL);
        sb.append(", selectedPermission=");
        sb.append(this.LJ);
        sb.append(", userList=");
        sb.append(this.LJFF);
        sb.append(", uidList=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2255821DAz(PermissionPanelParams permissionPanelParams, C1DAR c1dar, InterfaceC2255831DBa interfaceC2255831DBa, Integer num, List list, int i) {
        this(permissionPanelParams, c1dar, (i & 4) != 0 ? null : interfaceC2255831DBa, null, (i & 16) != 0 ? null : num, (i & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i & 64) != 0 ? CollectionsKt__CollectionsKt.emptyList() : null);
    }

    public C2255821DAz(PermissionPanelParams panelParams, C1DAR itemParams, InterfaceC2255831DBa interfaceC2255831DBa, Function0<Unit> function0, Integer num, List<? extends User> userList, List<String> uidList) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Intrinsics.checkNotNullParameter(itemParams, "itemParams");
        Intrinsics.checkNotNullParameter(userList, "userList");
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        this.LIZ = panelParams;
        this.LIZIZ = itemParams;
        this.LIZJ = interfaceC2255831DBa;
        this.LIZLLL = function0;
        this.LJ = num;
        this.LJFF = userList;
        this.LJI = uidList;
    }
}
