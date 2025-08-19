package Y;

import X.AbstractC452850Hia;
import X.C0HZA;
import X.C452880Hid;
import X.InterfaceC452910Hig;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class ATListenerS215S0300000_10 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return false;
        }
    }

    public static final boolean onTouch$2(ATListenerS215S0300000_10 aTListenerS215S0300000_10, View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long downTime = motionEvent.getDownTime();
        String strLJIIIZ = ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[expandTopEmptyAreaView-onTouch]x:");
        sb.append(x);
        sb.append(" y:");
        sb.append((int) y);
        sb.append(" viewHeight:");
        sb.append(((C452880Hid) aTListenerS215S0300000_10.l0).LJIJJ.getHeight());
        sb.append(" downTime:");
        sb.append(downTime);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        if (y <= 0.0f && x <= 0.0f) {
            AbstractC452850Hia abstractC452850Hia = (AbstractC452850Hia) aTListenerS215S0300000_10.l2;
            abstractC452850Hia.o = downTime;
            abstractC452850Hia.LIZLLL((InterfaceC452910Hig) aTListenerS215S0300000_10.l1);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS215S0300000_10 aTListenerS215S0300000_10, View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float height = ((C452880Hid) aTListenerS215S0300000_10.l0).LJIILIIL.getHeight() - y;
        long downTime = motionEvent.getDownTime();
        String strLJIIIZ = ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[fullToastView-onTouch]x:");
        sb.append(x);
        sb.append(" y:");
        sb.append((int) y);
        sb.append(" viewHeight:");
        sb.append(((C452880Hid) aTListenerS215S0300000_10.l0).LJIILIIL.getHeight());
        sb.append(" downTime:");
        sb.append(downTime);
        sb.append(" yFromBottom:");
        sb.append(height);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        if (x > 0.0f && y > 0.0f) {
            AbstractC452850Hia abstractC452850Hia = (AbstractC452850Hia) aTListenerS215S0300000_10.l2;
            Rect rect = abstractC452850Hia.w;
            if (rect != null && x >= rect.left && x <= rect.right) {
                int i = abstractC452850Hia.x.bottom;
                int i2 = i - rect.bottom;
                int i3 = i - rect.top;
                if (height > i2 && height < i3) {
                    C0HZA.LIZIZ(abstractC452850Hia.LJIIIZ(), "[rejectButtonView-onTouch]find user click full tst agree button");
                    ((InterfaceC452910Hig) aTListenerS215S0300000_10.l1).LIZIZ("user_click_tst_dialog_agree");
                    return false;
                }
            }
            Rect rect2 = abstractC452850Hia.v;
            if (rect2 != null && x >= rect2.left && x <= rect2.right) {
                int i4 = abstractC452850Hia.x.bottom;
                int i5 = i4 - rect2.bottom;
                int i6 = i4 - rect2.top;
                if (height > i5 && height < i6) {
                    C0HZA.LIZIZ(abstractC452850Hia.LJIIIZ(), "[rejectButtonView-onTouch]find user click full tst reject button");
                    ((InterfaceC452910Hig) aTListenerS215S0300000_10.l1).LIZLLL();
                    return false;
                }
            }
        }
        ((InterfaceC452910Hig) aTListenerS215S0300000_10.l1).LIZ();
        return false;
    }

    public static final boolean onTouch$1(ATListenerS215S0300000_10 aTListenerS215S0300000_10, View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long downTime = motionEvent.getDownTime();
        String strLJIIIZ = ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[agreeButtonView-onTouch]x:");
        sb.append(x);
        sb.append(" y:");
        sb.append((int) y);
        sb.append(" viewHeight:");
        sb.append(((View) aTListenerS215S0300000_10.l0).getHeight());
        sb.append(" downTime:");
        sb.append(downTime);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        if (x > 0.0f && y > 0.0f && x < ((View) aTListenerS215S0300000_10.l0).getWidth() && y < ((View) aTListenerS215S0300000_10.l0).getHeight()) {
            C0HZA.LIZIZ(((AbstractC452850Hia) aTListenerS215S0300000_10.l2).LJIIIZ(), "[agreeButtonView-onTouch]user click sts agree button");
            ((InterfaceC452910Hig) aTListenerS215S0300000_10.l1).LIZIZ("user_click_tst_dialog_agree");
            return false;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS215S0300000_10 aTListenerS215S0300000_10, View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long downTime = motionEvent.getDownTime();
        String strLJIIIZ = ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hostCustomView-onTouch]x:");
        sb.append(x);
        sb.append(" y:");
        sb.append((int) y);
        sb.append(" viewHeight:");
        sb.append(((C452880Hid) aTListenerS215S0300000_10.l0).LJIILJJIL.getHeight());
        sb.append(" downTime:");
        sb.append(downTime);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        if (y <= 0.0f && x <= 0.0f) {
            AbstractC452850Hia abstractC452850Hia = (AbstractC452850Hia) aTListenerS215S0300000_10.l2;
            abstractC452850Hia.p = downTime;
            abstractC452850Hia.LIZLLL((InterfaceC452910Hig) aTListenerS215S0300000_10.l1);
        }
        if (x > 0.0f && y > 0.0f) {
            int i = (int) (r1.i.LJJIIJZLJL + y);
            String strLJIIIZ2 = ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).LJIIIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[hostCustomView-onTouch]mClickViewMap size:");
            sb2.append(((HashMap) ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).u).size());
            sb2.append(" adjustY:");
            sb2.append(i);
            C0HZA.LIZIZ(strLJIIIZ2, StringBuilderCache.release(sb2));
            if (!((HashMap) ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).u).isEmpty()) {
                for (Rect rect : ((HashMap) ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).u).keySet()) {
                    if (rect.contains((int) x, i)) {
                        View view2 = (View) ((HashMap) ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).u).get(rect);
                        String strLJIIIZ3 = ((AbstractC452850Hia) aTListenerS215S0300000_10.l2).LJIIIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[hostCustomView-onTouch]find click view,callback click to ");
                        sb3.append(view2);
                        C0HZA.LIZIZ(strLJIIIZ3, StringBuilderCache.release(sb3));
                        if (view2 != null) {
                            view2.performClick();
                            ((InterfaceC452910Hig) aTListenerS215S0300000_10.l1).LIZJ();
                        }
                    }
                }
            }
        }
        return false;
    }

    public ATListenerS215S0300000_10(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.l1 = obj3;
    }
}
