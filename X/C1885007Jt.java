package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1885007Jt extends LiveRecyclableWidget {
    public final C06RE a;
    public final ITabView.Scene b;
    public ViewPager c;
    public LivePagerSlidingTabStrip d;
    public final CompositeDisposable e;
    public ImageView f;
    public C1889607Ln g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d402f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.e.clear();
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            viewPager.clearOnPageChangeListeners();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.d = (LivePagerSlidingTabStrip) findViewById(R.id.zvu);
        this.c = (ViewPager) findViewById(R.id.viewpager);
        this.f = (ImageView) findViewById(R.id.close);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws Resources.NotFoundException {
        List<C1889807Lp> list;
        List<C1889807Lp> list2;
        String tabName;
        List<C1889807Lp> list3;
        C1889807Lp c1889807Lp;
        ITabView.TabType tabType;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1889607Ln c1889607Ln = new C1889607Ln(dataCenter, this.b, new ALambdaS834S0100000_3(this, 386));
        this.g = c1889607Ln;
        c1889607Ln.LJJIFFI();
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            viewPager.setAdapter(this.g);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip = this.d;
        if (livePagerSlidingTabStrip != null) {
            livePagerSlidingTabStrip.setViewPager(this.c);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = this.d;
        if (livePagerSlidingTabStrip2 != null) {
            livePagerSlidingTabStrip2.setTabTextSelectColor(ColorStateList.valueOf(-1));
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip3 = this.d;
        boolean z = false;
        if (livePagerSlidingTabStrip3 != null) {
            livePagerSlidingTabStrip3.setIndicatorBottomMargin(0);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip4 = this.d;
        if (livePagerSlidingTabStrip4 != null) {
            livePagerSlidingTabStrip4.setIncludeFontPadding(false);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip5 = this.d;
        if (livePagerSlidingTabStrip5 != null) {
            livePagerSlidingTabStrip5.setTextSelectedStyle(1);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip6 = this.d;
        if (livePagerSlidingTabStrip6 != null) {
            livePagerSlidingTabStrip6.setTypeface(null, 0);
        }
        C1889607Ln c1889607Ln2 = this.g;
        if (c1889607Ln2 != null && (list2 = c1889607Ln2.d) != null && ((ArrayList) list2).size() > 0) {
            HashMap map = new HashMap();
            C1889607Ln c1889607Ln3 = this.g;
            if (c1889607Ln3 == null || (list3 = c1889607Ln3.d) == null || (c1889807Lp = (C1889807Lp) ((ArrayList) list3).get(0)) == null || (tabType = c1889807Lp.LIZ) == null || (tabName = tabType.getTabName()) == null) {
                tabName = "";
            }
            map.put("tab_name", tabName);
            Map<String, String> mapLIZ = C1883507Je.LIZ(this.dataCenter);
            if (mapLIZ != null) {
                map.putAll(mapLIZ);
            }
            AnonymousClass0701.LJIIJJI().sendLog("livesdk_relevant_live_panel_show", map, new Object[0]);
            ViewPager viewPager2 = this.c;
            if (viewPager2 != null) {
                TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.07K1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1889607Ln c1889607Ln4;
                        if (this.a.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && (c1889607Ln4 = this.a.g) != null) {
                            c1889607Ln4.onPageSelected(0);
                        }
                    }
                });
            }
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip7 = this.d;
        if (livePagerSlidingTabStrip7 != null) {
            C1889607Ln c1889607Ln4 = this.g;
            if (c1889607Ln4 != null && (list = c1889607Ln4.d) != null && ((ArrayList) list).size() > 1) {
                z = true;
            }
            livePagerSlidingTabStrip7.setEnableIndicator(z);
        }
        ViewPager viewPager3 = this.c;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.07Jw
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C1889607Ln c1889607Ln5;
                    List<C1889807Lp> list4;
                    String tabName2;
                    List<C1889807Lp> list5;
                    C1889807Lp c1889807Lp2;
                    ITabView.TabType tabType2;
                    if (i >= 0 && (c1889607Ln5 = this.a.g) != null && (list4 = c1889607Ln5.d) != null && i < ((ArrayList) list4).size()) {
                        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                        C1889607Ln c1889607Ln6 = this.a.g;
                        if (c1889607Ln6 == null || (list5 = c1889607Ln6.d) == null || (c1889807Lp2 = (C1889807Lp) ((ArrayList) list5).get(i)) == null || (tabType2 = c1889807Lp2.LIZ) == null || (tabName2 = tabType2.getTabName()) == null) {
                            tabName2 = "";
                        }
                        interfaceC18484075rLJIIJJI.sendLog("livesdk_relevant_live_panel_tab_change", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", tabName2)), new Object[0]);
                    }
                    C1889607Ln c1889607Ln7 = this.a.g;
                    if (c1889607Ln7 != null) {
                        c1889607Ln7.onPageSelected(i);
                    }
                }
            });
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(this.dataCenter);
        if (interfaceC1784806s7LIZ != null) {
            RxUtilKt.LIZIZ(interfaceC1784806s7LIZ.bE().onEvent().subscribe(new AConsumerS91S0100000_3(this, 572)), this.e);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS41S0100000_3(this, 221));
        }
    }

    public C1885007Jt(C07JO callback, ITabView.Scene scene) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = callback;
        this.b = scene;
        this.e = new CompositeDisposable();
    }
}
