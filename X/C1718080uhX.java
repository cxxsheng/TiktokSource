package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718080uhX implements InterfaceC1718350uhy {
    public final List<View> LIZ;
    public final InterfaceC1718340uhx LIZIZ;
    public View LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1718350uhy
    public void onLongTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        InterfaceC1718340uhx interfaceC1718340uhx;
        for (View view : this.LIZ) {
            if (view instanceof ViewGroup) {
                for (View viewLIZ : ViewKt.getChildren(view)) {
                    if (LIZ(motionEvent, viewLIZ) != null) {
                    }
                }
            } else {
                viewLIZ = LIZ(motionEvent, view);
            }
            if (viewLIZ != null) {
                if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                    if (numValueOf.intValue() == 2) {
                        if (!Intrinsics.areEqual(this.LIZJ, viewLIZ)) {
                            this.LIZLLL = false;
                            View view2 = this.LIZJ;
                            if (view2 != null && (interfaceC1718340uhx = this.LIZIZ) != null) {
                                interfaceC1718340uhx.LIZJ(view2);
                            }
                        }
                        if (!this.LIZLLL) {
                            this.LIZLLL = true;
                            InterfaceC1718340uhx interfaceC1718340uhx2 = this.LIZIZ;
                            if (interfaceC1718340uhx2 != null) {
                                interfaceC1718340uhx2.LIZIZ(viewLIZ);
                            }
                        }
                    } else if (numValueOf.intValue() == 1) {
                        InterfaceC1718340uhx interfaceC1718340uhx3 = this.LIZIZ;
                        if (interfaceC1718340uhx3 != null) {
                            interfaceC1718340uhx3.LIZ(viewLIZ);
                        }
                        viewLIZ.performClick();
                    } else {
                        numValueOf.intValue();
                    }
                }
                this.LIZJ = viewLIZ;
                return;
            }
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            InterfaceC1718340uhx interfaceC1718340uhx4 = this.LIZIZ;
            if (interfaceC1718340uhx4 != null) {
                interfaceC1718340uhx4.LIZJ(view3);
            }
            this.LIZJ = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1718080uhX(List<? extends View> targetReceiverViews, InterfaceC1718340uhx interfaceC1718340uhx) {
        Intrinsics.checkNotNullParameter(targetReceiverViews, "targetReceiverViews");
        this.LIZ = targetReceiverViews;
        this.LIZIZ = interfaceC1718340uhx;
    }

    public static View LIZ(MotionEvent motionEvent, View view) {
        int rawX;
        int rawY;
        int i;
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        if (motionEvent != null) {
            rawX = (int) motionEvent.getRawX();
            rawY = (int) motionEvent.getRawY();
        } else {
            rawX = 0;
            rawY = 0;
        }
        int i2 = iArr[0];
        if (rawX > i2 && rawX < i2 + view.getWidth() && rawY > (i = iArr[1]) && rawY < i + view.getHeight()) {
            return view;
        }
        return null;
    }
}
