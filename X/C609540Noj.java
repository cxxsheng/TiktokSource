package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Noj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609540Noj {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final FrameLayout LIZJ;
    public final WindowV3LiveRoomVO LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609540Noj)) {
            return false;
        }
        C609540Noj c609540Noj = (C609540Noj) obj;
        return Intrinsics.areEqual(this.LIZ, c609540Noj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609540Noj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609540Noj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c609540Noj.LIZLLL) && Intrinsics.areEqual(this.LJ, c609540Noj.LJ) && Intrinsics.areEqual(this.LJFF, c609540Noj.LJFF) && Intrinsics.areEqual(this.LJI, c609540Noj.LJI) && this.LJII == c609540Noj.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c609540Noj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c609540Noj.LJIIIZ) && this.LJIIJ == c609540Noj.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        FrameLayout frameLayout = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (frameLayout == null ? 0 : frameLayout.hashCode())) * 31;
        WindowV3LiveRoomVO windowV3LiveRoomVO = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (windowV3LiveRoomVO == null ? 0 : windowV3LiveRoomVO.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJII) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        return ((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "WindowFloatLiveContext(context=" + this.LIZ + ", fragment=" + this.LIZIZ + ", frameLayout=" + this.LIZJ + ", liveInfo=" + this.LIZLLL + ", passThroughLogData=" + this.LJ + ", ecomSceneId=" + this.LJFF + ", searchParam=" + this.LJI + ", floatBottomMargin=" + this.LJII + ", shopId=" + this.LJIIIIZZ + ", authorId=" + this.LJIIIZ + ", forceNotSharedLiveClient=" + this.LJIIJ + ')';
    }

    public C609540Noj(Context context, Fragment fragment, FrameLayout frameLayout, WindowV3LiveRoomVO windowV3LiveRoomVO, String str, String str2, String str3, int i, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = frameLayout;
        this.LIZLLL = windowV3LiveRoomVO;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = i;
        this.LJIIIIZZ = null;
        this.LJIIIZ = str4;
        this.LJIIJ = false;
    }
}
