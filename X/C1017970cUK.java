package X;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cUK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017970cUK {
    public final long LIZ;
    public final Fragment LIZIZ;
    public final FrameLayout LIZJ;
    public final NearbyPageType LIZLLL;
    public final boolean LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final InterfaceC1017990cUM LJII;
    public final Function0<HashMap<String, String>> LJIIIIZZ;
    public final RelativeLayout.LayoutParams LJIIIZ;

    public C1017970cUK() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1017970cUK)) {
            return false;
        }
        C1017970cUK c1017970cUK = (C1017970cUK) obj;
        return this.LIZ == c1017970cUK.LIZ && Intrinsics.areEqual(this.LIZIZ, c1017970cUK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1017970cUK.LIZJ) && this.LIZLLL == c1017970cUK.LIZLLL && this.LJ == c1017970cUK.LJ && Intrinsics.areEqual(this.LJFF, c1017970cUK.LJFF) && Intrinsics.areEqual(this.LJI, c1017970cUK.LJI) && Intrinsics.areEqual(this.LJII, c1017970cUK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1017970cUK.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1017970cUK.LJIIIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Function0<Unit> function0 = this.LJFF;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.LJI;
        int iHashCode3 = (iHashCode2 + (function02 == null ? 0 : function02.hashCode())) * 31;
        InterfaceC1017990cUM interfaceC1017990cUM = this.LJII;
        int iHashCode4 = (iHashCode3 + (interfaceC1017990cUM == null ? 0 : interfaceC1017990cUM.hashCode())) * 31;
        Function0<HashMap<String, String>> function03 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (function03 == null ? 0 : function03.hashCode())) * 31;
        RelativeLayout.LayoutParams layoutParams = this.LJIIIZ;
        return iHashCode5 + (layoutParams != null ? layoutParams.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveWindowParams(roomId=");
        sb.append(this.LIZ);
        sb.append(", fragment=");
        sb.append(this.LIZIZ);
        sb.append(", rootView=");
        sb.append(this.LIZJ);
        sb.append(", pageType=");
        sb.append(this.LIZLLL);
        sb.append(", shouldMute=");
        sb.append(this.LJ);
        sb.append(", onClickListener=");
        sb.append(this.LJFF);
        sb.append(", onShowListener=");
        sb.append(this.LJI);
        sb.append(", liveWindowListener=");
        sb.append(this.LJII);
        sb.append(", mobParamProvider=");
        sb.append(this.LJIIIIZZ);
        sb.append(", layoutParams=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1017970cUK(long j, Fragment fragment, FrameLayout rootView, NearbyPageType pageType, boolean z, Function0 function0, InterfaceC1017990cUM interfaceC1017990cUM, Function0 function02, RelativeLayout.LayoutParams layoutParams, int i) {
        z = (i & 16) != 0 ? false : z;
        function0 = (i & 32) != 0 ? null : function0;
        interfaceC1017990cUM = (i & 128) != 0 ? null : interfaceC1017990cUM;
        function02 = (i & 256) != 0 ? null : function02;
        layoutParams = (i & 512) != 0 ? null : layoutParams;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = j;
        this.LIZIZ = fragment;
        this.LIZJ = rootView;
        this.LIZLLL = pageType;
        this.LJ = z;
        this.LJFF = function0;
        this.LJI = null;
        this.LJII = interfaceC1017990cUM;
        this.LJIIIIZZ = function02;
        this.LJIIIZ = layoutParams;
    }
}
