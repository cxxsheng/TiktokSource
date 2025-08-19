package X;

import Y.ACListenerS44S0100000_7;
import Y.AObjectS184S0100000_49;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.PageFragmentViewModel;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchViewModel;
import com.ss.android.ugc.aweme.visionsearch.ui.image.WrappedImageLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS1031S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* renamed from: X.1DpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271741DpB extends Fragment implements SceneInterface {
    public static final /* synthetic */ int y = 0;
    public AObjectS184S0100000_49 d;
    public C2271711Dp8 e;
    public PageFragmentViewModel g;
    public VisionSearchViewModel h;
    public RecyclerView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f4746m;
    public ImageView n;
    public PageModel o;
    public InterfaceC2271931DpU p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean u;
    public Map<Integer, View> c = new LinkedHashMap();
    public int f = 4;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4747t = true;
    public final int v = 1;
    public final List<Integer> w = new ArrayList();
    public final ACListenerS44S0100000_7 x = new ACListenerS44S0100000_7(this, 77);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/visionsearch/ui/bottom/content/SearchResultPageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchResultPageFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AObjectS184S0100000_49 aObjectS184S0100000_49 = this.d;
        if (aObjectS184S0100000_49 != null) {
            PageFragmentViewModel pageFragmentViewModel = this.g;
            if (pageFragmentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                pageFragmentViewModel = null;
            }
            pageFragmentViewModel.c.removeObserver(aObjectS184S0100000_49);
            PageFragmentViewModel pageFragmentViewModel2 = this.g;
            if (pageFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                pageFragmentViewModel2 = null;
            }
            pageFragmentViewModel2.a.LIZIZ = null;
        }
    }

    public final void uV() {
        if (this.u || getArguments() == null) {
            return;
        }
        PageFragmentViewModel pageFragmentViewModel = this.g;
        if (pageFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            pageFragmentViewModel = null;
        }
        pageFragmentViewModel.b.setValue(new C318920CVj(0));
    }

    public final void wV() {
        View view = this.l;
        if (view != null) {
            view.setVisibility(0);
            int i = this.f;
            if (i != 3) {
                if (i != 4) {
                    View view2 = this.k;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
                        view2 = null;
                    }
                    view2.setVisibility(8);
                    return;
                }
                vV(0.0f, 0.0f, true);
                return;
            }
            vV(1.0f, 1.0f, true);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        InterfaceC2271391Doc interfaceC2271391DocLJ = C2271821DpJ.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("userVisibleHint  viewReady = ");
        sb.append(this.r);
        sb.append(",visibleToUser = ");
        sb.append(z);
        interfaceC2271391DocLJ.log(3, "VisionSearchHelper", StringBuilderCache.release(sb));
        if (z && this.r) {
            if (!this.s) {
                this.s = true;
                uV();
            }
            ((ArrayList) this.w).add(Integer.valueOf(this.v));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final RecyclerView recyclerView = null;
        if (getArguments() != null) {
            this.d = new AObjectS184S0100000_49(this, 15);
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            Serializable serializable = arguments.getSerializable("type_page_model");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.visionsearch.model.data.PageModel");
            final PageModel data = (PageModel) serializable;
            this.o = data;
            if (data == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPageModel");
                data = null;
            }
            Intrinsics.checkNotNullParameter(data, "data");
            PageFragmentViewModel pageFragmentViewModel = (PageFragmentViewModel) ViewModelProviders.of(this, new ViewModelProvider.Factory() { // from class: X.1DpO
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new PageFragmentViewModel(data);
                }
            }).get(PageFragmentViewModel.class);
            this.g = pageFragmentViewModel;
            AObjectS184S0100000_49 aObjectS184S0100000_49 = this.d;
            if (aObjectS184S0100000_49 != null) {
                if (pageFragmentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    pageFragmentViewModel = null;
                }
                pageFragmentViewModel.c.observe(this, aObjectS184S0100000_49);
            }
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        this.e = new C2271711Dp8(context, new ALambdaS1031S0100000_49(this, 5));
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            recyclerView = recyclerView2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mContentListView");
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        staggeredGridLayoutManager.setGapStrategy(0);
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        recyclerView.setAdapter(this.e);
        recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.183Z
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView view2, MotionEvent event) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView view2, MotionEvent event) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(event, "event");
            }
        });
        final Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context2) { // from class: X.0BRa
            public final Context a;

            {
                Intrinsics.checkNotNullParameter(context2, "context");
                this.a = context2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                if (((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex() == 0) {
                    outRect.left = (int) C292320BRb.LIZ(this.a, 16.0f);
                    outRect.right = (int) C292320BRb.LIZ(this.a, 4.0f);
                } else {
                    outRect.left = (int) C292320BRb.LIZ(this.a, 4.0f);
                    outRect.right = (int) C292320BRb.LIZ(this.a, 16.0f);
                }
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                if (((StaggeredGridLayoutManager.LayoutParams) layoutParams2).isFullSpan()) {
                    outRect.bottom = (int) C292320BRb.LIZ(this.a, 14.0f);
                    outRect.right = outRect.left;
                } else {
                    outRect.bottom = (int) C292320BRb.LIZ(this.a, 4.0f);
                }
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.1DpH
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                super.onScrollStateChanged(recyclerView3, i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView3, int i, int i2) {
                MutableLiveData<Boolean> mutableLiveData;
                MutableLiveData<Boolean> mutableLiveData2;
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                super.onScrolled(recyclerView3, i, i2);
                C2271741DpB c2271741DpB = this.a;
                int i3 = c2271741DpB.q + i2;
                c2271741DpB.q = i3;
                View view2 = c2271741DpB.f4746m;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view2 = null;
                }
                if (i3 > (view2.getHeight() * 2) / 3) {
                    VisionSearchViewModel visionSearchViewModel = this.a.h;
                    if (visionSearchViewModel != null && (mutableLiveData2 = visionSearchViewModel.d) != null) {
                        mutableLiveData2.postValue(Boolean.TRUE);
                    }
                } else {
                    VisionSearchViewModel visionSearchViewModel2 = this.a.h;
                    if (visionSearchViewModel2 != null && (mutableLiveData = visionSearchViewModel2.d) != null) {
                        mutableLiveData.postValue(Boolean.FALSE);
                    }
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null);
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                ((StaggeredGridLayoutManager) layoutManager2).findFirstVisibleItemPositions(null);
            }
        });
        final Context context3 = recyclerView.getContext();
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(context3) { // from class: X.1Dpf
            public int a;
            public int b;
            public final int[] c = new int[2];
            public final int d;
            public C2272051Dpg e;
            public final float f;

            {
                this.f = 0.75f;
                this.d = ViewConfiguration.get(context3).getScaledTouchSlop();
                this.f = 0.99f;
            }

            public final boolean LLJJIJIL(RecyclerView recyclerView3) {
                RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                if (layoutManager == null) {
                    return false;
                }
                if (layoutManager instanceof LinearLayoutManager) {
                    if (((LinearLayoutManager) layoutManager).getOrientation() != 1) {
                        return false;
                    }
                    return true;
                }
                if (!(layoutManager instanceof StaggeredGridLayoutManager) || ((StaggeredGridLayoutManager) layoutManager).getOrientation() != 1) {
                    return false;
                }
                return true;
            }

            public final void LLJJJIL(RecyclerView recyclerView3) {
                boolean z;
                int i;
                int i2;
                if (LLJJIJIL(recyclerView3)) {
                    Context context4 = recyclerView3.getContext();
                    if (this.a == 0) {
                        this.a = UIUtils.getScreenHeight(context4);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView3, this.c);
                    int childCount = recyclerView3.getChildCount();
                    int i3 = this.c[1];
                    int height = recyclerView3.getHeight() + i3;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        Object childViewHolder = recyclerView3.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView3, i4));
                        if (childViewHolder instanceof InterfaceC2271991Dpa) {
                            InterfaceC2271991Dpa interfaceC2271991Dpa = (InterfaceC2271991Dpa) childViewHolder;
                            WrappedImageLayout wrappedImageLayoutLLLIIIIL = interfaceC2271991Dpa.LLLIIIIL();
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(wrappedImageLayoutLLLIIIIL, iArr);
                            int i5 = iArr[1];
                            int height2 = wrappedImageLayoutLLLIIIIL.getHeight() + i5;
                            if (i5 < i3 && height2 > height) {
                                interfaceC2271991Dpa.setUserVisibleHint(true);
                                interfaceC2271991Dpa.LJLLI();
                            }
                            int height3 = wrappedImageLayoutLLLIIIIL.getHeight();
                            if (i5 < i3) {
                                i2 = height2 - i3;
                            } else if (height2 > height) {
                                i2 = i5 - height;
                            } else {
                                i2 = height3;
                            }
                            if (i2 / height3 > this.f) {
                                interfaceC2271991Dpa.setUserVisibleHint(true);
                                interfaceC2271991Dpa.LJLLI();
                            } else {
                                interfaceC2271991Dpa.setUserVisibleHint(false);
                                interfaceC2271991Dpa.LJJLJ();
                            }
                        }
                    }
                    return;
                }
                Context context5 = recyclerView3.getContext();
                if (this.b == 0) {
                    this.b = UIUtils.getScreenWidth(context5);
                }
                Context context6 = recyclerView3.getContext();
                if (this.a == 0) {
                    this.a = UIUtils.getScreenHeight(context6);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView3, this.c);
                int childCount2 = recyclerView3.getChildCount();
                int i6 = this.c[0];
                int width = recyclerView3.getWidth() + i6;
                int height4 = recyclerView3.getHeight();
                int i7 = this.c[1];
                if ((height4 >> 2) + i7 > 0 && this.a - i7 > (height4 >> 1)) {
                    z = false;
                } else {
                    z = true;
                }
                for (int i8 = 0; i8 < childCount2; i8++) {
                    Object childViewHolder2 = recyclerView3.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView3, i8));
                    if (childViewHolder2 instanceof InterfaceC2271991Dpa) {
                        InterfaceC2271991Dpa interfaceC2271991Dpa2 = (InterfaceC2271991Dpa) childViewHolder2;
                        if (z) {
                            interfaceC2271991Dpa2.setUserVisibleHint(false);
                            interfaceC2271991Dpa2.LJJLJ();
                        } else {
                            WrappedImageLayout wrappedImageLayoutLLLIIIIL2 = interfaceC2271991Dpa2.LLLIIIIL();
                            int[] iArr2 = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(wrappedImageLayoutLLLIIIIL2, iArr2);
                            int i9 = iArr2[0];
                            int width2 = wrappedImageLayoutLLLIIIIL2.getWidth() + i9;
                            if (i9 < i6 && width2 > width) {
                                interfaceC2271991Dpa2.setUserVisibleHint(true);
                                interfaceC2271991Dpa2.LJLLI();
                            }
                            int width3 = wrappedImageLayoutLLLIIIIL2.getWidth();
                            if (i9 < i6) {
                                i = width2 - i6;
                            } else if (width2 > width) {
                                i = i9 - width;
                            } else {
                                i = width3;
                            }
                            if (i / width3 > this.f) {
                                interfaceC2271991Dpa2.setUserVisibleHint(true);
                                interfaceC2271991Dpa2.LJLLI();
                            } else {
                                interfaceC2271991Dpa2.setUserVisibleHint(false);
                                interfaceC2271991Dpa2.LJJLJ();
                            }
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                super.onScrollStateChanged(recyclerView3, i);
                if (i == 0) {
                    LLJJJIL(recyclerView3);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView3, int i, int i2) {
                int scrollState = recyclerView3.getScrollState();
                if (this.e == null) {
                    this.e = new C2272051Dpg();
                }
                if (scrollState == 0) {
                    C2272051Dpg c2272051Dpg = this.e;
                    if (c2272051Dpg.LIZ != scrollState || c2272051Dpg.LIZIZ != i || c2272051Dpg.LIZJ != i2) {
                        c2272051Dpg.LIZ = scrollState;
                        c2272051Dpg.LIZIZ = i;
                        c2272051Dpg.LIZJ = i2;
                        if (LLJJIJIL(recyclerView3)) {
                            i = i2;
                        }
                        if (Math.abs(i) <= this.d) {
                            LLJJJIL(recyclerView3);
                        }
                    }
                }
            }
        });
        int i = this.f;
        this.f = i;
        if (this.r) {
            if (i == 4) {
                vV(0.0f, 0.0f, false);
            }
            if (this.f == 3) {
                vV(1.0f, 1.0f, false);
            }
        }
        if (!this.s) {
            this.s = true;
            uV();
        }
    }

    public final void vV(final float f, final float f2, final boolean z) {
        final View view = this.l;
        if (view != null) {
            TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.ptt), new Runnable() { // from class: X.1DpD
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 242
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2271761DpD.run():void");
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12c6, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f4746m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4vm_res_0x7f0ac811);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.j = recyclerView;
        View view = this.f4746m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4qp_res_0x7f0ac749);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.f4746m;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view2 = null;
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4ny_res_0x7f0ac6d9);
        View view3 = this.f4746m;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.lks);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.r = true;
        View view4 = this.f4746m;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            return null;
        }
        return view4;
    }

    public final void onVideoEvent(String videoId, String sessionId, String searchId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF = C2271821DpJ.LJFF();
        C19904312nW c19904312nW = new C19904312nW();
        c19904312nW.LIZJ("group_id", videoId);
        c19904312nW.LIZJ("vs_session_id", sessionId);
        C2271821DpJ.LIZ().LJFF();
        c19904312nW.LIZJ("vs_entrance_type", "trending_line");
        c19904312nW.LIZJ("search_id", searchId);
        Map<String, String> map = c19904312nW.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        interfaceC2271681Dp5LJFF.onEventV3("visual_video_exit", map);
        if (C2271821DpJ.LIZ().LIZIZ()) {
            InterfaceC2271931DpU interfaceC2271931DpU = this.p;
            if (interfaceC2271931DpU != null) {
                interfaceC2271931DpU.zz();
            }
            C2271821DpJ.LJIIJJI = true;
        }
    }
}
