package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1809240x4Z {
    public final boolean LIZ;
    public ConcurrentLinkedDeque<AbstractC1809240x4Z> LIZIZ;

    public abstract void LIZ(InterfaceC1805020wxl interfaceC1805020wxl);

    public AbstractC1809240x4Z(BdpAppContext baseAppContext, LaunchExternalAppParam launchExternalAppParam, boolean z) {
        Intrinsics.checkNotNullParameter(baseAppContext, "baseAppContext");
        Intrinsics.checkNotNullParameter(launchExternalAppParam, "launchExternalAppParam");
        this.LIZ = z;
    }
}
