package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.123Y, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C123Y implements C123Z {
    public C19758012Bz a;

    @Override // com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public void onRemove() {
        this.a = null;
    }

    @Override // X.C123Z
    public void LIZIZ(C19758012Bz runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }
}
