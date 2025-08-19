package X;

import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978820bTB implements InterfaceC978700bSz<C979280bTv> {
    public final Fragment LIZ;
    public final TriggerType LIZIZ;

    @Override // X.InterfaceC978700bSz
    public final TriggerType triggerType() {
        return this.LIZIZ;
    }

    public final void LIZ(C979280bTv c979280bTv) {
        C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this.LIZ);
        if (c979050bTYLIZ != null) {
            c979050bTYLIZ.cl1(this, c979280bTv);
        }
    }

    public C978820bTB(Fragment fragment, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.LIZ = fragment;
        this.LIZIZ = triggerType;
    }
}
