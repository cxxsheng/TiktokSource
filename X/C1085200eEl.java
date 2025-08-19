package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085200eEl implements InterfaceC1087100eHp {
    public final int LIZ;
    public final String LIZIZ;
    public String LIZJ;

    @Override // X.InterfaceC1087100eHp
    public final String LIZ() {
        int i = this.LIZ;
        if (i == 0) {
            return this.LIZJ;
        }
        String strLJFF = C817760Vvn.LJFF(i);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public /* synthetic */ C1085200eEl(String str) {
        this(str, "");
    }

    public /* synthetic */ C1085200eEl(int i) {
        this(i, "");
    }

    public C1085200eEl(int i, String labelKey) {
        Intrinsics.checkNotNullParameter(labelKey, "labelKey");
        this.LIZ = i;
        this.LIZIZ = labelKey;
        this.LIZJ = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1085200eEl(String label, String labelKey) {
        this(0, labelKey);
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(labelKey, "labelKey");
        this.LIZJ = label;
    }
}
