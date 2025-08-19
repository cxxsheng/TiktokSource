package X;

import android.view.View;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662890tGW {
    public final C1065520dj1 LIZ;
    public final View LIZIZ;
    public final InterfaceC1660220tCD LIZJ;
    public final HorizonParams LIZLLL;
    public final HorizonVHOwner LJ;

    public C1662890tGW(View itemView, InterfaceC1660220tCD outerOwner, HorizonParams horizonParams, HorizonVHOwner innerOwner) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(outerOwner, "outerOwner");
        Intrinsics.checkNotNullParameter(horizonParams, "horizonParams");
        Intrinsics.checkNotNullParameter(innerOwner, "innerOwner");
        this.LIZIZ = itemView;
        this.LIZJ = outerOwner;
        this.LIZLLL = horizonParams;
        this.LJ = innerOwner;
        this.LIZ = new C1065520dj1(itemView);
    }
}
