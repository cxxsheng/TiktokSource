package X;

import com.ss.android.ugc.aweme.im.sdk.chat.rips.RipsLoggerImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.RipsSetup$initLocked$1;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737790vDK {
    public static final C1737790vDK LIZ = new C1737790vDK();
    public static volatile boolean LIZIZ;

    public final void LIZ() {
        if (LIZIZ) {
            return;
        }
        synchronized (this) {
            if (LIZIZ) {
                return;
            }
            LIZIZ = true;
            C1737860vDR c1737860vDR = InterfaceC1737870vDS.LIZ;
            RipsLoggerImpl ripsLoggerImpl = new RipsLoggerImpl((RipsSetup$initLocked$1) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.RipsSetup$initLocked$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                    return MapsKt__MapsKt.emptyMap();
                }
            });
            c1737860vDR.getClass();
            C1737860vDR.LIZIZ = ripsLoggerImpl;
            C1728490uyK c1728490uyK = InterfaceC1728480uyJ.LIZ;
            C1737830vDO pools = new InterfaceC1728480uyJ() { // from class: X.0vDO
                @Override // X.InterfaceC1728480uyJ
                public final ExecutorService LIZ() {
                    return ImThreadManager.LJFF();
                }
            };
            c1728490uyK.getClass();
            Intrinsics.checkNotNullParameter(pools, "pools");
            C1728490uyK.LIZIZ = pools;
        }
    }
}
