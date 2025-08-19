package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.session.ui.SingleTabHeaderUI;
import com.ss.android.ugc.aweme.im.business.session.ui.SingleTabSessionRootUI;
import com.ss.android.ugc.aweme.im.business.session.ui.SingleTabSubPageUI;
import com.ss.android.ugc.aweme.im.business.session.ui.SingleTabTitleBarUI;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.rips.session.config.TitleBarDefault;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment5;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionbottom.SessionBottomLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionbottom.SessionBottomUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.SessionContentLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionHeaderLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarLogic;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneBottomTabShow;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.topwindow.view.GoToFeedFloatButtonLogic;
import com.ss.android.ugc.aweme.im.topwindow.view.GoToFeedFloatButtonUI;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0yVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864650yVw extends AbstractC1721280umh<C1865040yWZ<SingleTabSessionRootUI>> {
    public static final C1864650yVw LIZ = new C1864650yVw();
    public static final String LIZIZ = "TabSession-Normal";

    @Override // X.AbstractC1718970uiy
    public final boolean LIZLLL(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        return true;
    }

    @Override // X.AbstractC1718970uiy
    public final String LIZJ() {
        return LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0yWh] */
    @Override // X.AbstractC1721280umh
    public final AbstractC1865070yWc LJ(InterfaceC1728110uxi ripsContext) {
        boolean z;
        C1721260umf c1721260umfLJJIII;
        C1721260umf c1721260umf;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 281);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        final RipsNode ripsNode = new RipsNode(aLambdaS867S0100000_36, SingleTabSessionRootUI.class, TabSessionRootLogic.class, C1708080uRP.class, R.id.xv1);
        ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(ripsContext, 282);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_362, 0);
        final RipsNode ripsNode2 = new RipsNode(aLambdaS867S0100000_362, SingleTabTitleBarUI.class, TitleBarLogic.class, C1864890yWK.class, R.id._2au_res_0x7f0ab82b);
        TitleBarDefault titleBarDefault = TitleBarDefault.LIZ;
        titleBarDefault.getClass();
        final InterfaceC1721300umj interfaceC1721300umjLJ = TitleBarDefault.LJ(ripsContext);
        final C1721260umf c1721260umfLIZ = TitleBarDefault.LIZ(titleBarDefault, ripsContext);
        final InterfaceC1721300umj interfaceC1721300umjLJFF = TitleBarDefault.LJFF(ripsContext);
        final C1721260umf c1721260umfLIZJ = TitleBarDefault.LIZJ(titleBarDefault, ripsContext);
        final C1721260umf c1721260umfLIZIZ = TitleBarDefault.LIZIZ(titleBarDefault, ripsContext);
        final ?? r10 = new AbstractC1865090yWe<T>(ripsNode2, interfaceC1721300umjLJ, c1721260umfLIZ, interfaceC1721300umjLJFF, c1721260umfLIZJ, c1721260umfLIZIZ) { // from class: X.0yWh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(ripsNode2, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new InterfaceC1721300umj[]{interfaceC1721300umjLJ, c1721260umfLIZ, interfaceC1721300umjLJFF, c1721260umfLIZJ, c1721260umfLIZIZ}));
                Intrinsics.checkNotNullParameter(ripsNode2, "self");
                Intrinsics.checkNotNullParameter(interfaceC1721300umjLJ, "left");
                Intrinsics.checkNotNullParameter(c1721260umfLIZ, "center");
                Intrinsics.checkNotNullParameter(interfaceC1721300umjLJFF, "right");
            }
        };
        boolean zBooleanValue = ((Boolean) ripsContext.LJI().get(Boolean.class, "can_show_old_push_guide")).booleanValue();
        EnterMessageListActivityParams enterMessageListActivityParams = (EnterMessageListActivityParams) ripsContext.LJI().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        if (enterMessageListActivityParams != null) {
            enterMessageListActivityParams.getEnterFrom();
        }
        if (ABImGlobalPlaneBottomTabShow.INSTANCE.isOpen() && (ripsContext.getLifecycleOwner() instanceof MessagesFragment5)) {
            z = true;
        } else {
            z = false;
        }
        ALambdaS867S0100000_36 aLambdaS867S0100000_363 = new ALambdaS867S0100000_36(ripsContext, 278);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_363, 0);
        RipsNode ripsNode3 = new RipsNode(aLambdaS867S0100000_363, SingleTabSubPageUI.class, SessionContentLogic.class, C1708080uRP.class, R.id.xvi);
        ALambdaS867S0100000_36 aLambdaS867S0100000_364 = new ALambdaS867S0100000_36(ripsContext, 279);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_364, 0);
        RipsNode ripsNode4 = new RipsNode(aLambdaS867S0100000_364, SingleTabHeaderUI.class, SessionHeaderLogic.class, C1708080uRP.class, R.id.xvt);
        C1721260umf c1721260umfLJI = C1864660yVx.LJI(ripsContext);
        C1721260umf c1721260umfLIZIZ2 = C1864660yVx.LIZIZ(ripsContext);
        C1721260umf c1721260umfLIZJ2 = C1864660yVx.LIZJ(ripsContext);
        C1721260umf c1721260umfLIZLLL = C1864660yVx.LIZLLL(ripsContext);
        InterfaceC1721300umj interfaceC1721300umjLJIIIIZZ = C1864660yVx.LJIIIIZZ(ripsContext);
        C1864660yVx.LJII(ripsContext);
        C1864980yWT c1864980yWT = new C1864980yWT(ripsNode4, new C1865130yWi(c1721260umfLJI, c1721260umfLIZIZ2, c1721260umfLIZJ2, c1721260umfLIZLLL, interfaceC1721300umjLJIIIIZZ, C1864660yVx.LJ(ripsContext), C1864660yVx.LJFF(ripsContext), C1864660yVx.LIZ(ripsContext), 2));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        ActivityStack.getTopActivity();
        c1736950vByLIZJ.getClass();
        ALambdaS867S0100000_36 aLambdaS867S0100000_365 = new ALambdaS867S0100000_36(ripsContext, 277);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_365, 0);
        C1864730yW4 c1864730yW4 = new C1864730yW4(new RipsNode(aLambdaS867S0100000_365, SessionListUI.class, BaseSessionListLogic.class, SessionListState.class, R.id.xvz));
        C1721260umf c1721260umfLIZIZ3 = C1865160yWl.LIZIZ(ripsContext);
        if (zBooleanValue) {
            c1721260umfLJJIII = PlatformAbility.LIZIZ.getAwemeNotice().LJJIII(ripsContext);
        } else {
            c1721260umfLJJIII = null;
        }
        if (z) {
            ALambdaS867S0100000_36 aLambdaS867S0100000_366 = new ALambdaS867S0100000_36(ripsContext, 280);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_366, 0);
            c1721260umf = new C1721260umf(new RipsNode(aLambdaS867S0100000_366, GoToFeedFloatButtonUI.class, GoToFeedFloatButtonLogic.class, C1708080uRP.class, R.id.a_x_res_0x7f0a0c61), (List<? extends InterfaceC1721300umj>) null);
        } else {
            c1721260umf = null;
        }
        final C1865010yWW c1865010yWW = new C1865010yWW(ripsNode3, c1864980yWT, c1864730yW4, new C1865170yWm(c1721260umfLIZIZ3, null, c1721260umfLJJIII, c1721260umf, 2));
        C1721260umf c1721260umfLIZ2 = C1865160yWl.LIZ(ripsContext);
        ALambdaS867S0100000_36 aLambdaS867S0100000_367 = new ALambdaS867S0100000_36(ripsContext, 283);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_367, 0);
        final C1865150yWk c1865150yWk = new C1865150yWk(c1721260umfLIZ2, new C1721260umf(new RipsNode(aLambdaS867S0100000_367, SessionBottomUI.class, SessionBottomLogic.class, C1863960yUp.class, R.id.xvg), (List<? extends InterfaceC1721300umj>) null));
        return new AbstractC1865070yWc<T, C1865120yWh<?>, AbstractC1865060yWb<?, ?>>(ripsNode, r10, c1865010yWW, c1865150yWk) { // from class: X.0yWZ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(ripsNode, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new C1721260umf[]{r10, c1865010yWW, c1865150yWk}));
                Intrinsics.checkNotNullParameter(ripsNode, "self");
                Intrinsics.checkNotNullParameter(r10, "titleBar");
                Intrinsics.checkNotNullParameter(c1865010yWW, "subPage");
                Intrinsics.checkNotNullParameter(c1865150yWk, "options");
            }
        };
    }
}
