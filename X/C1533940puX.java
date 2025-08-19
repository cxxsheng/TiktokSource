package X;

import com.bytedance.locallife.cube.bridge.POINativeModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0puX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533940puX implements InterfaceC2329301Fzp {
    public final /* synthetic */ long LIZ;

    @Override // X.InterfaceC2329301Fzp
    public final void onSuccess() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cube instance init lynx env takes ");
        sb.append(System.currentTimeMillis() - this.LIZ);
        sb.append("ms");
        C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
        AtomicBoolean atomicBoolean = C1533970pua.LIZ;
        LynxEnv lynxEnvInst = LynxEnv.inst();
        if (lynxEnvInst != null) {
            lynxEnvInst.registerModule("POINativeModule", POINativeModule.class);
            C1533970pua.LIZ.set(true);
        } else {
            C2333271GEw.LIZIZ("register POINativeModule err: LynxEnv.inst() is null");
        }
    }

    public C1533940puX(long j) {
        this.LIZ = j;
    }

    @Override // X.InterfaceC2329301Fzp
    public final void onError(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cube instance init lynx env takes ");
        sb.append(System.currentTimeMillis() - this.LIZ);
        sb.append("ms");
        C2333271GEw.LIZJ(StringBuilderCache.release(sb), th);
    }
}
