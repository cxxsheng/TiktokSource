package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1810, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1810 {
    public static C10725041g LIZ(Context context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        C10725041g c10725041g = new C10725041g(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10725041g, new ViewGroup.LayoutParams(-1, -2));
        c10725041g.setTabMode(0);
        c10725041g.setSelectedTabIndicator(R.drawable.__res_0x7f0844c3);
        c10725041g.setSelectedTabIndicatorHeight(-1);
        c10725041g.setBackgroundResource(R.drawable.__res_0x7f0844c4);
        c10725041g.getBackground().mutate();
        Drawable tabSelectedIndicator = c10725041g.getTabSelectedIndicator();
        if (tabSelectedIndicator != null) {
            tabSelectedIndicator.mutate();
        }
        LynxTabBarView.Companion.getClass();
        try {
            Field declaredField = TabLayout.class.getDeclaredField("tabPaddingStart");
            declaredField.setAccessible(true);
            declaredField.set(c10725041g, 0);
            Field declaredField2 = TabLayout.class.getDeclaredField("tabPaddingEnd");
            declaredField2.setAccessible(true);
            declaredField2.set(c10725041g, 0);
            Field declaredField3 = TabLayout.class.getDeclaredField("tabPaddingTop");
            declaredField3.setAccessible(true);
            declaredField3.set(c10725041g, 0);
            Field declaredField4 = TabLayout.class.getDeclaredField("tabPaddingBottom");
            declaredField4.setAccessible(true);
            declaredField4.set(c10725041g, 0);
            Field declaredField5 = TabLayout.class.getDeclaredField("requestedTabMinWidth");
            declaredField5.setAccessible(true);
            declaredField5.set(c10725041g, 0);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.vie4.LynxTabBarView$Companion", "resetTabPadding", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return c10725041g;
    }
}
