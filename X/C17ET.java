package X;

import android.graphics.Rect;
import com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager.StreamLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ET, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ET implements C17F3 {
    public final /* synthetic */ StreamLayoutManager LIZ;

    @Override // X.C17F3
    public final void LIZ() {
        C17EW c17ew = this.LIZ.LIZLLL;
        if (c17ew != null) {
            c17ew.LIZ();
        }
    }

    @Override // X.C17F3
    public final boolean isEnabled() {
        C17EW c17ew = this.LIZ.LIZLLL;
        if (c17ew == null || !c17ew.isEnabled()) {
            return false;
        }
        return true;
    }

    @Override // X.C17F3
    public final C17EU LJ() {
        C903170ZOm c903170ZOmLIZIZ;
        C17EW c17ew = this.LIZ.LIZLLL;
        if (c17ew != null && (c903170ZOmLIZIZ = c17ew.LIZIZ()) != null) {
            return new C17EU(c903170ZOmLIZIZ.LIZ, c903170ZOmLIZIZ.LIZIZ, c903170ZOmLIZIZ.LIZJ, c903170ZOmLIZIZ.LIZLLL);
        }
        return null;
    }

    public C17ET(StreamLayoutManager streamLayoutManager) {
        this.LIZ = streamLayoutManager;
    }

    @Override // X.C17F3
    public final void LIZJ(int i) {
        C17EW c17ew = this.LIZ.LIZLLL;
        if (c17ew != null) {
            c17ew.LIZJ(i);
        }
    }

    @Override // X.C17F3
    public final boolean W2(String str) {
        C17EW c17ew = this.LIZ.LIZLLL;
        if (c17ew == null || !c17ew.W2(str)) {
            return false;
        }
        return true;
    }

    @Override // X.C17F3
    public final C17EU LIZLLL(String str, C17EU multiLayoutData, String str2) {
        C903170ZOm c903170ZOmLIZLLL;
        Intrinsics.checkNotNullParameter(multiLayoutData, "multiLayoutData");
        int i = multiLayoutData.LIZJ;
        int i2 = multiLayoutData.LIZLLL;
        Rect rect = new Rect(i, i2, multiLayoutData.LIZ + i, multiLayoutData.LIZIZ + i2);
        C17EW c17ew = this.LIZ.LIZLLL;
        if (c17ew != null && (c903170ZOmLIZLLL = c17ew.LIZLLL(str, rect, str2)) != null) {
            return new C17EU(c903170ZOmLIZLLL.LIZ, c903170ZOmLIZLLL.LIZIZ, c903170ZOmLIZLLL.LIZJ, c903170ZOmLIZLLL.LIZLLL);
        }
        return null;
    }
}
