package com.alibaba.android.vlayout.graduallyrender;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes15.dex */
public class GraduallyRenderCardEx {
    public static boolean rendering(GraduallyRenderCard graduallyRenderCard) {
        if (graduallyRenderCard.getRenderState() == 1) {
            return true;
        }
        return false;
    }

    public static void forceLayout(GraduallyRenderCard graduallyRenderCard) {
        boolean z = graduallyRenderCard instanceof View;
        Object obj = graduallyRenderCard;
        if (!z) {
            return;
        }
        while (true) {
            View view = (View) obj;
            if (!(view instanceof RecyclerView)) {
                view.forceLayout();
                ViewParent parent = view.getParent();
                if (!(parent instanceof View)) {
                    return;
                } else {
                    obj = parent;
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View getItemView(com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard r2) {
        /*
            boolean r0 = r2 instanceof android.view.View
            if (r0 == 0) goto L1d
            android.view.View r2 = (android.view.View) r2
        L6:
            boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 != 0) goto L1d
            android.view.ViewParent r1 = r2.getParent()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 != 0) goto L1c
            if (r1 == 0) goto L1c
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L1d
            r2 = r1
            android.view.View r2 = (android.view.View) r2
            goto L6
        L1c:
            return r2
        L1d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCardEx.getItemView(com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GraduallyRenderCard tryGetGraduallyRenderCard(View view) {
        if (view instanceof GraduallyRenderCard) {
            return (GraduallyRenderCard) view;
        }
        if (view instanceof GraduallyRenderCardRoot) {
            return ((GraduallyRenderCardRoot) view).getGraduallyRenderCard();
        }
        return null;
    }
}
