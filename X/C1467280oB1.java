package X;

import com.bytedance.bdp.live.livecontainer.sonicgame.SonicMethodManager;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oB1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467280oB1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String appid, int i, int i2, C1466560o9r processorListener) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(processorListener, "processorListener");
        SonicMethodManager.INSTANCE.screenshot(appid, i, i2, new ALambdaS914S0100000_30((InterfaceC1467310oB4) processorListener, 656), new ALambdaS914S0100000_30((InterfaceC1467310oB4) processorListener, 657));
    }
}
