package X;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiTagSearchBarView;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.setting.EnableEditCreationNewCustomTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.16Jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20795816Jd extends FrameLayout implements C16K0, C16JZ, ViewPager.OnPageChangeListener, InterfaceC20797816Jx {
    public final Function1<View, Unit> a;
    public final C1EPU b;
    public final PoiTagSearchBarView c;
    public final FrameLayout d;
    public final SparseArray<C20796316Ji> e;
    public PoiSearchDialogParams f;
    public String g;
    public boolean h;
    public int i;
    public boolean j;
    public String k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC20796016Jf f4279m;

    @Override // X.C16JZ
    public PoiStruct getSelectPoi() {
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC20797816Jx
    public final void LJIIIZ() {
        hideIme();
    }

    public final InterfaceC20796016Jf getOnPoiSelectListener() {
        return this.f4279m;
    }

    @Override // X.C16JZ
    public final void LJI() {
        LIZLLL(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C16JZ
    public final void onPageDestroy() {
        this.b.getClass();
    }

    @Override // X.C16K0
    public final void LIZ() {
        this.g = this.c.getText();
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            String str = this.g;
            C20796716Jm c20796716Jm = c20796316Ji.f4281t;
            if (c20796716Jm != null) {
                c20796716Jm.LIZIZ(str);
            }
        }
    }

    @Override // X.C16K0
    public final void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        C1903760zX1.LIZIZ("enter_text_poi", eventMapBuilderNewBuilder.builder());
    }

    @Override // X.C16JZ
    public String getCurrentLogId() {
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            return c20796316Ji.getLogId();
        }
        return null;
    }

    public final int getOpenGpsGuideCode() {
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            return c20796316Ji.u;
        }
        return -1;
    }

    @Override // X.C16JZ
    public String getPoiSearchRegionType() {
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            return c20796316Ji.getPoiSearchRegionType();
        }
        return null;
    }

    @Override // X.C16JZ
    public final void onPageSelected() {
        if (this.h) {
            Editable text = this.c.e.getText();
            if (text != null) {
                text.clear();
            }
            LIZLLL(false);
            this.h = false;
        }
    }

    @Override // X.C16JZ
    public final void hideIme() {
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            PoiTagSearchBarView poiTagSearchBarView = this.c;
            Activity activity = (Activity) context;
            poiTagSearchBarView.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (EnableEditCreationNewCustomTag.getValue()) {
                if (!poiTagSearchBarView.e.hasFocus()) {
                    C1220130hkO.LIZJ(activity, poiTagSearchBarView.e);
                }
            } else {
                C1220130hkO.LIZJ(activity, poiTagSearchBarView.e);
                poiTagSearchBarView.e.clearFocus();
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        onPageSelected();
    }

    public final void setOnPoiSelectListener(InterfaceC20796016Jf interfaceC20796016Jf) {
        this.f4279m = interfaceC20796016Jf;
    }

    @Override // X.C16K0
    public final void LIZJ(boolean z) {
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
            C1903760zX1.LIZIZ("click_text_box_poi", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // X.C16K0
    public final void LIZLLL(boolean z) {
        this.g = this.c.getText();
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            c20796316Ji.LJIIJJI(this.g, z);
        }
    }

    @Override // X.C16K0
    public final void LJ(int i) {
        String poiSearchRegionType;
        LIZLLL(!LJFF(i));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "slide");
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            poiSearchRegionType = c20796316Ji.getPoiSearchRegionType();
        } else {
            poiSearchRegionType = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_region_type", poiSearchRegionType);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("search_poi_tab_change", mapBuilder);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.TagPoiLocationSearchLayoutContainerView", "com_ss_android_ugc_aweme_poi_search_location_TagPoiLocationSearchLayoutContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setNotShowNoMyLocation(boolean z) {
        this.j = z;
        if (this.e.size() > 0) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                this.e.valueAt(i).setNotShowNoMyLocationInner(z);
            }
        }
    }

    public final void setPoiActivityTitle(String poiActivityTitle) {
        Intrinsics.checkNotNullParameter(poiActivityTitle, "poiActivityTitle");
        this.k = poiActivityTitle;
        if (this.e.size() > 0) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                this.e.valueAt(i).setPoiActivityTitleInner(poiActivityTitle);
            }
        }
    }

    @Subscribe
    public final void onEvent(C16JU event) {
        InterfaceC20796016Jf interfaceC20796016Jf;
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.l;
        if (view != null && view.isShown()) {
            int i = event.LIZ;
            if (i != 2) {
                if (i != 5) {
                    if (i != 6) {
                        if (i == 7 && (interfaceC20796016Jf = this.f4279m) != null) {
                            interfaceC20796016Jf.LIZLLL(event.LIZIZ);
                            return;
                        }
                        return;
                    }
                    InterfaceC20796016Jf interfaceC20796016Jf2 = this.f4279m;
                    if (interfaceC20796016Jf2 == null) {
                        return;
                    }
                    interfaceC20796016Jf2.LIZ(event.LIZLLL, event.LIZJ);
                    return;
                }
                InterfaceC20796016Jf interfaceC20796016Jf3 = this.f4279m;
                if (interfaceC20796016Jf3 == null) {
                    return;
                }
                interfaceC20796016Jf3.LIZJ();
                return;
            }
            InterfaceC20796016Jf interfaceC20796016Jf4 = this.f4279m;
            if (interfaceC20796016Jf4 == null) {
                return;
            }
            interfaceC20796016Jf4.LIZIZ(event.LIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(int r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams r5 = r6.f
            r4 = 0
            if (r5 == 0) goto L6a
            r6.i = r7
            android.widget.FrameLayout r0 = r6.d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            android.util.SparseArray<X.16Ji> r0 = r6.e
            java.lang.Object r3 = r0.get(r7)
            X.16Ji r3 = (X.C20796316Ji) r3
            if (r3 != 0) goto L59
            r2 = 0
            if (r7 == 0) goto L75
            r1 = 2
            if (r7 == r1) goto L6b
            r1 = 3
            if (r7 != r1) goto L6a
            X.16Ji r3 = new X.16Ji
            android.content.Context r0 = r6.getContext()
            r3.<init>(r0, r5, r1, r2)
        L28:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r1 = r3.getStatusView()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setForceDarkTheme(r0)
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r0 = r6.a
            r0.invoke(r3)
            r3.setHideImmListener(r6)
            java.lang.String r0 = r6.k
            r3.setPoiActivityTitleInner(r0)
            boolean r0 = r6.j
            r3.setNotShowNoMyLocationInner(r0)
            r0 = 1
            r3.setIsTagSearchMode(r0)
            android.util.SparseArray<X.16Ji> r0 = r6.e
            r0.put(r7, r3)
            Y.ASListenerS30S0100000_42 r1 = new Y.ASListenerS30S0100000_42
            r0 = 19
            r1.<init>(r6, r0)
            androidx.recyclerview.widget.RecyclerView r0 = r3.a
            r0.addOnScrollListener(r1)
            r4 = 1
        L59:
            android.widget.FrameLayout r0 = r6.d
            r0.addView(r3)
            X.1EPU r2 = r6.b
            r3.c = r2
            X.0kiO r1 = r3.b
            boolean r0 = r1 instanceof X.C161P
            if (r0 == 0) goto L6a
            r1.x = r2
        L6a:
            return r4
        L6b:
            X.16Ji r3 = new X.16Ji
            android.content.Context r0 = r6.getContext()
            r3.<init>(r0, r5, r1, r2)
            goto L28
        L75:
            boolean r0 = r5.isFromLive()
            if (r0 == 0) goto L86
            r1 = 4
        L7c:
            X.16Ji r3 = new X.16Ji
            android.content.Context r0 = r6.getContext()
            r3.<init>(r0, r5, r1, r2)
            goto L28
        L86:
            r1 = 0
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20795816Jd.LJFF(int):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20795816Jd(Context context, Function1 modifyUIFunc) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modifyUIFunc, "modifyUIFunc");
        this.a = modifyUIFunc;
        this.b = new C1EPU(SearchTab.Location);
        this.e = new SparseArray<>();
        this.g = "";
        this.h = true;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d29d5, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_e_res_0x7f0a84cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_g_res_0x7f0a84cf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (PoiTagSearchBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
