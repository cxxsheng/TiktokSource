package com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager;

import X.C0XNL;
import X.C1579320r5j;
import X.C1595620rW1;
import X.C1595630rW2;
import X.C1595640rW3;
import X.C1621630sBy;
import X.InterfaceC1578950r58;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenAreaPagerIndicatorV2 extends LinearLayout implements InterfaceC1578950r58 {
    public static final int d = C1621630sBy.LIZJ(8.0f);
    public static final int e = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d27);
    public static final int f = C1621630sBy.LIZJ(49.0f);
    public static final int g = C1621630sBy.LIZJ(56.0f);
    public static final float h = C1621630sBy.LIZJ(4.0f);
    public static final int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF");
    public static final int j = -1;
    public static final int k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000");
    public static final int l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
    public ViewPager a;
    public final C1595640rW3 b;
    public final C1595630rW2 c;

    public final boolean getChannelRedDotVisibility() {
        View childAt = getChildAt(1);
        if (childAt instanceof C1595620rW1) {
            return ((C1595620rW1) childAt).c;
        }
        return false;
    }

    public final void LIZLLL() {
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            int currentItem = viewPager.getCurrentItem();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                if (childAt instanceof C1595620rW1) {
                    if (i2 == currentItem) {
                        ((C1595620rW1) childAt).LIZIZ(true);
                    } else {
                        ((C1595620rW1) childAt).LIZIZ(false);
                    }
                }
            }
        }
    }

    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                int count = adapter.getCount();
                for (final int i2 = 0; i2 < count; i2++) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1595620rW1 c1595620rW1 = new C1595620rW1(context, i2);
                    if (i2 == 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1595620rW1, new LinearLayout.LayoutParams(f, e));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1595620rW1, new LinearLayout.LayoutParams(g, e));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1595620rW1, new View.OnClickListener() { // from class: X.0r9T
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) throws Resources.NotFoundException {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1581640r9T.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1581640r9T viewOnClickListenerC1581640r9T, View view) throws Resources.NotFoundException {
                            PublicScreenAreaPageType publicScreenAreaPageType;
                            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout;
                            if (i2 == 0) {
                                publicScreenAreaPageType = PublicScreenAreaPageType.PublicScreen;
                            } else {
                                publicScreenAreaPageType = PublicScreenAreaPageType.ChatChannel;
                            }
                            ViewPager viewPager2 = this.a;
                            String simpleName = null;
                            if ((viewPager2 instanceof PublicScreenAreaPagerLayout) && (publicScreenAreaPagerLayout = (PublicScreenAreaPagerLayout) viewPager2) != null) {
                                publicScreenAreaPagerLayout.LJIIJ(publicScreenAreaPageType, PublicScreenAreaPageChangeSource.TabClick);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1581640r9T.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.li.int.api.pub.vie4.PublicScreenAreaPagerIndicatorV2$addTab$1", "com_bytedance_android_livesdk_interactivity_api_publicscreen_viewpager_PublicScreenAreaPagerIndicatorV2$addTab$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    addView(c1595620rW1);
                }
            }
            requestLayout();
        }
    }

    public final void LIZJ(C1579320r5j trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        View childAt = getChildAt(1);
        if (childAt instanceof C1595620rW1) {
            ((C1595620rW1) childAt).LIZ(new ALambdaS863S0100000_32(trigger, 223), true);
        }
    }

    @Override // X.InterfaceC1578950r58
    public final void LIZ(PublicScreenAreaPagerLayout viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        ViewPager viewPager2 = this.a;
        if (viewPager2 != null) {
            viewPager2.removeOnPageChangeListener(this.c);
            PagerAdapter adapter = viewPager2.getAdapter();
            if (adapter != null) {
                adapter.unregisterDataSetObserver(this.b);
            }
        }
        this.a = viewPager;
        viewPager.addOnPageChangeListener(this.c);
        PagerAdapter adapter2 = viewPager.getAdapter();
        if (adapter2 != null) {
            adapter2.registerDataSetObserver(this.b);
        }
        LIZIZ();
        LIZLLL();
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.int.api.pub.vie4.PublicScreenAreaPagerIndicatorV2", "com_bytedance_android_livesdk_interactivity_api_publicscreen_viewpager_PublicScreenAreaPagerIndicatorV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rW3] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rW2] */
    public PublicScreenAreaPagerIndicatorV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new DataSetObserver() { // from class: X.0rW3
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                this.LIZ.LIZIZ();
                this.LIZ.LIZLLL();
            }
        };
        this.c = new ViewPager.OnPageChangeListener() { // from class: X.0rW2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f2, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                C1595620rW1 c1595620rW1;
                boolean z;
                int childCount = this.a.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.a.getChildAt(i3);
                    if ((childAt instanceof C1595620rW1) && (c1595620rW1 = (C1595620rW1) childAt) != null) {
                        if (i3 == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1595620rW1.LIZIZ(z);
                    }
                }
            }
        };
        setOrientation(0);
    }
}
