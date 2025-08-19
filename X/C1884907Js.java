package X;

import Y.AConsumerS91S0100000_3;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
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

/* renamed from: X.07Js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1884907Js extends LiveRecyclableWidget {
    public final C07JQ a;
    public final CompositeDisposable b;
    public ViewPager c;
    public LivePagerSlidingTabStrip d;
    public C1889607Ln e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f3f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.b.clear();
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            viewPager.clearOnPageChangeListeners();
        }
    }

    public final void Ig() {
        C1889607Ln c1889607Ln = this.e;
        if (c1889607Ln != null && c1889607Ln.getCount() > 1) {
            LivePagerSlidingTabStrip livePagerSlidingTabStrip = this.d;
            if (livePagerSlidingTabStrip != null) {
                livePagerSlidingTabStrip.setEnableIndicator(true);
            }
            LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = this.d;
            if (livePagerSlidingTabStrip2 != null) {
                livePagerSlidingTabStrip2.setTextSize(UtilityKotlinExtentionsKt.LJIIJ(15));
            }
            LivePagerSlidingTabStrip livePagerSlidingTabStrip3 = this.d;
            if (livePagerSlidingTabStrip3 != null) {
                LayoutParamExtensionsKt.LJIIJ(livePagerSlidingTabStrip3, UtilityKotlinExtentionsKt.LJIIJ(44));
            }
        } else {
            LivePagerSlidingTabStrip livePagerSlidingTabStrip4 = this.d;
            if (livePagerSlidingTabStrip4 != null) {
                livePagerSlidingTabStrip4.setEnableIndicator(false);
            }
            LivePagerSlidingTabStrip livePagerSlidingTabStrip5 = this.d;
            if (livePagerSlidingTabStrip5 != null) {
                livePagerSlidingTabStrip5.setTextSize(UtilityKotlinExtentionsKt.LJIIJ(17));
            }
            LivePagerSlidingTabStrip livePagerSlidingTabStrip6 = this.d;
            if (livePagerSlidingTabStrip6 != null) {
                LayoutParamExtensionsKt.LJIIJ(livePagerSlidingTabStrip6, UtilityKotlinExtentionsKt.LJIIJ(52));
            }
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (C1883707Jg.LJIIIZ(C1883907Ji.LJ(dataCenter))) {
            LivePagerSlidingTabStrip livePagerSlidingTabStrip7 = this.d;
            if (livePagerSlidingTabStrip7 != null) {
                LayoutParamExtensionsKt.LJIIL(livePagerSlidingTabStrip7, UtilityKotlinExtentionsKt.LJIIJ(0));
                return;
            }
            return;
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        if (RoomKt.LIZ(C1883907Ji.LJ(dataCenter2))) {
            LivePagerSlidingTabStrip livePagerSlidingTabStrip8 = this.d;
            if (livePagerSlidingTabStrip8 == null) {
                return;
            }
            LayoutParamExtensionsKt.LJIIL(livePagerSlidingTabStrip8, UtilityKotlinExtentionsKt.LJIIJ(8));
            return;
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip9 = this.d;
        if (livePagerSlidingTabStrip9 == null) {
            return;
        }
        LayoutParamExtensionsKt.LJIIL(livePagerSlidingTabStrip9, UtilityKotlinExtentionsKt.LJIIJ(0));
    }

    public C1884907Js(C07JL callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = new CompositeDisposable();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.d = (LivePagerSlidingTabStrip) findViewById(R.id.zvu);
        this.c = (ViewPager) findViewById(R.id.viewpager);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws Resources.NotFoundException {
        List<C1889807Lp> list;
        String tabName;
        List<C1889807Lp> list2;
        C1889807Lp c1889807Lp;
        ITabView.TabType tabType;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1889607Ln c1889607Ln = new C1889607Ln(dataCenter, ITabView.Scene.SCENE_LANDSCAPE, new ALambdaS834S0100000_3(this, 377));
        this.e = c1889607Ln;
        c1889607Ln.LJJIFFI();
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            viewPager.setAdapter(this.e);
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
        if (livePagerSlidingTabStrip3 != null) {
            livePagerSlidingTabStrip3.setIndicatorBottomMargin(UtilityKotlinExtentionsKt.LJIIJ(3));
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip4 = this.d;
        if (livePagerSlidingTabStrip4 != null) {
            livePagerSlidingTabStrip4.setTextSelectedStyle(1);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip5 = this.d;
        if (livePagerSlidingTabStrip5 != null) {
            livePagerSlidingTabStrip5.setTypeface(null, 0);
        }
        Ig();
        C1889607Ln c1889607Ln2 = this.e;
        if (c1889607Ln2 != null && (list = c1889607Ln2.d) != null && ((ArrayList) list).size() > 0) {
            HashMap map = new HashMap();
            C1889607Ln c1889607Ln3 = this.e;
            if (c1889607Ln3 == null || (list2 = c1889607Ln3.d) == null || (c1889807Lp = (C1889807Lp) ((ArrayList) list2).get(0)) == null || (tabType = c1889807Lp.LIZ) == null || (tabName = tabType.getTabName()) == null) {
                tabName = "";
            }
            map.put("tab_name", tabName);
            Map<String, String> mapLIZ = C1883507Je.LIZ(this.dataCenter);
            if (mapLIZ != null) {
                map.putAll(mapLIZ);
            }
            AnonymousClass0701.LJIIJJI().sendLog("livesdk_relevant_live_panel_show", map, C274780Aj3.class, Room.class);
            ViewPager viewPager2 = this.c;
            if (viewPager2 != null) {
                TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.07Jz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1889607Ln c1889607Ln4;
                        if (this.a.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && (c1889607Ln4 = this.a.e) != null) {
                            c1889607Ln4.onPageSelected(0);
                        }
                    }
                });
            }
        }
        ViewPager viewPager3 = this.c;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.07Jv
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C1889607Ln c1889607Ln4;
                    List<C1889807Lp> list3;
                    String tabName2;
                    List<C1889807Lp> list4;
                    C1889807Lp c1889807Lp2;
                    ITabView.TabType tabType2;
                    if (i >= 0 && (c1889607Ln4 = this.a.e) != null && (list3 = c1889607Ln4.d) != null && i < ((ArrayList) list3).size()) {
                        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                        C1889607Ln c1889607Ln5 = this.a.e;
                        if (c1889607Ln5 == null || (list4 = c1889607Ln5.d) == null || (c1889807Lp2 = (C1889807Lp) ((ArrayList) list4).get(i)) == null || (tabType2 = c1889807Lp2.LIZ) == null || (tabName2 = tabType2.getTabName()) == null) {
                            tabName2 = "";
                        }
                        interfaceC18484075rLJIIJJI.sendLog("livesdk_relevant_live_panel_tab_change", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", tabName2)), new Object[0]);
                    }
                    C1889607Ln c1889607Ln6 = this.a.e;
                    if (c1889607Ln6 != null) {
                        c1889607Ln6.onPageSelected(i);
                    }
                }
            });
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(this.dataCenter);
        if (interfaceC1784806s7LIZ != null) {
            RxUtilKt.LIZIZ(interfaceC1784806s7LIZ.bE().onEvent().subscribe(new AConsumerS91S0100000_3(this, 570)), this.b);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.07K3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup2;
                    C1884907Js c1884907Js = this.a;
                    if (c1884907Js.isViewValid && (viewGroup2 = c1884907Js.containerView) != null) {
                        viewGroup2.setPadding(0, 0, 0, 0);
                    }
                }
            }, 100L);
        }
    }
}
