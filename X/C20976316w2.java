package X;

import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976316w2 extends AbstractC20975316vs {
    public final boolean LJ;
    public final long LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C20976316w2(boolean z) {
        AbstractC284170AyC abstractC284170AyC;
        String str;
        if (z) {
            abstractC284170AyC = C212681184u.LJ;
            str = "pkGameFull";
        } else {
            abstractC284170AyC = C212680184t.LJ;
            str = "pkGame";
        }
        super(abstractC284170AyC, str, IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
        this.LJ = z;
        this.LJFF = 0L;
    }

    @Override // X.AbstractC20975316vs
    public final boolean LIZ(AbstractC20975316vs uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        if (uiLayout instanceof C20976316w2) {
            C20976316w2 c20976316w2 = (C20976316w2) uiLayout;
            if (c20976316w2.LJ == this.LJ) {
                long j = c20976316w2.LJFF;
                if (j == j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
