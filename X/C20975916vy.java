package X;

import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20975916vy extends AbstractC20975316vs {
    public final String LJ;
    public final String LJFF;

    @Override // X.AbstractC20975316vs
    public final boolean LIZ(AbstractC20975316vs uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        if ((uiLayout instanceof C20975916vy) && Intrinsics.areEqual(((C20975916vy) uiLayout).LJ, this.LJ) && uiLayout.LIZJ == this.LIZJ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20975916vy(String enlargeUID, String enlargeLinkerID, IAnchorUpdateLayoutContent.AnchorLayoutRange layoutRange, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateType) {
        super(C212671184k.LJ, "focus", layoutRange, updateType);
        Intrinsics.checkNotNullParameter(enlargeUID, "enlargeUID");
        Intrinsics.checkNotNullParameter(enlargeLinkerID, "enlargeLinkerID");
        Intrinsics.checkNotNullParameter(layoutRange, "layoutRange");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.LJ = enlargeUID;
        this.LJFF = enlargeLinkerID;
    }
}
