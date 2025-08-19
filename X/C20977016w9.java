package X;

import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977016w9 implements C170X {
    public final AnchorUILayoutManager LIZ;

    @Override // X.C170X
    public final UILayout LLLLLJIL() {
        AbstractC20975316vs abstractC20975316vs;
        UILayout uILayoutLIZJ;
        AnchorUILayoutManager anchorUILayoutManager = this.LIZ;
        if (anchorUILayoutManager == null || (abstractC20975316vs = anchorUILayoutManager.i) == null || (uILayoutLIZJ = C20976016vz.LIZJ(abstractC20975316vs)) == null) {
            return UILayout.Normal;
        }
        return uILayoutLIZJ;
    }

    public C20977016w9(AnchorUILayoutManager anchorUILayoutManager) {
        this.LIZ = anchorUILayoutManager;
    }

    @Override // X.C170X
    public final boolean LLLIL(String str) {
        String strLIZIZ;
        AbstractC20975316vs abstractC20975316vs;
        AnchorUILayoutManager anchorUILayoutManager = this.LIZ;
        if (anchorUILayoutManager != null && (abstractC20975316vs = anchorUILayoutManager.i) != null) {
            strLIZIZ = C20976016vz.LIZIZ(abstractC20975316vs);
        } else {
            strLIZIZ = null;
        }
        return Intrinsics.areEqual(strLIZIZ, str);
    }

    @Override // X.C170X
    public final boolean LLLLJI(String str) {
        AnchorUILayoutManager anchorUILayoutManager;
        AbstractC20975316vs abstractC20975316vs;
        if (!LLLIL(str) || (anchorUILayoutManager = this.LIZ) == null || (abstractC20975316vs = anchorUILayoutManager.i) == null || abstractC20975316vs.LIZJ != IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom) {
            return false;
        }
        return true;
    }

    @Override // X.C170X
    public final void LLLLII(String str, boolean z) {
        AnchorUILayoutManager anchorUILayoutManager = this.LIZ;
        if (anchorUILayoutManager != null) {
            anchorUILayoutManager.LIZJ(str, z, true);
        }
    }

    @Override // X.C170X
    public final void LLLLLILLIL(String str, boolean z) {
        AnchorUILayoutManager anchorUILayoutManager = this.LIZ;
        if (anchorUILayoutManager != null) {
            anchorUILayoutManager.LIZJ(str, z, false);
        }
    }
}
