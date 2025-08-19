package Y;

import X.C850810XJc;
import X.C850840XJf;
import X.InterfaceC850860XJh;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class ATListenerS448S0200000_20 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS448S0200000_20(C850810XJc c850810XJc, int i) {
        this.$t = i;
        this.l1 = c850810XJc;
    }

    public ATListenerS448S0200000_20(Ref.FloatRef floatRef, TopClipboardPermissionDialog topClipboardPermissionDialog, int i) {
        this.$t = i;
        this.l0 = floatRef;
        this.l1 = topClipboardPermissionDialog;
    }

    public static final boolean onTouch$0(ATListenerS448S0200000_20 aTListenerS448S0200000_20, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action != 1 && action != 3) || ((Ref.FloatRef) aTListenerS448S0200000_20.l0).element - motionEvent.getY() <= UIUtils.dip2Px(((TopClipboardPermissionDialog) aTListenerS448S0200000_20.l1).i, 3.0f)) {
                return true;
            }
            ((TopClipboardPermissionDialog) aTListenerS448S0200000_20.l1).LIZ(true);
            return true;
        }
        ((Ref.FloatRef) aTListenerS448S0200000_20.l0).element = motionEvent.getY();
        return true;
    }

    public static final boolean onTouch$1(ATListenerS448S0200000_20 aTListenerS448S0200000_20, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        C850840XJf c850840XJf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                C850810XJc c850810XJc = (C850810XJc) aTListenerS448S0200000_20.l1;
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int i = c850810XJc.d;
                List<RectF> list = c850810XJc.e;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RectF rectF = (RectF) next;
                        if (i2 != i && new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom).contains(x, y)) {
                            c850840XJf = new C850840XJf(0, Integer.valueOf(i2), rectF);
                            break;
                        }
                        i2 = i3;
                    }
                    c850840XJf = new C850840XJf(-1, null, null);
                } else {
                    c850840XJf = new C850840XJf(-1, null, null);
                }
                aTListenerS448S0200000_20.l0 = c850840XJf;
                if (c850840XJf.LIZ == 0) {
                    Integer num = c850840XJf.LIZIZ;
                    int selectedIndex = ((C850810XJc) aTListenerS448S0200000_20.l1).getSelectedIndex();
                    if (num == null || num.intValue() != selectedIndex) {
                        return true;
                    }
                }
                return false;
            }
            if (numValueOf.intValue() == 1) {
                C850840XJf c850840XJf2 = (C850840XJf) aTListenerS448S0200000_20.l0;
                aTListenerS448S0200000_20.l0 = null;
                if (c850840XJf2 == null || c850840XJf2.LIZ != 0) {
                    return false;
                }
                Integer num2 = c850840XJf2.LIZIZ;
                if (num2 != null) {
                    ((C850810XJc) aTListenerS448S0200000_20.l1).setSelectedIndex(num2.intValue());
                }
                Iterator<InterfaceC850860XJh> it2 = ((C850810XJc) aTListenerS448S0200000_20.l1).w.iterator();
                while (it2.hasNext()) {
                    it2.next().onClick();
                }
                return true;
            }
            if (numValueOf.intValue() == 3) {
                aTListenerS448S0200000_20.l0 = null;
            }
        }
        return false;
    }
}
