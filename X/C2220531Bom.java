package X;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.ContentFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.1Bom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2220531Bom extends ContentFrameLayout {
    public final /* synthetic */ AppCompatDelegateImpl i;

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(AppCompatResources.getDrawable(getContext(), i));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.i.dispatchKeyEvent(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.ContentFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            if (r0 != 0) goto L37
            float r0 = r6.getX()
            int r4 = (int) r0
            float r0 = r6.getY()
            int r3 = (int) r0
            r2 = 0
            r1 = 1
            r0 = -5
            if (r4 < r0) goto L27
            if (r3 < r0) goto L27
            int r0 = r5.getWidth()
            int r0 = r0 + 5
            if (r4 > r0) goto L27
            int r0 = r5.getHeight()
            int r0 = r0 + 5
            if (r3 <= r0) goto L37
        L27:
            androidx.appcompat.app.AppCompatDelegateImpl r0 = r5.i
            r0.closePanel(r2)
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L4e
            boolean r1 = r0.booleanValue()
            goto L3c
        L37:
            boolean r1 = super.onInterceptTouchEvent(r6)
            goto L2c
        L3c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L4d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L4d
            defpackage.v2.LIZIZ(r1, r6, r5)     // Catch: java.lang.Exception -> L4d
        L4d:
            return r1
        L4e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2220531Bom.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2220531Bom(AppCompatDelegateImpl appCompatDelegateImpl, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, null);
        this.i = appCompatDelegateImpl;
    }
}
