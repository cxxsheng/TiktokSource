package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import Y.ATListenerS653S0100000_49;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.banner.RoundIndicatorView;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1EP1, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EP1 extends C0BF6<FeedItem> {
    public final ViewPager c;
    public final RoundIndicatorView d;
    public C2284931EOy e;
    public final C0OCB f;
    public final C1EP3 g;
    public List<C264250AHc> h;
    public final String i;
    public boolean j;
    public final InterfaceC2284941EOz k;
    public final ViewGroup l;

    @Override // X.C0BF6
    public final void onViewAttachedToWindow() {
        this.a = true;
        this.j = true;
        C1EP3 c1ep3 = this.g;
        if (c1ep3 != null) {
            c1ep3.f = true;
        }
        start();
    }

    @Override // X.C0BF6
    public final void onViewDetachedFromWindow() {
        this.a = false;
        this.j = false;
        C1EP3 c1ep3 = this.g;
        if (c1ep3 != null) {
            c1ep3.f = false;
        }
        stop();
    }

    public final void stop() {
        TimonTransmit.android_view_View_removeCallbacks(this.c, this.f);
        this.c.clearOnPageChangeListeners();
        C1EP3 c1ep3 = this.g;
        if (c1ep3 != null) {
            c1ep3.d = false;
        }
    }

    public final void start() {
        View view;
        ViewPager viewPager;
        if (this.j && (view = this.itemView) != null && view.getVisibility() == 0) {
            j2(this.h);
            List<C264250AHc> list = this.h;
            if (list != null && list.size() > 1 && (viewPager = this.c) != null && this.d != null) {
                C1EP3 c1ep3 = this.g;
                if (c1ep3 != null) {
                    c1ep3.d = true;
                }
                viewPager.clearOnPageChangeListeners();
                this.c.addOnPageChangeListener(this.g);
                this.d.setViewPager(this.c);
                ViewPager viewPager2 = this.c;
                C0OCB c0ocb = this.f;
                TimonTransmit.android_view_View_removeCallbacks(viewPager2, c0ocb);
                TimonTransmit.android_view_View_postDelayed(viewPager2, c0ocb, 5000L);
            }
        }
    }

    public final void j2(List<C264250AHc> list) {
        int i;
        String str;
        String enterFromMerge;
        C1EP3 c1ep3 = this.g;
        if (c1ep3 != null) {
            i = c1ep3.e;
        } else {
            i = 0;
        }
        if (list != null && !list.isEmpty() && this.j) {
            C264250AHc c264250AHc = list.get(i % list.size());
            HashMap map = new HashMap();
            map.put("show_source", this.i);
            map.put("banner_id", String.valueOf(c264250AHc.getId()));
            map.put("banner_page", "more_anchor");
            if (OrientationUtils.LJIIL()) {
                str = "landscape";
            } else {
                str = "portrait";
            }
            map.put("screen_direction", str);
            try {
                enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.vie.dra43", "moc1banfirs", "java/lang/Exception", ProfileManager.VERSION);
                enterFromMerge = "drawer_null";
            }
            map.put("enter_from_merge", enterFromMerge);
            map.put("enter_method", "drawer_cover");
            C0B3N.LIZLLL("banner_show", map);
        }
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) throws Resources.NotFoundException {
        List<C264250AHc> list;
        List<C264250AHc> list2;
        int measuredWidth;
        FeedItem feedItem2 = feedItem;
        if (feedItem2 != null && (list = feedItem2.banners) != null && (list2 = this.h) != list) {
            if (list2 != null && list2.size() == list.size()) {
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    C264250AHc c264250AHc = list2.get(i2);
                    C264250AHc c264250AHc2 = list.get(i2);
                    if ((c264250AHc == null || c264250AHc.LIZ(c264250AHc2)) && (c264250AHc2 == null || c264250AHc2.LIZ(c264250AHc))) {
                    }
                }
                return;
            }
            j2(list);
            TimonTransmit.android_view_View_removeCallbacks(this.c, this.f);
            this.h = list;
            this.c.setAdapter(null);
            if (!list.isEmpty()) {
                ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
                Iterator<C264250AHc> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        C264250AHc next = it.next();
                        if (next != null && next.LJI() != 0) {
                            measuredWidth = (this.l.getMeasuredWidth() * next.LIZIZ()) / next.LJI();
                            break;
                        }
                    } else {
                        measuredWidth = 0;
                        break;
                    }
                }
                if (measuredWidth != layoutParams.height) {
                    layoutParams.height = measuredWidth;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
                }
                if (this.e == null) {
                    this.e = new C2284931EOy(this.itemView.getContext(), LayoutInflater.from(this.itemView.getContext()), this.i, this.k);
                }
                C2284931EOy c2284931EOy = this.e;
                List<C264250AHc> list3 = this.h;
                ((ArrayList) c2284931EOy.d).clear();
                if (list3 != null) {
                    ((ArrayList) c2284931EOy.d).addAll(list3);
                }
                c2284931EOy.notifyDataSetChanged();
                this.c.setAdapter(this.e);
                if (this.h.size() > 1) {
                    ViewPager viewPager = this.c;
                    C0OCB c0ocb = this.f;
                    TimonTransmit.android_view_View_removeCallbacks(viewPager, c0ocb);
                    TimonTransmit.android_view_View_postDelayed(viewPager, c0ocb, 5000L);
                    this.c.clearOnPageChangeListeners();
                    this.c.addOnPageChangeListener(this.g);
                    C1EP3 c1ep3 = this.g;
                    if (c1ep3 != null) {
                        c1ep3.d = true;
                    }
                    this.d.setViewPager(this.c);
                    this.d.setVisibility(0);
                    this.d.setCount(list.size());
                    this.c.setCurrentItem(this.h.size() * (UserPublishActiveness.INVALID_VALUE / (this.h.size() * 2)));
                    return;
                }
                this.d.setVisibility(8);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
            layoutParams2.height = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams2);
            this.e = null;
            this.d.setVisibility(8);
        }
    }

    public C1EP1(View view, C0B8Y c0b8y, FeedDataKey feedDataKey, PublishSubject<Object> publishSubject, PublishSubject<Object> publishSubject2, PublishSubject<Boolean> publishSubject3, InterfaceC2284941EOz interfaceC2284941EOz, ViewGroup viewGroup) {
        super(view);
        this.l = viewGroup;
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        this.c = viewPager;
        RoundIndicatorView roundIndicatorView = (RoundIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.indicator);
        this.d = roundIndicatorView;
        view.getContext();
        String str = feedDataKey.b;
        this.i = str;
        this.k = interfaceC2284941EOz;
        C0OCB c0ocb = new C0OCB(viewPager);
        this.f = c0ocb;
        TimonTransmit.android_view_View_removeCallbacks(viewPager, c0ocb);
        C1EP3 c1ep3 = new C1EP3(viewPager, c0ocb, str);
        this.g = c1ep3;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager, new ATListenerS653S0100000_49(this, 5));
        roundIndicatorView.setViewPager(viewPager);
        ViewPager viewPager2 = roundIndicatorView.k;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(c1ep3);
        }
        if (c0b8y != null) {
            c0b8y.LIZ(viewPager, view);
        }
        publishSubject3.subscribe(new AConsumerS136S0100000_49(this, 62), new AConsumerS182S0000000_19(2));
        publishSubject.subscribe(new AConsumerS136S0100000_49(this, 63), new AConsumerS182S0000000_19(2));
        publishSubject2.subscribe(new AConsumerS136S0100000_49(this, 64), new AConsumerS182S0000000_19(2));
    }
}
