package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarTouchDelegate;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarHotZoneSetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681410tkO {
    public static final C1681410tkO LIZ = new C1681410tkO();

    public static void LIZ(final C1681330tkG manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        final CustomizedUISeekBar customizedUISeekBar = manager.e.a;
        final Context context = customizedUISeekBar.getContext();
        View rootView = customizedUISeekBar.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        ViewParent viewParent = null;
        for (ViewParent parent = customizedUISeekBar.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView); parent = parent.getParent()) {
            if (parent instanceof InterfaceC285530B0y) {
                viewParent = parent;
            }
        }
        final InterfaceC285530B0y interfaceC285530B0y = (InterfaceC285530B0y) viewParent;
        if (interfaceC285530B0y == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(customizedUISeekBar.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0tko
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                int iLIZIZ;
                int iLIZ;
                boolean z;
                View view;
                Rect rect = new Rect();
                if (!(customizedUISeekBar.getParent() instanceof InterfaceC285530B0y) && !ComplianceServiceProvider.businessService().isGuestMode()) {
                    Object parent2 = customizedUISeekBar.getParent();
                    if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(customizedUISeekBar, rect);
                }
                Rect rect2 = new Rect(rect);
                if (rect.height() < UIUtils.dip2Px(context, 16.0f)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[VideoSeekBarHelper: initTouchDelegate] canDelegate: ");
                    sb.append(true);
                    sb.append(" , cause: bounds height < 16");
                    CrashlyticsWrapper.log("SeekBarMonitor", StringBuilderCache.release(sb));
                    z = false;
                } else {
                    if (PadBusinessFeedServiceImpl.LJIIZILJ().LJIILIIL()) {
                        Pair<Integer, Integer> pairLJIIIIZZ = PadBusinessFeedServiceImpl.LJIIZILJ().LJIIIIZZ();
                        rect.top -= (int) UIUtils.dip2Px(context, pairLJIIIIZZ.getFirst().intValue() - 6);
                        rect.bottom += (int) UIUtils.dip2Px(context, pairLJIIIIZZ.getSecond().intValue() - 10);
                    } else {
                        Lazy lazy = SeekBarHotZoneSetting.LIZIZ;
                        C1681680tkp c1681680tkp = (C1681680tkp) lazy.getValue();
                        if (c1681680tkp != null) {
                            iLIZIZ = c1681680tkp.LIZIZ();
                        } else {
                            iLIZIZ = 63;
                        }
                        double d = iLIZIZ - 8.0d;
                        C1681680tkp c1681680tkp2 = (C1681680tkp) lazy.getValue();
                        if (c1681680tkp2 != null) {
                            iLIZ = c1681680tkp2.LIZ();
                        } else {
                            iLIZ = 58;
                        }
                        rect.top -= UnitUtils.sp2px(d);
                        rect.bottom += UnitUtils.sp2px(iLIZ - 10.0d);
                    }
                    z = true;
                }
                CrashlyticsWrapper.log(4, "SeekBarMonitor", "initTouchDelegate: originBound: " + rect2 + ", bounds: " + rect + ", canDelegate: " + z + ", seekbar: " + customizedUISeekBar);
                StringBuilder sb2 = new StringBuilder("visibility:");
                sb2.append(customizedUISeekBar.getVisibility());
                CrashlyticsWrapper.log(4, "SeekBarMonitor", sb2.toString());
                if (z) {
                    interfaceC285530B0y.setSeekBarTouchDelegate(new SeekBarTouchDelegate(manager));
                    C1681330tkG c1681330tkG = manager;
                    c1681330tkG.getClass();
                    c1681330tkG.b = rect;
                    c1681330tkG.c = rect2;
                    c1681330tkG.e.a.setHasTouchDelegate(true);
                } else {
                    manager.e.a.setHasTouchDelegate(false);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(customizedUISeekBar.getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
    }

    public static C1681420tkP LIZIZ(CustomizedUISeekBar seekBarView) {
        Intrinsics.checkNotNullParameter(seekBarView, "seekBarView");
        Context context = seekBarView.getContext();
        if (context == null) {
            return null;
        }
        View rootView = seekBarView.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        ViewParent viewParent = null;
        for (ViewParent parent = seekBarView.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView); parent = parent.getParent()) {
            if (parent instanceof InterfaceC285530B0y) {
                viewParent = parent;
            }
        }
        InterfaceC285530B0y interfaceC285530B0y = (InterfaceC285530B0y) viewParent;
        if (interfaceC285530B0y == null) {
            return null;
        }
        C1681420tkP c1681420tkP = new C1681420tkP(context);
        c1681420tkP.LIZLLL = new ALambdaS837S0100000_6(interfaceC285530B0y, 296);
        interfaceC285530B0y.setViewPagerTouchDelegate(c1681420tkP);
        return c1681420tkP;
    }
}
