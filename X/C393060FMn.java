package X;

import android.graphics.RenderEffect;
import android.view.View;

/* renamed from: X.0FMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393060FMn {
    public static final C393060FMn LIZ = new C393060FMn();

    public final void LIZ(View view, AbstractC389370F8i abstractC389370F8i) {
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
        view.setRenderEffect(renderEffectLIZ);
    }
}
