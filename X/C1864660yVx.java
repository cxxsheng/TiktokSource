package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoNoticeSettings;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.aggregated.AggregatedLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.aggregated.AggregatedUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatBanTipsLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatBanTipsUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatPermissionGuideLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatPermissionGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.EnableImGuideLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.EnableImGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.NetworkDisConnectedLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.NetworkDisConnectedUI;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0yVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864660yVx {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1721300umj LJIIIIZZ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        return DefaultMessageTabFlavorService.LJIJI().LJIIJ(ripsContext, false);
    }

    public static InterfaceC1721300umj LIZ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        return LJIIIZ(false, new ALambdaS865S0100000_34(ripsContext, 827));
    }

    public static InterfaceC1721300umj LJFF(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        return LJIIIZ(false, new ALambdaS867S0100000_36(ripsContext, 419));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public static void LJII(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static C1721260umf LIZIZ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        boolean z = true;
        if (((C961060b0X) ImBanInfoNoticeSettings.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        if (!z) {
            return null;
        }
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 412);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, ChatBanTipsUI.class, ChatBanTipsLogic.class, C970370bFY.class, R.id.dew), (List<? extends InterfaceC1721300umj>) null);
    }

    public static C1721260umf LIZJ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 413);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, ChatPermissionGuideUI.class, ChatPermissionGuideLogic.class, C1856440yIh.class, R.id.df8), (List<? extends InterfaceC1721300umj>) null);
    }

    public static C1721260umf LJI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (!ImMessageTabShowLoadingExp.LIZ()) {
            return null;
        }
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 420);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, NetworkDisConnectedUI.class, NetworkDisConnectedLogic.class, C1864820yWD.class, R.id._5ah_res_0x7f0acb0e), (List<? extends InterfaceC1721300umj>) null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public static InterfaceC1721300umj LJIIJ(Function0 function0) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = function0.invoke();
        }
        return (InterfaceC1721300umj) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public static C1721260umf LIZLLL(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 414);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, EnableImGuideUI.class, EnableImGuideLogic.class, C1856430yIg.class, R.id.hpm), (List<? extends InterfaceC1721300umj>) null);
    }

    public static InterfaceC1721300umj LJ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (PlatformAbility.LIZIZ.getSocialNotice().LJLJLLL()) {
            DefaultFlavorService.LIZIZ().LIZ();
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 415);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
            return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, AggregatedUI.class, AggregatedLogic.class, C1708080uRP.class, R.id.oye), (List<? extends InterfaceC1721300umj>) null);
        }
        if (!C1851490yAi.LIZ(1)) {
            return null;
        }
        return LJIIJ(new ALambdaS867S0100000_36(ripsContext, 417));
    }

    public static InterfaceC1721300umj LJIIIZ(boolean z, Function0 function0) {
        if (!PlatformAbility.LIZIZ.getSocialNotice().LJLJLLL() && C962640b35.LIZIZ && !z && C1851490yAi.LIZ(1)) {
            return LJIIJ(new ALambdaS867S0100000_36(function0, (Function0<Unit>) 421));
        }
        return null;
    }
}
