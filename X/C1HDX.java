package X;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HDX, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HDX implements InterfaceC2358501HDx {
    public final /* synthetic */ C1HDQ LIZ;

    public C1HDX(C1HDQ c1hdq) {
        this.LIZ = c1hdq;
    }

    public final void LIZIZ(float f, int i) {
        C1HDQ c1hdq = this.LIZ;
        float f2 = 255.0f * f;
        c1hdq.i = f2;
        c1hdq.setBackgroundColor(c1hdq.LIZJ(f2));
        C1HDW c1hdw = this.LIZ.d;
        if (c1hdw != null && f <= 0.05d && i == 2) {
            List arrayList = c1hdw.LJI;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            ImageView imageView = (ImageView) arrayList.get(this.LIZ.d.LIZ);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
    }

    public final void LIZ(int i, int i2, int i3) throws Throwable {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        C1HDQ c1hdq = this.LIZ;
        c1hdq.j = false;
        if (i2 == 100) {
            if (i != 1) {
                if (i == 2) {
                    c1hdq.LJFF();
                }
            } else {
                c1hdq.LIZ();
                BounceBackViewPager bounceBackViewPager = this.LIZ.b;
                if (bounceBackViewPager != null) {
                    bounceBackViewPager.setVisibility(0);
                }
                C2358461HDt c2358461HDt = this.LIZ.a;
                if (c2358461HDt != null && (viewGroup2 = (ViewGroup) c2358461HDt.getParent()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c2358461HDt);
                }
            }
        } else if (i != 1) {
            if (i == 2 && i3 == 201) {
                c1hdq.LJFF();
            }
        } else if (i3 == 201) {
            c1hdq.LIZ();
            BounceBackViewPager bounceBackViewPager2 = this.LIZ.b;
            if (bounceBackViewPager2 != null) {
                bounceBackViewPager2.setVisibility(0);
            }
            C2358461HDt c2358461HDt2 = this.LIZ.a;
            if (c2358461HDt2 != null && (viewGroup = (ViewGroup) c2358461HDt2.getParent()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2358461HDt2);
            }
        }
        this.LIZ.getClass();
    }
}
