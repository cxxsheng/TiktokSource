package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0id6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254050id6 extends AbstractC1254170idI {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ AbstractC1254170idI LIZIZ;
    public final /* synthetic */ C1253830ick LIZJ;
    public final /* synthetic */ ActivityInfo LIZLLL;
    public final /* synthetic */ Intent LJ;
    public final /* synthetic */ Context LJFF;
    public final /* synthetic */ ResolveInfo LJI;

    @Override // X.AbstractC1254170idI
    public final void LIZJ(ControlRule controlRule) {
        AbstractC1254170idI abstractC1254170idI = this.LIZIZ;
        if (abstractC1254170idI != null) {
            abstractC1254170idI.LIZJ(controlRule);
        }
    }

    @Override // X.AbstractC1254170idI
    public final void LIZLLL(ControlRule controlRule) {
        AbstractC1254170idI abstractC1254170idI = this.LIZIZ;
        if (abstractC1254170idI != null) {
            abstractC1254170idI.LIZLLL(controlRule);
        }
    }

    @Override // X.AbstractC1254170idI
    public final void LIZIZ(final C1253780icf c1253780icf) {
        AbstractC1254510idq abstractC1254510idqLIZ = C1253750icc.LIZ();
        InterfaceC1255060iej interfaceC1255060iej = new InterfaceC1255060iej() { // from class: X.0id8
            @Override // X.InterfaceC1255060iej
            public final void LIZ() {
                AbstractC1254510idq abstractC1254510idqLIZ2 = C1253750icc.LIZ();
                Context context = this.LIZ.LIZ;
                abstractC1254510idqLIZ2.getClass();
                if (C1250900iY1.LIZ().LJIIZILJ()) {
                    TransmitHandler transmitHandler = C305600Brf.LIZ;
                    RunnableC1254230idO runnableC1254230idO = new RunnableC1254230idO(context);
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        runnableC1254230idO.run();
                    } else {
                        C305600Brf.LIZ.post(runnableC1254230idO);
                    }
                }
            }

            @Override // X.InterfaceC1255060iej
            public final void LIZIZ() {
                C1254050id6 c1254050id6 = this.LIZ;
                ControlRule controlRule = c1253780icf.LIZJ;
                c1254050id6.getClass();
                if (!C1250900iY1.LIZ().LJIILL().LJI) {
                    C1253830ick c1253830ick = c1254050id6.LIZJ;
                    Context context = c1254050id6.LJFF;
                    Intent intent = c1254050id6.LJ;
                    c1253830ick.LIZ(context, intent, c1254050id6.LJI, true, controlRule);
                    c1253830ick.LIZIZ(context, intent);
                }
            }
        };
        abstractC1254510idqLIZ.getClass();
        interfaceC1255060iej.LIZIZ();
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportControlRuleMissMatch() called with: ruleMatchResult = ");
        sb.append(c1253780icf);
        logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
        AbstractC1254170idI abstractC1254170idI = this.LIZIZ;
        if (abstractC1254170idI != null) {
            abstractC1254170idI.LIZIZ(c1253780icf);
        }
    }

    @Override // X.AbstractC1254170idI
    public final void LIZ(ControlRule controlRule, boolean z) {
        super.LIZ(controlRule, z);
        if (z) {
            if (!C1250900iY1.LIZ().LJIILL().LJI) {
                C1253830ick c1253830ick = this.LIZJ;
                Context context = this.LJFF;
                Intent intent = this.LJ;
                c1253830ick.LIZ(context, intent, this.LJI, true, controlRule);
                c1253830ick.LIZIZ(context, intent);
            }
        } else {
            if (controlRule.actionIsIntercept()) {
                AbstractC1254510idq abstractC1254510idqLIZ = C1253750icc.LIZ();
                Context context2 = this.LIZ;
                abstractC1254510idqLIZ.getClass();
                AbstractC1254510idq.LJII(context2, controlRule);
            }
            C1253830ick c1253830ick2 = this.LIZJ;
            ActivityInfo componentInfo = this.LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(componentInfo, "componentInfo");
            Intent intent2 = this.LJ;
            c1253830ick2.getClass();
            C1253670icU.LJIIL(componentInfo, intent2, ComponentType.ACTIVITY, controlRule, "startActivity", null);
        }
        AbstractC1254170idI abstractC1254170idI = this.LIZIZ;
        if (abstractC1254170idI != null) {
            abstractC1254170idI.LIZ(controlRule, z);
        }
    }

    public C1254050id6(Context context, C1253950icw c1253950icw, C1253830ick c1253830ick, ActivityInfo activityInfo, Intent intent, Context context2, ResolveInfo resolveInfo) {
        this.LIZ = context;
        this.LIZIZ = c1253950icw;
        this.LIZJ = c1253830ick;
        this.LIZLLL = activityInfo;
        this.LJ = intent;
        this.LJFF = context2;
        this.LJI = resolveInfo;
    }
}
