package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312430C6k extends C0CHR {
    public boolean b;
    public boolean c;

    @Override // X.C0CHV
    public final void LIZIZ() {
        this.b = true;
    }

    @Override // X.C0CHV
    public final void detach() {
        this.b = false;
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        return new C315210CHc(true, oldMergeDataList, null);
    }

    public final void LJFF(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, boolean z) {
        if (this.b && this.c != z) {
            this.c = z;
            if (z) {
                LIZ().LJIIL(new C312500C6r(iLinkPlayerInfoBridge, true));
            } else {
                LIZ().LJIIL(new C312500C6r(null, false));
            }
            LJ();
        }
    }
}
