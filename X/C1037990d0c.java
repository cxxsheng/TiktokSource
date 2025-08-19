package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037990d0c implements InterfaceC1031210cpg {
    public final C1043750d9u a;

    @Override // X.InterfaceC1031210cpg
    public final void LJFF(String commentStr) {
        Intrinsics.checkNotNullParameter(commentStr, "commentStr");
        InterfaceC1049520dJD interfaceC1049520dJD = this.a.G;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.X9(commentStr, "quick_cmt_publish", null, null);
        }
    }

    public C1037990d0c(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.a = c1043750d9uLIZIZ;
    }
}
