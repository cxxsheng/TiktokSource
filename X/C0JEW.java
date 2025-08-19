package X;

import android.content.Context;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.view.SubPageTitleBarKt$initSubPageTitleBarV2$titleBarConfig$1;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JEW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JEW {
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2 LIZ(com.bytedance.bdp.appbase.context.BdpAppContext r5, android.view.ViewGroup r6) {
        /*
            com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2$Companion r3 = com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2.Companion
            if (r5 == 0) goto La
            android.app.Application r2 = r5.getApplicationContext()
            if (r2 != 0) goto Le
        La:
            android.app.Application r2 = com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil.getHostApplication()
        Le:
            java.lang.String r0 = "appContext?.applicationC…Util.getHostApplication()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            kotlin.jvm.internal.ALambdaS895S0100000_11 r1 = new kotlin.jvm.internal.ALambdaS895S0100000_11
            r0 = 85
            r1.<init>(r5, r0)
            com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2 r4 = r3.create(r2, r5, r1)
            com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar$LeftViewState r0 = com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar.LeftViewState.NONE
            r4.setLeftViewState(r0)
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService> r0 = com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService r0 = (com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService) r0
            boolean r0 = r0.isTitleBarMoreMenuVisible()
            r4.setRightViewVisibility(r0)
            r3 = 1
            r1 = 0
            if (r5 == 0) goto L9e
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r5.getAppInfo()
            if (r0 == 0) goto L53
            boolean r0 = r0.isPlayableGame()
            if (r0 != r3) goto L53
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r5.getAppInfo()
            boolean r0 = r0.isLocalTest()
            if (r0 != 0) goto L53
            r4.setRightViewVisibility(r1)
        L53:
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r5.getAppInfo()
            if (r0 == 0) goto L91
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.getSchemeInfo()
            if (r0 == 0) goto L91
            boolean r0 = com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt.openGameUseInteractionSdk(r0)
            if (r0 != r3) goto L91
        L65:
            r4.setMoreIconVisibility(r1)
            if (r5 == 0) goto L8d
            if (r6 == 0) goto L8d
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r5.getAppInfo()
            boolean r0 = r0.isPlayableGame()
            if (r0 != 0) goto L8d
            java.lang.Class<com.minigame.merge.miniapp.game.more.MoreGameManager> r0 = com.minigame.merge.miniapp.game.more.MoreGameManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r5.getService(r0)
            com.minigame.merge.miniapp.game.more.MoreGameManager r2 = (com.minigame.merge.miniapp.game.more.MoreGameManager) r2
            if (r2 == 0) goto L8d
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            android.widget.FrameLayout r1 = r4.getGcContainer()
            android.widget.ImageView r0 = r4.getGameCenter()
            r2.initFixedView(r6, r1, r0)
        L8d:
            r4.setLightBackground(r3)
            return r4
        L91:
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r5.getAppInfo()
            if (r0 == 0) goto L9e
            boolean r0 = r0.isPlayableGame()
            if (r0 != r3) goto L9e
            goto L65
        L9e:
            r1 = 1
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0JEW.LIZ(com.bytedance.bdp.appbase.context.BdpAppContext, android.view.ViewGroup):com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2");
    }

    public static final BdpTitleBarV2 LIZIZ(Context context, String title, Function1 onBackClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        BdpTitleBarV2 bdpTitleBarV2Create = BdpTitleBarV2.Companion.create(context, null, new ALambdaS895S0100000_11(new AbsBdpTitleBar.TitleBarConfig(AFLambdaS364S0000000_11.get$arr$(37), onBackClick, AFLambdaS364S0000000_11.get$arr$(39), AFLambdaS364S0000000_11.get$arr$(40), AFLambdaS364S0000000_11.get$arr$(41), AFLambdaS364S0000000_11.get$arr$(42), AFLambdaS364S0000000_11.get$arr$(43), AFLambdaS364S0000000_11.get$arr$(44), (SubPageTitleBarKt$initSubPageTitleBarV2$titleBarConfig$1) new Function1<Boolean, Pair<? extends Boolean, ? extends Boolean>>() { // from class: com.minigame.merge.miniapp.view.SubPageTitleBarKt$initSubPageTitleBarV2$titleBarConfig$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends Boolean> invoke(Boolean bool) {
                return TuplesKt.to(Boolean.valueOf(bool.booleanValue()), Boolean.FALSE);
            }
        }), 86));
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(context, bdpTitleBarV2Create.getRootView(), true);
        bdpTitleBarV2Create.setTitle(title, false);
        bdpTitleBarV2Create.getDrawableStyle().setBackIconDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f084839));
        bdpTitleBarV2Create.setLeftViewState(AbsBdpTitleBar.LeftViewState.BACK);
        bdpTitleBarV2Create.setTitleBarBackGroundColor(-1);
        bdpTitleBarV2Create.setRightViewVisibility(false);
        return bdpTitleBarV2Create;
    }
}
