package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.PresetStageEnum;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ib6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1252810ib6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1252790ib4 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ boolean c;

    public RunnableC1252810ib6(C1252790ib4 c1252790ib4, Activity activity, boolean z) {
        this.a = c1252790ib4;
        this.b = activity;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        boolean zLJII;
        C1253070ibW c1253070ibW;
        String strLIZJ = this.a.LIZJ(this.b);
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleActivityOnResume() called with: activity = ");
        sb.append(this.b);
        sb.append(", isStart = ");
        sb.append(this.c);
        sb.append(", routeSession = ");
        sb.append(strLIZJ);
        logger.i("RouteInMonitor", StringBuilderCache.release(sb));
        if (strLIZJ.length() == 0) {
            return;
        }
        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(strLIZJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleActivityOnResume() tryAddTransitionPageResumeStage, singleRouteStack = ");
        sb2.append(c1252820ib7LIZJ);
        logger.i("RouteInMonitor", StringBuilderCache.release(sb2));
        if (c1252820ib7LIZJ != null) {
            Activity activity = this.b;
            boolean z = this.c;
            if (c1252820ib7LIZJ.LJIILJJIL) {
                zLJII = false;
            } else {
                String activityClassName = activity.getClass().getName();
                if (c1252820ib7LIZJ.LJIIIIZZ(activity)) {
                    if (z) {
                        String strLJIILIIL = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL, activityClassName, PresetStageEnum.TRANSITION_PAGE_ON_RESUME_START);
                    } else {
                        String strLJIILIIL2 = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL2, activityClassName, PresetStageEnum.TRANSITION_PAGE_ON_RESUME_END);
                    }
                    if (!c1252820ib7LIZJ.LJIILJJIL) {
                        C1251840iZX c1251840iZX = new C1251840iZX(activity, "onResume");
                        if (!c1252820ib7LIZJ.LJIILIIL.contains(c1251840iZX)) {
                            c1252820ib7LIZJ.LJIILIIL.add(c1251840iZX);
                        }
                    }
                    zLJII = c1252820ib7LIZJ.LJII(c1253070ibW);
                } else {
                    zLJII = false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("addTransitionPageResumeStage() called with: activity = ");
                sb3.append(activity);
                sb3.append(", isStart = ");
                sb3.append(z);
                sb3.append(", addStageResult = ");
                sb3.append(zLJII);
                logger.i("SingleRouteStack", StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("handleActivityOnResume() tryPostReportViewShow, routeSession = ");
            sb4.append(strLIZJ);
            sb4.append(", stageAddResult = ");
            sb4.append(zLJII);
            logger.i("RouteInMonitor", StringBuilderCache.release(sb4));
            if (zLJII && !this.c) {
                C1252790ib4 c1252790ib4 = this.a;
                Activity activity2 = this.b;
                c1252790ib4.getClass();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("postReportViewShow() called with: activity = ");
                sb5.append(activity2);
                logger.i("RouteInMonitor", StringBuilderCache.release(sb5));
                String strLIZJ2 = c1252790ib4.LIZJ(activity2);
                if (strLIZJ2.length() != 0) {
                    C305600Brf.LIZ.post(new RunnableC1252930ibI(activity2, strLIZJ2, activity2.toString()));
                    return;
                }
                return;
            }
            return;
        }
        int size = C1252660iar.LIZ.size();
        C1252790ib4 c1252790ib42 = this.a;
        String name = this.b.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("activity_on_resume_");
        sb6.append(this.c);
        String strRelease = StringBuilderCache.release(sb6);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("current_activity_session", strLIZJ);
        Intent intent = this.b.getIntent();
        if (intent == null || (string = intent.toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("intent", string);
        pairArr[2] = TuplesKt.to("current_route_page_stack_size", String.valueOf(size));
        C958940ax7 c958940ax7 = new C958940ax7(name, strRelease, MapsKt__MapsKt.mapOf(pairArr));
        c1252790ib42.getClass();
        C1252790ib4.LIZ(c958940ax7, false);
    }
}
