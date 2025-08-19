package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZP0, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZP0 {
    public final C903240ZOt LIZ;
    public final Function1<C21030917Bo, Unit> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final IRoom LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final LiveMode LJIIJJI;
    public final Context LJIIL;
    public C17EW LJIILIIL;
    public final C903230ZOs LJIILJJIL;

    public C0ZP0() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZP0)) {
            return false;
        }
        C0ZP0 c0zp0 = (C0ZP0) obj;
        return Intrinsics.areEqual(this.LIZ, c0zp0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zp0.LIZIZ) && this.LIZJ == c0zp0.LIZJ && this.LIZLLL == c0zp0.LIZLLL && this.LJ == c0zp0.LJ && Intrinsics.areEqual(this.LJFF, c0zp0.LJFF) && this.LJI == c0zp0.LJI && this.LJII == c0zp0.LJII && this.LJIIIIZZ == c0zp0.LJIIIIZZ && this.LJIIIZ == c0zp0.LJIIIZ && this.LJIIJ == c0zp0.LJIIJ && this.LJIIJJI == c0zp0.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c0zp0.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0zp0.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0zp0.LJIILJJIL);
    }

    public final int hashCode() {
        C903240ZOt c903240ZOt = this.LIZ;
        int iHashCode = (c903240ZOt == null ? 0 : c903240ZOt.hashCode()) * 31;
        Function1<C21030917Bo, Unit> function1 = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        IRoom iRoom = this.LJFF;
        int iHashCode3 = (((((((((((((iHashCode2 + (iRoom == null ? 0 : iRoom.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31;
        Context context = this.LJIIL;
        int iHashCode4 = (iHashCode3 + (context == null ? 0 : context.hashCode())) * 31;
        C17EW c17ew = this.LJIILIIL;
        int iHashCode5 = (iHashCode4 + (c17ew == null ? 0 : c17ew.hashCode())) * 31;
        C903230ZOs c903230ZOs = this.LJIILJJIL;
        return iHashCode5 + (c903230ZOs != null ? c903230ZOs.hashCode() : 0);
    }

    public final String toString() {
        return "RevenuePlayerLayoutContextExternal(extraLayoutData=" + this.LIZ + ", feedPlayerEvent=" + this.LIZIZ + ", isPad=" + this.LIZJ + ", isFoldScreenFullType=" + this.LIZLLL + ", isPortrait=" + this.LJ + ", room=" + this.LJFF + ", isPreview=" + this.LJI + ", containerWidth=" + this.LJII + ", containerHeight=" + this.LJIIIIZZ + ", videoWidth=" + this.LJIIIZ + ", videoHeight=" + this.LJIIJ + ", streamType=" + this.LJIIJJI + ", activityContext=" + this.LJIIL + ", extraRenderControoler=" + this.LJIILIIL + ", bottomSizeInfo=" + this.LJIILJJIL + ')';
    }

    public C0ZP0(C903240ZOt c903240ZOt, Function1 function1, boolean z, boolean z2, boolean z3, IRoom iRoom, boolean z4, int i, int i2, int i3, int i4, LiveMode streamType, Context context, C903230ZOs c903230ZOs, int i5) {
        C903230ZOs c903230ZOs2 = c903230ZOs;
        Context context2 = (i5 & 4096) != 0 ? null : context;
        c903230ZOs2 = (i5 & 16384) != 0 ? null : c903230ZOs2;
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        this.LIZ = c903240ZOt;
        this.LIZIZ = function1;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = iRoom;
        this.LJI = z4;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LJIIJ = i4;
        this.LJIIJJI = streamType;
        this.LJIIL = context2;
        this.LJIILIIL = null;
        this.LJIILJJIL = c903230ZOs2;
    }
}
