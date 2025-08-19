package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S1102200_43;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkPrecisionMatchInviteFragment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173Z, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C173Z extends AbstractC210089173c {
    public Disposable LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C173Z(final InteractPkPrecisionMatchInviteFragment view) {
        new AnonymousClass1762<AbstractC210088173b>(view) { // from class: X.173c
        };
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void LJ(int i, long j, int i2, long j2, String flexActivityId) {
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(flexActivityId, "flexActivityId");
        Observable observableLJJJJ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJJJ(i, j, i2, j2, flexActivityId);
        if (observableLJJJJ != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJJJ.as(LIZJ())) != null) {
            interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS0S1102200_43(this, i, j, i2, flexActivityId, j2, 1), 435), new AConsumerS130S0100000_43((Object) new AObjectS0S1102200_43(this, i, j, i2, flexActivityId, j2, 0), 437));
        }
    }
}
