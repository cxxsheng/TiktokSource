package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.170N, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170N implements InterfaceC20996916zM {
    public final InterfaceC637280OsN LIZ;
    public final boolean LIZIZ;

    @Override // X.InterfaceC20996916zM
    public final void detach() {
        if (this.LIZIZ) {
            return;
        }
        Object obj = null;
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C170O.class), null);
        if (objLIZJ instanceof C170O) {
            obj = objLIZJ;
        }
        C170O c170o = (C170O) obj;
        if (c170o != null) {
            c170o.setVisible(false);
            c170o.LJJJJZ(-1.0f);
            c170o.LLILZIL(0.0f);
            c170o.LLLIL(-2.0f);
            c170o.LJJJI(0.0f);
            LIZIZ(this.LIZ, c170o);
        }
    }

    @Override // X.InterfaceC20996916zM
    public final void LIZ(C20996216zF renderState) {
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        RectF rectF = renderState.LIZLLL;
        Object obj = null;
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C170O.class), null);
        if (objLIZJ instanceof C170O) {
            obj = objLIZJ;
        }
        C170O c170o = (C170O) obj;
        if (c170o != null) {
            c170o.LJJJI(rectF.left);
            c170o.LLLIL(rectF.top);
            c170o.LLILZIL(rectF.right);
            c170o.LJJJJZ(rectF.bottom);
            c170o.setVisible(renderState.LIZIZ);
            c170o.setMode(2);
            c170o.LJJL(renderState.LJ);
            LIZIZ(this.LIZ, c170o);
        }
    }

    public C170N(InterfaceC637280OsN host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = z;
    }

    public static void LIZIZ(InterfaceC637280OsN interfaceC637280OsN, C170O c170o) {
        Float fValueOf;
        C170O layerDescription = interfaceC637280OsN.getLayerDescription();
        if (layerDescription != null) {
            fValueOf = Float.valueOf(layerDescription.getLeft());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, c170o.getLeft()) || layerDescription.getTop() != c170o.getTop() || layerDescription.getRight() != c170o.getRight() || layerDescription.getBottom() != c170o.getBottom() || layerDescription.getVisible() != c170o.getVisible() || layerDescription.getMode() != c170o.getMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do layout layer with left=");
            sb.append(c170o.getLeft());
            sb.append(", top=");
            sb.append(c170o.getTop());
            sb.append(", right=");
            sb.append(c170o.getRight());
            sb.append(", bottom=");
            sb.append(c170o.getBottom());
            sb.append(", zOrder=");
            sb.append(c170o.LJIIJ());
            sb.append("visible=");
            sb.append(c170o.getVisible());
            C21223317um.LIZJ(4, "LayerRenderFrame", StringBuilderCache.release(sb), null);
            interfaceC637280OsN.LLJLLIL(c170o);
        }
    }
}
