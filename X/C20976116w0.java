package X;

import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16w0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976116w0 extends AbstractC20975316vs {
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;

    @Override // X.AbstractC20975316vs
    public final boolean LIZ(AbstractC20975316vs uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        if ((uiLayout instanceof C20976116w0) && this.LJ == ((C20976116w0) uiLayout).LJ) {
            String str = this.LJFF;
            if (Intrinsics.areEqual(str, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20976116w0(boolean z, String fullUID, String fullLinkerID) {
        AbstractC284170AyC abstractC284170AyC;
        String str;
        Intrinsics.checkNotNullParameter(fullUID, "fullUID");
        Intrinsics.checkNotNullParameter(fullLinkerID, "fullLinkerID");
        if (z) {
            abstractC284170AyC = C212670184j.LJ;
            str = "full_record";
        } else {
            abstractC284170AyC = C212674184n.LJ;
            str = "full_record_normal";
        }
        super(abstractC284170AyC, str, IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
        this.LJ = z;
        this.LJFF = fullUID;
        this.LJI = fullLinkerID;
    }
}
