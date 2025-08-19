package X;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HE4, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HE4 implements C1HEL {
    public final /* synthetic */ C1HE2 LIZ;

    public C1HE4(C1HE2 c1he2) {
        this.LIZ = c1he2;
    }

    public final void LIZIZ(float f, int i) {
        C1HE2 c1he2 = this.LIZ;
        float f2 = 255.0f * f;
        c1he2.j = f2;
        c1he2.setBackgroundColor(c1he2.LIZJ(f2));
        if (f <= 0.05d && i == 2) {
            List arrayList = this.LIZ.d.LJI;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            ImageView imageView = (ImageView) arrayList.get(this.LIZ.d.LIZ);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
    }

    public final void LIZ(int i, int i2, int i3) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        C1HE2 c1he2 = this.LIZ;
        c1he2.k = false;
        if (i2 == 100) {
            if (i != 1) {
                if (i == 2) {
                    c1he2.LJFF();
                    return;
                }
                return;
            }
            c1he2.LIZ();
            this.LIZ.b.setVisibility(0);
            C2358511HDy c2358511HDy = this.LIZ.a;
            if (c2358511HDy == null || (viewGroup2 = (ViewGroup) c2358511HDy.getParent()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c2358511HDy);
            return;
        }
        if (i != 1) {
            if (i != 2 || i3 != 201) {
                return;
            }
            c1he2.LJFF();
            return;
        }
        if (i3 != 201) {
            return;
        }
        c1he2.LIZ();
        this.LIZ.b.setVisibility(0);
        C2358511HDy c2358511HDy2 = this.LIZ.a;
        if (c2358511HDy2 == null || (viewGroup = (ViewGroup) c2358511HDy2.getParent()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2358511HDy2);
    }
}
