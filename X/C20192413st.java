package X;

import Y.ARunnableS45S0101000_40;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.location.LocationService;
import com.ss.android.ugc.aweme.feed.service.ILocationService;
import com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate;
import com.ss.android.ugc.aweme.feed.util.ErrorType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.Triple;

/* renamed from: X.13st, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20192413st implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ C20234613zh a;

    public C20192413st(C20234613zh c20234613zh) {
        this.a = c20234613zh;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.a.u2.h.setValue(Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        ILocationService iLocationServiceLIZIZ;
        if (C3103012c.LIZ) {
            ThreadPoolHelper.getIOExecutor().submit(new ARunnableS45S0101000_40(this, i, 0));
        } else {
            this.a.getClass();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocationService.class, false);
            if (serviceFromMap != null) {
                iLocationServiceLIZIZ = (ILocationService) serviceFromMap;
            } else {
                iLocationServiceLIZIZ = LocationService.LIZIZ();
            }
            iLocationServiceLIZIZ.LIZ(i, TokenCert.with("bpea-follow_feed_tryToLocate_index"));
        }
        int iIntValue = ((Integer) this.a.g2.get("key_last_read_Index", 0)).intValue();
        FollowFeedLastReadViewDelegate.LJIILIIL.getClass();
        if (i > 0 && iIntValue == i) {
            this.a.g2.bl1(Boolean.TRUE, "key_show_last_read_view");
        }
        C20192613sv c20192613sv = this.a.u2;
        if (c20192613sv != null) {
            c20192613sv.g.setValue(Integer.valueOf(i));
        }
        if (i == 1) {
            C20220513xQ.LIZJ(ErrorType.SLIDE_NOT_PLAY);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        C20192613sv c20192613sv = this.a.u2;
        if (c20192613sv != null) {
            c20192613sv.f.setValue(new Triple<>(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)));
        }
    }
}
