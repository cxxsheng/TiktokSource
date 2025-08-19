package Y;

import X.C1FIY;
import X.C1G4H;
import X.C1G4J;
import X.C1G4K;
import X.C1G4O;
import X.C1G4Z;
import X.ViewOnClickListenerC2330451G4a;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputController;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressEventDelegate;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectProductTagContainerView;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectUserTagContainerView;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView;

/* loaded from: classes47.dex */
public class ATListenerS654S0100000_50 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS654S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$3(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            TagStickerController tagStickerController = ((C1G4H) aTListenerS654S0100000_50.l0).LIZIZ;
            C1G4J.LJI(tagStickerController.f12886t, tagStickerController.LJIJI(), "poi");
        }
        view.performClick();
        return false;
    }

    public static final boolean onTouch$8(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            ((C1G4Z) aTListenerS654S0100000_50.l0).a.LIZLLL();
        }
        ((C1G4Z) aTListenerS654S0100000_50.l0).performClick();
        return false;
    }

    public static final boolean onTouch$9(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            ((ViewOnClickListenerC2330451G4a) aTListenerS654S0100000_50.l0).a.LIZLLL();
        }
        ((ViewOnClickListenerC2330451G4a) aTListenerS654S0100000_50.l0).performClick();
        return false;
    }

    public static final boolean onTouch$0(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
            InputController inputController = (InputController) aTListenerS654S0100000_50.l0;
            ecomModuleClickEvent.LJI = "input";
            ecomModuleClickEvent.LIZLLL = inputController.j.invoke();
            ecomModuleClickEvent.LIZJ(inputController.i, null, null);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            TagStickerController tagStickerController = ((SelectProductTagContainerView) aTListenerS654S0100000_50.l0).a;
            C1G4J.LJI(tagStickerController.f12886t, tagStickerController.LJIJI(), "goods");
        }
        ((SelectProductTagContainerView) aTListenerS654S0100000_50.l0).performClick();
        return false;
    }

    public static final boolean onTouch$5(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            TagStickerController tagStickerController = ((SelectUserTagContainerView) aTListenerS654S0100000_50.l0).a;
            C1G4J.LJI(tagStickerController.f12886t, tagStickerController.LJIJI(), "user");
        }
        ((SelectUserTagContainerView) aTListenerS654S0100000_50.l0).performClick();
        return false;
    }

    public static final boolean onTouch$6(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            C1G4K.LJI(((C1G4O) aTListenerS654S0100000_50.l0).getCreationData(), Integer.valueOf(((C1G4O) aTListenerS654S0100000_50.l0).LJJJJLI()), "poi");
        }
        view.performClick();
        return false;
    }

    public static final boolean onTouch$7(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            C1G4K.LJI(((InfiniCameraPositionTagContainerView) aTListenerS654S0100000_50.l0).a.getCreationData(), Integer.valueOf(((InfiniCameraPositionTagContainerView) aTListenerS654S0100000_50.l0).a.LJJJJLI()), "shoot_position");
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS654S0100000_50 aTListenerS654S0100000_50, View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    ((LongPressEventDelegate) aTListenerS654S0100000_50.l0).getClass();
                    if (motionEvent.getX() == 0.0f && motionEvent.getY() == 0.0f) {
                        return false;
                    }
                    if (QmiHandler.hasMessages2(((LongPressEventDelegate) aTListenerS654S0100000_50.l0).LJI, 9527)) {
                        QmiHandler.removeMessages2(((LongPressEventDelegate) aTListenerS654S0100000_50.l0).LJI, 9527);
                    }
                    ((LongPressEventDelegate) aTListenerS654S0100000_50.l0).LIZ(false);
                    return true;
                }
            } else {
                ((LongPressEventDelegate) aTListenerS654S0100000_50.l0).getClass();
                LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aTListenerS654S0100000_50.l0;
                if (longPressEventDelegate.LIZLLL != null) {
                    if (QmiHandler.hasMessages2(longPressEventDelegate.LJI, 9527)) {
                        LongPressEventDelegate longPressEventDelegate2 = (LongPressEventDelegate) aTListenerS654S0100000_50.l0;
                        if (longPressEventDelegate2.LJFF) {
                            longPressEventDelegate2.LIZ.performClick();
                        }
                        QmiHandler.removeMessages2(((LongPressEventDelegate) aTListenerS654S0100000_50.l0).LJI, 9527);
                    }
                } else {
                    longPressEventDelegate.LIZ.performClick();
                }
                ((LongPressEventDelegate) aTListenerS654S0100000_50.l0).LIZ(false);
                return true;
            }
        } else {
            ((LongPressEventDelegate) aTListenerS654S0100000_50.l0).getClass();
            ((LongPressEventDelegate) aTListenerS654S0100000_50.l0).getClass();
            LongPressEventDelegate longPressEventDelegate3 = (LongPressEventDelegate) aTListenerS654S0100000_50.l0;
            if (longPressEventDelegate3.LIZLLL != null) {
                C1FIY c1fiy = longPressEventDelegate3.LJI;
                c1fiy.sendMessageDelayed(Message.obtain(c1fiy, 9527), ((LongPressEventDelegate) aTListenerS654S0100000_50.l0).LIZJ);
            }
            LongPressEventDelegate longPressEventDelegate4 = (LongPressEventDelegate) aTListenerS654S0100000_50.l0;
            longPressEventDelegate4.LJFF = true;
            longPressEventDelegate4.LIZ(true);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$2(Y.ATListenerS654S0100000_50 r9, android.view.View r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS654S0100000_50.onTouch$2(Y.ATListenerS654S0100000_50, android.view.View, android.view.MotionEvent):boolean");
    }
}
