package X;

import Y.ACListenerS42S0100000_4;
import Y.ATListenerS615S0100000_4;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.property.EnableOneClickFilmPanelScrollFPSMonitor;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.CenterLayoutManager;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ljx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373620ljx implements InterfaceC1373520ljn {
    public final InterfaceC2155808Px LIZ;
    public final C772630UCk LIZIZ;
    public final CreationData LIZJ;
    public ViewGroup LIZLLL;
    public ViewGroup LJ;
    public ViewGroup LJFF;
    public View LJI;
    public DuxImageView LJII;
    public C703340Rbd LJIIIIZZ;
    public SimpleDraweeView LJIIIZ;
    public TextView LJIIJ;
    public TextView LJIIJJI;
    public TextView LJIIL;
    public TextView LJIILIIL;
    public TextView LJIILJJIL;
    public RecyclerView LJIILL;
    public View LJIILLIIL;
    public View LJIIZILJ;
    public View LJIJ;
    public FrameLayout LJIJI;
    public ToolsCustomizedUISeekBar LJIJJ;
    public RelativeLayout LJIJJLI;
    public RelativeLayout LJIL;
    public TextView LJJ;
    public TextView LJJI;
    public List<? extends InterfaceC1373650lk0> LJJIFFI;
    public C2155908Py LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;

    @Override // X.InterfaceC1373520ljn
    public final ViewGroup LJIIIIZZ() {
        ViewGroup viewGroup = this.LJ;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateBottomSheet");
            return null;
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1373520ljn
    public final View LJIIJ() {
        RelativeLayout relativeLayout = this.LJIJJLI;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBarShadowContainer");
            return null;
        }
        return relativeLayout;
    }

    @Override // X.InterfaceC1373520ljn
    public final View LJIIL() {
        View view = this.LJI;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureContainer");
            return null;
        }
        return view;
    }

    @Override // X.InterfaceC1373520ljn
    public final View LJIILLIIL() {
        View view = this.LJIJ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
            return null;
        }
        return view;
    }

    public final boolean LJIJJLI() {
        return ((Boolean) this.LJJIIJZLJL.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1373520ljn
    public final ToolsCustomizedUISeekBar getProgressBar() {
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.LJIJJ;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            return null;
        }
        return toolsCustomizedUISeekBar;
    }

    @Override // X.InterfaceC1373520ljn
    public final View getVideoContainer() {
        ViewGroup viewGroup = this.LJFF;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIILL() {
        List<? extends InterfaceC1373650lk0> list;
        View viewFindViewByPosition;
        if (this.LIZLLL != null && (list = this.LJJIFFI) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) obj;
                if (interfaceC1373650lk0.LIZIZ() && i != -1) {
                    RecyclerView recyclerView = this.LJIILL;
                    RecyclerView recyclerView2 = null;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("materialRv");
                        recyclerView = null;
                    }
                    recyclerView.smoothScrollToPosition(i);
                    RecyclerView recyclerView3 = this.LJIILL;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("materialRv");
                    } else {
                        recyclerView2 = recyclerView3;
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
                        viewFindViewByPosition.setFocusable(true);
                        viewFindViewByPosition.sendAccessibilityEvent(8);
                    }
                    LJIL(interfaceC1373650lk0);
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIILIIL(int i) {
        DuxImageView duxImageView = this.LJII;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlIcon");
            duxImageView = null;
        }
        duxImageView.setImageResource(i);
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIIIZ(boolean z) {
        int i;
        DuxImageView duxImageView = this.LJII;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlIcon");
            duxImageView = null;
        }
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        duxImageView.setVisibility(i);
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIIZILJ(boolean z) {
        int i;
        RelativeLayout relativeLayout = this.LJIL;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintContainer");
            relativeLayout = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        relativeLayout.setVisibility(i);
    }

    @Override // X.InterfaceC1373520ljn
    public final void LIZ(CommonUiState state) {
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        C703340Rbd c703340Rbd = this.LJIIIIZZ;
        View view = null;
        if (c703340Rbd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            c703340Rbd = null;
        }
        c703340Rbd.setState((Enum) state);
        View view2 = this.LJIILLIIL;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorContainer");
        } else {
            view = view2;
        }
        if (state == CommonUiState.NONE) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJII(int i) {
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.LJIJJ;
        TextView textView = null;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        toolsCustomizedUISeekBar.setProgress(i);
        TextView textView2 = this.LJJ;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrent");
        } else {
            textView = textView2;
        }
        textView.setText(C0QY6.LIZ(i));
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIIJJI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C1373700lk5 c1373700lk5 = (C1373700lk5) this.LJJIII.getValue();
        c1373700lk5.getClass();
        Iterator it = ((ArrayList) c1373700lk5.e).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(id, ((InterfaceC1373650lk0) next).getId())) {
                c1373700lk5.notifyItemChanged(i);
                return;
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIJ(int i) {
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.LJIJJ;
        TextView textView = null;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        toolsCustomizedUISeekBar.setMax(i);
        TextView textView2 = this.LJJI;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTotal");
        } else {
            textView = textView2;
        }
        textView.setText(C0QY6.LIZ(i));
    }

    @Override // X.InterfaceC1373520ljn
    public final void LIZIZ(boolean z) {
        int i;
        if (this.LIZLLL == null) {
            return;
        }
        ViewGroup viewGroup = null;
        if (z) {
            View view = this.LJIJ;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                view = null;
            }
            view.setVisibility(8);
            ViewGroup viewGroup2 = this.LJ;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateBottomSheet");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(8);
            FrameLayout frameLayout = this.LJIJI;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editPanelLayout");
            } else {
                viewGroup = frameLayout;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (C769100TzV.LIZ(this.LIZJ)) {
                i = GenericTemplateRootScene.h - GenericTemplateRootScene.i;
            } else {
                i = GenericTemplateRootScene.h;
            }
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            viewGroup.setVisibility(0);
            return;
        }
        View view2 = this.LJIJ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
            view2 = null;
        }
        view2.setVisibility(0);
        FrameLayout frameLayout2 = this.LJIJI;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPanelLayout");
            frameLayout2 = null;
        }
        frameLayout2.setVisibility(8);
        ViewGroup viewGroup3 = this.LJ;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateBottomSheet");
        } else {
            viewGroup = viewGroup3;
        }
        viewGroup.setVisibility(0);
    }

    @Override // X.InterfaceC1373520ljn
    public final void LIZJ(List<? extends InterfaceC1373650lk0> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C1373700lk5 c1373700lk5 = (C1373700lk5) this.LJJIII.getValue();
        c1373700lk5.getClass();
        if (!list.isEmpty()) {
            ((ArrayList) c1373700lk5.e).clear();
            ((ArrayList) c1373700lk5.e).addAll(list);
            c1373700lk5.notifyDataSetChanged();
        }
        this.LJJIFFI = list;
        if (this.LIZLLL != null) {
            final int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) obj;
                if (interfaceC1373650lk0.LIZIZ()) {
                    ViewGroup viewGroup = this.LIZLLL;
                    if (viewGroup == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                        viewGroup = null;
                    }
                    TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0ljy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewFindViewByPosition;
                            RecyclerView recyclerView = this.a.LJIILL;
                            RecyclerView recyclerView2 = null;
                            if (recyclerView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("materialRv");
                                recyclerView = null;
                            }
                            recyclerView.smoothScrollToPosition(i);
                            RecyclerView recyclerView3 = this.a.LJIILL;
                            if (recyclerView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("materialRv");
                            } else {
                                recyclerView2 = recyclerView3;
                            }
                            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                            if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
                                viewFindViewByPosition.sendAccessibilityEvent(8);
                            }
                        }
                    }, 100L);
                    LJIL(interfaceC1373650lk0);
                }
                i = i2;
            }
        }
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C1373700lk5 c1373700lk5 = (C1373700lk5) this.LJJIII.getValue();
        c1373700lk5.getClass();
        Iterator it = ((ArrayList) c1373700lk5.e).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) next;
            if (Intrinsics.areEqual(id, interfaceC1373650lk0.getId()) || interfaceC1373650lk0.LIZLLL()) {
                c1373700lk5.notifyItemChanged(i);
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIJJ(ToolsSeekBarState.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.LJIJJ;
        RelativeLayout relativeLayout = null;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        toolsCustomizedUISeekBar.LIZLLL(action);
        if (action == ToolsSeekBarState.Action.DRAG) {
            RelativeLayout relativeLayout2 = this.LJIJJLI;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBarShadowContainer");
            } else {
                relativeLayout = relativeLayout2;
            }
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C719500S4b.LIZ(148);
                return;
            }
            return;
        }
        if (action != ToolsSeekBarState.Action.RESUME) {
            return;
        }
        RelativeLayout relativeLayout3 = this.LJIJJLI;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBarShadowContainer");
        } else {
            relativeLayout = relativeLayout3;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.height = C719500S4b.LIZ(36);
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIILJJIL(boolean z) {
        if (this.LIZLLL == null) {
            return;
        }
        if (z) {
            C1373660lk1 c1373660lk1 = (C1373660lk1) this.LJJIIJ.getValue();
            ViewGroup view = this.LIZLLL;
            LottieAnimationView lottieAnimationView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                view = null;
            }
            c1373660lk1.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            if (c1373660lk1.LIZIZ == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, c1373660lk1.LIZ);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                c1373660lk1.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d0b6a, viewGroup, false);
                int screenWidth = ScreenUtils.getScreenWidth(view.getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                int i = (int) (screenWidth * 0.5d);
                layoutParams.width = i;
                layoutParams.height = i;
                View view2 = c1373660lk1.LIZIZ;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
                View view3 = c1373660lk1.LIZIZ;
                if (view3 != null) {
                    lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.p9b);
                }
                c1373660lk1.LIZJ = lottieAnimationView;
                viewGroup.addView(c1373660lk1.LIZIZ);
            }
            LottieAnimationView lottieAnimationView2 = c1373660lk1.LIZJ;
            if (lottieAnimationView2 != null) {
                C1373670lk2.LJI(lottieAnimationView2);
            }
            LottieAnimationView lottieAnimationView3 = c1373660lk1.LIZJ;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.playAnimation();
                return;
            }
            return;
        }
        C1373660lk1 c1373660lk12 = (C1373660lk1) this.LJJIIJ.getValue();
        LottieAnimationView lottieAnimationView4 = c1373660lk12.LIZJ;
        if (lottieAnimationView4 != null) {
            C1373670lk2.LIZIZ(lottieAnimationView4);
        }
        LottieAnimationView lottieAnimationView5 = c1373660lk12.LIZJ;
        if (lottieAnimationView5 == null) {
            return;
        }
        lottieAnimationView5.cancelAnimation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [android.widget.TextView] */
    public final void LJIL(InterfaceC1373650lk0 interfaceC1373650lk0) {
        if (this.LIZLLL == null || LJIJJLI()) {
            return;
        }
        SimpleDraweeView simpleDraweeView = null;
        if (interfaceC1373650lk0 instanceof C772700UCr) {
            TextView textView = this.LJIIJ;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authorName");
                textView = null;
            }
            textView.setVisibility(8);
            SimpleDraweeView simpleDraweeView2 = this.LJIIIZ;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authorIcon");
                simpleDraweeView2 = null;
            }
            simpleDraweeView2.setVisibility(8);
            ?? r0 = this.LJIIJJI;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("authorLabel");
            } else {
                simpleDraweeView = r0;
            }
            simpleDraweeView.setVisibility(8);
            return;
        }
        TextView textView2 = this.LJIIJJI;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorLabel");
            textView2 = null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.LJIIJ;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorName");
            textView3 = null;
        }
        textView3.setVisibility(0);
        SimpleDraweeView simpleDraweeView3 = this.LJIIIZ;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorIcon");
            simpleDraweeView3 = null;
        }
        simpleDraweeView3.setVisibility(0);
        TextView textView4 = this.LJIIJ;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorName");
            textView4 = null;
        }
        textView4.setText(interfaceC1373650lk0.getAuthorName());
        TextView textView5 = this.LJIIJ;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorName");
            textView5 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("作者");
        sb.append(interfaceC1373650lk0.getAuthorName());
        textView5.setContentDescription(StringBuilderCache.release(sb));
        SimpleDraweeView simpleDraweeView4 = this.LJIIIZ;
        if (simpleDraweeView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorIcon");
        } else {
            simpleDraweeView = simpleDraweeView4;
        }
        AVFrescoHelper.bindImage(simpleDraweeView, interfaceC1373650lk0.LJIIIIZZ());
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJIJI(boolean z, boolean z2) {
        int i;
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.LJIJJ;
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = null;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        int i2 = 0;
        if (z2 && z) {
            i = 0;
        } else {
            i = 8;
        }
        toolsCustomizedUISeekBar.setVisibility(i);
        RelativeLayout relativeLayout = this.LJIJJLI;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBarShadowContainer");
            relativeLayout = null;
        }
        if (!z2 || !z) {
            i2 = 8;
        }
        relativeLayout.setVisibility(i2);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.LJIJJ;
        if (toolsCustomizedUISeekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            toolsCustomizedUISeekBar2 = toolsCustomizedUISeekBar3;
        }
        toolsCustomizedUISeekBar2.setContentDescription("进度条");
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJ(boolean z, boolean z2) {
        int i;
        RelativeLayout relativeLayout = null;
        int i2 = 8;
        if (z) {
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.LJIJJ;
            if (toolsCustomizedUISeekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                toolsCustomizedUISeekBar = null;
            }
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            toolsCustomizedUISeekBar.setVisibility(i);
            RelativeLayout relativeLayout2 = this.LJIJJLI;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBarShadowContainer");
            } else {
                relativeLayout = relativeLayout2;
            }
            if (z2) {
                i2 = 0;
            }
            relativeLayout.setVisibility(i2);
            return;
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.LJIJJ;
        if (toolsCustomizedUISeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar2 = null;
        }
        toolsCustomizedUISeekBar2.setVisibility(8);
        RelativeLayout relativeLayout3 = this.LJIJJLI;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBarShadowContainer");
        } else {
            relativeLayout = relativeLayout3;
        }
        relativeLayout.setVisibility(8);
    }

    @Override // X.InterfaceC1373520ljn
    public final void LJFF(InterfaceC1373650lk0 model, final int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        C1373700lk5 c1373700lk5 = (C1373700lk5) this.LJJIII.getValue();
        c1373700lk5.getClass();
        Iterator it = ((ArrayList) c1373700lk5.e).iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) next;
            if (Intrinsics.areEqual(model.getId(), interfaceC1373650lk0.getId())) {
                interfaceC1373650lk0.LIZ(model.LIZIZ());
                c1373700lk5.notifyItemChanged(i2, Boolean.FALSE);
                break;
            }
            i2 = i3;
        }
        if (this.LIZLLL != null && model.LIZIZ()) {
            ViewGroup viewGroup = this.LIZLLL;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                viewGroup = null;
            }
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0ljz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewByPosition;
                    RecyclerView recyclerView = this.a.LJIILL;
                    RecyclerView recyclerView2 = null;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("materialRv");
                        recyclerView = null;
                    }
                    recyclerView.smoothScrollToPosition(i);
                    RecyclerView recyclerView3 = this.a.LJIILL;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("materialRv");
                    } else {
                        recyclerView2 = recyclerView3;
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
                        viewFindViewByPosition.sendAccessibilityEvent(8);
                    }
                }
            }, 100L);
            LJIL(model);
        }
    }

    @Override // X.InterfaceC1373520ljn
    public final ViewGroup LIZLLL(LayoutInflater inflater, ViewGroup container) throws Throwable {
        int i;
        int i2;
        float f;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (C772680UCp.LIZ(this.LIZJ)) {
            i = R.layout.__res_0x7f0d2e26;
        } else if (LJIJJLI()) {
            i = R.layout.__res_0x7f0d2e27;
        } else if (C769100TzV.LIZ(this.LIZJ)) {
            i = R.layout.__res_0x7f0d2e25;
        } else {
            i = R.layout.__res_0x7f0d2e23;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LIZLLL = viewGroup;
        View view = null;
        if (CreationReviewerExtKt.LIZIZ(this.LIZJ) || CreationReviewerExtKt.LLLILZJ(this.LIZJ)) {
            if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                int i3 = C2276541Dwv.LIZ;
                ViewGroup viewGroup2 = this.LIZLLL;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                    viewGroup2 = null;
                }
                if (C2276541Dwv.LIZLLL(viewGroup2.getContext())) {
                    i2 = 0;
                } else {
                    i2 = 11;
                }
                if (CameraUIUnifyV1.LIZ()) {
                    ViewGroup viewGroup3 = this.LIZLLL;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                        viewGroup3 = null;
                    }
                    ViewGroup viewGroup4 = this.LIZLLL;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                        viewGroup4 = null;
                    }
                    Context context = viewGroup4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ViewExKt.LIZ((int) UIUtils.dip2Px(context, 63.0f - i2), viewGroup3);
                } else {
                    ViewGroup viewGroup5 = this.LIZLLL;
                    if (viewGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                        viewGroup5 = null;
                    }
                    ViewGroup viewGroup6 = this.LIZLLL;
                    if (viewGroup6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                        viewGroup6 = null;
                    }
                    Context context2 = viewGroup6.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ViewExKt.LIZ((int) UIUtils.dip2Px(context2, 56.0f - i2), viewGroup5);
                }
            } else if (CameraUIUnifyV1.LIZ()) {
                ViewGroup viewGroup7 = this.LIZLLL;
                if (viewGroup7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                    viewGroup7 = null;
                }
                ViewGroup viewGroup8 = this.LIZLLL;
                if (viewGroup8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                    viewGroup8 = null;
                }
                Context context3 = viewGroup8.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                ViewExKt.LIZ((int) UIUtils.dip2Px(context3, 63.0f), viewGroup7);
            }
        }
        ViewGroup viewGroup9 = this.LIZLLL;
        if (viewGroup9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.ptq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup10 = this.LIZLLL;
        if (viewGroup10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup10 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup11 = this.LIZLLL;
        if (viewGroup11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup11 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.jxp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup12 = this.LIZLLL;
        if (viewGroup12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup12 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.nba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJII = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup viewGroup13 = this.LIZLLL;
        if (viewGroup13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup13 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.wix);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ViewGroup viewGroup14 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS387S0000000_29.get$arr$(322)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS888S0100000_4(this, 773)), TuplesKt.to(CommonUiState.EMPTY, new ALambdaS886S0100000_2(viewGroup14, 402)));
        Context context4 = viewGroup14.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context4, mapMapOf, CommonUiState.NONE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, new FrameLayout.LayoutParams(-1, -1));
        viewGroup14.addView(c703340Rbd);
        this.LJIIIIZZ = c703340Rbd;
        ViewGroup viewGroup15 = this.LIZLLL;
        if (viewGroup15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup15 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup15, R.id.a_4_res_0x7f0a0cb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIIZ = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewGroup viewGroup16 = this.LIZLLL;
        if (viewGroup16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup16 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup16, R.id._w_res_0x7f0a0691);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        ViewGroup viewGroup17 = this.LIZLLL;
        if (viewGroup17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup17 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup17, R.id.a_8_res_0x7f0a0cbc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIJJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        ViewGroup viewGroup18 = this.LIZLLL;
        if (viewGroup18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup18 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup18, R.id.e7e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        ViewGroup viewGroup19 = this.LIZLLL;
        if (viewGroup19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup19 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup19, R.id.e7o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        ViewGroup viewGroup20 = this.LIZLLL;
        if (viewGroup20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup20 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup20, R.id.qmb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIILL = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        ViewGroup viewGroup21 = this.LIZLLL;
        if (viewGroup21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup21 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup21, R.id.b4l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIILLIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        ViewGroup viewGroup22 = this.LIZLLL;
        if (viewGroup22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup22 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup22, R.id.ndh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        ViewGroup viewGroup23 = this.LIZLLL;
        if (viewGroup23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup23 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup23, R.id.qwi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.LJIILJJIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        ViewGroup viewGroup24 = this.LIZLLL;
        if (viewGroup24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup24 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup24, R.id.b6y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        ViewGroup viewGroup25 = this.LIZLLL;
        if (viewGroup25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup25 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup25, R.id.hg4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.LJIJI = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        ViewGroup viewGroup26 = this.LIZLLL;
        if (viewGroup26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup26 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup26, R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.LJIJJ = (ToolsCustomizedUISeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        ViewGroup viewGroup27 = this.LIZLLL;
        if (viewGroup27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup27 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup27, R.id.u2p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.LJIJJLI = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        ViewGroup viewGroup28 = this.LIZLLL;
        if (viewGroup28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup28 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup28, R.id.d8r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.LJJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        ViewGroup viewGroup29 = this.LIZLLL;
        if (viewGroup29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup29 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup29, R.id._03a_res_0x7f0ab016);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.LJJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        ViewGroup viewGroup30 = this.LIZLLL;
        if (viewGroup30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup30 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup30, R.id._0i9_res_0x7f0aacd9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.LJIL = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        if (!this.LIZIZ.LIZ.invoke().booleanValue()) {
            ViewGroup viewGroup31 = this.LIZLLL;
            if (viewGroup31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
                viewGroup31 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup31, R.id.tii).setVisibility(8);
        }
        TextView textView = this.LJIILJJIL;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendText");
            textView = null;
        }
        textView.setText(StyleRecommendTextManager.LIZ(4));
        if (!C0TRM.LJIJI()) {
            TextView textView2 = this.LJIILJJIL;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendText");
                textView2 = null;
            }
            textView2.setText(viewGroup.getContext().getText(R.string.__res_0x7f1135ec));
        }
        if (LJIJJLI()) {
            TextView textView3 = this.LJIILJJIL;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendText");
                textView3 = null;
            }
            textView3.setText(viewGroup.getContext().getText(R.string.__res_0x7f1129e3));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.LJIJJ;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        toolsCustomizedUISeekBar.LIZLLL(ToolsSeekBarState.Action.VIDEO_CHANGE);
        RecyclerView recyclerView = this.LJIILL;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("materialRv");
            recyclerView = null;
        }
        recyclerView.setAdapter((RecyclerView.Adapter) this.LJJIII.getValue());
        recyclerView.setLayoutManager(new CenterLayoutManager(recyclerView.getContext(), 0, false));
        if (C772680UCp.LIZ(this.LIZJ)) {
            f = 12.0f;
        } else {
            f = 8.0f;
        }
        if (CameraUIUnifyV1.LIZ() || LJIJJLI()) {
            f = 4.0f;
        }
        Context context5 = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context5, f);
        recyclerView.addItemDecoration(new C2250108ky(iDip2Px / 2, iDip2Px));
        final C2155908Py c2155908Py = this.LJJII;
        if (c2155908Py == null) {
            c2155908Py = new C2155908Py(this);
            this.LJJII = c2155908Py;
            Intrinsics.checkNotNull(c2155908Py);
        } else {
            Intrinsics.checkNotNull(c2155908Py);
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(c2155908Py) { // from class: X.0QVd
            public final InterfaceC2155808Px a;
            public boolean b;
            public final String c;
            public final String d;

            {
                Intrinsics.checkNotNullParameter(c2155908Py, "viewAction");
                this.a = c2155908Py;
                this.c = "scroll";
                this.d = "scroll_idle";
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i4) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i4);
                if (i4 != 0 && i4 != 1) {
                    return;
                }
                LLJJIJIL(recyclerView2, false);
                if (i4 != 0 || !((Boolean) EnableOneClickFilmPanelScrollFPSMonitor.LIZ.getValue()).booleanValue()) {
                    return;
                }
                this.a.LJJIII(this.d);
                this.b = false;
            }

            public final void LLJJIJIL(RecyclerView recyclerView2, boolean z) {
                Object objCreateFailure;
                if (!z && (recyclerView2.getVisibility() != 0 || !recyclerView2.getGlobalVisibleRect(new Rect()))) {
                    return;
                }
                try {
                    objCreateFailure = recyclerView2.getLayoutManager();
                    if (objCreateFailure != null) {
                        if (objCreateFailure instanceof LinearLayoutManager) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Integer.valueOf(((LinearLayoutManager) objCreateFailure).findFirstVisibleItemPosition()));
                            arrayList.add(Integer.valueOf(((LinearLayoutManager) objCreateFailure).findLastVisibleItemPosition()));
                            if (!arrayList.isEmpty() && arrayList.size() >= 2) {
                                int iIntValue = ((Number) arrayList.get(0)).intValue();
                                Object obj = arrayList.get(1);
                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                int iIntValue2 = ((Number) obj).intValue();
                                if (iIntValue <= iIntValue2) {
                                    while (true) {
                                        RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                                        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.view.GenericRvAdapter");
                                        InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) ((ArrayList) ((C1373700lk5) adapter).e).get(iIntValue);
                                        if (!interfaceC1373650lk0.LJIIIZ()) {
                                            this.a.LIZLLL(interfaceC1373650lk0, iIntValue);
                                            interfaceC1373650lk0.LJ();
                                        }
                                        if (iIntValue == iIntValue2) {
                                            break;
                                        } else {
                                            iIntValue++;
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.gen13.pa.v.rvo", "hvisite", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ToolsLogUtil.d(C1098190eZi.LIZIZ, "findVisibleItem exception: " + thM1869exceptionOrNullimpl);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i4, int i5) {
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, i4, i5);
                if (i4 == 0 && i5 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                LLJJIJIL(recyclerView2, z);
                if (((Boolean) EnableOneClickFilmPanelScrollFPSMonitor.LIZ.getValue()).booleanValue() && !this.b) {
                    this.b = true;
                    this.a.startMonitorFps(this.c);
                }
            }
        });
        if (CameraUIUnifyV1.LIZ()) {
            ViewGroup viewGroup32 = this.LJ;
            if (viewGroup32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateBottomSheet");
                viewGroup32 = null;
            }
            viewGroup32.setBackgroundResource(R.drawable.__res_0x7f0803df);
        }
        if (this.LIZLLL != null) {
            TextView textView4 = this.LJIIL;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controlCancel");
                textView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS42S0100000_4(this, 566));
            TextView textView5 = this.LJIILIIL;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controlSave");
                textView5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS42S0100000_4(this, 567));
            View view2 = this.LJI;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureContainer");
                view2 = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS615S0100000_4(this, 11));
            View view3 = this.LJIIZILJ;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPrivacy");
            } else {
                view = view3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 568));
        }
        return viewGroup;
    }

    public C1373620ljx(C1373570ljs action, C772630UCk viewConfig, CreationData creationData) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = action;
        this.LIZIZ = viewConfig;
        this.LIZJ = creationData;
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 994));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(687));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 993));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(777));
    }
}
