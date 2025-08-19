package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840530xt2 {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final SharePackage LIZJ;
    public final Function0<Unit> LIZLLL;
    public final C1840770xtQ LJ;
    public final InterfaceC1082500eAP LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840530xt2)) {
            return false;
        }
        C1840530xt2 c1840530xt2 = (C1840530xt2) obj;
        return Intrinsics.areEqual(this.LIZ, c1840530xt2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1840530xt2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1840530xt2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1840530xt2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1840530xt2.LJ) && Intrinsics.areEqual(this.LJFF, c1840530xt2.LJFF);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        int iHashCode2 = (iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31;
        SharePackage sharePackage = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (sharePackage == null ? 0 : sharePackage.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        C1840770xtQ c1840770xtQ = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1840770xtQ == null ? 0 : c1840770xtQ.hashCode())) * 31;
        InterfaceC1082500eAP interfaceC1082500eAP = this.LJFF;
        return iHashCode5 + (interfaceC1082500eAP != null ? interfaceC1082500eAP.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactSelectSharePanelPayload(context=");
        sb.append(this.LIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZIZ);
        sb.append(", sharePackage=");
        sb.append(this.LIZJ);
        sb.append(", onDismiss=");
        sb.append(this.LIZLLL);
        sb.append(", recentShareParams=");
        sb.append(this.LJ);
        sb.append(", selectCallBack=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1840530xt2(Context context, LifecycleOwner lifecycleOwner, SharePackage sharePackage, Function0 function0, C1840770xtQ c1840770xtQ) {
        this(context, lifecycleOwner, sharePackage, function0, c1840770xtQ, null);
    }

    public C1840530xt2(Context context, LifecycleOwner lifecycleOwner, SharePackage sharePackage, Function0<Unit> function0, C1840770xtQ c1840770xtQ, InterfaceC1082500eAP interfaceC1082500eAP) {
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = sharePackage;
        this.LIZLLL = function0;
        this.LJ = c1840770xtQ;
        this.LJFF = interfaceC1082500eAP;
    }
}
