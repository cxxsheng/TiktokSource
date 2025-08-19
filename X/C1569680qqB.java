package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569680qqB {
    public final Activity LIZ;
    public final Bundle LIZIZ;
    public final Function0<ViewGroup> LIZJ;
    public final C1569520qpv LIZLLL;
    public final Runnable LJ;
    public final Runnable LJFF;
    public final boolean LJI;
    public final FragmentManager LJII;
    public final C1569690qqC LJIIIIZZ;
    public final InterfaceC1553110qPS LJIIIZ;

    public C1569680qqB() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569680qqB)) {
            return false;
        }
        C1569680qqB c1569680qqB = (C1569680qqB) obj;
        return Intrinsics.areEqual(this.LIZ, c1569680qqB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1569680qqB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1569680qqB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1569680qqB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1569680qqB.LJ) && Intrinsics.areEqual(this.LJFF, c1569680qqB.LJFF) && this.LJI == c1569680qqB.LJI && Intrinsics.areEqual(this.LJII, c1569680qqB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1569680qqB.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1569680qqB.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C1569520qpv c1569520qpv = this.LIZLLL;
        int iHashCode2 = (((((((iHashCode + (c1569520qpv == null ? 0 : c1569520qpv.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        FragmentManager fragmentManager = this.LJII;
        int iHashCode3 = (iHashCode2 + (fragmentManager == null ? 0 : fragmentManager.hashCode())) * 31;
        C1569690qqC c1569690qqC = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (c1569690qqC == null ? 0 : c1569690qqC.hashCode())) * 31;
        InterfaceC1553110qPS interfaceC1553110qPS = this.LJIIIZ;
        return iHashCode4 + (interfaceC1553110qPS != null ? interfaceC1553110qPS.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DelegateModel(activity=");
        sb.append(this.LIZ);
        sb.append(", paramsBundle=");
        sb.append(this.LIZIZ);
        sb.append(", getRootViewFun=");
        sb.append(this.LIZJ);
        sb.append(", realUserModel=");
        sb.append(this.LIZLLL);
        sb.append(", closeRunnable=");
        sb.append(this.LJ);
        sb.append(", backDelegate=");
        sb.append(this.LJFF);
        sb.append(", isPopUpWebPageView=");
        sb.append(this.LJI);
        sb.append(", supportFragmentManager=");
        sb.append(this.LJII);
        sb.append(", delegateExtraModel=");
        sb.append(this.LJIIIIZZ);
        sb.append(", sifContainerHandler=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1569680qqB(Activity activity, Bundle paramsBundle, Function0 getRootViewFun, C1569520qpv c1569520qpv, Runnable closeRunnable, Runnable backDelegate, boolean z, FragmentManager fragmentManager, C1569690qqC c1569690qqC, InterfaceC1553110qPS interfaceC1553110qPS, int i) {
        c1569520qpv = (i & 8) != 0 ? null : c1569520qpv;
        closeRunnable = (i & 16) != 0 ? new Runnable() { // from class: X.0qqD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        } : closeRunnable;
        backDelegate = (i & 32) != 0 ? new Runnable() { // from class: X.0qqE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        } : backDelegate;
        z = (i & 64) != 0 ? false : z;
        fragmentManager = (i & 128) != 0 ? null : fragmentManager;
        c1569690qqC = (i & 256) != 0 ? null : c1569690qqC;
        interfaceC1553110qPS = (i & 512) != 0 ? null : interfaceC1553110qPS;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paramsBundle, "paramsBundle");
        Intrinsics.checkNotNullParameter(getRootViewFun, "getRootViewFun");
        Intrinsics.checkNotNullParameter(closeRunnable, "closeRunnable");
        Intrinsics.checkNotNullParameter(backDelegate, "backDelegate");
        this.LIZ = activity;
        this.LIZIZ = paramsBundle;
        this.LIZJ = getRootViewFun;
        this.LIZLLL = c1569520qpv;
        this.LJ = closeRunnable;
        this.LJFF = backDelegate;
        this.LJI = z;
        this.LJII = fragmentManager;
        this.LJIIIIZZ = c1569690qqC;
        this.LJIIIZ = interfaceC1553110qPS;
    }
}
