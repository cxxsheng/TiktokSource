package X;

import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;

/* renamed from: X.0bTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979250bTs implements InterfaceC978700bSz<C979280bTv> {
    public final Fragment LIZ;

    @Override // X.InterfaceC978700bSz
    public final TriggerType triggerType() {
        return TriggerType.OnRefresh;
    }

    public C979250bTs(Fragment fragment) {
        this.LIZ = fragment;
    }

    public final void LIZ(C979280bTv c979280bTv) {
        C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this.LIZ);
        if (c979050bTYLIZ != null) {
            c979050bTYLIZ.cl1(this, c979280bTv);
        }
    }
}
