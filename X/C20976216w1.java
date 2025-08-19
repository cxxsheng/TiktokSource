package X;

import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16w1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976216w1 extends AbstractC20975316vs {
    public final String LJ;
    public final String LJFF;

    @Override // X.AbstractC20975316vs
    public final boolean LIZ(AbstractC20975316vs uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        if ((uiLayout instanceof C20976216w1) && Intrinsics.areEqual(((C20976216w1) uiLayout).LJ, this.LJ) && uiLayout.LIZJ == this.LIZJ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20976216w1(String fullUID, String fullLinkerID, IAnchorUpdateLayoutContent.AnchorLayoutRange layoutRange, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateType) {
        super(C212673184m.LJ, "full", layoutRange, updateType);
        Intrinsics.checkNotNullParameter(fullUID, "fullUID");
        Intrinsics.checkNotNullParameter(fullLinkerID, "fullLinkerID");
        Intrinsics.checkNotNullParameter(layoutRange, "layoutRange");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.LJ = fullUID;
        this.LJFF = fullLinkerID;
    }
}
