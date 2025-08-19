package X;

import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1633106Kw implements InterfaceC1633206Kx {
    public final LayerType a;
    public final LayerIndex b;
    public final C06LB c;

    @Override // X.InterfaceC1633206Kx
    public final LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext> getLayerDelegate() {
        return this.c;
    }

    @Override // X.InterfaceC1633206Kx
    public final LayerIndex getLayerIndex() {
        return this.b;
    }

    @Override // X.InterfaceC1633206Kx
    public final LayerType getLayerTypeV2() {
        return this.a;
    }

    @Override // X.InterfaceC1633206Kx
    public final Set<Descriptor<LayerContext>> getDescriptorSet() {
        return this.c.getDescriptorSet$tetris_release();
    }

    @Override // X.InterfaceC1633206Kx
    public final void LJLJI(Descriptor<LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.c.addDescriptor$tetris_release(descriptor);
    }

    @Override // X.InterfaceC1633206Kx
    public final Element<?> Wg(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        return this.c.findElementByType$tetris_release(elementType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1633106Kw(com.bytedance.android.live.core.tetris.componentx.layout.LayerType r3, com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex r4, com.bytedance.android.live.core.tetris.layer.LayerContext r5, java.lang.Class<X.C06LB<com.bytedance.android.live.core.tetris.layer.LayerContext>> r6) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r2 = this;
            java.lang.String r0 = "layerType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "layerIndex"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "layerContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2.<init>()
            r2.a = r3
            r2.b = r4
            if (r6 == 0) goto L25
            java.lang.Object r1 = r6.newInstance()
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.delegate.ServiceLayerDelegate<com.bytedance.android.live.core.tetris.layer.LayerContext>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.06LB r1 = (X.C06LB) r1
            if (r1 != 0) goto L2a
        L25:
            X.06LC r1 = new X.06LC
            r1.<init>()
        L2a:
            r1.setLayer$tetris_release(r2)
            r1.c = r5
            r2.c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1633106Kw.<init>(com.bytedance.android.live.core.tetris.componentx.layout.LayerType, com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex, com.bytedance.android.live.core.tetris.layer.LayerContext, java.lang.Class):void");
    }
}
