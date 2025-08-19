package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterReplaceExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.exp.C2ExitBackOptExp;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.VideoRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BE1, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BE1 extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        FragmentActivity fragmentActivity;
        Aweme aweme;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iIntValue;
        Function0<Integer> function0;
        FragmentActivity fragmentActivity2;
        Function0<Integer> function02;
        if (C2204521B9r.LJI(getCardContext()) || C2204521B9r.LJFF(getCardContext())) {
            return;
        }
        int iIntValue2 = 0;
        if (getCardContext().c.getScene() == C2Scene.HOMEPAGE_SQUARE && !C2RouterReplaceExp.LIZ()) {
            Context context = getPageContext().getContext();
            if (!(context instanceof FragmentActivity) || (fragmentActivity2 = (FragmentActivity) context) == null || getAweme() == null) {
                return;
            }
            Aweme aweme2 = getAweme();
            if (aweme2 != null && C1BJZ.LIZ()) {
                C1BJX.LIZ(fragmentActivity2, aweme2);
            }
            View viewFindViewById = findViewById(R.id.cw__res_0x7f0a1738);
            View view = getCardContext().k;
            C1BE3 c1be3 = (C1BE3) getCardContext().LJII(C1BE3.class);
            if (c1be3 != null && (function02 = c1be3.LIZ) != null) {
                iIntValue2 = function02.invoke().intValue();
            }
            RouterUtils.LIZIZ(getAweme(), fragmentActivity2, viewFindViewById, iIntValue2, view, getCardContext());
            return;
        }
        final C2CardContext cardContext = getCardContext();
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Context context2 = cardContext.c.getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (aweme = cardContext.l) != null) {
            boolean z = true;
            if (C2ExitBackOptExp.LIZ()) {
                C2VariableStore.INSTANCE.getClass();
                C2VariableStore.LJIIIZ("homepage_square").LJIL = true;
            }
            FallCardStruct fallCardStruct = aweme.fallCardStruct;
            if (fallCardStruct == null || !fallCardStruct.isTidy) {
                z = false;
            }
            String str = "";
            if (z) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//slides/detail");
                smartRouteBuildRoute.withParam("enter_from", C569080MDn.LIZ(cardContext.c));
                smartRouteBuildRoute.withParam("enter_method", "click");
                String aid = aweme.getAid();
                if (aid != null) {
                    str = aid;
                }
                smartRouteBuildRoute.withParam("id", str);
                smartRouteBuildRoute.open();
                return;
            }
            View view2 = cardContext.k;
            if (view2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cw__res_0x7f0a1738)) == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) cardContext.LIZIZ("anim_view");
            }
            View view3 = cardContext.k;
            if (view3 == null) {
                view3 = (View) cardContext.LIZIZ("anim_view");
            }
            if (C1BJZ.LIZ()) {
                C1BJX.LIZ(fragmentActivity, aweme);
            }
            C1BE3 c1be32 = (C1BE3) cardContext.LJII(C1BE3.class);
            if (c1be32 != null && (function0 = c1be32.LIZ) != null) {
                iIntValue = function0.invoke().intValue();
            } else {
                iIntValue = 0;
            }
            final Map<String, String> mapLIZJ = cardContext.c.getArguments().LIZJ.LIZJ(cardContext);
            InterfaceC1067450dm8 interfaceC1067450dm8 = new InterfaceC1067450dm8() { // from class: X.032a
                @Override // X.InterfaceC1067450dm8
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 parentTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                public final void w9(C03B7 params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
                    Map<String, String> map = mapLIZJ;
                    if (map != null) {
                        C03B7.LJ(params, map);
                    }
                }
            };
            Function2<SlidesDetailParamsProxy.Builder, C2CardContext, Unit> function2 = cardContext.c.getArguments().LIZIZ.LJIIL.LIZ.LIZIZ;
            C826420WNh c826420WNh = new C826420WNh();
            c826420WNh.LIZIZ = "c2feed";
            c826420WNh.LIZJ.put("index", Integer.valueOf(iIntValue));
            C826410WNg c826410WNgLIZ = c826420WNh.LIZ();
            String strLIZ = C569080MDn.LIZ(cardContext.c);
            SlidesDetailParamsProxy.Companion.getClass();
            SlidesDetailParamsProxy.Builder builderLIZIZ = C1678930tgO.LIZIZ();
            builderLIZIZ.LJI("click");
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            builderLIZIZ.LIZLLL(str);
            builderLIZIZ.LJIIL(C569080MDn.LIZ(cardContext.c));
            builderLIZIZ.LJIILIIL(interfaceC1067450dm8);
            builderLIZIZ.LJFF(false);
            builderLIZIZ.LJIIJJI(iIntValue);
            Bundle bundle = new Bundle();
            bundle.putString("from_gid", aweme.getAid());
            builderLIZIZ.setOptExtraBundle(bundle);
            RouterUtils.LJII(builderLIZIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C1673290tXI.LIZIZ(c826410WNgLIZ, builderLIZIZ);
            if (function2 != null) {
                function2.invoke(builderLIZIZ, cardContext);
            }
            SlidesStartContext slidesStartContext = new SlidesStartContext(fragmentActivity, aweme, strLIZ, builderLIZIZ);
            if (cardContext.c.getArguments().LIZIZ.LJIIL.LIZ.LIZ) {
                if (C2AnimCardReplaceCoverExp.LIZ()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = view3;
                }
                slidesStartContext.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            C1079290e5E.LIZIZ.LIZ(slidesStartContext, new IEnterResultHandler() { // from class: X.1BE2
                @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
                public final void onEnterFail() {
                    VideoRouter videoRouter = VideoRouter.LIZ;
                    C2CardContext c2CardContext = cardContext;
                    videoRouter.getClass();
                    VideoRouter.LIZ(c2CardContext);
                }
            });
        }
    }
}
