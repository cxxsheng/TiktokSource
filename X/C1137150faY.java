package X;

import com.bytedance.ug.sdk.luckybird.incentive.component.base.ILuckyBirdComponent;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137150faY {
    public static volatile boolean LIZ;
    public static final CopyOnWriteArrayList<InterfaceC1137270fak> LIZIZ = new CopyOnWriteArrayList<>();

    public static InterfaceC1134780fWj LIZ() {
        ILuckyBirdComponent iLuckyBirdComponent;
        C1137190fac c1137190fac = C1137210fae.LIZJ;
        if (c1137190fac != null) {
            ILuckyBirdComponent.ComponentName name = ILuckyBirdComponent.ComponentName.PENDANT;
            Intrinsics.checkNotNullParameter(name, "name");
            iLuckyBirdComponent = c1137190fac.LIZ.get(name);
        } else {
            iLuckyBirdComponent = null;
        }
        if (!(iLuckyBirdComponent instanceof InterfaceC1134780fWj)) {
            return null;
        }
        return (InterfaceC1134780fWj) iLuckyBirdComponent;
    }
}
