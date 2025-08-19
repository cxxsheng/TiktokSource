package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725070SPm {
    public final BottomBarMenu LIZ;
    public final List<C058X> LIZIZ;
    public final EditMode LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C725070SPm)) {
            return false;
        }
        C725070SPm c725070SPm = (C725070SPm) obj;
        return this.LIZ == c725070SPm.LIZ && Intrinsics.areEqual(this.LIZIZ, c725070SPm.LIZIZ) && this.LIZJ == c725070SPm.LIZJ && this.LIZLLL == c725070SPm.LIZLLL;
    }

    public final int hashCode() {
        BottomBarMenu bottomBarMenu = this.LIZ;
        int iHashCode = (bottomBarMenu == null ? 0 : bottomBarMenu.hashCode()) * 31;
        List<C058X> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        EditMode editMode = this.LIZJ;
        return ((iHashCode2 + (editMode != null ? editMode.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarStateV2(menu=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", editMode=");
        sb.append(this.LIZJ);
        sb.append(", visible=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C725070SPm(BottomBarMenu bottomBarMenu, List<C058X> list, EditMode editMode, boolean z) {
        this.LIZ = bottomBarMenu;
        this.LIZIZ = list;
        this.LIZJ = editMode;
        this.LIZLLL = z;
    }

    public static C725070SPm LIZ(C725070SPm c725070SPm, BottomBarMenu bottomBarMenu, List list, EditMode editMode, boolean z, int i) {
        if ((i & 1) != 0) {
            bottomBarMenu = c725070SPm.LIZ;
        }
        if ((i & 2) != 0) {
            list = c725070SPm.LIZIZ;
        }
        if ((i & 4) != 0) {
            editMode = c725070SPm.LIZJ;
        }
        if ((i & 8) != 0) {
            z = c725070SPm.LIZLLL;
        }
        c725070SPm.getClass();
        return new C725070SPm(bottomBarMenu, list, editMode, z);
    }
}
