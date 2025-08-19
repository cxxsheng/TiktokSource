package X;

import android.view.View;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0YAO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YAO {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0YAd] */
    public static void LIZ(InterfaceC873960YAd interfaceC873960YAd, LynxContext lynxContext) {
        Integer num;
        LynxUI lynxUI;
        View view;
        View view2;
        Object tag;
        View view3;
        C0Y8T c0y8t;
        LynxUI lynxUI2;
        Object view4 = null;
        if (lynxContext != null && lynxContext.getContextData() != null) {
            Object obj = lynxContext.getContextData().get("sessionId");
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            if (num == null || num.intValue() == -1) {
                if ((interfaceC873960YAd instanceof LynxUI) && (lynxUI = (LynxUI) interfaceC873960YAd) != null && (view = lynxUI.getView()) != null) {
                    int i = 0;
                    for (View parent = view.getParent(); parent != 0 && i < 30; parent = parent.getParent()) {
                        i++;
                        boolean z = parent instanceof View;
                        if (z) {
                            view2 = parent;
                        } else {
                            view2 = null;
                        }
                        if (view2 != null) {
                            tag = view2.getTag(R.id.xf2);
                        } else {
                            tag = null;
                        }
                        if ((tag instanceof Integer) && (num = (Integer) tag) != null && num.intValue() != -1) {
                            if (z && parent != null) {
                                view3.setTag(R.id.xf2, null);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            num.intValue();
            if ((interfaceC873960YAd instanceof LynxUI) && (lynxUI2 = (LynxUI) interfaceC873960YAd) != null) {
                view4 = lynxUI2.getView();
            }
            if ((view4 instanceof C0Y8S) && (c0y8t = (C0Y8T) view4) != null) {
                int iSessionId = c0y8t.sessionId();
                if (num.intValue() != -1 && num.intValue() != iSessionId) {
                    if (C876030YIc.LIZ.LIZIZ(num.intValue()) != null) {
                        interfaceC873960YAd.setSessionId(num.toString());
                    }
                }
            }
        }
    }
}
