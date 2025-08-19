package X;

import X.C1ASX;
import Y.ACListenerS60S0200000_49;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ekd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2294401Ekd<T extends C1ASX> extends LinearLayout {
    public final int[] A;
    public final Rect B;
    public final Rect C;
    public boolean D;
    public int E;
    public InterfaceC2294571Eku F;
    public String G;
    public String H;
    public T a;
    public LynxTabBarView b;
    public float c;
    public final AbstractC2294401Ekd<T>.a d;
    public boolean e;
    public boolean f;
    public final List<LynxViewpagerItem> g;
    public final List<LynxViewpagerItem> h;
    public final List<String> i;
    public TabLayout j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public int f4844m;
    public float n;
    public int o;
    public boolean p;
    public boolean q;
    public InterfaceC2294551Eks r;
    public TabLayout.OnTabSelectedListener s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2288561EbD f4845t;
    public int u;
    public int v;
    public boolean w;
    public int x;
    public final HashMap<View, C2294531Ekq> y;
    public final HashSet<C2294521Ekp> z;

    public abstract void setTabBarElementAdded(boolean z);

    public final boolean getMChanged() {
        return this.f;
    }

    public final List<LynxViewpagerItem> getMPendingChildren() {
        return this.h;
    }

    public final LynxTabBarView getMTabBarView() {
        return this.b;
    }

    public final TabLayout getMTabLayout() {
        return this.j;
    }

    public final List<String> getMTabLayoutTitles() {
        return this.i;
    }

    public final T getMViewPager() {
        return this.a;
    }

    public final int getTabLayoutCodeMode() {
        return this.k;
    }

    /* renamed from: X.1Ekd$a */
    public final class a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            return ((ArrayList) AbstractC2294401Ekd.this.g).size();
        }

        public a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getItemPosition(Object object) {
            Intrinsics.checkNotNullParameter(object, "object");
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) AbstractC2294401Ekd.this.g, object);
            if (iIndexOf == -1) {
                return -2;
            }
            return iIndexOf;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final CharSequence getPageTitle(int i) {
            if (i <= AbstractC2294401Ekd.this.getMTabLayoutTitles().size() - 1) {
                AbstractC2294401Ekd<T> abstractC2294401Ekd = AbstractC2294401Ekd.this;
                if (abstractC2294401Ekd.k != 1) {
                    return abstractC2294401Ekd.getMTabLayoutTitles().get(i);
                }
                return null;
            }
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final boolean isViewFromObject(View view, Object obj) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(obj, "obj");
            if (!(obj instanceof LynxViewpagerItem) || view != ((LynxUI) obj).getView()) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
        /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View] */
        @Override // androidx.viewpager.widget.PagerAdapter
        public final Object instantiateItem(ViewGroup container, int i) {
            Intrinsics.checkNotNullParameter(container, "container");
            LynxViewpagerItem lynxViewpagerItem = (LynxViewpagerItem) ((ArrayList) AbstractC2294401Ekd.this.g).get(i);
            ViewGroup viewGroup = (ViewGroup) lynxViewpagerItem.getView().getParent();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, lynxViewpagerItem.getView());
            }
            container.addView(lynxViewpagerItem.getView());
            lynxViewpagerItem.sendIsAttachedEvent$x_element_fold_view_release(true, i);
            return lynxViewpagerItem;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
        @Override // androidx.viewpager.widget.PagerAdapter
        public final void destroyItem(ViewGroup container, int i, Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            if (object instanceof LynxViewpagerItem) {
                LynxViewpagerItem lynxViewpagerItem = (LynxViewpagerItem) object;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, lynxViewpagerItem.getView());
                lynxViewpagerItem.sendIsAttachedEvent$x_element_fold_view_release(false, i);
            }
        }
    }

    public final void LIZ() throws Throwable {
        Drawable background;
        if (this.j == null) {
            LIZIZ(null);
        }
        TabLayout tabLayout = this.j;
        if (tabLayout == null || tabLayout.getBackground() == null) {
            TabLayout tabLayout2 = this.j;
            if (tabLayout2 != null) {
                tabLayout2.setBackgroundResource(R.drawable.__res_0x7f0844c4);
            }
            TabLayout tabLayout3 = this.j;
            if (tabLayout3 != null && (background = tabLayout3.getBackground()) != null) {
                background.mutate();
            }
        }
    }

    public final void LIZJ() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (View view : this.y.keySet()) {
            C2294531Ekq c2294531Ekq = this.y.get(view);
            if (c2294531Ekq != null && view.isShown() && c2294531Ekq.LIZIZ) {
                this.C.set(0, 0, view.getWidth(), view.getHeight());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.A);
                Rect rect = this.C;
                int[] iArr = this.A;
                rect.offset(iArr[0], iArr[1]);
                if (this.C.intersect(this.B)) {
                    C2294521Ekp c2294521Ekp = new C2294521Ekp(this.E, c2294531Ekq.LIZ);
                    hashSet.add(c2294521Ekp);
                    if (!this.z.contains(c2294521Ekp)) {
                        arrayList.add(c2294521Ekp);
                    }
                }
            }
        }
        this.z.removeAll(hashSet);
        Iterator<C2294521Ekp> it = this.z.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            C2294521Ekp mLastVisibleCells = it.next();
            Intrinsics.checkNotNullExpressionValue(mLastVisibleCells, "mLastVisibleCells");
            C2294521Ekp c2294521Ekp2 = mLastVisibleCells;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disappear: [sign, position] = [");
            sb.append(c2294521Ekp2.LIZ);
            sb.append(", ");
            sb.append(c2294521Ekp2.LIZIZ);
            LLog.i("Foldview#BaseViewPagerImpl", StringBuilderCache.release(sb));
            InterfaceC2294571Eku interfaceC2294571Eku = this.F;
            if (interfaceC2294571Eku != null) {
                int i = c2294521Ekp2.LIZIZ;
                String str2 = this.H;
                if (str2 != null) {
                    str = str2;
                }
                interfaceC2294571Eku.LIZ(i, str);
            }
        }
        this.z.clear();
        this.z.addAll(hashSet);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object appearCells = it2.next();
            Intrinsics.checkNotNullExpressionValue(appearCells, "appearCells");
            C2294521Ekp c2294521Ekp3 = (C2294521Ekp) appearCells;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appear: [sign, position] = [");
            sb2.append(c2294521Ekp3.LIZ);
            sb2.append(", ");
            sb2.append(c2294521Ekp3.LIZIZ);
            LLog.i("Foldview#BaseViewPagerImpl", StringBuilderCache.release(sb2));
            InterfaceC2294571Eku interfaceC2294571Eku2 = this.F;
            if (interfaceC2294571Eku2 != null) {
                int i2 = c2294521Ekp3.LIZIZ;
                String str3 = this.G;
                if (str3 == null) {
                    str3 = "";
                }
                interfaceC2294571Eku2.LIZ(i2, str3);
            }
        }
    }

    public final void LJFF() throws Throwable {
        TabLayout.Tab tabAt;
        Typeface typeface;
        int i;
        Typeface typeface2;
        if (this.k == 1) {
            LynxTabBarView lynxTabBarView = this.b;
            if (lynxTabBarView != null) {
                lynxTabBarView.refreshCustomView(this.x);
                return;
            }
            return;
        }
        if (this.j == null) {
            this.a.setCurrentItem(this.x, false);
        }
        this.y.clear();
        TabLayout tabLayout = this.j;
        if (tabLayout != null) {
            int tabCount = tabLayout.getTabCount();
            for (int i2 = 0; i2 < tabCount; i2++) {
                TabLayout tabLayout2 = this.j;
                if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(i2)) != null) {
                    if (i2 == this.x) {
                        tabAt.select();
                    }
                    if (tabAt.getCustomView() == null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1f3a, tabAt.view, false);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, android.R.id.text1);
                        textView.setText(tabAt.getText());
                        TabLayout tabLayout3 = this.j;
                        if (tabLayout3 != null && i2 == tabLayout3.getSelectedTabPosition()) {
                            textView.setTextSize(1, this.l);
                            if (this.p) {
                                typeface2 = Typeface.DEFAULT_BOLD;
                            } else {
                                typeface2 = Typeface.DEFAULT;
                            }
                            textView.setTypeface(typeface2);
                            int i3 = this.f4844m;
                            if (i3 != 0) {
                                textView.setTextColor(i3);
                            }
                        } else {
                            textView.setTextSize(1, this.n);
                            if (this.q) {
                                typeface = Typeface.DEFAULT_BOLD;
                            } else {
                                typeface = Typeface.DEFAULT;
                            }
                            textView.setTypeface(typeface);
                            int i4 = this.o;
                            if (i4 != 0) {
                                textView.setTextColor(i4);
                            }
                        }
                        if (this.D) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this) { // from class: X.1Eki
                                public final /* synthetic */ AbstractC2294401Ekd<T> a;

                                {
                                    this.a = this;
                                }

                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewAttachedToWindow(View view) {
                                    C2294531Ekq c2294531Ekq;
                                    if (view != null && (c2294531Ekq = this.a.y.get(view)) != null) {
                                        c2294531Ekq.LIZIZ = true;
                                    }
                                }

                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewDetachedFromWindow(View view) {
                                    C2294531Ekq c2294531Ekq;
                                    if (view != null && (c2294531Ekq = this.a.y.get(view)) != null) {
                                        c2294531Ekq.LIZIZ = false;
                                    }
                                }
                            });
                            this.y.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new C2294531Ekq(tabAt.getPosition(), 2));
                        }
                        tabAt.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        TabLayout.TabView tabView = tabAt.view;
                        Intrinsics.checkNotNullExpressionValue(tabView, "tabView.view");
                        tabView.setBackgroundColor(0);
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        int iLIZ = C2294441Ekh.LIZ(context, this.c);
                        if (this.u == -1109) {
                            this.u = iLIZ;
                        }
                        if (this.v == -1109) {
                            this.v = iLIZ;
                        }
                        if (i2 == 0) {
                            i = this.u;
                        } else {
                            i = iLIZ;
                        }
                        if (i2 == ((ArrayList) this.i).size() - 1) {
                            iLIZ = this.v;
                        }
                        View customView = tabAt.getCustomView();
                        if (customView != null) {
                            ViewCompat.setPaddingRelative(customView, i, customView.getPaddingTop(), iLIZ, customView.getPaddingBottom());
                        }
                        TabLayout.TabView tabView2 = tabAt.view;
                        if (tabView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tabView2, new ACListenerS60S0200000_49(this, tabAt, 7));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    public final void setMChanged(boolean z) {
        this.f = z;
    }

    public final void setMTabBarView(LynxTabBarView lynxTabBarView) {
        this.b = lynxTabBarView;
    }

    public final void setMTabLayout(TabLayout tabLayout) {
        this.j = tabLayout;
    }

    public final void setRTLMode(boolean z) {
        this.e = z;
    }

    public final void setSelectedIndex(int i) {
        this.x = i;
    }

    public final void setTabBarDragEnable(boolean z) {
        this.w = z;
    }

    public final void setTabSelectedListener$x_element_fold_view_release(TabLayout.OnTabSelectedListener onTabSelectedListener) {
        this.s = onTabSelectedListener;
    }

    public final void setAllowHorizontalGesture(boolean z) {
        this.a.setMAllowHorizontalGesture(z);
    }

    public final void setCurrentSelectIndex(int i) throws Resources.NotFoundException {
        this.a.setCurrentItem(i);
    }

    public final void setMViewPager(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.a = t2;
    }

    public final void setTabClickListenerListener(InterfaceC2294551Eks tabClickListener) {
        Intrinsics.checkNotNullParameter(tabClickListener, "tabClickListener");
        this.r = tabClickListener;
    }

    public final void setTabInterspace(float f) {
        this.c = f / 2;
    }

    public final void setTabLayoutUpdateListener$x_element_fold_view_release(InterfaceC2288561EbD mOnTabLayoutUpdateListener) {
        Intrinsics.checkNotNullParameter(mOnTabLayoutUpdateListener, "mOnTabLayoutUpdateListener");
        this.f4845t = mOnTabLayoutUpdateListener;
    }

    public final void setLynxDirection(int i) throws Throwable {
        boolean z;
        if (i != 2 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z != this.e) {
            LJ(z);
        }
    }

    public final void setTabLayout(LynxTabBarView lynxTabBarView) throws Throwable {
        Intrinsics.checkNotNullParameter(lynxTabBarView, "lynxTabBarView");
        this.b = lynxTabBarView;
        LIZIZ(lynxTabBarView.getTabLayout());
    }

    public final void setKeepItemView(boolean z) throws Resources.NotFoundException {
        if (z) {
            this.a.setOffscreenPageLimit(UserPublishActiveness.INVALID_VALUE);
        } else {
            this.a.setOffscreenPageLimit(1);
        }
    }

    public final void setSelectedTabIndicatorColor(String color) throws Throwable {
        Intrinsics.checkNotNullParameter(color, "color");
        if (this.j == null) {
            LIZIZ(null);
        }
        TabLayout tabLayout = this.j;
        if (tabLayout != null) {
            tabLayout.setSelectedTabIndicatorColor(C2294441Ekh.LIZLLL(color));
        }
    }

    public final void setTabPaddingBottom(int i) throws Throwable {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C2294441Ekh.LIZ(context, i);
        LJFF();
    }

    public final void setTabPaddingEnd(int i) throws Throwable {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.v = C2294441Ekh.LIZ(context, i);
        LJFF();
    }

    public final void setTabPaddingStart(int i) throws Throwable {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.u = C2294441Ekh.LIZ(context, i);
        LJFF();
    }

    public final void setTabPaddingTop(int i) throws Throwable {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C2294441Ekh.LIZ(context, i);
        LJFF();
    }

    public final void LJ(boolean z) throws Throwable {
        C1ASH reversingAdapter = this.a.getReversingAdapter();
        int currentItem = this.a.getCurrentItem();
        this.e = z;
        this.a.setRTL(z);
        if (reversingAdapter != null) {
            reversingAdapter.b = z;
            reversingAdapter.notifyDataSetChanged();
        }
        if (this.k == 1) {
            LynxTabBarView lynxTabBarView = this.b;
            if (lynxTabBarView != null) {
                lynxTabBarView.updatedTabbarCustomView(0, currentItem);
            }
        } else {
            LJFF();
        }
        this.a.setCurrentItem(currentItem);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.Pager", "com_bytedance_ies_xelement_viewpager_Pager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBorderLineColor(String color) throws Throwable {
        Drawable background;
        Intrinsics.checkNotNullParameter(color, "color");
        LIZ();
        TabLayout tabLayout = this.j;
        if (tabLayout != null && (background = tabLayout.getBackground()) != null) {
            Drawable drawable = ((LayerDrawable) background).getDrawable(1);
            if (drawable != null) {
                ((GradientDrawable) drawable).setColor(C2294441Ekh.LIZLLL(color));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
    }

    public final void setSelectedTextColor(String color) {
        Integer numValueOf;
        TabLayout.Tab tabAt;
        View customView;
        TextView textView;
        Intrinsics.checkNotNullParameter(color, "color");
        this.f4844m = C2294441Ekh.LIZLLL(color);
        TabLayout tabLayout = this.j;
        if (tabLayout != null && (numValueOf = Integer.valueOf(tabLayout.getSelectedTabPosition())) != null) {
            int iIntValue = numValueOf.intValue();
            TabLayout tabLayout2 = this.j;
            if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(iIntValue)) != null && (customView = tabAt.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, android.R.id.text1)) != null) {
                setSelectedTextStyle(textView);
            }
        }
    }

    public final void setSelectedTextSize(float f) {
        Integer numValueOf;
        TabLayout.Tab tabAt;
        View customView;
        TextView textView;
        this.l = f;
        TabLayout tabLayout = this.j;
        if (tabLayout != null && (numValueOf = Integer.valueOf(tabLayout.getSelectedTabPosition())) != null) {
            int iIntValue = numValueOf.intValue();
            TabLayout tabLayout2 = this.j;
            if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(iIntValue)) != null && (customView = tabAt.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, android.R.id.text1)) != null) {
                setSelectedTextStyle(textView);
            }
        }
    }

    public final void setSelectedTextStyle(TextView textView) {
        Typeface typeface;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (this.k != 0) {
            return;
        }
        textView.setTextSize(1, this.l);
        if (this.p) {
            typeface = Typeface.DEFAULT_BOLD;
        } else {
            typeface = Typeface.DEFAULT;
        }
        textView.setTypeface(typeface);
        textView.setTextColor(this.f4844m);
    }

    public final void setTabIndicatorRadius(float f) throws Throwable {
        Drawable tabSelectedIndicator;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        Drawable drawable = null;
        if (this.j == null) {
            LIZIZ(null);
        }
        TabLayout tabLayout = this.j;
        if (tabLayout != null) {
            tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
        } else {
            tabSelectedIndicator = null;
        }
        if ((tabSelectedIndicator instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) tabSelectedIndicator) != null) {
            drawable = layerDrawable.getDrawable(0);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            gradientDrawable.setCornerRadius(C2294441Ekh.LIZ(context, f));
        }
        TabLayout tabLayout2 = this.j;
        if (tabLayout2 != null) {
            tabLayout2.requestLayout();
        }
    }

    public final void setTabbarBackground(String color) throws Throwable {
        Drawable background;
        Intrinsics.checkNotNullParameter(color, "color");
        LIZ();
        TabLayout tabLayout = this.j;
        if (tabLayout != null && (background = tabLayout.getBackground()) != null) {
            Drawable drawable = ((LayerDrawable) background).getDrawable(0);
            if (drawable != null) {
                ((GradientDrawable) drawable).setColor(C2294441Ekh.LIZLLL(color));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
    }

    public final void setTextBold(String boldMode) {
        Intrinsics.checkNotNullParameter(boldMode, "boldMode");
        if (Intrinsics.areEqual(boldMode, "selected")) {
            this.p = true;
            this.q = false;
        } else {
            if (!Intrinsics.areEqual(boldMode, "unselected")) {
                return;
            }
            this.p = false;
            this.q = true;
        }
    }

    public final void setUnSelectedTextStyle(TextView textView) {
        Typeface typeface;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (this.k != 0) {
            return;
        }
        textView.setTextSize(1, this.n);
        if (this.q) {
            typeface = Typeface.DEFAULT_BOLD;
        } else {
            typeface = Typeface.DEFAULT;
        }
        textView.setTypeface(typeface);
        textView.setTextColor(this.o);
    }

    public final void LIZIZ(TabLayout tabLayout) throws Throwable {
        if (tabLayout == null) {
            if (this.j != null) {
                return;
            }
            AnonymousClass1810 anonymousClass1810 = LynxTabBarView.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            anonymousClass1810.getClass();
            C10725041g c10725041gLIZ = AnonymousClass1810.LIZ(context);
            this.j = c10725041gLIZ;
            TabLayout.OnTabSelectedListener onTabSelectedListener = this.s;
            if (onTabSelectedListener != null) {
                c10725041gLIZ.addOnTabSelectedListener(onTabSelectedListener);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.j);
            TabLayout tabLayout2 = this.j;
            if (tabLayout2 != null) {
                tabLayout2.setupWithViewPager(null);
            }
            this.j = tabLayout;
            ((ArrayList) this.i).clear();
            this.k = 1;
        }
        TabLayout tabLayout3 = this.j;
        if (tabLayout3 != null) {
            tabLayout3.setupWithViewPager(this.a);
        }
        this.a.setAdapter(this.d);
        LJ(this.e);
        TabLayout tabLayout4 = this.j;
        if (tabLayout4 == null || tabLayout4.getParent() == null) {
            addView(this.j, 0);
        }
        InterfaceC2288561EbD interfaceC2288561EbD = this.f4845t;
        if (interfaceC2288561EbD != null) {
            interfaceC2288561EbD.LIZ(this.j, this.w);
        }
    }

    public final void setBorderHeight(float f) throws Throwable {
        Drawable background;
        LIZ();
        TabLayout tabLayout = this.j;
        if (tabLayout != null && (background = tabLayout.getBackground()) != null) {
            Drawable drawable = ((LayerDrawable) background).getDrawable(1);
            if (drawable != null) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                int intrinsicWidth = gradientDrawable.getIntrinsicWidth();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                gradientDrawable.setSize(intrinsicWidth, C2294441Ekh.LIZ(context, f));
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                C2294441Ekh.LIZ(context2, f);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
    }

    public final void setBorderWidth(float f) throws Throwable {
        Drawable background;
        LIZ();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int iLIZIZ = (int) (C2294441Ekh.LIZIZ(context) * (f / 375.0f));
        TabLayout tabLayout = this.j;
        if (tabLayout != null && (background = tabLayout.getBackground()) != null) {
            Drawable drawable = ((LayerDrawable) background).getDrawable(1);
            if (drawable != null) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                gradientDrawable.setSize(iLIZIZ, gradientDrawable.getIntrinsicHeight());
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                C2294441Ekh.LIZ(context2, f);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
    }

    public final void setTabIndicatorHeight(float f) throws Throwable {
        Drawable tabSelectedIndicator;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        Drawable drawable = null;
        if (this.j == null) {
            LIZIZ(null);
        }
        TabLayout tabLayout = this.j;
        if (tabLayout != null) {
            tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
        } else {
            tabSelectedIndicator = null;
        }
        if ((tabSelectedIndicator instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) tabSelectedIndicator) != null) {
            drawable = layerDrawable.getDrawable(0);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            int intrinsicWidth = gradientDrawable.getIntrinsicWidth();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            gradientDrawable.setSize(intrinsicWidth, C2294441Ekh.LIZ(context, f));
        }
        TabLayout tabLayout2 = this.j;
        if (tabLayout2 != null) {
            tabLayout2.requestLayout();
        }
    }

    public final void setTabIndicatorWidth(float f) throws Throwable {
        Drawable tabSelectedIndicator;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        Drawable drawable = null;
        if (this.j == null) {
            LIZIZ(null);
        }
        TabLayout tabLayout = this.j;
        if (tabLayout != null) {
            tabSelectedIndicator = tabLayout.getTabSelectedIndicator();
        } else {
            tabSelectedIndicator = null;
        }
        if ((tabSelectedIndicator instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) tabSelectedIndicator) != null) {
            drawable = layerDrawable.getDrawable(0);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            gradientDrawable.setSize((int) (C2294441Ekh.LIZIZ(context) * (f / 375.0f)), gradientDrawable.getIntrinsicHeight());
        }
        TabLayout tabLayout2 = this.j;
        if (tabLayout2 != null) {
            tabLayout2.requestLayout();
        }
    }

    public final void setUnSelectedTextColor(String color) {
        Integer numValueOf;
        TabLayout tabLayout;
        TabLayout.Tab tabAt;
        View customView;
        TextView textView;
        Intrinsics.checkNotNullParameter(color, "color");
        TabLayout tabLayout2 = this.j;
        if (tabLayout2 != null) {
            numValueOf = Integer.valueOf(tabLayout2.getSelectedTabPosition());
        } else {
            numValueOf = null;
        }
        this.o = C2294441Ekh.LIZLLL(color);
        TabLayout tabLayout3 = this.j;
        if (tabLayout3 != null) {
            int tabCount = tabLayout3.getTabCount();
            for (int i = 0; i < tabCount; i++) {
                if ((numValueOf == null || numValueOf.intValue() != i) && (tabLayout = this.j) != null && (tabAt = tabLayout.getTabAt(i)) != null && (customView = tabAt.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, android.R.id.text1)) != null) {
                    setUnSelectedTextStyle(textView);
                }
            }
        }
    }

    public final void setUnSelectedTextSize(float f) {
        Integer numValueOf;
        TabLayout tabLayout;
        TabLayout.Tab tabAt;
        View customView;
        TextView textView;
        this.n = f;
        TabLayout tabLayout2 = this.j;
        if (tabLayout2 != null) {
            numValueOf = Integer.valueOf(tabLayout2.getSelectedTabPosition());
        } else {
            numValueOf = null;
        }
        TabLayout tabLayout3 = this.j;
        if (tabLayout3 != null) {
            int tabCount = tabLayout3.getTabCount();
            for (int i = 0; i < tabCount; i++) {
                if ((numValueOf == null || numValueOf.intValue() != i) && (tabLayout = this.j) != null && (tabAt = tabLayout.getTabAt(i)) != null && (customView = tabAt.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, android.R.id.text1)) != null) {
                    setUnSelectedTextStyle(textView);
                }
            }
        }
    }

    public final void setTablayoutGravity(String gravity) throws Throwable {
        TabLayout tabLayout;
        Field declaredField;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        if (this.j == null) {
            LIZIZ(null);
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = gravity.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -1364013995) {
            if (iHashCode != 3143043) {
                if (iHashCode == 3317767 && lowerCase.equals("left")) {
                    TabLayout tabLayout2 = this.j;
                    if (tabLayout2 != null && (layoutParams3 = tabLayout2.getLayoutParams()) != null) {
                        layoutParams3.width = -1;
                    }
                    TabLayout tabLayout3 = this.j;
                    if (tabLayout3 != null) {
                        tabLayout3.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!lowerCase.equals("fill")) {
                return;
            }
            TabLayout tabLayout4 = this.j;
            if (tabLayout4 != null) {
                tabLayout4.setTabMode(1);
            }
            TabLayout tabLayout5 = this.j;
            if (tabLayout5 != null && (layoutParams2 = tabLayout5.getLayoutParams()) != null) {
                layoutParams2.width = -1;
            }
            TabLayout tabLayout6 = this.j;
            if (tabLayout6 != null) {
                tabLayout6.setTabGravity(0);
            }
            TabLayout tabLayout7 = this.j;
            if (tabLayout7 == null) {
                return;
            }
            tabLayout7.requestLayout();
            return;
        }
        if (!lowerCase.equals("center")) {
            return;
        }
        TabLayout tabLayout8 = this.j;
        if (tabLayout8 != null) {
            tabLayout8.setTabGravity(1);
        }
        TabLayout tabLayout9 = this.j;
        if (tabLayout9 != null && (layoutParams = tabLayout9.getLayoutParams()) != null) {
            layoutParams.width = -1;
        }
        try {
            tabLayout = this.j;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.vie4.Pager", "setab9gra3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (tabLayout != null && (declaredField = tabLayout.getClass().getDeclaredField("slidingTabIndicator")) != null) {
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this.j);
            if (obj != null) {
                LinearLayout linearLayout = (LinearLayout) obj;
                linearLayout.setGravity(17);
                linearLayout.getLayoutParams().width = -2;
                Result.m1866constructorimpl(Unit.INSTANCE);
                TabLayout tabLayout10 = this.j;
                if (tabLayout10 == null) {
                    return;
                }
                tabLayout10.requestLayout();
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
    }

    public final void LIZLLL(float f, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (z) {
            TabLayout tabLayout = this.j;
            if (tabLayout != null && (layoutParams2 = tabLayout.getLayoutParams()) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                layoutParams2.height = C2294441Ekh.LIZJ(f, context);
            }
        } else {
            TabLayout tabLayout2 = this.j;
            if (tabLayout2 != null && (layoutParams = tabLayout2.getLayoutParams()) != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                layoutParams.height = C2294441Ekh.LIZ(context2, f);
            }
        }
        TabLayout tabLayout3 = this.j;
        if (tabLayout3 != null) {
            tabLayout3.getLayoutParams();
        }
        TabLayout tabLayout4 = this.j;
        if (tabLayout4 != null) {
            tabLayout4.requestLayout();
        }
    }

    public AbstractC2294401Ekd(T mViewPager, Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mViewPager, "mViewPager");
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = mViewPager;
        this.c = 9.0f;
        AbstractC2294401Ekd<T>.a aVar = new a();
        this.d = aVar;
        this.f = true;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.l = 16.0f;
        this.n = 16.0f;
        this.u = -1109;
        this.v = -1109;
        this.w = true;
        this.y = new HashMap<>();
        this.z = new HashSet<>();
        this.A = new int[2];
        this.B = new Rect();
        this.C = new Rect();
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new LinearLayout.LayoutParams(-1, -1));
        this.a.setAdapter(aVar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        addView(this.a, 0);
    }
}
