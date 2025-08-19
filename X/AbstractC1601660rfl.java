package X;

import com.bytedance.live.artist.render.RenderEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1601660rfl {
    public RenderEntity LIZ;
    public final C1601790rfy LIZIZ = new C1601790rfy(0.0f, 0.0f);

    public void LIZLLL() {
    }

    public abstract void LJ();

    public abstract void LJFF();

    public final RenderEntity LIZJ() {
        RenderEntity renderEntity = this.LIZ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entity");
        }
        return renderEntity;
    }
}
