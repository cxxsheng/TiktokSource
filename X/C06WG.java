package X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.tetris.TetrisElement;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06WG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06WG {
    public boolean LIZ;
    public final Element<?> LIZIZ;
    public final C06EX LIZJ;
    public final View LIZLLL;
    public ClearScreenConst$AnimType LJ;
    public final boolean LJFF;
    public ViewPropertyAnimator LJI;
    public final String LJII;
    public final DataCenter LJIIIIZZ;
    public final MiddlewareBaseLayerContext LJIIIZ;

    public C06WG() {
        this(0);
    }

    public final Float LIZ() {
        float alpha;
        if (this.LJFF) {
            View view = this.LIZLLL;
            if (view != null) {
                alpha = view.getAlpha();
            } else {
                return null;
            }
        } else {
            C06EX c06ex = this.LIZJ;
            if (c06ex != null) {
                alpha = c06ex.LIZ.getAlpha();
            } else {
                return null;
            }
        }
        return Float.valueOf(alpha);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewPropertyAnimator LIZIZ() {
        /*
            r1 = this;
            boolean r0 = r1.LJFF
            if (r0 == 0) goto Lf
            android.view.View r0 = r1.LIZLLL
            if (r0 == 0) goto L18
            android.view.ViewPropertyAnimator r0 = r0.animate()
        Lc:
            r1.LJI = r0
            return r0
        Lf:
            X.06EX r0 = r1.LIZJ
            if (r0 == 0) goto L18
            android.view.ViewPropertyAnimator r0 = r0.LIZ()
            goto Lc
        L18:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06WG.LIZIZ():android.view.ViewPropertyAnimator");
    }

    public final boolean LIZJ() {
        if (this.LJFF) {
            View view = this.LIZLLL;
            if (view != null && view.getVisibility() == 0) {
                return true;
            }
            return false;
        }
        C06EX c06ex = this.LIZJ;
        if (c06ex != null && c06ex.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public C06WG(int i) {
        this.LIZ = false;
        this.LJ = ClearScreenConst$AnimType.TRANS;
        this.LJII = "";
    }

    public final void LJ(int i) {
        if (this.LJFF) {
            View view = this.LIZLLL;
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            return;
        }
        C06EX c06ex = this.LIZJ;
        if (c06ex == null) {
            return;
        }
        c06ex.setVisibility(i);
    }

    public final void LIZLLL(ArrayList<String> clearGoneList) {
        String strWb;
        String strWb2;
        Intrinsics.checkNotNullParameter(clearGoneList, "clearGoneList");
        if (C917970Zt2.LIZJ.getValue().booleanValue() && C917970Zt2.LIZLLL.getValue().booleanValue() && !this.LJFF) {
            Element<?> element = this.LIZIZ;
            if (element instanceof WidgetElement) {
                Intrinsics.checkNotNull(element, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement");
                InterfaceC1593270rSE interfaceC1593270rSE = (InterfaceC1593270rSE) element.LJFF(InterfaceC1593270rSE.class);
                if (interfaceC1593270rSE != null && (strWb2 = interfaceC1593270rSE.Wb()) != null) {
                    clearGoneList.remove(strWb2);
                    return;
                }
                return;
            }
            Element<?> element2 = this.LIZIZ;
            if (!(element2 instanceof TetrisElement)) {
                return;
            }
            Intrinsics.checkNotNull(element2, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.tetris.TetrisElement");
            List<Element<?>> list = ((TetrisElement) element2).q;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof WidgetElement) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Element element3 = (Element) it2.next();
                Intrinsics.checkNotNull(element3, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement");
                InterfaceC1593270rSE interfaceC1593270rSE2 = (InterfaceC1593270rSE) element3.LJFF(InterfaceC1593270rSE.class);
                if (interfaceC1593270rSE2 != null && (strWb = interfaceC1593270rSE2.Wb()) != null) {
                    clearGoneList.remove(strWb);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C06WG(Element<?> element, ClearScreenConst$AnimType animType) {
        this(0);
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(animType, "animType");
        this.LIZJ = element.LJII();
        this.LJ = animType;
        this.LIZIZ = element;
        this.LJFF = false;
        this.LJII = element.e.LIZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C06WG(View view, ClearScreenConst$AnimType animType, String description, MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        DataCenter dataCenter;
        this(0);
        Intrinsics.checkNotNullParameter(animType, "animType");
        Intrinsics.checkNotNullParameter(description, "description");
        this.LIZLLL = view;
        this.LJ = animType;
        this.LJFF = true;
        this.LJII = description;
        this.LJIIIZ = middlewareBaseLayerContext;
        if (middlewareBaseLayerContext != null) {
            dataCenter = middlewareBaseLayerContext.getDataCenter();
        } else {
            dataCenter = null;
        }
        this.LJIIIIZZ = dataCenter;
    }
}
