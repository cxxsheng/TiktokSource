package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZV {
    public final List<C769110TzW> LIZ;
    public final UIEvent<C769110TzW> LIZIZ;
    public final UIEvent<C0QSO> LIZJ;
    public final UIEvent<Unit> LIZLLL;
    public final C0QZW LJ;
    public final C0QZX LJFF;
    public final UIEvent<Boolean> LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final ToolsSeekBarState.Action LJIIJ;

    public C0QZV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QZV)) {
            return false;
        }
        C0QZV c0qzv = (C0QZV) obj;
        return Intrinsics.areEqual(this.LIZ, c0qzv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0qzv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0qzv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0qzv.LIZLLL) && Intrinsics.areEqual(this.LJ, c0qzv.LJ) && Intrinsics.areEqual(this.LJFF, c0qzv.LJFF) && Intrinsics.areEqual(this.LJI, c0qzv.LJI) && this.LJII == c0qzv.LJII && this.LJIIIIZZ == c0qzv.LJIIIIZZ && this.LJIIIZ == c0qzv.LJIIIZ && this.LJIIJ == c0qzv.LJIIJ;
    }

    public final int hashCode() {
        List<C769110TzW> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        UIEvent<C769110TzW> uIEvent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<C0QSO> uIEvent2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Unit> uIEvent3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        C0QZW c0qzw = this.LJ;
        int iHashCode5 = (iHashCode4 + (c0qzw == null ? 0 : c0qzw.hashCode())) * 31;
        C0QZX c0qzx = this.LJFF;
        return ((((((((((iHashCode5 + (c0qzx != null ? c0qzx.hashCode() : 0)) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "SlotEditState(editInfo=" + this.LIZ + ", updateItem=" + this.LIZIZ + ", updatePlayStatus=" + this.LIZJ + ", hideFunction=" + this.LIZLLL + ", slotEditConfig=" + this.LJ + ", slotEditBottomTabConfig=" + this.LJFF + ", enableEdit=" + this.LJI + ", isPlay=" + this.LJII + ", currentTime=" + this.LJIIIIZZ + ", totalTime=" + this.LJIIIZ + ", progressAction=" + this.LJIIJ + ')';
    }

    public /* synthetic */ C0QZV(int i) {
        this(null, null, null, null, new C0QZW(CollectionsKt__CollectionsKt.emptyList()), new C0QZX(null), new UIEvent(Boolean.TRUE), true, 0, 0, ToolsSeekBarState.Action.VIDEO_CHANGE);
    }

    public C0QZV(List<C769110TzW> list, UIEvent<C769110TzW> uIEvent, UIEvent<C0QSO> uIEvent2, UIEvent<Unit> uIEvent3, C0QZW c0qzw, C0QZX c0qzx, UIEvent<Boolean> enableEdit, boolean z, int i, int i2, ToolsSeekBarState.Action progressAction) {
        Intrinsics.checkNotNullParameter(enableEdit, "enableEdit");
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        this.LIZ = list;
        this.LIZIZ = uIEvent;
        this.LIZJ = uIEvent2;
        this.LIZLLL = uIEvent3;
        this.LJ = c0qzw;
        this.LJFF = c0qzx;
        this.LJI = enableEdit;
        this.LJII = z;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = progressAction;
    }

    public static C0QZV LIZ(C0QZV c0qzv, List list, UIEvent uIEvent, UIEvent uIEvent2, C0QZW c0qzw, C0QZX c0qzx, UIEvent uIEvent3, boolean z, int i, int i2, ToolsSeekBarState.Action action, int i3) {
        UIEvent<C769110TzW> uIEvent4;
        ToolsSeekBarState.Action progressAction = action;
        int i4 = i2;
        int i5 = i;
        boolean z2 = z;
        UIEvent enableEdit = uIEvent3;
        C0QZX c0qzx2 = c0qzx;
        C0QZW c0qzw2 = c0qzw;
        UIEvent uIEvent5 = uIEvent2;
        UIEvent uIEvent6 = uIEvent;
        List list2 = list;
        if ((i3 & 1) != 0) {
            list2 = c0qzv.LIZ;
        }
        if ((i3 & 2) != 0) {
            uIEvent4 = c0qzv.LIZIZ;
        } else {
            uIEvent4 = null;
        }
        if ((i3 & 4) != 0) {
            uIEvent6 = c0qzv.LIZJ;
        }
        if ((i3 & 8) != 0) {
            uIEvent5 = c0qzv.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            c0qzw2 = c0qzv.LJ;
        }
        if ((i3 & 32) != 0) {
            c0qzx2 = c0qzv.LJFF;
        }
        if ((i3 & 64) != 0) {
            enableEdit = c0qzv.LJI;
        }
        if ((i3 & 128) != 0) {
            z2 = c0qzv.LJII;
        }
        if ((i3 & 256) != 0) {
            i5 = c0qzv.LJIIIIZZ;
        }
        if ((i3 & 512) != 0) {
            i4 = c0qzv.LJIIIZ;
        }
        if ((i3 & 1024) != 0) {
            progressAction = c0qzv.LJIIJ;
        }
        c0qzv.getClass();
        Intrinsics.checkNotNullParameter(enableEdit, "enableEdit");
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        return new C0QZV(list2, uIEvent4, uIEvent6, uIEvent5, c0qzw2, c0qzx2, enableEdit, z2, i5, i4, progressAction);
    }
}
