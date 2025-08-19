package Y;

import X.C1065250dia;
import X.C847350X5u;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* loaded from: classes18.dex */
public class ARunnableS39S0201000_24 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS39S0201000_24 aRunnableS39S0201000_24) {
        View view = (View) aRunnableS39S0201000_24.l0;
        ViewGroup viewGroup = (ViewGroup) aRunnableS39S0201000_24.l1;
        int i = aRunnableS39S0201000_24.i2;
        Rect rect = new Rect();
        view.setEnabled(true);
        C847350X5u.LIZIZ(viewGroup, view, rect);
        int i2 = rect.right;
        int i3 = rect.left;
        int i4 = (i - (i2 - i3)) / 2;
        rect.left = i3 - i4;
        rect.right = i2 + i4;
        C1065250dia.LJFF(rect, view, viewGroup);
    }

    public static final void run$1(ARunnableS39S0201000_24 aRunnableS39S0201000_24) {
        View view = (View) aRunnableS39S0201000_24.l0;
        int i = aRunnableS39S0201000_24.i2;
        View view2 = (View) aRunnableS39S0201000_24.l1;
        Rect rect = new Rect();
        view.setEnabled(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
        int i2 = rect.bottom;
        int i3 = rect.top;
        int i4 = (i - (i2 - i3)) / 2;
        rect.top = i3 - i4;
        rect.bottom = i2 + i4;
        C1065250dia.LJFF(rect, view, view2);
    }

    public ARunnableS39S0201000_24(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
