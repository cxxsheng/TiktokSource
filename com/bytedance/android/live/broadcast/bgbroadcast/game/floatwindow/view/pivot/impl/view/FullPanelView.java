package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.view;

import X.C0XNL;
import X.C1452880nnn;
import X.C1452890nno;
import X.C1456350ntO;
import X.C1458270nwU;
import X.C1458280nwV;
import X.C1458370nwe;
import X.C1621630sBy;
import X.C910030ZgE;
import X.InterfaceC1458260nwT;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder.GiftPanelHolder;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder.GiftPanelHolderV3;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder.MessagePanelHolder;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder.MessagePanelHolderV3;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder.SetupPanelHolderV3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FullPanelView extends ConstraintLayout {
    public final ViewGravity a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final List<InterfaceC1458260nwT> h;
    public final Lazy i;
    public final C1458280nwV j;
    public final C1458270nwU k;
    public Function1<? super MenuType, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5582m;
    public TabLayout.Tab n;

    public final ViewGravity getGravity() {
        return this.a;
    }

    private final ConstraintLayout getContentView() {
        return (ConstraintLayout) this.c.getValue();
    }

    private final TabLayout getMenuTabLayout() {
        return (TabLayout) this.f.getValue();
    }

    private final ViewPager2 getMenuViewPager() {
        return (ViewPager2) this.d.getValue();
    }

    private final ConstraintLayout getRootView() {
        return (ConstraintLayout) this.b.getValue();
    }

    private final FrameLayout getSpecialMessageLayout() {
        return (FrameLayout) this.g.getValue();
    }

    private final ImageView getTempBackgroundView() {
        return (ImageView) this.i.getValue();
    }

    public final FrameLayout getContent() {
        return (FrameLayout) this.e.getValue();
    }

    public final C910030ZgE getManageTeamPanelHolderV3() {
        return (C910030ZgE) this.f5582m.getValue();
    }

    public final void onShow() {
        InterfaceC1458260nwT interfaceC1458260nwT;
        int i;
        int currentItem = 0;
        if (FloatWindowSetting.LJI()) {
            List<InterfaceC1458260nwT> list = this.h;
            C1458270nwU c1458270nwU = this.k;
            if (c1458270nwU != null) {
                i = c1458270nwU.e;
            } else {
                i = 0;
            }
            interfaceC1458260nwT = (InterfaceC1458260nwT) CollectionsKt___CollectionsKt.getOrNull(list, i);
            if (interfaceC1458260nwT != null) {
                interfaceC1458260nwT.getRootView().setVisibility(0);
            } else {
                return;
            }
        } else {
            List<InterfaceC1458260nwT> list2 = this.h;
            ViewPager2 menuViewPager = getMenuViewPager();
            if (menuViewPager != null) {
                currentItem = menuViewPager.getCurrentItem();
            }
            interfaceC1458260nwT = (InterfaceC1458260nwT) CollectionsKt___CollectionsKt.getOrNull(list2, currentItem);
            if (interfaceC1458260nwT == null) {
                return;
            }
        }
        interfaceC1458260nwT.onShow();
        Function1<? super MenuType, Unit> function1 = this.l;
        if (function1 != null) {
            function1.invoke(interfaceC1458260nwT.getType());
        }
        C1458280nwV c1458280nwV = this.j;
        if (c1458280nwV != null) {
            MenuType menu = interfaceC1458260nwT.getType();
            Intrinsics.checkNotNullParameter(menu, "menu");
            c1458280nwV.f = menu;
        }
        C1458270nwU c1458270nwU2 = this.k;
        if (c1458270nwU2 != null) {
            MenuType menu2 = interfaceC1458260nwT.getType();
            Intrinsics.checkNotNullParameter(menu2, "menu");
            c1458270nwU2.c = menu2;
        }
        C1456350ntO.LJIILIIL(interfaceC1458260nwT.getType());
    }

    public final void D1() {
        TabLayout.Tab tabNewTab;
        C1458270nwU c1458270nwU;
        if (this.n != null) {
            return;
        }
        ((ArrayList) this.h).add(3, getManageTeamPanelHolderV3());
        getManageTeamPanelHolderV3().bind();
        FrameLayout content = getContent();
        if (content != null) {
            content.addView(getManageTeamPanelHolderV3());
        }
        TabLayout menuTabLayout = getMenuTabLayout();
        if (menuTabLayout != null) {
            tabNewTab = menuTabLayout.newTab();
        } else {
            tabNewTab = null;
        }
        if (tabNewTab != null) {
            TextView textView = new TextView(getContext());
            textView.setText(MenuType.MANAGEMENT.getMenu());
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
            layoutParams.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
            layoutParams.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
            layoutParams.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            if (FloatWindowSetting.LJI()) {
                textView.setPadding((int) C1621630sBy.LIZIZ(10.0f), 0, (int) C1621630sBy.LIZIZ(10.0f), 0);
            }
            textView.setGravity(17);
            textView.setTextAppearance(textView.getContext(), R.style.__res_0x7f120c09);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            FloatWindowSetting.LJIIIIZZ(textView);
            tabNewTab.setCustomView(textView);
        }
        this.n = tabNewTab;
        if (tabNewTab != null && (c1458270nwU = this.k) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addTab:");
            sb.append(3);
            ALogger.d("team_apply_tag", StringBuilderCache.release(sb));
            c1458270nwU.a.addTab(tabNewTab, 3, false);
            int i = c1458270nwU.e;
            if (i >= 3) {
                c1458270nwU.LIZ(i + 1);
            }
        }
    }

    public final void E1() {
        C1458270nwU c1458270nwU;
        if (this.n != null && (c1458270nwU = this.k) != null) {
            MenuType type = MenuType.MANAGEMENT;
            ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 79);
            Intrinsics.checkNotNullParameter(type, "type");
            InterfaceC1458260nwT interfaceC1458260nwT = (InterfaceC1458260nwT) CollectionsKt___CollectionsKt.getOrNull(c1458270nwU.b, c1458270nwU.e);
            int i = 0;
            if (interfaceC1458260nwT != null && interfaceC1458260nwT.getType() == type) {
                c1458270nwU.LIZ(0);
            }
            Iterator<T> it = c1458270nwU.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (((InterfaceC1458260nwT) next).getType() == type) {
                        break;
                    } else {
                        i = i2;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeTab:");
            sb.append(i);
            ALogger.d("team_apply_tag", StringBuilderCache.release(sb));
            if (i != -1) {
                c1458270nwU.b.remove(i);
                c1458270nwU.a.removeTabAt(i);
                int i3 = c1458270nwU.e;
                if (i3 > i) {
                    c1458270nwU.LIZ(i3 - 1);
                }
            }
            aLambdaS914S0100000_30.invoke(Integer.valueOf(i));
        }
        this.n = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.im.v.FullPanelView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_pivot_impl_view_FullPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FullPanelView(final FragmentActivity context, ViewGravity gravity) throws Throwable {
        TabLayout.Tab tabNewTab;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.a = gravity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 65));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 62));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 64));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 61));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 63));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 66));
        final ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 67));
        this.f5582m = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(context, 271));
        new CompositeDisposable();
        int iLJFF = FloatWindowSetting.LJ().LJII().LJFF();
        if (iLJFF != 1) {
            if (iLJFF != 2) {
                if (iLJFF != 3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3bfe, this, true);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c00, this, true);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3bff, this, true);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3bfe, this, true);
        }
        if (FloatWindowSetting.LJI()) {
            arrayList.addAll(CollectionsKt__CollectionsKt.listOf(new MessagePanelHolderV3(context), new GiftPanelHolderV3(context), new C1452880nnn(context), new SetupPanelHolderV3(context)));
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c0b, getMenuViewPager(), false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c0b, getMenuViewPager(), false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3bfc, getMenuViewPager(), false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            arrayList.addAll(CollectionsKt__CollectionsKt.listOf(new MessagePanelHolder(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), new GiftPanelHolder(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2), new C1452890nno(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3)));
            ViewPager2 menuViewPager = getMenuViewPager();
            if (menuViewPager != null) {
                menuViewPager.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(context, arrayList) { // from class: X.0nwH
                    public final Context a;
                    public final List<InterfaceC1458260nwT> b;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return this.b.size();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemViewType(int i) {
                        return this.b.get(i).getType().getViewType();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if (holder instanceof InterfaceC1458260nwT) {
                            ((InterfaceC1458260nwT) holder).bind();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(arrayList, "list");
                        this.a = context;
                        this.b = arrayList;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                        Object next;
                        RecyclerView.ViewHolder viewHolder;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Iterator<T> it = this.b.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((InterfaceC1458260nwT) next).getType().getViewType() == i) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        InterfaceC1458260nwT interfaceC1458260nwT = (InterfaceC1458260nwT) next;
                        if (interfaceC1458260nwT == null || (viewHolder = interfaceC1458260nwT.getViewHolder()) == null) {
                            Context context2 = this.a;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d3bfc, parent, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                            return new C1458130nwG(context2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                        }
                        return viewHolder;
                    }
                });
            }
            ViewPager2 menuViewPager2 = getMenuViewPager();
            if (menuViewPager2 != null) {
                menuViewPager2.setOffscreenPageLimit(arrayList.size());
            }
            ViewPager2 menuViewPager3 = getMenuViewPager();
            if (menuViewPager3 != null) {
                menuViewPager3.setUserInputEnabled(false);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1458260nwT interfaceC1458260nwT = (InterfaceC1458260nwT) next;
            if (FloatWindowSetting.LJI()) {
                interfaceC1458260nwT.bind();
                FrameLayout content = getContent();
                if (content != null) {
                    Intrinsics.checkNotNull(interfaceC1458260nwT, "null cannot be cast to non-null type android.view.View");
                    content.addView((View) interfaceC1458260nwT);
                }
            }
            TabLayout menuTabLayout = getMenuTabLayout();
            if (menuTabLayout != null && (tabNewTab = menuTabLayout.newTab()) != null) {
                TextView textView = new TextView(context);
                textView.setText(interfaceC1458260nwT.getType().getMenu());
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                if (FloatWindowSetting.LJI()) {
                    textView.setPadding((int) C1621630sBy.LIZIZ(10.0f), 0, (int) C1621630sBy.LIZIZ(10.0f), 0);
                }
                textView.setGravity(17);
                if (interfaceC1458260nwT.getType() == MenuType.MESSAGE) {
                    textView.setTextAppearance(context, R.style.__res_0x7f120c08);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                } else {
                    textView.setTextAppearance(context, R.style.__res_0x7f120c09);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                }
                FloatWindowSetting.LJIIIIZZ(textView);
                tabNewTab.setCustomView(textView);
                TabLayout menuTabLayout2 = getMenuTabLayout();
                if (menuTabLayout2 != null) {
                    menuTabLayout2.addTab(tabNewTab);
                }
            }
            i = i2;
        }
        if (FloatWindowSetting.LJI()) {
            TabLayout menuTabLayout3 = getMenuTabLayout();
            Intrinsics.checkNotNull(menuTabLayout3);
            C1458270nwU c1458270nwU = new C1458270nwU(menuTabLayout3, this.h);
            this.k = c1458270nwU;
            c1458270nwU.a.removeOnTabSelectedListener(c1458270nwU);
            c1458270nwU.a.addOnTabSelectedListener(c1458270nwU);
        } else {
            ViewPager2 menuViewPager4 = getMenuViewPager();
            Intrinsics.checkNotNull(menuViewPager4);
            TabLayout menuTabLayout4 = getMenuTabLayout();
            Intrinsics.checkNotNull(menuTabLayout4);
            C1458280nwV c1458280nwV = new C1458280nwV(menuViewPager4, menuTabLayout4, this.h);
            this.j = c1458280nwV;
            c1458280nwV.a.unregisterOnPageChangeCallback(c1458280nwV);
            c1458280nwV.a.registerOnPageChangeCallback(c1458280nwV);
            c1458280nwV.b.removeOnTabSelectedListener(c1458280nwV);
            c1458280nwV.b.addOnTabSelectedListener(c1458280nwV);
        }
        FrameLayout specialMessageLayout = getSpecialMessageLayout();
        if (specialMessageLayout != null) {
            specialMessageLayout.setClipToOutline(true);
        }
        FrameLayout specialMessageLayout2 = getSpecialMessageLayout();
        if (specialMessageLayout2 != null) {
            specialMessageLayout2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08UH
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    int width;
                    int height;
                    if (outline != null) {
                        if (view != null) {
                            width = view.getWidth();
                            height = view.getHeight();
                        } else {
                            width = 0;
                            height = 0;
                        }
                        outline.setRoundRect(0, 0, width, height, C1621630sBy.LIZJ(6.0f));
                    }
                }
            });
        }
        ImageView tempBackgroundView = getTempBackgroundView();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C1621630sBy.LIZJ(24.0f));
        if (FloatWindowSetting.LJFF()) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        } else {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99000000"));
        }
        gradientDrawable.setStroke(C1621630sBy.LIZJ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"));
        tempBackgroundView.setBackground(gradientDrawable);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(getRootView());
        int i3 = C1458370nwe.LIZ[this.a.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                constraintSet.connect(R.id.loq, 2, 0, 2);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            constraintSet.connect(R.id.loq, 1, 0, 1);
        }
        constraintSet.applyTo(getRootView());
    }
}
