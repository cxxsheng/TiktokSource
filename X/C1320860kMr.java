package X;

import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320860kMr extends RecyclerView.ViewHolder implements GenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3165m = 0;
    public View a;
    public RecyclerView b;
    public DmtTextView c;
    public DmtTextView d;
    public ImageView e;
    public final LifecycleOwner f;
    public C1320820kMn g;
    public final List<HotSearchItem> h;
    public final String i;
    public final InterfaceC1320880kMt j;
    public long k;
    public boolean l;

    public final void h2() {
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.itemView.getResources().getString(R.string.network_unavailable)).show();
        }
        SmartRouter.buildRoute(this.itemView.getContext(), "//search/trending").open();
        if (SharePrefCache.inst().getIsShowRankingIndicator().getCache().booleanValue() && SharePrefCache.inst().getIsHotSearchAwemeBillboardEnable().getCache().booleanValue() && ABManager.getInstance().getBooleanValue(true, "enable_hotsearch_aweme_billboard", 31744, false)) {
            SharePrefCache.inst().getIsShowRankingIndicator().LIZLLL(Boolean.FALSE, false);
        }
    }

    public final void i2(boolean z) {
        String str;
        if (TextUtils.equals(this.i, "hot_search_section_search")) {
            str = "hot_search_keyword_show";
        } else {
            str = "hot_search_keyword_show_detail";
        }
        for (int i = 0; i < ((ArrayList) this.h).size(); i++) {
            HotSearchItem hotSearchItem = (HotSearchItem) ((ArrayList) this.h).get(i);
            if (hotSearchItem.isAd() && (!hotSearchItem.getHasSentMob() || z)) {
                hotSearchItem.setHasSentMob(true);
                HotSearchAdData adData = hotSearchItem.getAdData();
                UrlModel trackUrl = adData.getTrackUrl();
                long creativeId = adData.getCreativeId();
                ((SendTrackServiceImpl) C21400218iD.LJIIIIZZ()).LJFF(trackUrl, adData.getLogExtra(), creativeId);
                C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                c19810812WhLIZ.LIZ = "result_ad";
                c19810812WhLIZ.LIZIZ = str;
                c19810812WhLIZ.LJIIIZ(this.i);
                c19810812WhLIZ.LJIIIIZZ(hotSearchItem.getAdData().getLogExtra());
                c19810812WhLIZ.LIZJ(Long.valueOf(hotSearchItem.getAdData().getCreativeId()));
                c19810812WhLIZ.LJIIJ(this.itemView.getContext());
                C19810812Wh c19810812WhLIZ2 = C19810912Wi.LIZ();
                c19810812WhLIZ2.LIZ = "result_ad";
                c19810812WhLIZ2.LIZIZ = "show";
                c19810812WhLIZ2.LJIIIIZZ(hotSearchItem.getAdData().getLogExtra());
                c19810812WhLIZ2.LIZJ(Long.valueOf(hotSearchItem.getAdData().getCreativeId()));
                c19810812WhLIZ2.LJIIJ(this.itemView.getContext());
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.equals(Lifecycle.Event.ON_RESUME)) {
            if (!this.l && ViewCompat.isAttachedToWindow(this.itemView)) {
                i2(true);
            }
            this.l = false;
        }
    }

    public C1320860kMr(View view, String str, InterfaceC1320880kMt interfaceC1320880kMt, LifecycleOwner lifecycleOwner) {
        super(view);
        this.l = true;
        new HotSearchImageViewHolder_ViewBinding(this, view);
        this.h = new ArrayList();
        this.i = str;
        this.j = interfaceC1320880kMt;
        this.f = lifecycleOwner;
        if ("hot_search_section_search".equals(str)) {
            this.c.setTextSize(1, 17.0f);
            this.c.setCompoundDrawablePadding(0);
            this.c.setCompoundDrawables(null, null, null, null);
            DmtTextView dmtTextView = this.c;
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.ConstTextInverse));
            DmtTextView dmtTextView2 = this.d;
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView2.getContext().getResources(), R.color.__res_0x7f060198));
            this.e.setImageResource(R.drawable.__res_0x7f08564e);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            marginLayoutParams.setMarginStart(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
            marginLayoutParams2.topMargin = UnitUtils.dp2px(10.0d);
            marginLayoutParams2.bottomMargin = UnitUtils.dp2px(16.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams2);
        }
        final Context context = this.itemView.getContext();
        this.b.setLayoutManager(new WrapGridLayoutManager(context) { // from class: X.0kMs
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        Context context2 = this.itemView.getContext();
        final ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RectShape());
        shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.BGPrimary));
        int iDip2Px = (int) UIUtils.dip2Px(this.itemView.getContext(), 6.0f);
        shapeDrawable.setIntrinsicWidth(iDip2Px);
        shapeDrawable.setIntrinsicHeight(iDip2Px);
        this.b.addItemDecoration(new RecyclerView.ItemDecoration(shapeDrawable, shapeDrawable) { // from class: X.05Xr
            public final Drawable a;
            public final Drawable b;

            public final int LIZLLL(RecyclerView recyclerView) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    return ((GridLayoutManager) layoutManager).getSpanCount();
                }
                if (layoutManager instanceof StaggeredGridLayoutManager) {
                    return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
                }
                return -1;
            }

            {
                this.a = shapeDrawable;
                this.b = shapeDrawable;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                int childCount;
                int i;
                int iLIZLLL = LIZLLL(recyclerView);
                int childCount2 = recyclerView.getChildCount();
                int i2 = childCount2 / iLIZLLL;
                int i3 = childCount2 % iLIZLLL;
                for (int i4 = 1; i4 < iLIZLLL; i4++) {
                    if (i4 < i3) {
                        i = i2 * iLIZLLL;
                    } else {
                        i = (i2 - 1) * iLIZLLL;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i4);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i + i4);
                    int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop();
                    int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft();
                    this.a.setBounds(left - this.a.getIntrinsicWidth(), top, left, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getBottom());
                    this.a.draw(canvas);
                }
                int iLIZLLL2 = LIZLLL(recyclerView);
                int childCount3 = recyclerView.getChildCount() / iLIZLLL2;
                for (int i5 = 1; i5 < childCount3; i5++) {
                    if (i5 == childCount3) {
                        childCount = recyclerView.getChildCount();
                    } else {
                        childCount = (i5 * iLIZLLL2) + iLIZLLL2;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i5 * iLIZLLL2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, childCount - 1);
                    int left2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getLeft();
                    int top2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getTop();
                    this.b.setBounds(left2, top2 - this.b.getIntrinsicHeight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getRight(), top2);
                    this.b.draw(canvas);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void getItemOffsets(android.graphics.Rect r8, android.view.View r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.State r11) {
                /*
                    r7 = this;
                    android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
                    androidx.recyclerview.widget.RecyclerView$LayoutParams r0 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r0
                    int r3 = r0.getViewLayoutPosition()
                    int r6 = r7.LIZLLL(r10)
                    androidx.recyclerview.widget.RecyclerView$Adapter r0 = r10.getAdapter()
                    int r5 = r0.getItemCount()
                    androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r10.getLayoutManager()
                    boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager
                    r4 = 1
                    r2 = 0
                    if (r0 == 0) goto L4e
                    int r0 = r5 % r6
                    int r5 = r5 / r6
                    if (r0 == 0) goto L27
                    int r5 = r5 + 1
                L27:
                    int r0 = r3 / r6
                    int r0 = r0 + 1
                    if (r5 != r0) goto L66
                L2d:
                    int r1 = r6 + (-1)
                    android.graphics.drawable.Drawable r0 = r7.a
                    int r0 = r0.getIntrinsicWidth()
                    int r1 = r1 * r0
                    int r1 = r1 / r6
                    android.graphics.drawable.Drawable r0 = r7.a
                    int r0 = r0.getIntrinsicWidth()
                    int r0 = r0 - r1
                    int r3 = r3 % r6
                    int r3 = r3 * r0
                    int r1 = r1 - r3
                    android.graphics.drawable.Drawable r0 = r7.b
                    int r0 = r0.getIntrinsicHeight()
                    if (r4 == 0) goto L4a
                    r0 = 0
                L4a:
                    r8.set(r3, r2, r1, r0)
                    return
                L4e:
                    boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
                    if (r0 == 0) goto L66
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
                    int r0 = r1.getOrientation()
                    if (r0 != r4) goto L60
                    int r0 = r5 % r6
                    int r5 = r5 - r0
                    if (r3 < r5) goto L66
                    goto L2d
                L60:
                    int r0 = r3 + 1
                    int r0 = r0 % r6
                    if (r0 != 0) goto L66
                    goto L2d
                L66:
                    r4 = 0
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1411605Xr.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
            }
        });
        C1320820kMn c1320820kMn = new C1320820kMn(this);
        this.g = c1320820kMn;
        this.b.setAdapter(c1320820kMn);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, new AbstractC1033940cu5() { // from class: X.0kMp
            @Override // X.AbstractC1033940cu5
            public final void LIZLLL(MotionEvent motionEvent, View view2) {
                String str2;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("action_type", "click");
                C1320860kMr c1320860kMr = this.a;
                if (TextUtils.equals("hot_search_section_discovery", c1320860kMr.i)) {
                    str2 = "discovery";
                } else {
                    str2 = c1320860kMr.i;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_read_more");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageViewHolder", "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageViewHolder$2", "onAction", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "0");
                this.a.h2();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS65S0100000_28(this, 95));
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
