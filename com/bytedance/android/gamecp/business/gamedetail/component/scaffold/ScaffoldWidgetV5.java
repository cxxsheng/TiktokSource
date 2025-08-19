package com.bytedance.android.gamecp.business.gamedetail.component.scaffold;

import O.O;
import X.C0WPS;
import X.C1618880s7X;
import X.C1884240z1X;
import X.C19619511ig;
import X.C19622511jA;
import X.C19626811jr;
import X.C19634111l2;
import X.C19660911pM;
import X.C19661111pO;
import X.C19663611pn;
import X.C19664911q0;
import X.C19665311q4;
import X.C19670511qu;
import X.C19672911rI;
import X.C19681511sg;
import X.C646030PFm;
import X.C823010WAe;
import X.C826900WPd;
import X.InterfaceC19641011m9;
import X.InterfaceC19657211ol;
import X.InterfaceC19669411qj;
import X.InterfaceC19671511r4;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.ShowType;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4;
import com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.ui.RoundRectLayoutV2;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes35.dex */
public final class ScaffoldWidgetV5 extends BaseMonitorRecyclerList<C19663611pn, DetailPageViewItemProps, NestedParentRecyclerView> implements InterfaceC19657211ol, InterfaceC19669411qj {
    public View A;
    public View B;
    public View C;
    public View D;
    public float E;
    public View F;
    public float G;
    public View H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public FrameLayout f5466J;
    public FrameLayout K;
    public HSImageView L;
    public float M;
    public boolean N;
    public final C19619511ig h;
    public PureWidget<DetailPageViewItemProps> i;
    public PureWidget<DetailPageViewItemProps> j;
    public PureWidget<DetailPageViewItemProps> k;
    public final C19664911q0 l;

