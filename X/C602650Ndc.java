package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ndc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602650Ndc {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final FrameLayout LIZJ;
    public final StoreV3LiveRoomVO LIZLLL;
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
        if (!(obj instanceof C602650Ndc)) {
            return false;
        }
        C602650Ndc c602650Ndc = (C602650Ndc) obj;
        return Intrinsics.areEqual(this.LIZ, c602650Ndc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c602650Ndc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c602650Ndc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c602650Ndc.LIZLLL) && Intrinsics.areEqual(this.LJ, c602650Ndc.LJ) && Intrinsics.areEqual(this.LJFF, c602650Ndc.LJFF) && Intrinsics.areEqual(this.LJI, c602650Ndc.LJI) && this.LJII == c602650Ndc.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c602650Ndc.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c602650Ndc.LJIIIZ) && this.LJIIJ == c602650Ndc.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        FrameLayout frameLayout = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (frameLayout == null ? 0 : frameLayout.hashCode())) * 31;
        StoreV3LiveRoomVO storeV3LiveRoomVO = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (storeV3LiveRoomVO == null ? 0 : storeV3LiveRoomVO.hashCode())) * 31;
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
        return "FloatLiveContext(context=" + this.LIZ + ", fragment=" + this.LIZIZ + ", frameLayout=" + this.LIZJ + ", liveInfo=" + this.LIZLLL + ", passThroughLogData=" + this.LJ + ", ecomSceneId=" + this.LJFF + ", searchParam=" + this.LJI + ", floatBottomMargin=" + this.LJII + ", shopId=" + this.LJIIIIZZ + ", authorId=" + this.LJIIIZ + ", forceNotSharedLiveClient=" + this.LJIIJ + ')';
    }

    public C602650Ndc(Context context, DialogFragment dialogFragment, FrameLayout frameLayout, StoreV3LiveRoomVO storeV3LiveRoomVO, String str, String str2, int i, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = dialogFragment;
        this.LIZJ = frameLayout;
        this.LIZLLL = storeV3LiveRoomVO;
        this.LJ = str;
        this.LJFF = "1003";
        this.LJI = str2;
        this.LJII = i;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = null;
        this.LJIIJ = false;
    }
}
