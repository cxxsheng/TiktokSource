package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.transition.AutoTransition;
import androidx.transition.Fade;
import androidx.transition.Scene;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.header.utils.WindowHeaderStrategy;
import com.bytedance.android.window.shop.widget.WindowHeaderNumItemCard;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0Noy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC609690Noy extends ECWindowHolderBaseFragmentPresenter implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public final LinkedHashSet<ECWindowHolderBaseFragmentPresenter> d;
    public View e;
    public ViewGroup f;
    public SimpleDraweeView g;
    public LinearLayout h;
    public C609740Np3 i;
    public boolean j;
    public final Set<Integer> k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
        super.onUnBind();
    }

    @Override // com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter
    public final View LLJLIL() {
        ViewGroup viewGroup;
        View childAt;
        View view = this.a;
        if (view == null) {
            View view2 = getView();
            if (!(view2 instanceof ViewGroup) || (viewGroup = (ViewGroup) view2) == null || (childAt = viewGroup.getChildAt(0)) == null) {
                return getView();
            }
            return childAt;
        }
        return view;
    }

    public final boolean LLJZIJLIL() {
        return Intrinsics.areEqual(getFragment().getTag(), String.valueOf(WindowHeaderStrategy.ONLY_SHOW_IN_SPLIT.getStrategy()));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJLILLLLZIIL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC609690Noy.class.getName());
            LLJLILLLLZIIL(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLL(java.lang.String r8) {
        /*
            r7 = this;
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            boolean r4 = r0.Yk1()
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            kotlin.jvm.functions.Function1<? super X.0Aue, java.lang.Boolean> r2 = r0.Q
            r1 = 1
            if (r2 == 0) goto L20
            X.0Aua r0 = new X.AbstractC281970Aue() { // from class: X.0Aua
                static {
                    /*
                        X.0Aua r0 = new X.0Aua
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Aua) X.0Aua.LIZIZ X.0Aua
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C281930Aua.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        java.lang.String r0 = "windowAuthorAvatarClicked"
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C281930Aua.<init>():void");
                }

                @Override // X.AbstractC281970Aue
                public final java.util.Map<java.lang.String, java.lang.Object> LIZ() {
                    /*
                        r1 = this;
                        java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C281930Aua.LIZ():java.util.Map");
                }
            }
            java.lang.Object r0 = r2.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L20
            return
        L20:
            java.lang.String r3 = "click_area"
            java.lang.String r2 = "store_experience_score_click"
            if (r4 == 0) goto L43
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r4 = r0.P
            if (r4 == 0) goto L35
            java.lang.String r1 = "live_cell_head"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.invoke(r1, r0, r8)
        L35:
            java.lang.String r0 = "1031"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r7.LLJLLL(r2, r0)
            return
        L43:
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            boolean r0 = r0.il1()
            if (r0 == 0) goto L87
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            X.03m7<java.lang.Integer> r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Le0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto Le0
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            androidx.lifecycle.MutableLiveData<java.lang.Float> r0 = r0.x
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Le0
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            androidx.lifecycle.MutableLiveData<java.lang.Float> r0 = r0.x
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r1 = r0.floatValue()
            r0 = 1061158912(0x3f400000, float:0.75)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Le0
        L87:
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            com.bytedance.android.window.shop.home.ECWindowParam r0 = r0.i
            java.lang.String r0 = r0.getAuthorId()
            boolean r0 = X.C337620D5h.LIZJ(r0)
            if (r0 == 0) goto Le0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aweme://user/profile/"
            r1.append(r0)
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r7.LLJJL()
            com.bytedance.android.window.shop.home.ECWindowParam r0 = r0.i
            java.lang.String r0 = r0.getAuthorId()
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.view.View r0 = r7.getView()
            com.bytedance.android.btm.api.model.PageFinder r4 = com.bytedance.android.btm.api.model.PageFinder.via(r0)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r1 = 0
            java.lang.String r0 = "a1.b7635.c2240.d0"
            java.lang.String r6 = X.C606020Nj3.LIZJ(r1, r4, r5, r0)
            com.bytedance.android.ec.sdk.helper.ECRouterService r5 = com.bytedance.android.ec.sdk.helper.ECRouterService.INSTANCE
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r4 = r7.getQContext()
            android.content.Context r0 = r4.context()
            androidx.fragment.app.FragmentActivity r1 = com.bytedance.android.ec.core.utils.ECUIExtensionsKt.findFragmentActivity(r0)
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Ld9
            if (r1 != 0) goto Ldd
        Ld9:
            androidx.fragment.app.FragmentActivity r1 = r4.activity()
        Ldd:
            r5.openSchema(r1, r6)
        Le0:
            java.lang.String r0 = "1032"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r7.LLJLLL(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC609690Noy.LLL(java.lang.String):void");
    }

    public final void LLLFF(List<C610140Nph> list) {
        if (list != null && !list.isEmpty()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.hb5);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.setVisibility(0);
            }
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View viewInflate = LayoutInflater.from(getQContext().context()).inflate(R.layout.__res_0x7f0d0f0b, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.ui.base.widget.round.RoundLinearLayout");
                ViewGroup viewGroup2 = (ViewGroup) viewInflate;
                List<C610090Npc> list2 = ((C610140Nph) obj).LIZ;
                if (list2 != null) {
                    for (C610090Npc c610090Npc : list2) {
                        TextView textView = new TextView(getQContext().context());
                        textView.setText(c610090Npc.LIZ);
                        textView.setTextSize(1, 10.0f);
                        textView.setTextColor(c610090Npc.LIZIZ);
                        textView.setMaxLines(1);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        viewGroup2.addView(textView, new ViewGroup.LayoutParams(-2, -2));
                        textView.setPadding(C357840Dtj.LIZIZ(Integer.valueOf(c610090Npc.LIZJ)), 0, C357840Dtj.LIZIZ(Integer.valueOf(c610090Npc.LIZLLL)), 0);
                    }
                }
                if (viewGroup != null) {
                    viewGroup.addView(viewGroup2);
                }
                if (i >= 1) {
                    C0DU9.LJ(viewGroup2, false, C357840Dtj.LIZIZ(6), 0, 0, 0);
                }
                i = i2;
            }
        }
    }

    public final void LLJZ(C609740Np3 c609740Np3) throws Throwable {
        List<C610200Npn> listTake;
        WindowHeaderNumItemCard windowHeaderNumItemCard;
        LinearLayout linearLayout = this.h;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("newReputationContainer");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        List<C610200Npn> list = c609740Np3.o;
        if (list != null && (listTake = CollectionsKt___CollectionsKt.take(list, 3)) != null) {
            for (C610200Npn data : listTake) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0efa, null, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof WindowHeaderNumItemCard) {
                    windowHeaderNumItemCard = (WindowHeaderNumItemCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    if (windowHeaderNumItemCard != null) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        String str = data.LIZ;
                        if (str != null) {
                            TextView textView = windowHeaderNumItemCard.a;
                            if (textView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("amountView");
                                textView = null;
                            }
                            textView.setText(str);
                        } else {
                            TextView textView2 = windowHeaderNumItemCard.a;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("amountView");
                                textView2 = null;
                            }
                            textView2.setVisibility(8);
                        }
                        String str2 = data.LIZIZ;
                        if (str2 != null) {
                            TextView textView3 = windowHeaderNumItemCard.b;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("unitView");
                                textView3 = null;
                            }
                            textView3.setText(str2);
                        } else {
                            TextView textView4 = windowHeaderNumItemCard.b;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("unitView");
                                textView4 = null;
                            }
                            textView4.setVisibility(8);
                        }
                        String str3 = data.LIZJ;
                        if (str3 != null) {
                            windowHeaderNumItemCard.getTitleView().setText(str3);
                        } else {
                            windowHeaderNumItemCard.getTitleView().setVisibility(8);
                        }
                    }
                } else {
                    windowHeaderNumItemCard = null;
                }
                LinearLayout linearLayout3 = this.h;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("newReputationContainer");
                    linearLayout3 = null;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C357840Dtj.LIZIZ(80), -2);
                layoutParams.setMargins(0, C357840Dtj.LIZIZ(2), 0, 0);
                linearLayout3.addView(windowHeaderNumItemCard, layoutParams);
                LinearLayout linearLayout4 = this.h;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("newReputationContainer");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.g4a);
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                layoutParams3.bottomToBottom = R.id.hbt;
                layoutParams3.topToTop = R.id.hbt;
                ((ViewGroup.MarginLayoutParams) layoutParams3).height = C357840Dtj.LIZIZ(28);
                ((ViewGroup.MarginLayoutParams) layoutParams3).width = C357840Dtj.LIZIZ(68);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            }
            return;
        }
        LinearLayout linearLayout5 = this.h;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("newReputationContainer");
        } else {
            linearLayout2 = linearLayout5;
        }
        linearLayout2.setVisibility(8);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updateExpandState(C0NJL expandState) {
        Boolean bool;
        List<C610200Npn> list;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(expandState, "expandState");
        if (LLJL().getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) < 0 || !Intrinsics.areEqual(expandState.LIZIZ, LLJJL().i.getSecAuthorId())) {
            return;
        }
        String str = expandState.LIZ;
        if (Intrinsics.areEqual(str, "collapsed")) {
            bool = Boolean.TRUE;
        } else if (Intrinsics.areEqual(str, "expanded")) {
            bool = Boolean.FALSE;
        } else {
            return;
        }
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            this.j = false;
            C609740Np3 c609740Np3 = this.i;
            if (c609740Np3 != null && (list = c609740Np3.o) != null && !list.isEmpty() && !Intrinsics.areEqual(c609740Np3.j, Boolean.valueOf(zBooleanValue))) {
                c609740Np3.u = LLJJL().i.getFollowStatus();
                c609740Np3.j = Boolean.valueOf(zBooleanValue);
                View view = getView();
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    View childAt = viewGroup.getChildAt(0);
                    if ((childAt instanceof ViewGroup) && (viewGroup2 = (ViewGroup) childAt) != null) {
                        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                        Context context = getView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        View view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(context), R.layout.__res_0x7f0d0f09, null, false, 6, null);
                        Intrinsics.checkNotNull(view$default, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup endView = (ViewGroup) view$default;
                        this.a = endView;
                        long j = WindowConstDef.LIZLLL;
                        Intrinsics.checkNotNullParameter(endView, "endView");
                        ArrayList arrayList = new ArrayList();
                        C609720Np1.LIZ(arrayList, viewGroup2);
                        ArrayList arrayList2 = new ArrayList();
                        C609720Np1.LIZ(arrayList2, endView);
                        Set setIntersect = CollectionsKt___CollectionsKt.intersect(arrayList, arrayList2);
                        Set setSubtract = CollectionsKt___CollectionsKt.subtract(arrayList2, arrayList);
                        Set setSubtract2 = CollectionsKt___CollectionsKt.subtract(arrayList, arrayList2);
                        Scene scene = new Scene(viewGroup, endView);
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        transitionSet.setDuration(j);
                        Transition transitionLIZIZ = C609720Np1.LIZIZ(new Fade(1), setIntersect);
                        if (transitionLIZIZ != null) {
                            transitionSet.addTransition(transitionLIZIZ);
                        }
                        Transition transitionLIZIZ2 = C609720Np1.LIZIZ(new Fade(), setSubtract);
                        if (transitionLIZIZ2 != null) {
                            transitionSet.addTransition(transitionLIZIZ2);
                        }
                        Transition transitionLIZIZ3 = C609720Np1.LIZIZ(new Fade(), setSubtract2);
                        if (transitionLIZIZ3 != null) {
                            transitionSet.addTransition(transitionLIZIZ3);
                        }
                        AutoTransition autoTransition = TransitionManager.LIZ;
                        ViewGroup viewGroup3 = scene.LIZIZ;
                        ArrayList<ViewGroup> arrayList3 = TransitionManager.LIZJ;
                        if (!arrayList3.contains(viewGroup3)) {
                            arrayList3.add(viewGroup3);
                            Transition transitionMo86clone = transitionSet.mo86clone();
                            transitionMo86clone.setSceneRoot(viewGroup3);
                            Scene scene2 = (Scene) viewGroup3.getTag(R.id._05n_res_0x7f0ab073);
                            if (scene2 != null && scene2.LIZ > 0) {
                                transitionMo86clone.setCanRemoveViews(true);
                            }
                            TransitionManager.LIZJ(viewGroup3, transitionMo86clone);
                            scene.LIZ();
                            ViewTreeObserverOnPreDrawListenerC854180XWb viewTreeObserverOnPreDrawListenerC854180XWb = new ViewTreeObserverOnPreDrawListenerC854180XWb(viewGroup3, transitionMo86clone);
                            viewGroup3.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC854180XWb);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewGroup3.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC854180XWb);
                        }
                        Iterator<ECWindowHolderBaseFragmentPresenter> it = this.d.iterator();
                        while (it.hasNext()) {
                            ECWindowHolderBaseFragmentPresenter next = it.next();
                            next.onUnBind();
                            next.onBind(c609740Np3);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0303  */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v42 */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC609690Noy.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC609690Noy(Fragment fragment, LinkedHashSet<ECWindowHolderBaseFragmentPresenter> bindNotifiers) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bindNotifiers, "bindNotifiers");
        this.d = bindNotifiers;
        bindNotifiers.add(this);
        this.k = SetsKt__SetsJVMKt.setOf(Integer.valueOf(R.id.hb4));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLLL(java.lang.String r11, java.util.Map<java.lang.String, java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC609690Noy.LLJLLL(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067 A[Catch: all -> 0x00ba, TRY_ENTER, TryCatch #1 {all -> 0x00ba, blocks: (B:19:0x0067, B:21:0x006d, B:28:0x0090, B:29:0x0093, B:33:0x00a7, B:35:0x00b5, B:24:0x007c, B:26:0x0082, B:30:0x0098), top: B:92:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJLILLLLZIIL(X.ViewOnClickListenerC609690Noy r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC609690Noy.LLJLILLLLZIIL(X.0Noy, android.view.View):void");
    }
}
