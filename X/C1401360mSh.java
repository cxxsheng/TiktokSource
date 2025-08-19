package X;

import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401360mSh {
    public final String LIZ;
    public final ScaleType LIZIZ;
    public final String LIZJ;
    public final Aweme LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final InterfaceC1390605Pp LJI;
    public final InterfaceC1390705Pq LJII;
    public final Function1<? super String, Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final String LJIIL;

    public C1401360mSh() {
        this(null, null, null, null, null, null, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1401360mSh)) {
            return false;
        }
        C1401360mSh c1401360mSh = (C1401360mSh) obj;
        return Intrinsics.areEqual(this.LIZ, c1401360mSh.LIZ) && this.LIZIZ == c1401360mSh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1401360mSh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1401360mSh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1401360mSh.LJ) && Intrinsics.areEqual(this.LJFF, c1401360mSh.LJFF) && Intrinsics.areEqual(this.LJI, c1401360mSh.LJI) && Intrinsics.areEqual(this.LJII, c1401360mSh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1401360mSh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1401360mSh.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1401360mSh.LJIIJ) && this.LJIIJJI == c1401360mSh.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1401360mSh.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        InterfaceC1390605Pp interfaceC1390605Pp = this.LJI;
        int iHashCode6 = (iHashCode5 + (interfaceC1390605Pp == null ? 0 : interfaceC1390605Pp.hashCode())) * 31;
        InterfaceC1390705Pq interfaceC1390705Pq = this.LJII;
        int iHashCode7 = (iHashCode6 + (interfaceC1390705Pq == null ? 0 : interfaceC1390705Pq.hashCode())) * 31;
        Function1<? super String, Unit> function1 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode10 = (((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        String str6 = this.LJIIL;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "GaussianBlurParams(enterFrom=" + this.LIZ + ", actualImageScaleType=" + this.LIZIZ + ", gaussianBlurUrl=" + this.LIZJ + ", aweme=" + this.LIZLLL + ", guideText=" + this.LJ + ", subGuideText=" + this.LJFF + ", notSeeHimCallBack=" + this.LJI + ", passCfCallBack=" + this.LJII + ", clickUserCallBack=" + this.LJIIIIZZ + ", shootButtonCallback=" + this.LJIIIZ + ", sceneType=" + this.LJIIJ + ", gaussianByLocal=" + this.LJIIJJI + ", shootBtnText=" + this.LJIIL + ')';
    }

    public C1401360mSh(String str, String str2, Aweme aweme, InterfaceC1390605Pp interfaceC1390605Pp, InterfaceC1390705Pq interfaceC1390705Pq, Function1 function1, int i) {
        ScaleType actualImageScaleType;
        String str3;
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            actualImageScaleType = ScaleType.CENTER_CROP;
        } else {
            actualImageScaleType = null;
        }
        str2 = (i & 4) != 0 ? null : str2;
        aweme = (i & 8) != 0 ? null : aweme;
        interfaceC1390605Pp = (i & 64) != 0 ? null : interfaceC1390605Pp;
        interfaceC1390705Pq = (i & 128) != 0 ? null : interfaceC1390705Pq;
        function1 = (i & 256) != 0 ? null : function1;
        if ((i & 1024) != 0) {
            str3 = "reverse_close_friends";
        } else {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(actualImageScaleType, "actualImageScaleType");
        this.LIZ = str;
        this.LIZIZ = actualImageScaleType;
        this.LIZJ = str2;
        this.LIZLLL = aweme;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = interfaceC1390605Pp;
        this.LJII = interfaceC1390705Pq;
        this.LJIIIIZZ = function1;
        this.LJIIIZ = null;
        this.LJIIJ = str3;
        this.LJIIJJI = false;
        this.LJIIL = null;
    }
}
