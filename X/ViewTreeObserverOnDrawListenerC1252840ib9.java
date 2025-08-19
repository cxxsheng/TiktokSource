package X;

import android.app.Activity;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.PresetStageEnum;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ib9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ViewTreeObserverOnDrawListenerC1252840ib9 implements ViewTreeObserver.OnDrawListener {
    public boolean a;
    public final /* synthetic */ ViewTreeObserver b;
    public final /* synthetic */ RunnableC1252930ibI c;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean zLJII;
        if (this.a) {
            return;
        }
        this.a = true;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewShow() called with routeSession = ");
        sb.append(this.c.b);
        sb.append(", activity = ");
        sb.append(this.c.c);
        logger.i("RouteInMonitor", StringBuilderCache.release(sb));
        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(this.c.b);
        if (c1252820ib7LIZJ != null) {
            Activity activity = this.c.a;
            if (!c1252820ib7LIZJ.LJIILJJIL) {
                if (c1252820ib7LIZJ.LJIIIIZZ(activity)) {
                    String strLJIILIIL = c1252820ib7LIZJ.LJIILIIL();
                    String name = activity.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
                    zLJII = c1252820ib7LIZJ.LJII(new C1253070ibW(strLJIILIIL, name, PresetStageEnum.TRANSITION_PAGE_ON_VIEW_SHOW));
                } else {
                    zLJII = false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addTransitionPageViewShowStage() called with: activity = ");
                sb2.append(activity);
                sb2.append(", addStageResult = ");
                sb2.append(zLJII);
                logger.i("SingleRouteStack", StringBuilderCache.release(sb2));
                c1252820ib7LIZJ.LJJIII();
            }
        }
        C305600Brf.LIZ.post(new Runnable() { // from class: X.0ibQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.b.isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(this.a.b, this);
                }
            }
        });
    }

    public ViewTreeObserverOnDrawListenerC1252840ib9(ViewTreeObserver viewTreeObserver, RunnableC1252930ibI runnableC1252930ibI) {
        this.b = viewTreeObserver;
        this.c = runnableC1252930ibI;
    }
}
