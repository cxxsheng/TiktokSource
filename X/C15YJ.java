package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15YJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YJ extends C15YR implements InterfaceC20580815Yl {
    public String LIZJ;
    public String LIZLLL;
    public InterfaceC20580815Yl LJ;

    @Override // X.InterfaceC20580815Yl
    public final boolean LIZ() {
        InterfaceC20580815Yl interfaceC20580815Yl = this.LJ;
        if (interfaceC20580815Yl != null) {
            return interfaceC20580815Yl.LIZ();
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15YJ(String label) {
        super(label);
        Intrinsics.checkNotNullParameter(label, "label");
    }

    @Override // X.InterfaceC20580815Yl
    public final String LIZIZ(Context context) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC20580815Yl interfaceC20580815Yl = this.LJ;
        if (interfaceC20580815Yl == null || (strLIZIZ = interfaceC20580815Yl.LIZIZ(context)) == null) {
            return "";
        }
        return strLIZIZ;
    }
}
