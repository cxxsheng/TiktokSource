package X;

import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1524905rI implements InterfaceC1634606Ll {
    public final ViewGroup LIZ;

    @Override // X.InterfaceC1634606Ll
    public final ViewGroup LIZ(LayerType layerType) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        return this.LIZ;
    }

    public C1524905rI(ViewGroup masterView) {
        Intrinsics.checkNotNullParameter(masterView, "masterView");
        this.LIZ = masterView;
    }
}
