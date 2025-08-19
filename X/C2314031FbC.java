package X;

import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import java.util.List;

/* renamed from: X.1FbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314031FbC implements AnrListener {
    public static final C2314031FbC a = new C2314031FbC();

    @Override // com.bytedance.sysoptimizer.anr.AnrListener
    public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
        if (z && i >= C2314001Fb9.LJ) {
            List<AbstractC2314041FbD> list = C2314001Fb9.LIZ;
            C2314001Fb9.LJFF = true;
        }
    }
}
