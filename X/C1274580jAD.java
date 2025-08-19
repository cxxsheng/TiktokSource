package X;

import com.bytedance.libcore.perfconfig.ScalpelPerfConfigItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1274580jAD implements InterfaceC1273540j8X {
    public volatile boolean LIZ;

    @Override // X.InterfaceC1273540j8X
    public void LIZLLL(List<Object> perfInfoList, boolean z) {
        Intrinsics.checkNotNullParameter(perfInfoList, "perfInfoList");
    }

    public void LJ() {
        this.LIZ = false;
    }

    @Override // X.InterfaceC1273570j8a
    public void init() {
    }

    @Override // X.InterfaceC1273540j8X
    public void start() {
        this.LIZ = true;
    }

    public ScalpelPerfConfigItem LIZIZ(String threadName) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        return C1274750jAU.LIZ;
    }

    public final void LIZJ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.LIZ) {
            block.invoke();
        }
    }
}
