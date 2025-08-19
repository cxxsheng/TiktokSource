package Y;

import X.C1065250dia;
import X.C847350X5u;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* loaded from: classes18.dex */
public class ARunnableS3S0202000_24 implements Runnable {
    public final int $t;
    public int i2;
    public int i3;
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

    public static final void run$0(ARunnableS3S0202000_24 aRunnableS3S0202000_24) {
        View view = (View) aRunnableS3S0202000_24.l0;
        int i = aRunnableS3S0202000_24.i2;
        int i2 = aRunnableS3S0202000_24.i3;
        View view2 = (View) aRunnableS3S0202000_24.l1;
        Rect rect = new Rect();
        view.setEnabled(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
        int i3 = rect.bottom;
        int i4 = rect.top;
        int i5 = (i - (i3 - i4)) / 2;
        rect.top = i4 - i5;
        rect.bottom = i3 + i5;
        int i6 = rect.right;
        int i7 = rect.left;
        int i8 = (i2 - (i6 - i7)) / 2;
        rect.left = i7 - i8;
        rect.right = i6 + i8;
        C1065250dia.LJFF(rect, view, view2);
    }

    public static final void run$1(ARunnableS3S0202000_24 aRunnableS3S0202000_24) {
        View view = (View) aRunnableS3S0202000_24.l0;
        ViewGroup viewGroup = (ViewGroup) aRunnableS3S0202000_24.l1;
        int i = aRunnableS3S0202000_24.i2;
        int i2 = aRunnableS3S0202000_24.i3;
        Rect rect = new Rect();
        view.setEnabled(true);
        C847350X5u.LIZIZ(viewGroup, view, rect);
        int i3 = rect.bottom;
        int i4 = rect.top;
        int i5 = (i - (i3 - i4)) / 2;
        rect.top = i4 - i5;
        rect.bottom = i3 + i5;
        int i6 = rect.right;
        int i7 = rect.left;
        int i8 = (i2 - (i6 - i7)) / 2;
        rect.left = i7 - i8;
        rect.right = i6 + i8;
        C1065250dia.LJFF(rect, view, viewGroup);
    }

    public ARunnableS3S0202000_24(int i, int i2, Object obj, Object obj2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
        this.i3 = i2;
    }
}
