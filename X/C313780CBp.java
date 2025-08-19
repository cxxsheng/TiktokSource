package X;

import Y.AObjectS16S0000000_6;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* renamed from: X.0CBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C313780CBp implements InterfaceC311670C3m {
    public final Disposable LIZ(DataCenter dataCenter) {
        InteractAnimationController interactAnimationController = new InteractAnimationController(dataCenter);
        Pair pairLIZ = C183P.LIZ(new AObjectS16S0000000_6(1));
        ((C0CKO) pairLIZ.getFirst()).Zk1().LIZLLL(interactAnimationController);
        C183P.LIZLLL(C0CKO.class, (C1627510sLS) pairLIZ.getFirst());
        return (Disposable) pairLIZ.getSecond();
    }
}
