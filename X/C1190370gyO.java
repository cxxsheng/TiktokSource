package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import Y.ACListenerS8S1201000_26;
import Y.ATListenerS632S0100000_26;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.visualsearch.ShowSearchMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionDynamicTextEmptyQueryToastExp;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageGuideConfig;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageHint;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageHintList;
import com.ss.android.ugc.aweme.search.visualsearch.mob.MaskLayerShowEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.ui.VisualCircleSearchPageGuideView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190370gyO {
    public final Fragment LIZ;
    public final FragmentActivity LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final ConstraintLayout LJ;
    public final ConstraintLayout LJFF;
    public final LinearLayout LJI;
    public final SearchEditText LJII;
    public final LinearLayout LJIIIIZZ;
    public final View LJIIIZ;
    public final VisualSearchViewModel LJIIJ;
    public final VisualSearchResultViewModel LJIIJJI;
    public LottieAnimationView LJIIL;
    public VisualCircleSearchPageGuideView LJIILIIL;
    public final View LJIILJJIL;
    public final RecyclerView LJIILL;
    public boolean LJIILLIIL;
    public final VisualSearchParams LJIIZILJ;
    public final C1190380gyP LJIJ;
    public final C1190480gyZ LJIJI;

    public final void LIZJ() {
        LinearLayout linearLayout;
        Lazy<Keva> lazy = VisualCircleSearchPageGuideView.LJ;
        if (C1360405Dz.LIZ().getInt("visual_search_result_bg_guide", 0) >= ((C1190450gyW) VisionCircleSearchPageGuideConfig.LIZIZ.getValue()).LIZLLL() && (linearLayout = this.LJIIIIZZ) != null) {
            linearLayout.setVisibility(0);
        }
    }

    public final void LIZ() {
        ViewGroup viewGroup;
        Window window;
        ViewGroup viewGroup2;
        LiveData liveData;
        VisualSearchViewModel visualSearchViewModel = this.LJIIJ;
        if (visualSearchViewModel != null && (liveData = (LiveData) visualSearchViewModel.p.getValue()) != null) {
            liveData.setValue(Boolean.FALSE);
        }
        KeyboardUtils.dismissKeyboard(this.LJII);
        LottieAnimationView lottieAnimationView = this.LJIIL;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        View view = this.LIZ.getView();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.LJ);
        }
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJIIL);
        }
        Lifecycle lifecycle = this.LIZIZ.getLifecycle();
        if (lifecycle != null) {
            lifecycle.removeObserver(this.LJIJI);
        }
    }

    public final void LIZIZ(String str, String str2) {
        Context context;
        if (str != null && str.length() != 0) {
            VisualSearchResultViewModel visualSearchResultViewModel = this.LJIIJJI;
            if (visualSearchResultViewModel != null) {
                visualSearchResultViewModel.j = str2;
            }
            VisualSearchViewModel visualSearchViewModel = this.LJIIJ;
            if (visualSearchViewModel != null) {
                visualSearchViewModel.o = "text";
                visualSearchViewModel.n = 1;
            }
            VisualSearchViewModel visualSearchViewModel2 = this.LJIIJ;
            if (visualSearchViewModel2 != null) {
                visualSearchViewModel2.j = str;
                NextLiveData<VisualResultState> nextLiveDataZk1 = visualSearchViewModel2.Zk1();
                if (nextLiveDataZk1 != null) {
                    nextLiveDataZk1.setValue(VisualResultState.TEXT_SEARCH);
                }
            }
            Function0<Unit> function0 = this.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            LIZ();
            return;
        }
        SearchEditText searchEditText = this.LJII;
        if (searchEditText != null && (context = searchEditText.getContext()) != null) {
            DuxToast.showToast(context, (String) SearchVisionDynamicTextEmptyQueryToastExp.LIZ.getValue(), (Drawable) null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0gyP] */
    public C1190370gyO(Fragment fragment, FragmentActivity activity, Function0<Unit> function0, Function0<Unit> function02) throws Throwable {
        ViewGroup viewGroup;
        VisualSearchParams value;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String enterFrom;
        String enterFromSecond;
        String searchFrom;
        String groupId;
        String enterFrom2;
        String enterFromSecond2;
        String groupId2;
        final ViewGroup viewGroup2;
        MutableLiveData<Bitmap> mutableLiveData;
        Bitmap value2;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = fragment;
        this.LIZIZ = activity;
        this.LIZJ = function0;
        this.LIZLLL = function02;
        View view = fragment.getView();
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragment.getContext()), R.layout.__res_0x7f0d322e, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewGroup != null) {
            viewGroup.addView(constraintLayout);
        }
        this.LJ = constraintLayout;
        this.LJFF = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wl_res_0x7f0ac838);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wp_res_0x7f0ac83c);
        this.LJI = linearLayout;
        SearchEditText searchEditText = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wb_res_0x7f0ac82e);
        this.LJII = searchEditText;
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wc_res_0x7f0ac82f);
        this.LJIIIIZZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wo_res_0x7f0ac83b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wf_res_0x7f0ac832);
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        VisualSearchViewModel visualSearchViewModelLIZ = C1194790h5W.LIZ(activity);
        this.LJIIJ = visualSearchViewModelLIZ;
        VisualSearchResultViewModel visualSearchResultViewModelLIZ = C837900WnB.LIZ(activity);
        this.LJIIJJI = visualSearchResultViewModelLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wd_res_0x7f0ac830);
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._4wn_res_0x7f0ac83a);
        this.LJIILL = recyclerView;
        if (visualSearchViewModelLIZ != null && (nextLiveDataAl1 = visualSearchViewModelLIZ.al1()) != null) {
            value = nextLiveDataAl1.getValue();
        } else {
            value = null;
        }
        this.LJIIZILJ = value;
        this.LJIJ = new C0XDY() { // from class: X.0gyP
            @Override // X.C0XDY
            public final void onHide() {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                C1190370gyO c1190370gyO = this.LIZ;
                if (!c1190370gyO.LJIILLIIL) {
                    return;
                }
                c1190370gyO.LJIILLIIL = false;
                View view2 = c1190370gyO.LJIIIZ;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                LinearLayout linearLayout2 = this.LIZ.LJI;
                if (linearLayout2 != null) {
                    linearLayout2.setSelected(false);
                }
                LinearLayout linearLayout3 = this.LIZ.LJI;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (linearLayout3 != null) {
                    layoutParams = linearLayout3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    C1190370gyO c1190370gyO2 = this.LIZ;
                    marginLayoutParams2.setMarginEnd((int) C850710XIs.LIZIZ(10));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1190370gyO2.LJI, marginLayoutParams2);
                }
                ConstraintLayout constraintLayout2 = this.LIZ.LJFF;
                if (constraintLayout2 != null) {
                    constraintLayout2.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZIZ, R.color.ConstBGInverse)));
                }
                ConstraintLayout constraintLayout3 = this.LIZ.LJFF;
                if (constraintLayout3 != null) {
                    C1072340du1.LIZ(constraintLayout3, (int) C850710XIs.LIZIZ(24));
                }
                View view3 = this.LIZ.LJIILJJIL;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                SearchEditText searchEditText2 = this.LIZ.LJII;
                if (searchEditText2 != null) {
                    searchEditText2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchEditText2.getContext(), R.color.__res_0x7f0601ad));
                }
                SearchEditText searchEditText3 = this.LIZ.LJII;
                if (searchEditText3 != null) {
                    searchEditText3.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchEditText3.getContext(), R.color.__res_0x7f060291));
                }
                SearchEditText searchEditText4 = this.LIZ.LJII;
                if (searchEditText4 != null) {
                    searchEditText4.setCursorVisible(false);
                }
                RecyclerView recyclerView2 = this.LIZ.LJIILL;
                if (recyclerView2 != null) {
                    layoutParams2 = recyclerView2.getLayoutParams();
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    C1190370gyO c1190370gyO3 = this.LIZ;
                    marginLayoutParams.bottomMargin = (int) C850710XIs.LIZIZ(4);
                    RecyclerView recyclerView3 = c1190370gyO3.LJIILL;
                    if (recyclerView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, marginLayoutParams);
                    }
                }
                final C1190370gyO c1190370gyO4 = this.LIZ;
                LinearLayout linearLayout4 = c1190370gyO4.LJIIIIZZ;
                if (linearLayout4 != null) {
                    TimonTransmit.android_view_View_post(linearLayout4, new Runnable() { // from class: X.0gyR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1190370gyO4.LIZJ();
                        }
                    });
                }
            }

            @Override // X.C0XDY
            public final void onShow() {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                C1190370gyO c1190370gyO = this.LIZ;
                if (c1190370gyO.LJIILLIIL) {
                    return;
                }
                c1190370gyO.LJIILLIIL = true;
                View view2 = c1190370gyO.LJIIIZ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                LinearLayout linearLayout2 = this.LIZ.LJI;
                if (linearLayout2 != null) {
                    linearLayout2.setSelected(true);
                }
                LinearLayout linearLayout3 = this.LIZ.LJI;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (linearLayout3 != null) {
                    layoutParams = linearLayout3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    C1190370gyO c1190370gyO2 = this.LIZ;
                    marginLayoutParams.setMarginEnd(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1190370gyO2.LJI, marginLayoutParams);
                }
                ConstraintLayout constraintLayout2 = this.LIZ.LJFF;
                if (constraintLayout2 != null) {
                    constraintLayout2.setBackground(null);
                }
                ConstraintLayout constraintLayout3 = this.LIZ.LJFF;
                if (constraintLayout3 != null) {
                    C1072340du1.LIZ(constraintLayout3, (int) C850710XIs.LIZIZ(8));
                }
                View view3 = this.LIZ.LJIILJJIL;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                SearchEditText searchEditText2 = this.LIZ.LJII;
                if (searchEditText2 != null) {
                    searchEditText2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchEditText2.getContext(), R.color.__res_0x7f0601ae));
                }
                SearchEditText searchEditText3 = this.LIZ.LJII;
                if (searchEditText3 != null) {
                    searchEditText3.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchEditText3.getContext(), R.color.__res_0x7f0601c0));
                }
                SearchEditText searchEditText4 = this.LIZ.LJII;
                if (searchEditText4 != null) {
                    searchEditText4.setCursorVisible(true);
                }
                RecyclerView recyclerView2 = this.LIZ.LJIILL;
                if (recyclerView2 != null) {
                    layoutParams2 = recyclerView2.getLayoutParams();
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    C1190370gyO c1190370gyO3 = this.LIZ;
                    marginLayoutParams2.bottomMargin = (int) C850710XIs.LIZIZ(2);
                    RecyclerView recyclerView3 = c1190370gyO3.LJIILL;
                    if (recyclerView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, marginLayoutParams2);
                    }
                }
                LinearLayout linearLayout4 = this.LIZ.LJIIIIZZ;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
            }
        };
        if (visualSearchResultViewModelLIZ != null && (mutableLiveData = visualSearchResultViewModelLIZ.b) != null && (value2 = mutableLiveData.getValue()) != null) {
            int iLIZIZ = ((int) C850710XIs.LIZIZ(32)) * 2;
            Bitmap bitmapLJFF = C1218180hhF.LJFF(iLIZIZ, iLIZIZ, value2);
            if (appCompatImageView != null) {
                appCompatImageView.setImageBitmap(bitmapLJFF);
            }
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(activity, 0, false));
            recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.0gy3
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i) {
                    return i;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return ((String[]) VisionCircleSearchPageHintList.LIZIZ.getValue()).length;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                    String groupId3;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    C1190370gyO c1190370gyO = this.a;
                    String str = ((String[]) VisionCircleSearchPageHintList.LIZIZ.getValue())[i];
                    c1190370gyO.getClass();
                    int iLIZIZ2 = (int) C850710XIs.LIZIZ(10);
                    int iLIZIZ3 = (int) C850710XIs.LIZIZ(8);
                    final DuxTextView duxTextView = new DuxTextView(c1190370gyO.LIZIZ, null, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new LinearLayout.LayoutParams(-2, -2));
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1190370gyO.LIZIZ, R.color.__res_0x7f0601ad));
                    duxTextView.setTextSize(2, 14.0f);
                    duxTextView.setPadding(iLIZIZ2, iLIZIZ3, iLIZIZ2, iLIZIZ3);
                    duxTextView.setElevation(C850710XIs.LIZ(2.0f));
                    duxTextView.setText(str);
                    duxTextView.setBackground(ContextCompat.getDrawable(c1190370gyO.LIZIZ, R.drawable.__res_0x7f085705));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS8S1201000_26(i, c1190370gyO, duxTextView, str, 3));
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    trendingWordsShowMobEvent.LJJIII(c1190370gyO.LIZ, "c72566.d0");
                    VisualSearchParams visualSearchParams = c1190370gyO.LJIIZILJ;
                    if (visualSearchParams != null) {
                        groupId3 = visualSearchParams.getGroupId();
                    } else {
                        groupId3 = null;
                    }
                    trendingWordsShowMobEvent.LJJIJIL(groupId3);
                    trendingWordsShowMobEvent.LLIIIZ(str);
                    trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
                    trendingWordsShowMobEvent.LLIIL("visual_recom_search");
                    trendingWordsShowMobEvent.LJJI("is_draw_page", ProfileManager.VERSION);
                    trendingWordsShowMobEvent.post();
                    return new RecyclerView.ViewHolder(duxTextView) { // from class: X.0gy4
                    };
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05SF
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter == null || childAdapterPosition != adapter.getItemCount() - 1) {
                        outRect.right = (int) C850710XIs.LIZIZ(8);
                    }
                    if (childAdapterPosition == 0) {
                        outRect.left = (int) C850710XIs.LIZIZ(12);
                    }
                }
            });
        }
        if (searchEditText != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(searchEditText, new ATListenerS632S0100000_26(this, 14));
            searchEditText.setHint((String) VisionCircleSearchPageHint.LIZ.getValue());
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3729));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS63S0100000_26(this, 73));
        }
        if (SearchTool.LJIIJJI() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnLongClickListener() { // from class: X.05Dy
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC1360305Dy.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC1360305Dy viewOnLongClickListenerC1360305Dy, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC1360305Dy.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.VisualCircleSearchPageMaskView$5", "com_ss_android_ugc_aweme_search_visualsearch_ui_VisualCircleSearchPageMaskView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    DuxToast.showToast(viewOnLongClickListenerC1360305Dy.a.LIZIZ, "清理成功", (Drawable) null);
                    Lazy<Keva> lazy = VisualCircleSearchPageGuideView.LJ;
                    C1360405Dz.LIZ().clear();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        if (searchEditText != null) {
            searchEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0gy5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    String string;
                    Editable text;
                    if (i == 3 || (keyEvent != null && keyEvent.getKeyCode() == 66 && keyEvent.getAction() == 1)) {
                        C1190370gyO c1190370gyO = this.a;
                        SearchEditText searchEditText2 = c1190370gyO.LJII;
                        if (searchEditText2 != null && (text = searchEditText2.getText()) != null) {
                            string = text.toString();
                        } else {
                            string = null;
                        }
                        c1190370gyO.LIZIZ(string, "visual_normal_search");
                        Function0<Unit> function03 = this.a.LIZLLL;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
        Window window = activity.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0gyS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    LottieAnimationView lottieAnimationView;
                    C1190370gyO c1190370gyO = this.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1190370gyO.LIZIZ), R.layout.__res_0x7f0d322c, viewGroup2, false);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 instanceof LottieAnimationView) {
                        lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                    } else {
                        lottieAnimationView = null;
                    }
                    c1190370gyO.LJIIL = lottieAnimationView;
                    viewGroup2.addView(this.a.LJIIL);
                    this.a.LIZJ();
                    final C1190370gyO c1190370gyO2 = this.a;
                    final LottieAnimationView lottieAnimationView2 = c1190370gyO2.LJIIL;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.useHardwareAcceleration(true);
                        lottieAnimationView2.enableMergePathsForKitKatAndAbove(true);
                        lottieAnimationView2.setRenderMode(RenderMode.HARDWARE);
                        lottieAnimationView2.setLayerType(2, null);
                        lottieAnimationView2.setImageAssetsFolder("lottie/images/");
                        lottieAnimationView2.setAnimation("lottie/visual_search_circle_page_edge_anim.json");
                        lottieAnimationView2.addAnimatorListener(new BaseAnimatorListener() { // from class: X.0gyT
                            public DelegateAnimatorListener _d_p;

                            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                final LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                                final C1190370gyO c1190370gyO3 = c1190370gyO2;
                                TimonTransmit.android_view_View_postDelayed(lottieAnimationView3, new Runnable() { // from class: X.0gyQ
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
                                    @Override // java.lang.Runnable
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void run() {
                                        /*
                                            r5 = this;
                                            X.0gyO r4 = r2
                                            com.airbnb.lottie.LottieAnimationView r1 = r1
                                            java.lang.String r0 = "$this$isVisible"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                            int r0 = r1.getVisibility()
                                            r2 = 0
                                            if (r0 != 0) goto L53
                                            X.0gyO r1 = r2
                                            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel r0 = r1.LJIIJJI
                                            if (r0 == 0) goto L53
                                            boolean r0 = r0.v
                                            if (r0 != 0) goto L53
                                            androidx.fragment.app.Fragment r0 = r1.LIZ
                                            android.content.Context r0 = r0.getContext()
                                            if (r0 == 0) goto L53
                                            kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.search.visualsearch.ui.VisualCircleSearchPageGuideView.LJ
                                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageGuideConfig.LIZIZ
                                            java.lang.Object r1 = r0.getValue()
                                            X.0gyW r1 = (X.C1190450gyW) r1
                                            com.bytedance.keva.Keva r0 = X.C1360405Dz.LIZ()
                                            java.lang.String r3 = "visual_search_result_bg_guide"
                                            int r2 = r0.getInt(r3, r2)
                                            int r0 = r1.LIZLLL()
                                            if (r2 >= r0) goto L53
                                            com.bytedance.keva.Keva r1 = X.C1360405Dz.LIZ()
                                            int r0 = r2 + 1
                                            r1.storeInt(r3, r0)
                                            com.ss.android.ugc.aweme.search.visualsearch.ui.VisualCircleSearchPageGuideView r2 = new com.ss.android.ugc.aweme.search.visualsearch.ui.VisualCircleSearchPageGuideView
                                            X.0gyO r0 = r2
                                            androidx.fragment.app.Fragment r1 = r0.LIZ
                                            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.LJ
                                            r2.<init>(r1, r0)
                                        L50:
                                            r4.LJIILIIL = r2
                                            return
                                        L53:
                                            r2 = 0
                                            goto L50
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1190390gyQ.run():void");
                                    }
                                }, 1200L);
                            }
                        });
                        lottieAnimationView2.playAnimation();
                    }
                }
            });
        }
        Fragment fragment2 = this.LIZ;
        KeyboardUtils.LIZ(fragment2, fragment2.getView(), this.LJIJ);
        MaskLayerShowEvent maskLayerShowEvent = new MaskLayerShowEvent();
        maskLayerShowEvent.LJJIII(fragment, "c0.d0");
        if (value != null) {
            enterFrom = value.getEnterFrom();
        } else {
            enterFrom = null;
        }
        maskLayerShowEvent.LJJIJIIJI(enterFrom);
        if (value != null) {
            enterFromSecond = value.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        maskLayerShowEvent.LJJJLL(enterFromSecond);
        if (value != null) {
            searchFrom = value.getSearchFrom();
        } else {
            searchFrom = null;
        }
        maskLayerShowEvent.LJJJLZIJ(searchFrom);
        if (value != null) {
            groupId = value.getGroupId();
        } else {
            groupId = null;
        }
        maskLayerShowEvent.LJJIJIL(groupId);
        maskLayerShowEvent.post();
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            ShowSearchMobEvent showSearchMobEvent = new ShowSearchMobEvent();
            showSearchMobEvent.LJJIII(fragment, "c955743.d0");
            if (value != null) {
                enterFrom2 = value.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            showSearchMobEvent.LJJIJIIJI(enterFrom2);
            if (value != null) {
                enterFromSecond2 = value.getEnterFromSecond();
            } else {
                enterFromSecond2 = null;
            }
            showSearchMobEvent.LJJJLL(enterFromSecond2);
            if (value != null) {
                groupId2 = value.getGroupId();
            } else {
                groupId2 = null;
            }
            showSearchMobEvent.LJJIJIL(groupId2);
            showSearchMobEvent.LJJIFFI(value != null ? value.getAuthorId() : null);
            showSearchMobEvent.post();
        }
        C1190480gyZ c1190480gyZ = new C1190480gyZ(this);
        this.LJIJI = c1190480gyZ;
        Lifecycle lifecycle = activity.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(c1190480gyZ);
        }
    }
}
