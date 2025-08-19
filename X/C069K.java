package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069K {
    public final /* synthetic */ C069J LIZ;
    public final /* synthetic */ LayerConfig LIZIZ;

    public final InterfaceC1566005xv<LayerContext> LIZ() {
        InterfaceC1566005xv<LayerContext> interfaceC1566005xv = this.LIZIZ.LIZ;
        if (interfaceC1566005xv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerDelegateConfig");
            return null;
        }
        return interfaceC1566005xv;
    }

    public C069K(C069J c069j, LayerConfig layerConfig) {
        this.LIZ = c069j;
        this.LIZIZ = layerConfig;
    }
}
