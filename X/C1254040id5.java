package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0id5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254040id5 extends AbstractC1254170idI {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ AbstractC1254170idI LIZIZ;
    public final /* synthetic */ C1253840icl LIZJ;
    public final /* synthetic */ ActivityInfo LIZLLL;
    public final /* synthetic */ Intent LJ;
    public final /* synthetic */ Intent[] LJFF;
    public final /* synthetic */ Context LJI;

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
        InterfaceC1255060iej interfaceC1255060iej = new InterfaceC1255060iej() { // from class: X.0id7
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
                C1254040id5 c1254040id5 = this.LIZ;
                ControlRule controlRule = c1253780icf.LIZJ;
                c1254040id5.getClass();
                if (!C1250900iY1.LIZ().LJIILL().LJII) {
                    C1253840icl c1253840icl = c1254040id5.LIZJ;
                    Context context = c1254040id5.LJI;
                    Intent[] intentArr = c1254040id5.LJFF;
                    c1253840icl.LIZ(context, intentArr, c1253840icl.LIZJ, true, controlRule);
                    C1254270idS c1254270idS = c1253840icl.LIZLLL;
                    if (context == null) {
                        context = c1253840icl.LIZ.get();
                    }
                    c1254270idS.getClass();
                    if (context != null && intentArr != null) {
                        c1254270idS.LIZ(context, intentArr);
                    }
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
            if (!C1250900iY1.LIZ().LJIILL().LJII) {
                C1253840icl c1253840icl = this.LIZJ;
                Context context = this.LJI;
                Intent[] intentArr = this.LJFF;
                c1253840icl.LIZ(context, intentArr, c1253840icl.LIZJ, true, controlRule);
                C1254270idS c1254270idS = c1253840icl.LIZLLL;
                if (context == null) {
                    context = c1253840icl.LIZ.get();
                }
                c1254270idS.getClass();
                if (context != null && intentArr != null) {
                    c1254270idS.LIZ(context, intentArr);
                }
            }
        } else {
            if (controlRule.actionIsIntercept()) {
                AbstractC1254510idq abstractC1254510idqLIZ = C1253750icc.LIZ();
                Context context2 = this.LIZ;
                abstractC1254510idqLIZ.getClass();
                AbstractC1254510idq.LJII(context2, controlRule);
            }
            C1253840icl c1253840icl2 = this.LIZJ;
            ActivityInfo firstOutResolveInfo = this.LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(firstOutResolveInfo, "firstOutResolveInfo");
            Intent intent = this.LJ;
            Intent[] intentArr2 = this.LJFF;
            c1253840icl2.getClass();
            C1253670icU.LJIIL(firstOutResolveInfo, intent, ComponentType.ACTIVITY, controlRule, "startActivities", intentArr2);
        }
        AbstractC1254170idI abstractC1254170idI = this.LIZIZ;
        if (abstractC1254170idI != null) {
            abstractC1254170idI.LIZ(controlRule, z);
        }
    }

    public C1254040id5(Context context, C1253920ict c1253920ict, C1253840icl c1253840icl, ActivityInfo activityInfo, Intent intent, Intent[] intentArr, Context context2) {
        this.LIZ = context;
        this.LIZIZ = c1253920ict;
        this.LIZJ = c1253840icl;
        this.LIZLLL = activityInfo;
        this.LJ = intent;
        this.LJFF = intentArr;
        this.LJI = context2;
    }
}
