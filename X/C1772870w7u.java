package X;

import Y.ATListenerS5S0100002_1;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0w7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772870w7u {
    public static long LIZ;

    public static final void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final boolean LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public static final void LJIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS5S0100002_1(view, 0.75f, 0));
    }

    public static final boolean LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 8) {
            return true;
        }
        return false;
    }

    public static final void LJIIIIZZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
    }

    public static final List<View> LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, ((IntIterator) it).nextInt()));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final void LJIILIIL(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static void LJI(View view, Function1 onClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(onClick, (Function1<? super View, Unit>) view, (View) 20);
        final long j = 500;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener(j, aLambdaS529S0200000_4) { // from class: X.04kz
            public final long a;
            public final Function0<Unit> b;
            public long c;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1231004kz.class.getName());
                    LIZ(this, view2);
                }
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS529S0200000_4, "callback");
                this.a = j;
                this.b = aLambdaS529S0200000_4;
            }

            public static void LIZ(ViewOnClickListenerC1231004kz viewOnClickListenerC1231004kz, View view2) {
                String simpleName;
                viewOnClickListenerC1231004kz.getClass();
                if (view2 != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(jCurrentTimeMillis - viewOnClickListenerC1231004kz.c) > viewOnClickListenerC1231004kz.a) {
                        viewOnClickListenerC1231004kz.c = jCurrentTimeMillis;
                        viewOnClickListenerC1231004kz.b.invoke();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1231004kz.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.ext1.DebounceClickListener", "com_ss_android_ugc_aweme_closefriends_runtime_extension_DebounceClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LJII(View view, Function1 onClick) {
        final long j = 200;
        final long j2 = 500;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(onClick, (Function1<? super View, Unit>) view, (View) 21);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener(j, j2, aLambdaS529S0200000_4) { // from class: X.04oh
            public final long a;
            public final long b;
            public final Function0<Unit> c;
            public long d;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1254004oh.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1254004oh viewOnClickListenerC1254004oh, View view2) {
                String simpleName;
                viewOnClickListenerC1254004oh.getClass();
                if (view2 != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(jCurrentTimeMillis - C1772870w7u.LIZ) > viewOnClickListenerC1254004oh.a && Math.abs(jCurrentTimeMillis - viewOnClickListenerC1254004oh.d) > viewOnClickListenerC1254004oh.b) {
                        C1772870w7u.LIZ = jCurrentTimeMillis;
                        viewOnClickListenerC1254004oh.d = jCurrentTimeMillis;
                        viewOnClickListenerC1254004oh.c.invoke();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1254004oh.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.ext1.GlobalDebounceClickListener", "com_ss_android_ugc_aweme_closefriends_runtime_extension_GlobalDebounceClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS529S0200000_4, "callback");
                this.a = j;
                this.b = j2;
                this.c = aLambdaS529S0200000_4;
            }
        });
    }

    public static final void LJIIIZ(CircleDraweeView circleDraweeView, int i) {
        Intrinsics.checkNotNullParameter(circleDraweeView, "<this>");
        ViewGroup.LayoutParams layoutParams = circleDraweeView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
        }
        circleDraweeView.requestLayout();
    }

    public static final void LJIIJ(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
        }
    }

    public static final void LJIIJJI(CircleDraweeView circleDraweeView, int i) {
        Intrinsics.checkNotNullParameter(circleDraweeView, "<this>");
        ViewGroup.LayoutParams layoutParams = circleDraweeView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
        }
        circleDraweeView.requestLayout();
    }
}
