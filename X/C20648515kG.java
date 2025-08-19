package X;

import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;

/* renamed from: X.15kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20648515kG implements InterfaceC20649215kN {
    public static final C20648515kG LIZ = new C20648515kG();

    @Override // X.InterfaceC20649215kN
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC20649215kN
    public final boolean LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = DebugToastUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("planB success cost: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        DebugToastUtils.LIZJ(StringBuilderCache.release(sb));
        return true;
    }
}
