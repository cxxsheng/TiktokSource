package X;

import com.bytedance.libcore.context.SAppContext;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelAppContext;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelNetworkContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0isM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263510isM {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZ(ScalpelAppContext appContext, ScalpelNetworkContext networkContext, InterfaceC1273120j7r interfaceC1273120j7r) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(networkContext, "networkContext");
        if (LIZ) {
            return;
        }
        SAppContext.LIZIZ = appContext;
        C1272790j7K.LIZ = networkContext;
        C1273100j7p.LIZIZ = interfaceC1273120j7r;
        LIZIZ = true;
    }
}
