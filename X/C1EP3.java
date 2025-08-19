package X;

import Y.ARunnableS344S0100000_6;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdk.feed.banner.BannerViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1EP3, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EP3 implements ViewPager.OnPageChangeListener {
    public final ViewPager a;
    public final C0OCB b;
    public final String c;
    public boolean d;
    public int e;
    public boolean f = true;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        C2284931EOy c2284931EOy;
        List<C264250AHc> list;
        int size;
        this.e = i;
        if (!this.d) {
            return;
        }
        ViewPager viewPager = this.a;
        C0OCB c0ocb = this.b;
        int i2 = C1EP2.f4807m;
        TimonTransmit.android_view_View_removeCallbacks(viewPager, c0ocb);
        TimonTransmit.android_view_View_postDelayed(viewPager, c0ocb, 5000L);
        if (this.f && this.a.getAdapter() != null && (list = (c2284931EOy = (C2284931EOy) this.a.getAdapter()).d) != null && !((ArrayList) list).isEmpty() && i >= 0) {
            C264250AHc c264250AHc = (C264250AHc) ((ArrayList) c2284931EOy.d).get(i % ((ArrayList) c2284931EOy.d).size());
            if (c264250AHc != null) {
                HashMap map = new HashMap();
                map.put("show_source", this.c);
                map.put("banner_id", String.valueOf(c264250AHc.getId()));
                map.put("banner_page", "more_anchor");
                List<C264250AHc> list2 = ((C2284931EOy) this.a.getAdapter()).d;
                if (list2 == null) {
                    size = 0;
                } else {
                    size = ((ArrayList) list2).size();
                }
                if (size > 0) {
                    map.put("index", String.valueOf((this.e % size) + 1));
                }
                C0B3N.LIZLLL("banner_show", map);
                ViewPager viewPager2 = this.a;
                if (viewPager2 instanceof BannerViewPager) {
                    BannerViewPager bannerViewPager = (BannerViewPager) viewPager2;
                    MotionEvent motionEvent = bannerViewPager.e;
                    if (motionEvent == null || motionEvent.getAction() == 3 || bannerViewPager.e.getAction() == 1) {
                        TimonTransmit.android_view_View_post(bannerViewPager, new ARunnableS344S0100000_6(bannerViewPager, 29));
                    }
                }
            }
        }
    }

    public C1EP3(ViewPager viewPager, C0OCB c0ocb, String str) {
        this.a = viewPager;
        this.b = c0ocb;
        this.c = str;
    }
}