    /* renamed from: m, reason: collision with root package name */
    public final C19665311q4 f5467m;
    public final C19660911pM n;
    public final Function2<Integer, SVEAdapter<DetailPageViewItemProps, ?>, RecyclerViewItemWidget<? extends DetailPageViewItemProps>> o;
    public Function1<? super ScaffoldWidgetV5, Unit> p;
    public FrameLayout q;
    public View r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public BottomSheetBehavior<View> f5468t;
    public final boolean u;
    public final Lazy v;
    public View w;
    public final Lazy x;
    public boolean y;
    public View z;

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList, com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19669411qj
    public final NestedParentRecyclerView H1() {
        return uh();
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C0WPS.LIZ()) {
            return R.layout.__res_0x7f0d143e;
        }
        return R.layout.__res_0x7f0d143f;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        uh().setAdapter(null);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        if (this.w == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.w = C823010WAe.LIZ(context, getLayoutId());
        }
        return this.w;
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: zh, reason: merged with bridge method [inline-methods] */
    public final NestedParentRecyclerView uh() {
        NestedParentRecyclerView nestedParentRecyclerView;
        View view = this.contentView;
        if (view == null || (nestedParentRecyclerView = (NestedParentRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn1)) == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return new NestedParentRecyclerView(context, null, 6, 0);
        }
        return nestedParentRecyclerView;
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        int itemCount;
        ListAdapter listAdapter = this.d;
        if (listAdapter != null) {
            itemCount = listAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        IntRange intRange = new IntRange(0, itemCount);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = uh().findViewHolderForAdapterPosition(first);
                if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition instanceof C19672911rI)) {
                    LifecycleOwner lifecycleOwner = ((C19672911rI) viewHolderFindViewHolderForAdapterPosition).a;
                    if (lifecycleOwner instanceof GameTabWidget) {
                        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget");
                        BaseGameDetailTabWidget<?> baseGameDetailTabWidgetKh = ((GameTabWidget) lifecycleOwner).Kh();
                        if (baseGameDetailTabWidgetKh == null) {
                            return null;
                        }
                        return baseGameDetailTabWidgetKh.Zb();
                    }
                    LifecycleOwner lifecycleOwner2 = ((C19672911rI) viewHolderFindViewHolderForAdapterPosition).a;
                    if (lifecycleOwner2 instanceof NavBarWidget) {
                        Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget");
                        return ((NavBarWidget) lifecycleOwner2).Zb();
                    }
                    LifecycleOwner lifecycleOwner3 = ((C19672911rI) viewHolderFindViewHolderForAdapterPosition).a;
                    if (lifecycleOwner3 instanceof NavTabWidgetV4) {
                        Intrinsics.checkNotNull(lifecycleOwner3, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4");
                        return ((NavTabWidgetV4) lifecycleOwner3).Zb();
                    }
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [X.0wDx] */
    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        boolean z;
        View view;
        C19619511ig c19619511ig;
        C19661111pO c19661111pO;
        FrameLayout frameLayout;
        HSImageView hSImageView;
        C19681511sg c19681511sgLJ;
        GameImageBundler gameImageBundlerLJFF;
        C19661111pO c19661111pO2;
        FrameLayout frameLayout2;
        int i;
        C19661111pO c19661111pO3;
        C19661111pO c19661111pO4;
        RoundRectLayoutV2 roundRectLayoutV2;
        super.onMount();
        Function1<? super ScaffoldWidgetV5, Unit> function1 = this.p;
        if (function1 != null) {
            function1.invoke(this);
        }
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView.getRootView(), R.id.izz);
        C19664911q0 c19664911q0 = this.l;
        final int measuredWidth = 0;
        if (c19664911q0 != null && (c19661111pO4 = c19664911q0.LJIIJ) != null && c19661111pO4.LIZIZ() && (roundRectLayoutV2 = (RoundRectLayoutV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jrd)) != null) {
            roundRectLayoutV2.LIZ(0.0f, 0.0f, 0.0f, 0.0f);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView.getRootView(), R.id.ehu);
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            this.s = UtilityKotlinExtentionsKt.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            this.f5468t = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        C19634111l2 c19634111l2 = C19634111l2.LIZIZ;
        C19626811jr c19626811jr = (C19626811jr) C19622511jA.LIZ(this, c19634111l2);
        if (c19626811jr != null && c19626811jr.LJI) {
            z = true;
        } else {
            z = false;
        }
        this.N = z;
        FrameLayout frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jt__res_0x7f0a42fe);
        this.f5466J = frameLayout3;
        if (frameLayout3 != null) {
            UtilsKt.LIZJ(frameLayout3);
            C19664911q0 c19664911q02 = this.l;
            if (c19664911q02 != null && (c19661111pO3 = c19664911q02.LJIIJ) != null && c19661111pO3.LIZIZ()) {
                FrameLayout frameLayout4 = this.q;
                if (frameLayout4 != null) {
                    frameLayout4.addView(frameLayout3, 0);
                }
            } else {
                ViewGroup viewGroup = this.s;
                if (viewGroup != null) {
                    viewGroup.addView(frameLayout3, 0);
                }
            }
        }
        View view2 = this.r;
        if (view2 != null && (frameLayout2 = this.f5466J) != null) {
            C19670511qu.LJIIIIZZ(frameLayout2, C19670511qu.LIZIZ(view2));
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams != null) {
                i = layoutParams.height;
            } else {
                i = 0;
            }
            C19670511qu.LIZLLL(frameLayout2, i);
            C19670511qu.LIZJ(frameLayout2, C19670511qu.LIZ(view2));
        }
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView.getRootView(), R.id.jrc);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0_o_res_0x7f0ab164);
        C19664911q0 c19664911q03 = this.l;
        if ((c19664911q03 == null || (c19661111pO2 = c19664911q03.LJIIJ) == null || c19661111pO2.LIZ != ShowType.FLOAT) && ((this.u || ((c19664911q03 != null && (c19661111pO = c19664911q03.LJIIJ) != null && c19661111pO.LIZIZ()) || ((c19619511ig = this.h) != null && c19619511ig.LJIIJ == 2))) && (view = this.z) != null)) {
            view.setPadding(0, ((Number) this.v.getValue()).intValue(), 0, 0);
        }
        FrameLayout frameLayout5 = this.f5466J;
        if (frameLayout5 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, R.id.jv0);
        } else {
            frameLayout = null;
        }
        this.K = frameLayout;
        if (frameLayout != null) {
            C19670511qu.LIZLLL(frameLayout, C826900WPd.LIZIZ(44.0f) + ((Number) this.v.getValue()).intValue() + C826900WPd.LIZIZ(12.0f));
        }
        FrameLayout frameLayout6 = this.f5466J;
        if (frameLayout6 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout6, R.id.jvz);
        } else {
            hSImageView = null;
        }
        this.L = hSImageView;
        C19626811jr c19626811jr2 = (C19626811jr) C19622511jA.LIZ(this, c19634111l2);
        if (c19626811jr2 != null && (c19681511sgLJ = c19626811jr2.LJ()) != null && (gameImageBundlerLJFF = c19681511sgLJ.LJFF()) != null) {
            boolean z2 = C1884240z1X.LIZ;
            String strLIZLLL = C1884240z1X.LIZLLL(gameImageBundlerLJFF);
            if (strLIZLLL != null) {
                ImageModel imageModel = new ImageModel();
                imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(strLIZLLL));
                View view3 = this.r;
                if (view3 != null) {
                    measuredWidth = view3.getMeasuredWidth();
                }
                C1618880s7X.LIZLLL(this.L, imageModel, new BasePostprocessor(measuredWidth) { // from class: X.0wDx
                    public final int LIZ;
                    public SimpleCacheKey LIZIZ;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CacheKey getPostprocessorCacheKey() {
                        if (this.LIZIZ == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GameCPDetailTitleBarBGProcessor");
                            sb.append(this.LIZ);
                            this.LIZIZ = new SimpleCacheKey(StringBuilderCache.release(sb));
                        }
                        return this.LIZIZ;
                    }

                    {
                        this.LIZ = measuredWidth;
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor
                    public final void process(Bitmap bitmap) {
                        int i2;
                        Object objCreateFailure;
                        super.process(bitmap);
                        if (bitmap != null) {
                            try {
                                int width = bitmap.getWidth();
                                if (width > 0) {
                                    int i3 = this.LIZ;
                                    if (i3 > 0) {
                                        i2 = (width * 80) / i3;
                                    } else {
                                        i2 = 16;
                                    }
                                    NativeBlurFilter.iterativeBoxBlur(bitmap, 3, i2);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.sca5.gam62", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            GameCPLogger.LIZJ("GameCPDetailTitleBarBGProcessor", O.C("blur exception \n ", Log.getStackTraceString(thM1869exceptionOrNullimpl)));
                        }
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                        Bitmap bitmapCopy;
                        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                        try {
                            Bitmap.Config config = sourceBitmap.getConfig();
                            Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
                            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                            if (config != config2) {
                                bitmapCopy = sourceBitmap.copy(config2, true);
                                Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                            } else {
                                bitmapCopy = sourceBitmap;
                            }
                            CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal = bitmapFactory.createBitmapInternal(sourceBitmap.getWidth(), sourceBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            try {
                                process(closeableReferenceCreateBitmapInternal.get(), bitmapCopy);
                                CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmapInternal);
                                Intrinsics.checkNotNull(closeableReferenceCloneOrNull);
                                return closeableReferenceCloneOrNull;
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.sca5.gam62", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                GameCPLogger.LIZJ("GameCPDetailTitleBarBGProcessor", O.C("process exception \n ", Log.getStackTraceString(thM1869exceptionOrNullimpl)));
                            }
                            CloseableReference<Bitmap> closeableReferenceProcess = super.process(sourceBitmap, bitmapFactory);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess, "process(...)");
                            return closeableReferenceProcess;
                        }
                    }
                }, null);
            }
        }
        NestedParentRecyclerView nestedParentRecyclerViewUh = uh();
        nestedParentRecyclerViewUh.setMChildNestedScrollViewProvider(this);
        nestedParentRecyclerViewUh.setItemAnimator(null);
        nestedParentRecyclerViewUh.LJJIFFI();
        nestedParentRecyclerViewUh.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.11qA
            public boolean a;
            public boolean b;
            public float c;
            public float d;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i2);
                float fComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange() - recyclerView.getMeasuredHeight();
                if (fComputeVerticalScrollRange > 0.0f) {
                    this.c = fComputeVerticalScrollRange;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i2, i3);
                this.d += i3;
                float fComputeVerticalScrollRange = this.c;
                float f = 0.0f;
                if (fComputeVerticalScrollRange <= 0.0f) {
                    fComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange() - recyclerView.getMeasuredHeight();
                }
                this.a = false;
                this.b = false;
                if (!recyclerView.canScrollVertically(1)) {
                    fComputeVerticalScrollRange = this.d;
                    this.a = true;
                } else if (!recyclerView.canScrollVertically(-1)) {
                    this.d = 0.0f;
                    this.b = true;
                }
                if (fComputeVerticalScrollRange > 0.0f) {
                    f = this.d / fComputeVerticalScrollRange;
                    if (f > 1.0f) {
                        f = 1.0f;
                    }
                }
                this.e.obtainStore().Yk1(C19625611jf.LIZ(), new C19665811q9(new C19664311pu(f, fComputeVerticalScrollRange, this.d, i3, this.a, this.b)));
                ScaffoldWidgetV5 scaffoldWidgetV5 = this.e;
                scaffoldWidgetV5.getClass();
                if (i3 > 0) {
                    scaffoldWidgetV5.sendIntent(new C1758370vkW(0, true));
                } else {
                    if (i3 >= 0) {
                        return;
                    }
                    scaffoldWidgetV5.sendIntent(new C1758370vkW(1, true));
                }
            }
        });
        InterfaceC19671511r4 interfaceC19671511r4 = new InterfaceC19671511r4() { // from class: X.11r2
            @Override // X.InterfaceC19671511r4
            public void onTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                if (ev.getAction() == 0) {
                    this.LIZ.getClass();
                    ScaffoldWidgetV5.Bh("touchesBegan");
                } else {
                    if (ev.getAction() != 1) {
                        return;
                    }
                    this.LIZ.getClass();
                    ScaffoldWidgetV5.Bh("touchesEnded");
                }
            }
        };
        if (!nestedParentRecyclerViewUh.k.contains(interfaceC19671511r4)) {
            nestedParentRecyclerViewUh.k.add(interfaceC19671511r4);
        }
    }

    public static void Bh(String str) {
        Unit unit;
        try {
            InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
            if (interfaceC19641011m9 != null) {
                interfaceC19641011m9.sendJsEventToEventCenter("gamecpDetailTouchesEvents", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventType", str)));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.sca5.sca52", "sentoemetly", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009f  */
    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList, com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: Ah, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J4(X.C19663611pn r4) {
        /*
            r3 = this;
            java.lang.String r0 = "props"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.J4(r4)
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1
                static {
                    /*
                        com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1 r0 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1) com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1.INSTANCE com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.11pn> r3 = X.C19663611pn.class
                        java.lang.String r2 = "getItemList()Ljava/util/List;"
                        r1 = 0
                        java.lang.String r0 = "itemList"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.11pn r2 = (X.C19663611pn) r2
                        java.util.List<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps> r0 = r2.LJII
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$1.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS512S0200000_39 r1 = new kotlin.jvm.internal.ALambdaS512S0200000_39
            r0 = 87
            r1.<init>(r4, r3, r0)
            r0 = 49
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS453S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS453S0000000_39) r0
            r3.k2(r4, r2, r0, r1)
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3
                static {
                    /*
                        com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3 r0 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3) com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3.INSTANCE com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.11pn> r3 = X.C19663611pn.class
                        java.lang.String r2 = "getTitleBar()Lcom/bytedance/android/gamecp/business/gamedetail/component/scaffold/AudienceGameTitleBarPropsV2;"
                        r1 = 0
                        java.lang.String r0 = "titleBar"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.11pn r2 = (X.C19663611pn) r2
                        X.11pp r0 = r2.LIZLLL
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$3.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 219(0xdb, float:3.07E-43)
            r1.<init>(r3, r0)
            r0 = 49
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS453S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS453S0000000_39) r0
            r3.k2(r4, r2, r0, r1)
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5
                static {
                    /*
                        com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5 r0 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5) com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5.INSTANCE com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.11pn> r3 = X.C19663611pn.class
                        java.lang.String r2 = "getBottomConvertBar()Lcom/bytedance/android/gamecp/business/gamedetail/component/scaffold/BottomConvertBarProps;"
                        r1 = 0
                        java.lang.String r0 = "bottomConvertBar"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.11pn r2 = (X.C19663611pn) r2
                        X.11pq r0 = r2.LJ
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$5.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 220(0xdc, float:3.08E-43)
            r1.<init>(r3, r0)
            r0 = 49
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS453S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS453S0000000_39) r0
            r3.k2(r4, r2, r0, r1)
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7
                static {
                    /*
                        com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7 r0 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7) com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7.INSTANCE com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.11pn> r3 = X.C19663611pn.class
                        java.lang.String r2 = "getBottomFloatingArea()Lcom/bytedance/android/gamecp/business/gamedetail/component/scaffold/BottomFloatingProps;"
                        r1 = 0
                        java.lang.String r0 = "bottomFloatingArea"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.11pn r2 = (X.C19663611pn) r2
                        X.11pr r0 = r2.LJFF
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$7.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 221(0xdd, float:3.1E-43)
            r1.<init>(r3, r0)
            r0 = 49
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS453S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS453S0000000_39) r0
            r3.k2(r4, r2, r0, r1)
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9
                static {
                    /*
                        com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9 r0 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9) com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9.INSTANCE com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.11pn> r3 = X.C19663611pn.class
                        java.lang.String r2 = "getDragBar()Lcom/bytedance/android/gamecp/business/gamedetail/page/root/DetailDragBarProps;"
                        r1 = 0
                        java.lang.String r0 = "dragBar"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.11pn r2 = (X.C19663611pn) r2
                        X.11ps r0 = r2.LJI
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$9.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 217(0xd9, float:3.04E-43)
            r1.<init>(r3, r0)
            r0 = 49
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS453S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS453S0000000_39) r0
            r3.k2(r4, r2, r0, r1)
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11
                static {
                    /*
                        com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11 r0 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11) com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11.INSTANCE com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.11pn> r3 = X.C19663611pn.class
                        java.lang.String r2 = "getOuterRVScrollData()Lcom/bytedance/android/gamecp/business/gamedetail/page/root/OuterRVScrollData;"
                        r1 = 0
                        java.lang.String r0 = "outerRVScrollData"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.11pn r2 = (X.C19663611pn) r2
                        X.11pu r0 = r2.LJIIIIZZ
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5$onUpdate$11.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS923S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS923S0100000_39
            r0 = 218(0xda, float:3.05E-43)
            r1.<init>(r3, r0)
            r0 = 49
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS453S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS453S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS453S0000000_39) r0
            r3.k2(r4, r2, r0, r1)
            boolean r0 = r3.N
            if (r0 == 0) goto L9e
            X.11l2 r0 = X.C19634111l2.LIZIZ
            X.11iX r0 = X.C19622511jA.LIZ(r3, r0)
            X.11jr r0 = (X.C19626811jr) r0
            if (r0 == 0) goto L9f
            boolean r1 = r0.LJI
            r0 = 1
            if (r1 != r0) goto L9f
        L93:
            r3.N = r0
            com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView r1 = r3.uh()
            boolean r0 = r3.N
            r1.setMIsNeedInterceptTouchEvent(r0)
        L9e:
            return
        L9f:
            r0 = 0
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV5.vh(X.11pn):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScaffoldWidgetV5(C19619511ig c19619511ig, PureWidget<DetailPageViewItemProps> pureWidget, PureWidget<DetailPageViewItemProps> pureWidget2, PureWidget<DetailPageViewItemProps> pureWidget3, C19664911q0 c19664911q0, C19665311q4 uiStyle, C19660911pM componentFactory, Function2<? super Integer, ? super SVEAdapter<DetailPageViewItemProps, ?>, ? extends RecyclerViewItemWidget<? extends DetailPageViewItemProps>> block) {
        super(block);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(block, "block");
        this.h = c19619511ig;
        this.i = pureWidget;
        this.j = pureWidget2;
        this.k = pureWidget3;
        this.l = c19664911q0;
        this.f5467m = uiStyle;
        this.n = componentFactory;
        this.o = block;
        this.u = !C0WPS.LIZ();
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(111));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 115));
        this.G = -1.0f;
        this.I = -1.0f;
        this.M = -1.0f;
    }
}
