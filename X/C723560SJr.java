package X;

import android.widget.FrameLayout;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723560SJr {
    public final FrameLayout LIZ;
    public final InterfaceC723630SJy LIZIZ;
    public C0RVH LIZJ;
    public Effect LIZLLL;

    public C723560SJr(FrameLayout frameLayout) {
        InterfaceC723630SJy interfaceC723630SJy = new InterfaceC723630SJy() { // from class: X.0SJu
            @Override // X.InterfaceC723630SJy
            public final C0RVH LIZ(Effect effect) {
                if (effect == null) {
                    return new C0RVG();
                }
                return new C2182731ANw(effect);
            }
        };
        this.LIZ = frameLayout;
        this.LIZIZ = interfaceC723630SJy;
    }

    public final void LIZ(Effect effect) {
        C0RVH c0rvh = this.LIZJ;
        if (c0rvh != null) {
            c0rvh.hide(false);
        }
        if (effect == null || Intrinsics.areEqual(effect, this.LIZLLL)) {
            return;
        }
        this.LIZLLL = effect;
        C0RVH c0rvhLIZ = this.LIZIZ.LIZ(effect);
        this.LIZJ = c0rvhLIZ;
        if (c0rvhLIZ != null) {
            c0rvhLIZ.LIZ(this.LIZ);
        }
    }
}
