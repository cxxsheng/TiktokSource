package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1564605xh implements InterfaceC16043069u {
    public final boolean LIZ = ComponentManagerABHelper.LIZIZ();
    public final String LIZIZ;

    @Override // X.InterfaceC16043069u
    public final boolean supportDebugInfo() {
        return this.LIZ;
    }

    public final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.e(this.LIZIZ, info);
    }

    @Override // X.InterfaceC16043069u
    public final void log(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i(this.LIZIZ, info);
    }

    public C1564605xh(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentManager_");
        sb.append(str);
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
