package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZO {
    public final C0QSQ LIZ;
    public final UIEvent<C0QSP> LIZIZ;
    public final UIEvent<C0QSO> LIZJ;
    public final UIEvent<Boolean> LIZLLL;
    public final UIEvent<Boolean> LJ;

    public C0QZO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QZO)) {
            return false;
        }
        C0QZO c0qzo = (C0QZO) obj;
        return Intrinsics.areEqual(this.LIZ, c0qzo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0qzo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0qzo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0qzo.LIZLLL) && Intrinsics.areEqual(this.LJ, c0qzo.LJ);
    }

    public final int hashCode() {
        C0QSQ c0qsq = this.LIZ;
        int iHashCode = (c0qsq == null ? 0 : c0qsq.hashCode()) * 31;
        UIEvent<C0QSP> uIEvent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<C0QSO> uIEvent2 = this.LIZJ;
        return ((((iHashCode2 + (uIEvent2 != null ? uIEvent2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateEditState(editInfo=");
        sb.append(this.LIZ);
        sb.append(", updateItem=");
        sb.append(this.LIZIZ);
        sb.append(", updatePlayStatus=");
        sb.append(this.LIZJ);
        sb.append(", showOrHidePanel=");
        sb.append(this.LIZLLL);
        sb.append(", enableEdit=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0QZO(int i) {
        this(null, null, null, new UIEvent(Boolean.FALSE), new UIEvent(Boolean.TRUE));
    }

    public C0QZO(C0QSQ c0qsq, UIEvent<C0QSP> uIEvent, UIEvent<C0QSO> uIEvent2, UIEvent<Boolean> showOrHidePanel, UIEvent<Boolean> enableEdit) {
        Intrinsics.checkNotNullParameter(showOrHidePanel, "showOrHidePanel");
        Intrinsics.checkNotNullParameter(enableEdit, "enableEdit");
        this.LIZ = c0qsq;
        this.LIZIZ = uIEvent;
        this.LIZJ = uIEvent2;
        this.LIZLLL = showOrHidePanel;
        this.LJ = enableEdit;
    }

    public static C0QZO LIZ(C0QZO c0qzo, C0QSQ c0qsq, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, int i) {
        UIEvent enableEdit = uIEvent4;
        UIEvent showOrHidePanel = uIEvent3;
        UIEvent uIEvent5 = uIEvent2;
        UIEvent uIEvent6 = uIEvent;
        C0QSQ c0qsq2 = c0qsq;
        if ((i & 1) != 0) {
            c0qsq2 = c0qzo.LIZ;
        }
        if ((i & 2) != 0) {
            uIEvent6 = c0qzo.LIZIZ;
        }
        if ((i & 4) != 0) {
            uIEvent5 = c0qzo.LIZJ;
        }
        if ((i & 8) != 0) {
            showOrHidePanel = c0qzo.LIZLLL;
        }
        if ((i & 16) != 0) {
            enableEdit = c0qzo.LJ;
        }
        c0qzo.getClass();
        Intrinsics.checkNotNullParameter(showOrHidePanel, "showOrHidePanel");
        Intrinsics.checkNotNullParameter(enableEdit, "enableEdit");
        return new C0QZO(c0qsq2, uIEvent6, uIEvent5, showOrHidePanel, enableEdit);
    }
}
