package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.utility.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836780WlN {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0WlM, android.view.TouchDelegate] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0WlM, android.view.TouchDelegate] */
    public static void LIZ(View view, final View view2) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(view, "<this>");
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(8);
        int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(8);
        int iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(8);
        int iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(8);
        if (view2 != 0) {
            View view3 = view;
            while (true) {
                Object parent = view3.getParent();
                int i4 = 0;
                if (parent == view2) {
                    int[] locationInAncestor = UIUtils.getLocationInAncestor(view, view2);
                    if (locationInAncestor != null) {
                        Rect rect = new Rect();
                        if (locationInAncestor.length > 0) {
                            i = locationInAncestor[0];
                        } else {
                            i = 0;
                        }
                        rect.left = i - iLJIIJ;
                        if (1 < locationInAncestor.length) {
                            i2 = locationInAncestor[1];
                        } else {
                            i2 = 0;
                        }
                        rect.top = i2 - iLJIIJ2;
                        if (locationInAncestor.length > 0) {
                            i3 = locationInAncestor[0];
                        } else {
                            i3 = 0;
                        }
                        rect.right = i3 + view.getWidth() + iLJIIJ3;
                        if (1 < locationInAncestor.length) {
                            i4 = locationInAncestor[1];
                        }
                        rect.bottom = i4 + view.getHeight() + iLJIIJ4;
                        TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                        final Rect rect2 = new Rect();
                        TouchDelegate touchDelegate2 = view2.getTouchDelegate();
                        if (touchDelegate2 instanceof C836770WlM) {
                            TouchDelegate touchDelegate3 = view2.getTouchDelegate();
                            Intrinsics.checkNotNull(touchDelegate3, "null cannot be cast to non-null type com.bytedance.android.live.soloktv.util.TouchDelegateComposite");
                            ((C836770WlM) touchDelegate3).LIZ(touchDelegate);
                            return;
                        } else {
                            if (touchDelegate2 != null) {
                                ?? r2 = new TouchDelegate(rect2, view2) { // from class: X.0WlM
                                    public static final /* synthetic */ int LIZIZ = 0;
                                    public final List<TouchDelegate> LIZ;

                                    public final void LIZ(TouchDelegate delegate) {
                                        Intrinsics.checkNotNullParameter(delegate, "delegate");
                                        ((ArrayList) this.LIZ).add(delegate);
                                    }

                                    @Override // android.view.TouchDelegate
                                    public final boolean onTouchEvent(MotionEvent event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        float x = event.getX();
                                        float y = event.getY();
                                        Iterator it = ((ArrayList) this.LIZ).iterator();
                                        while (true) {
                                            boolean z = false;
                                            while (it.hasNext()) {
                                                TouchDelegate touchDelegate4 = (TouchDelegate) it.next();
                                                event.setLocation(x, y);
                                                if (touchDelegate4.onTouchEvent(event) || z) {
                                                    z = true;
                                                }
                                            }
                                            return z;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(rect2, view2);
                                        Intrinsics.checkNotNullParameter(rect2, "bounds");
                                        Intrinsics.checkNotNullParameter(view2, "delegateView");
                                        this.LIZ = new ArrayList();
                                    }
                                };
                                TouchDelegate touchDelegate4 = view2.getTouchDelegate();
                                Intrinsics.checkNotNullExpressionValue(touchDelegate4, "getTouchDelegate(...)");
                                r2.LIZ(touchDelegate4);
                                r2.LIZ(touchDelegate);
                                view2.setTouchDelegate(r2);
                                return;
                            }
                            ?? r0 = new TouchDelegate(rect2, view2) { // from class: X.0WlM
                                public static final /* synthetic */ int LIZIZ = 0;
                                public final List<TouchDelegate> LIZ;

                                public final void LIZ(TouchDelegate delegate) {
                                    Intrinsics.checkNotNullParameter(delegate, "delegate");
                                    ((ArrayList) this.LIZ).add(delegate);
                                }

                                @Override // android.view.TouchDelegate
                                public final boolean onTouchEvent(MotionEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    float x = event.getX();
                                    float y = event.getY();
                                    Iterator it = ((ArrayList) this.LIZ).iterator();
                                    while (true) {
                                        boolean z = false;
                                        while (it.hasNext()) {
                                            TouchDelegate touchDelegate42 = (TouchDelegate) it.next();
                                            event.setLocation(x, y);
                                            if (touchDelegate42.onTouchEvent(event) || z) {
                                                z = true;
                                            }
                                        }
                                        return z;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(rect2, view2);
                                    Intrinsics.checkNotNullParameter(rect2, "bounds");
                                    Intrinsics.checkNotNullParameter(view2, "delegateView");
                                    this.LIZ = new ArrayList();
                                }
                            };
                            r0.LIZ(touchDelegate);
                            view2.setTouchDelegate(r0);
                            return;
                        }
                    }
                    return;
                }
                if (!(parent instanceof View)) {
                    return;
                } else {
                    view3 = (View) parent;
                }
            }
        }
    }
}
