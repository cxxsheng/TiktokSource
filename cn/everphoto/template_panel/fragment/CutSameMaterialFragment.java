package cn.everphoto.template_panel.fragment;

import X.AbstractViewOnClickListenerC1378590lry;
import X.C0U20;
import X.C1377740lqb;
import X.C1377880lqp;
import X.ServiceConnectionC1377790lqg;
import Y.AObjectS163S0100000_25;
import Y.AObjectS166S0100000_29;
import Y.AUListenerS1S0101001_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphohto.template_base.textedit.controller.PlayerTextEditController;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import cn.everphohto.template_base.textedit.view.PlayerTextEditView;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.template_panel.fragment.CutSameMaterialFragment;
import cn.everphoto.template_panel.helper.TextEditManager;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import cn.everphoto.template_panel.tools.ScrollToCenterLinearLayoutManager;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsameconsumer.templatemodel.CanvasConfig;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class CutSameMaterialFragment extends Fragment {
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 8));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 9));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 6));
    public boolean g;
    public boolean h;
    public ViewModelProvider j;

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final CutSameMaterialViewModel vV() {
        return (CutSameMaterialViewModel) this.f.getValue();
    }

    public final C1377880lqp wV() {
        return (C1377880lqp) this.d.getValue();
    }

    public final CutSameTemplateViewModel xV() {
        return (CutSameTemplateViewModel) this.e.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1377740lqb c1377740lqb = vV().l;
        if (c1377740lqb != null) {
            ServiceConnectionC1377790lqg<INTERFACE> serviceConnectionC1377790lqg = c1377740lqb.e;
            if (serviceConnectionC1377790lqg != 0) {
                c1377740lqb.a.unbindService(serviceConnectionC1377790lqg);
                serviceConnectionC1377790lqg.a.setValue(null);
            }
            c1377740lqb.e = null;
        }
    }

    public final void uV() {
        vV().o.setValue(new Pair<>(Boolean.FALSE, 300L));
        if (!wV().Zk1().LIZJ) {
            wV().q.setValue(new Pair<>(Boolean.TRUE, 300L));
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

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1377880lqp c1377880lqpWV = wV();
        if (c1377880lqpWV.b != null && c1377880lqpWV.a != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                FragmentManager fragmentManager = getFragmentManager();
                if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(this);
                    fragmentTransactionBeginTransaction.commit();
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        final C1377880lqp c1377880lqpWV2 = wV();
        SurfaceView surfaceView = c1377880lqpWV2.e;
        if (surfaceView != null) {
            TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: X.0lqz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceView surfaceView2 = c1377880lqpWV2.e;
                    if (surfaceView2 != null) {
                        C915603bD.LIZ = surfaceView2.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ea3);
                        C915603bD.LIZIZ = surfaceView2.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ea3);
                        C915603bD.LIZJ = surfaceView2.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ea8);
                        C915603bD.LJFF = surfaceView2.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ea5);
                        C915603bD.LIZLLL = surfaceView2.getMeasuredHeight();
                        C915603bD.LJ = surfaceView2.getMeasuredWidth();
                    }
                }
            });
        }
        c1377880lqpWV2.bl1().LJIJI(new ALambdaS913S0100000_29(c1377880lqpWV2, 0));
        CutSameMaterialViewModel cutSameMaterialViewModelVV = vV();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C1377740lqb c1377740lqb = new C1377740lqb(contextRequireContext);
        c1377740lqb.LIZIZ(null);
        cutSameMaterialViewModelVV.l = c1377740lqb;
        if (wV().Zk1().LIZJ) {
            ((TextView) _$_findCachedViewById(R.id.b3h)).setText(requireActivity().getResources().getString(R.string.__res_0x7f112a48));
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.ql3);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        recyclerView.setLayoutManager(new ScrollToCenterLinearLayoutManager(contextRequireContext2));
        recyclerView.setHasFixedSize(true);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        final int i = (int) ((contextRequireContext3.getResources().getDisplayMetrics().density * 12.0f) + 0.5f);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(i) { // from class: X.05TY
            public final int b;
            public final int a = 0;
            public final int c = 0;
            public final int d = 1;

            {
                this.b = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                if (this.c > 0) {
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        int childLayoutPosition = parent.getChildLayoutPosition(view2);
                        int i2 = this.c;
                        if ((1 % i2) + childLayoutPosition == 0) {
                            outRect.left = this.b / 2;
                        }
                        if (childLayoutPosition % i2 == 0) {
                            outRect.right = this.b / 2;
                        }
                        if (childLayoutPosition % i2 != 0 && childLayoutPosition + (1 % i2) != 0) {
                            int i3 = this.b;
                            outRect.left = i3 / 2;
                            outRect.right = i3 / 2;
                        }
                        int itemCount = adapter.getItemCount();
                        int i4 = this.c;
                        int i5 = itemCount % i4;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int childAdapterPosition = parent.getChildAdapterPosition(view2);
                        if (childAdapterPosition < this.c) {
                            outRect.bottom = this.a / 2;
                        }
                        if (childAdapterPosition >= adapter.getItemCount() - i4) {
                            outRect.top = this.a / 2;
                        }
                        if (childAdapterPosition >= this.c && childAdapterPosition < adapter.getItemCount() - i4) {
                            int i6 = this.a;
                            outRect.top = i6 / 2;
                            outRect.bottom = i6 / 2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this.d > 0) {
                    RecyclerView.Adapter adapter2 = parent.getAdapter();
                    if (adapter2 == null) {
                        return;
                    }
                    int childLayoutPosition2 = parent.getChildLayoutPosition(view2);
                    int i7 = this.d;
                    if ((1 % i7) + childLayoutPosition2 == 0) {
                        outRect.top = this.a / 2;
                    }
                    if (childLayoutPosition2 % i7 == 0) {
                        outRect.bottom = this.a / 2;
                    }
                    if ((1 % i7) + childLayoutPosition2 != 0 && childLayoutPosition2 % i7 != 0) {
                        int i8 = this.a;
                        outRect.top = i8 / 2;
                        outRect.bottom = i8 / 2;
                    }
                    int itemCount2 = adapter2.getItemCount();
                    int i9 = this.d;
                    int i10 = itemCount2 % i9;
                    if (i10 != 0) {
                        i9 = i10;
                    }
                    int childAdapterPosition2 = parent.getChildAdapterPosition(view2);
                    if (childAdapterPosition2 < this.c) {
                        outRect.right = this.b / 2;
                    }
                    if (childAdapterPosition2 >= adapter2.getItemCount() - i9) {
                        outRect.left = this.b / 2;
                    }
                    if (childAdapterPosition2 < this.c || childAdapterPosition2 >= adapter2.getItemCount() - i9) {
                        return;
                    }
                    int i11 = this.b;
                    outRect.left = i11 / 2;
                    outRect.right = i11 / 2;
                    return;
                }
                throw new RuntimeException("Neither rowCountLimit nor horizontalSpace is larger than 0");
            }
        });
        if (wV().Zk1().LJIIZILJ) {
            C0U20.LIZJ(_$_findCachedViewById(R.id.z_8_res_0x7f0aab6a), false);
        }
        AbstractViewOnClickListenerC1378590lry abstractViewOnClickListenerC1378590lry = new AbstractViewOnClickListenerC1378590lry() { // from class: X.0lqo
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v71, types: [X.0lqy] */
            /* JADX WARN: Type inference failed for: r10v1, types: [X.0lrL, java.lang.Object] */
            @Override // X.AbstractViewOnClickListenerC1378590lry
            public final void LIZ(View v) {
                List<String> listLIZ;
                String strLIZIZ;
                TemplateModel templateModel;
                CanvasConfig canvasConfigLIZ;
                TextEditManager textEditManager;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(v, "v");
                CutSameMaterialFragment cutSameMaterialFragment = this.f;
                Long lValueOf2 = null;
                C973010bJo c973010bJo = 0;
                Long lValueOf3 = null;
                boolean zLJIILJJIL = false;
                if (Intrinsics.areEqual(v, cutSameMaterialFragment._$_findCachedViewById(R.id.z_8_res_0x7f0aab6a))) {
                    if (cutSameMaterialFragment.g) {
                        InterfaceC1377840lql interfaceC1377840lql = cutSameMaterialFragment.vV().e;
                        if (interfaceC1377840lql != null) {
                            EpTemplateWrapper epTemplateWrapper = cutSameMaterialFragment.xV().i;
                            if (epTemplateWrapper != null) {
                                lValueOf = Long.valueOf(epTemplateWrapper.getId());
                            } else {
                                lValueOf = null;
                            }
                            interfaceC1377840lql.LJJII(lValueOf);
                        }
                        cutSameMaterialFragment.wV().o.setValue(Boolean.TRUE);
                        TextEditManager textEditManager2 = cutSameMaterialFragment.vV().f5118m;
                        if (textEditManager2 != null) {
                            final PlayerTextEditController playerTextEditController = textEditManager2.LIZLLL;
                            PlayerTextEditView playerTextEditView = playerTextEditController.LIZ;
                            if (playerTextEditView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                                playerTextEditView = null;
                            }
                            C1378210lrM c1378210lrM = playerTextEditView.c;
                            if (c1378210lrM == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
                                c1378210lrM = null;
                            }
                            if (c1378210lrM.getItemCount() > 0) {
                                View view2 = playerTextEditController.LIZIZ;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoListView");
                                    view2 = null;
                                }
                                final PlayerTextEditView playerTextEditView2 = playerTextEditController.LIZ;
                                if (playerTextEditView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                                    playerTextEditView2 = null;
                                }
                                final ?? r10 = new InterfaceC1378060lr7() { // from class: X.0lrL
                                    @Override // X.InterfaceC1378060lr7
                                    public final void LIZ(float f, float f2, int i2, boolean z2) {
                                        InterfaceC1378060lr7 interfaceC1378060lr7 = playerTextEditController.LJI;
                                        if (interfaceC1378060lr7 != null) {
                                            interfaceC1378060lr7.LIZ(f, f2, i2, z2);
                                        }
                                        PlayerTextEditController playerTextEditController2 = playerTextEditController;
                                        playerTextEditController2.LJII = f;
                                        playerTextEditController2.LJIIIIZZ = f2;
                                        playerTextEditController2.LJIIJJI = i2;
                                        PlayerTextEditView playerTextEditView3 = playerTextEditController2.LIZ;
                                        if (playerTextEditView3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                                            playerTextEditView3 = null;
                                        }
                                        playerTextEditView3.LIZ(0);
                                        PlayerTextEditView playerTextEditView4 = playerTextEditController.LIZ;
                                        if (playerTextEditView4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                                            playerTextEditView4 = null;
                                        }
                                        RecyclerView recyclerView2 = playerTextEditView4.b;
                                        if (recyclerView2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("textRecyleView");
                                            recyclerView2 = null;
                                        }
                                        recyclerView2.scrollToPosition(0);
                                        PlayerTextEditController playerTextEditController3 = playerTextEditController;
                                        PlayerTextEditView playerTextEditView5 = playerTextEditController3.LIZ;
                                        if (playerTextEditView5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                                            playerTextEditView5 = null;
                                        }
                                        playerTextEditController3.LJIIJJI(playerTextEditView5.getCurSelectItemData(), 0, null);
                                        playerTextEditController.LJIILJJIL.LIZ(true);
                                        PlayerTextEditExtraView playerTextEditExtraView = playerTextEditController.LJIILJJIL.LIZ;
                                        if (playerTextEditExtraView != null) {
                                            playerTextEditExtraView.LIZ(false);
                                        }
                                        PlayerTextEditExtraView playerTextEditExtraView2 = playerTextEditController.LJIILJJIL.LIZ;
                                        if (playerTextEditExtraView2 != null) {
                                            playerTextEditExtraView2.setVisibility(0);
                                        }
                                    }

                                    @Override // X.InterfaceC1378060lr7
                                    public final void LIZIZ(float f, float f2, float f3, int i2, boolean z2) {
                                        InterfaceC1378060lr7 interfaceC1378060lr7 = playerTextEditController.LJI;
                                        if (interfaceC1378060lr7 != null) {
                                            interfaceC1378060lr7.LIZIZ(f, f2, f3, i2 / 2, z2);
                                        }
                                    }
                                };
                                if (view2 != null && playerTextEditView2 != null) {
                                    int i2 = C915603bD.LIZIZ;
                                    int i3 = C915603bD.LIZ;
                                    final int i4 = i2 - i3;
                                    final float f = ((r15 - i4) * 1.0f) / C915603bD.LIZLLL;
                                    AnimatorSet animatorSetLIZJ = C915603bD.LIZJ(view2, i3, false, true);
                                    AnimatorSet animatorSetLIZJ2 = C915603bD.LIZJ(playerTextEditView2, C915603bD.LIZIZ, true, false);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSetLIZJ2, new AnimatorListenerAdapter() { // from class: X.0lr1
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            playerTextEditView2.setVisibility(0);
                                        }

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            super.onAnimationEnd(animation);
                                            InterfaceC1378060lr7 interfaceC1378060lr7 = r10;
                                            if (interfaceC1378060lr7 != null) {
                                                float f2 = f;
                                                interfaceC1378060lr7.LIZ(f2, f2, i4, true);
                                            }
                                        }
                                    });
                                    Animator animator = animatorSetLIZJ2.getChildAnimations().get(0);
                                    if (animator != null) {
                                        ((ValueAnimator) animator).addUpdateListener(new AUListenerS1S0101001_29(f, i4, r10, 0));
                                        animatorSetLIZJ2.start();
                                        animatorSetLIZJ.start();
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type android.animation.ObjectAnimator");
                                    }
                                }
                                View view3 = playerTextEditController.LIZJ;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                    view3 = null;
                                }
                                C915603bD.LIZ(view3, false);
                                int iLIZ = C0WQY.LIZ(30.0f);
                                int iLIZ2 = C0WQY.LIZ(30.0f);
                                List<C1113820eyv> list = playerTextEditController.LJIIL;
                                if (list != null) {
                                    C973010bJo c973010bJo2 = playerTextEditController.LJIILIIL;
                                    if (c973010bJo2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("thumbCreator");
                                    } else {
                                        c973010bJo = c973010bJo2;
                                    }
                                    c973010bJo.LIZ(list, iLIZ, iLIZ2, new InterfaceC972620bJB() { // from class: X.0lqy
                                        @Override // X.InterfaceC972620bJB
                                        public final void LIZ(HashMap<String, Bitmap> map) {
                                            if (map == null) {
                                                return;
                                            }
                                            PlayerTextEditView playerTextEditView3 = playerTextEditController.LIZ;
                                            C1378210lrM c1378210lrM2 = null;
                                            if (playerTextEditView3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                                                playerTextEditView3 = null;
                                            }
                                            C1378210lrM c1378210lrM3 = playerTextEditView3.c;
                                            if (c1378210lrM3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
                                            } else {
                                                c1378210lrM2 = c1378210lrM3;
                                            }
                                            c1378210lrM2.getClass();
                                            if (map.size() != 0) {
                                                c1378210lrM2.d = map;
                                                c1378210lrM2.notifyDataSetChanged();
                                            }
                                        }
                                    });
                                }
                                playerTextEditController.LJIILL = true;
                            }
                        }
                        cutSameMaterialFragment._$_findCachedViewById(R.id.ffv).setImportantForAccessibility(2);
                        cutSameMaterialFragment._$_findCachedViewById(R.id._0ia_res_0x7f0aacb6).setImportantForAccessibility(2);
                        cutSameMaterialFragment._$_findCachedViewById(R.id.ql3).setImportantForAccessibility(2);
                        cutSameMaterialFragment._$_findCachedViewById(R.id.z_8_res_0x7f0aab6a).setImportantForAccessibility(2);
                        cutSameMaterialFragment.vV().j = true;
                        return;
                    }
                    InterfaceC1378070lr8 interfaceC1378070lr8Al1 = cutSameMaterialFragment.wV().al1();
                    Context contextRequireContext4 = cutSameMaterialFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    interfaceC1378070lr8Al1.LIZ(contextRequireContext4);
                    return;
                }
                if (Intrinsics.areEqual(v, cutSameMaterialFragment._$_findCachedViewById(R.id.ffv))) {
                    TextEditManager textEditManager3 = cutSameMaterialFragment.vV().f5118m;
                    if (textEditManager3 != null) {
                        zLJIILJJIL = textEditManager3.LIZLLL.LJIILJJIL();
                    }
                    if (cutSameMaterialFragment.vV().f.size() == 0 && !zLJIILJJIL) {
                        cutSameMaterialFragment.uV();
                        InterfaceC1377840lql interfaceC1377840lql2 = cutSameMaterialFragment.vV().e;
                        if (interfaceC1377840lql2 == null) {
                            return;
                        }
                        EpTemplateWrapper epTemplateWrapper2 = cutSameMaterialFragment.xV().i;
                        if (epTemplateWrapper2 != null) {
                            lValueOf3 = Long.valueOf(epTemplateWrapper2.getId());
                        }
                        interfaceC1377840lql2.LJIILLIIL(lValueOf3);
                        return;
                    }
                    InterfaceC1378070lr8 interfaceC1378070lr8Al12 = cutSameMaterialFragment.wV().al1();
                    Context contextRequireContext5 = cutSameMaterialFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                    interfaceC1378070lr8Al12.LIZIZ(contextRequireContext5, new C1378080lr9(R.string.__res_0x7f110fb4, R.string.__res_0x7f112196), AFLambdaS327S0000000_29.get$arr$(0), new ALambdaS860S0100000_29(cutSameMaterialFragment, 7));
                    return;
                }
                if (!Intrinsics.areEqual(v, cutSameMaterialFragment._$_findCachedViewById(R.id._0ia_res_0x7f0aacb6))) {
                    return;
                }
                CutSameMaterialViewModel cutSameMaterialViewModelVV2 = cutSameMaterialFragment.vV();
                if (cutSameMaterialViewModelVV2.f.size() != 0 || ((textEditManager = cutSameMaterialViewModelVV2.f5118m) != null && textEditManager.LIZLLL.LJIILJJIL())) {
                    cutSameMaterialViewModelVV2.f.clear();
                    cutSameMaterialViewModelVV2.k = true;
                }
                C1377880lqp c1377880lqpWV3 = cutSameMaterialFragment.wV();
                if (!c1377880lqpWV3.Zk1().LIZJ && cutSameMaterialFragment.vV().k) {
                    CutSameMaterialViewModel cutSameMaterialViewModelVV3 = cutSameMaterialFragment.vV();
                    List<MediaItem> list2 = cutSameMaterialViewModelVV3.g;
                    Intrinsics.checkNotNullParameter(list2, "<set-?>");
                    cutSameMaterialViewModelVV3.c = list2;
                    List<TextItem> list3 = cutSameMaterialViewModelVV3.i;
                    Intrinsics.checkNotNullParameter(list3, "<set-?>");
                    cutSameMaterialViewModelVV3.d = list3;
                    EpTemplate epTemplate = c1377880lqpWV3.Zk1().LJIIIZ;
                    List<String> listYk1 = cutSameMaterialFragment.vV().Yk1();
                    TextEditManager textEditManager4 = cutSameMaterialFragment.vV().f5118m;
                    if (textEditManager4 != null) {
                        listLIZ = textEditManager4.LIZ();
                    } else {
                        listLIZ = null;
                    }
                    int iAl1 = cutSameMaterialFragment.xV().al1();
                    int iZk1 = cutSameMaterialFragment.xV().Zk1();
                    CutSameTemplateViewModel cutSameTemplateViewModelXV = cutSameMaterialFragment.xV();
                    if (cutSameTemplateViewModelXV.Yk1() || (templateModel = cutSameTemplateViewModelXV.p) == null || (canvasConfigLIZ = templateModel.LIZ()) == null || (strLIZIZ = canvasConfigLIZ.LIZIZ()) == null) {
                        strLIZIZ = "original";
                    }
                    c1377880lqpWV3.y.setValue(new C757000Tfz(false, epTemplate, listYk1, listLIZ, iAl1, iZk1, strLIZIZ));
                }
                InterfaceC1377840lql interfaceC1377840lql3 = cutSameMaterialFragment.vV().e;
                if (interfaceC1377840lql3 != null) {
                    EpTemplateWrapper epTemplateWrapper3 = cutSameMaterialFragment.xV().i;
                    if (epTemplateWrapper3 != null) {
                        lValueOf2 = Long.valueOf(epTemplateWrapper3.getId());
                    }
                    interfaceC1377840lql3.LJIL(lValueOf2);
                }
                cutSameMaterialFragment.uV();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z_8_res_0x7f0aab6a), abstractViewOnClickListenerC1378590lry);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ffv), abstractViewOnClickListenerC1378590lry);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0ia_res_0x7f0aacb6), abstractViewOnClickListenerC1378590lry);
        CutSameMaterialViewModel cutSameMaterialViewModelVV2 = vV();
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 4);
        ALambdaS860S0100000_29 aLambdaS860S0100000_292 = new ALambdaS860S0100000_29(this, 5);
        cutSameMaterialViewModelVV2.getClass();
        cutSameMaterialViewModelVV2.C = aLambdaS860S0100000_29;
        cutSameMaterialViewModelVV2.D = aLambdaS860S0100000_292;
        wV().x.observe(getViewLifecycleOwner(), new AObjectS163S0100000_25(this, 0));
        vV().p.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 3));
        vV().f5119t.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 4));
        vV().B.observe(getViewLifecycleOwner(), new AObjectS163S0100000_25(this, 1));
        vV().z.observe(getViewLifecycleOwner(), new AObjectS163S0100000_25(this, 2));
        vV().r.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 8));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0ad6, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
