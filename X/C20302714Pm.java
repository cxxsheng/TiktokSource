package X;

import android.view.View;
import com.bytedance.aweme.fluent.view.FluentCostComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.14Pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20302714Pm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FluentCostComponent fluentCostComponent, Function0 function0) {
        LJI(fluentCostComponent, FluentCostComponent.CostType.ADDVIEW, function0);
    }

    public static void LJII(FluentCostComponent fluentCostComponent, int i) {
        if (i == 0 && fluentCostComponent != null) {
            fluentCostComponent.setHasVisibled(true);
        }
    }

    public static void LIZIZ(FluentCostComponent fluentCostComponent, Function0 function0) {
        if (fluentCostComponent != null) {
            try {
                if (fluentCostComponent.getHasDraw()) {
                    function0.invoke();
                    return;
                }
                fluentCostComponent.setHasDraw(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.com.FluentMill", "dra", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        }
        LJI(fluentCostComponent, FluentCostComponent.CostType.DRAW, function0);
        if (fluentCostComponent != null) {
            fluentCostComponent.setHasDraw(false);
        }
    }

    public static void LIZJ(FluentCostComponent fluentCostComponent, Function0 function0) {
        if (fluentCostComponent != null) {
            try {
                if (fluentCostComponent.getHasLayout()) {
                    function0.invoke();
                    return;
                }
                fluentCostComponent.setHasLayout(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.com.FluentMill", "layout", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        }
        LJI(fluentCostComponent, FluentCostComponent.CostType.LAYOUT, function0);
        if (fluentCostComponent != null) {
            fluentCostComponent.setHasLayout(false);
        }
    }

    public static void LIZLLL(FluentCostComponent fluentCostComponent, Function0 function0) {
        if (fluentCostComponent != null) {
            try {
                if (fluentCostComponent.getHasMeasured()) {
                    function0.invoke();
                    return;
                }
                fluentCostComponent.setHasMeasured(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.com.FluentMill", "measure", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        }
        LJI(fluentCostComponent, FluentCostComponent.CostType.MEASURE, function0);
        if (fluentCostComponent != null) {
            fluentCostComponent.setHasMeasured(false);
        }
    }

    public static void LJFF(FluentCostComponent fluentCostComponent, Function0 function0) {
        View view;
        View view2 = null;
        if (fluentCostComponent != null) {
            try {
                WeakReference<? extends View> viewHost = fluentCostComponent.getViewHost();
                if (viewHost != null) {
                    view = viewHost.get();
                } else {
                    view = null;
                }
                fluentCostComponent.invokeRLayoutStart(view);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.com.FluentMill", "requestLayout", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        }
        function0.invoke();
        if (fluentCostComponent != null) {
            WeakReference<? extends View> viewHost2 = fluentCostComponent.getViewHost();
            if (viewHost2 != null) {
                view2 = viewHost2.get();
            }
            fluentCostComponent.invokeRLayoutEnd(view2);
        }
    }

    public static void LJI(FluentCostComponent fluentCostComponent, FluentCostComponent.CostType costType, Function0 function0) {
        if (fluentCostComponent != null) {
            fluentCostComponent.start();
        }
        function0.invoke();
        if (fluentCostComponent != null) {
            fluentCostComponent.end(costType);
        }
    }

    public static void LJ(FluentCostComponent fluentCostComponent, View view, View view2, Function0 function0) throws Exception {
        View view3;
        View view4 = null;
        if (fluentCostComponent != null) {
            try {
                WeakReference<? extends View> viewHost = fluentCostComponent.getViewHost();
                if (viewHost != null) {
                    view3 = viewHost.get();
                } else {
                    view3 = null;
                }
                fluentCostComponent.invokeInvalidateStart(view3, view, view2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.flu.com.FluentMill", "onDescendantInvalidated", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        }
        function0.invoke();
        if (fluentCostComponent != null) {
            WeakReference<? extends View> viewHost2 = fluentCostComponent.getViewHost();
            if (viewHost2 != null) {
                view4 = viewHost2.get();
            }
            fluentCostComponent.invokeInvalidateEnd(view4, view, view2);
        }
    }
}
