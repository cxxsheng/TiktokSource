package com.bytedance.android.ecom.arch.slice.render.util.touch_delegate;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.widget.SlcRootView;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class SlcTouchDelegateHelper {
    public static final Companion LIZLLL = new Companion();
    public SlcHackTouchDelegate LIZ;
    public final View LIZIZ;
    public final WeakReference<View> LIZJ;

    public SlcTouchDelegateHelper() {
        throw null;
    }

    public final void LIZIZ() {
        TouchDelegate touchDelegate;
        SlcHackTouchDelegate slcHackTouchDelegate;
        TouchDelegate touchDelegate2;
        View view = this.LIZJ.get();
        TouchDelegate touchDelegate3 = null;
        if (view != null) {
            touchDelegate = view.getTouchDelegate();
        } else {
            touchDelegate = null;
        }
        if ((touchDelegate instanceof SlcTouchDelegateComposite) && (slcHackTouchDelegate = this.LIZ) != null) {
            View view2 = this.LIZJ.get();
            if (view2 != null) {
                touchDelegate2 = view2.getTouchDelegate();
            } else {
                touchDelegate2 = null;
            }
            if (touchDelegate2 instanceof SlcTouchDelegateComposite) {
                touchDelegate3 = touchDelegate2;
            }
            SlcTouchDelegateComposite slcTouchDelegateComposite = (SlcTouchDelegateComposite) touchDelegate3;
            if (slcTouchDelegateComposite != null) {
                SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(slcHackTouchDelegate, 9));
                slcTouchDelegateComposite.LIZ.remove(slcHackTouchDelegate);
            }
        }
    }

    public SlcTouchDelegateHelper(View view, WeakReference weakReference) {
        this.LIZIZ = view;
        this.LIZJ = weakReference;
    }

    public static final class Companion {
        public static int[] LIZIZ(View view, View view2) {
            int[] iArr = new int[2];
            float[] fArr = {0.0f, 0.0f};
            fArr[0] = view.getLeft() + 0.0f;
            fArr[1] = fArr[1] + view.getTop();
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                View view3 = (View) parent;
                if (parent == view2) {
                    iArr[0] = (int) fArr[0];
                    iArr[1] = (int) fArr[1];
                    return iArr;
                }
                fArr[0] = fArr[0] - view3.getScrollX();
                fArr[1] = fArr[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view3);
                fArr[0] = fArr[0] + view3.getLeft();
                fArr[1] = fArr[1] + view3.getTop();
                parent = view3.getParent();
            }
            return null;
        }

        public static View LIZ(View view, int i, int i2, int i3, int i4) {
            if (view == null || (view instanceof SlcRootView)) {
                return null;
            }
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 1;
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                parent = null;
            }
            View view2 = (View) parent;
            while (view2 != null && !(view2 instanceof SlcRootView)) {
                int[] iArrLIZIZ = LIZIZ(view, view2);
                if (iArrLIZIZ == null) {
                    Object parent2 = view2.getParent();
                    if (!(parent2 instanceof View)) {
                        parent2 = null;
                    }
                    view2 = (View) parent2;
                    intRef.element++;
                } else {
                    int i5 = iArrLIZIZ[0];
                    if (i5 - i < -1) {
                        Object parent3 = view2.getParent();
                        if (!(parent3 instanceof View)) {
                            parent3 = null;
                        }
                        view2 = (View) parent3;
                        intRef.element++;
                    } else if (iArrLIZIZ[1] - i2 < -1) {
                        Object parent4 = view2.getParent();
                        if (!(parent4 instanceof View)) {
                            parent4 = null;
                        }
                        view2 = (View) parent4;
                        intRef.element++;
                    } else if (i5 + view.getWidth() + i3 > view2.getWidth() + 1) {
                        Object parent5 = view2.getParent();
                        if (!(parent5 instanceof View)) {
                            parent5 = null;
                        }
                        view2 = (View) parent5;
                        intRef.element++;
                    } else if (iArrLIZIZ[1] + view.getHeight() + i4 > view2.getHeight() + 1) {
                        Object parent6 = view2.getParent();
                        if (!(parent6 instanceof View)) {
                            parent6 = null;
                        }
                        view2 = (View) parent6;
                        intRef.element++;
                    } else {
                        SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(intRef, 10));
                        return view2;
                    }
                }
            }
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(intRef, 11));
            return view2;
        }
    }

    public final void LIZ(int i, int i2, int i3, int i4) {
        View view = this.LIZJ.get();
        if (view == null) {
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(this, 12));
            return;
        }
        if (this.LIZIZ.getWidth() != 0 && this.LIZIZ.getHeight() != 0 && view.getWidth() != 0 && view.getHeight() != 0) {
            Companion companion = LIZLLL;
            View view2 = this.LIZIZ;
            companion.getClass();
            int[] iArrLIZIZ = Companion.LIZIZ(view2, view);
            if (iArrLIZIZ == null) {
                SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(this, 13));
                return;
            }
            SlcLogUtil slcLogUtil = SlcLogUtil.INSTANCE;
            slcLogUtil.d(new ALambdaS921S0100000_37(this, 14));
            Rect rect = new Rect();
            int i5 = iArrLIZIZ[0];
            rect.left = i5 - i;
            rect.top = iArrLIZIZ[1] - i2;
            rect.right = i5 + this.LIZIZ.getWidth() + i3;
            rect.bottom = iArrLIZIZ[1] + this.LIZIZ.getHeight() + i4;
            slcLogUtil.d(new ALambdaS921S0100000_37(this, 15));
            SlcHackTouchDelegate slcHackTouchDelegate = new SlcHackTouchDelegate(rect, this.LIZIZ);
            LIZIZ();
            this.LIZ = slcHackTouchDelegate;
            if (view.getTouchDelegate() instanceof SlcTouchDelegateComposite) {
                TouchDelegate touchDelegate = view.getTouchDelegate();
                if (!(touchDelegate instanceof SlcTouchDelegateComposite)) {
                    touchDelegate = null;
                }
                SlcTouchDelegateComposite slcTouchDelegateComposite = (SlcTouchDelegateComposite) touchDelegate;
                if (slcTouchDelegateComposite != null) {
                    slcTouchDelegateComposite.LIZ(slcHackTouchDelegate);
                }
            } else {
                SlcTouchDelegateComposite slcTouchDelegateComposite2 = new SlcTouchDelegateComposite(view);
                slcTouchDelegateComposite2.LIZ(slcHackTouchDelegate);
                view.setTouchDelegate(slcTouchDelegateComposite2);
            }
            slcLogUtil.d(new ALambdaS921S0100000_37(this, 16));
            return;
        }
        SlcLogUtil.INSTANCE.d(new ALambdaS510S0200000_37(this, view, 3));
    }
}
