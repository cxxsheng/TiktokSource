package X;

import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16w5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976616w5 extends AbstractC20975316vs {
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;

    @Override // X.AbstractC20975316vs
    public final boolean LIZ(AbstractC20975316vs uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        if (uiLayout instanceof C20976616w5) {
            C20976616w5 c20976616w5 = (C20976616w5) uiLayout;
            if (c20976616w5.LJ == this.LJ && c20976616w5.LJFF == this.LJFF) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20976616w5(boolean z, boolean z2, String selfUID, String guestUID) {
        super(C212677184q.LJ, "pkWithAudience", IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
        Intrinsics.checkNotNullParameter(selfUID, "selfUID");
        Intrinsics.checkNotNullParameter(guestUID, "guestUID");
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = selfUID;
        this.LJII = guestUID;
    }
}
