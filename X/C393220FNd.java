package X;

import android.graphics.RenderEffect;
import android.graphics.RenderNode;

/* renamed from: X.0FNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393220FNd {
    public static final C393220FNd LIZ = new C393220FNd();

    public final void LIZ(RenderNode renderNode, AbstractC389370F8i abstractC389370F8i) {
        RenderEffect renderEffectLIZ;
        if (abstractC389370F8i != null) {
            renderEffectLIZ = abstractC389370F8i.LIZ;
            if (renderEffectLIZ == null) {
                renderEffectLIZ = abstractC389370F8i.LIZ();
                abstractC389370F8i.LIZ = renderEffectLIZ;
            }
        } else {
            renderEffectLIZ = null;
        }
        renderNode.setRenderEffect(renderEffectLIZ);
    }
}
