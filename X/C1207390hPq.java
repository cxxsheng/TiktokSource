package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import org.json.JSONObject;

/* renamed from: X.0hPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207390hPq extends AbstractCachalotCard<AiCardClientDataHolder> {
    public final ViewGroup e;
    public final C1207400hPr f;
    public final LottieAnimationView g;
    public final View h;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.h;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() {
        super.onViewRecycled();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        C1207400hPr c1207400hPr = this.f;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJI(c1207400hPr);
    }

    public final String LJJLIIIJJIZ(BreakPointUpdate breakPointUpdate) {
        AiContainerScene aiContainerScene;
        BreakPointClass breakPointClassLJIILIIL;
        C896600Yzf c896600Yzf = (C896600Yzf) getContext().LIZLLL(C896600Yzf.class);
        AiContainerScene aiContainerScene2 = null;
        if (c896600Yzf != null) {
            aiContainerScene = c896600Yzf.LIZIZ;
        } else {
            aiContainerScene = null;
        }
        if (aiContainerScene != AiContainerScene.HUBBLE_FULL_PAGE_GENERAL) {
            if (c896600Yzf != null) {
                aiContainerScene2 = c896600Yzf.LIZIZ;
            }
            if (aiContainerScene2 != AiContainerScene.HUBBLE_NEW_FEED) {
                if (SearchAiFoldAndPadUtils.LIZJ()) {
                    if (breakPointUpdate != null && breakPointUpdate.getHorizontalBreakPoint() != null) {
                        breakPointClassLJIILIIL = breakPointUpdate.getHorizontalBreakPoint();
                    } else {
                        BreakPointConfig breakPointConfig = new BreakPointConfig(getContext().LIZJ);
                        breakPointConfig.setOrientation(1);
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
                    }
                    if (breakPointClassLJIILIIL.LIZ >= BreakPointClass.LJI.LIZ) {
                        if (TiktokSkinHelper.isNightMode()) {
                            return "lottie/search_ai_card_loading_progress_fold_night.json";
                        }
                        return "lottie/search_ai_card_loading_progress_fold.json";
                    }
                }
                if (SearchAiFoldAndPadUtils.LIZIZ() && ((Boolean) SearchAiFoldAndPadUtils.LIZ.getValue()).booleanValue()) {
                    IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
                    if (iFoldCommonServiceDelegate.getFoldStatus() == 3 || iFoldCommonServiceDelegate.getFoldStatus() == 2 || iFoldCommonServiceDelegate.getFoldStatusV2() == 3) {
                        if (TiktokSkinHelper.isNightMode()) {
                            return "lottie/search_ai_card_loading_progress_fold_night.json";
                        }
                        return "lottie/search_ai_card_loading_progress_fold.json";
                    }
                }
                if (TiktokSkinHelper.isNightMode()) {
                    return "lottie/search_ai_card_loading_progress_night.json";
                }
                return "lottie/search_ai_card_loading_progress.json";
            }
        }
        if (TiktokSkinHelper.isNightMode()) {
            return "lottie/search_hubble_loading_skeleton_progress_night.json";
        }
        return "lottie/search_hubble_loading_skeleton_progress_light.json";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.lottie_view);
        lottieAnimationView.setAnimation(LJJLIIIJJIZ(null));
        lottieAnimationView.playAnimation();
        if (SearchAiFoldAndPadUtils.LIZIZ() || SearchAiFoldAndPadUtils.LIZJ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1207400hPr c1207400hPr = this.f;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZJ(c1207400hPr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hPr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1207390hPq(com.ss.ugc.android.cachalot.core.CachalotContext r7, android.view.ViewGroup r8) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6.<init>(r7)
            r6.e = r8
            X.0hPr r0 = new X.0hPr
            r0.<init>()
            r6.f = r0
            android.content.Context r0 = r7.LIZJ
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            r1 = 2131570391(0x7f0d2ed7, float:1.8766435E38)
            r0 = 0
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r1, r8, r0)
            r0 = 2131389358(0x7f0a6bae, float:1.8399257E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            com.airbnb.lottie.LottieAnimationView r5 = (com.airbnb.lottie.LottieAnimationView) r5
            r3 = 0
            if (r5 == 0) goto L8e
            java.lang.String r0 = r6.LJJLIIIJJIZ(r3)
            r5.setAnimation(r0)
        L37:
            r6.g = r5
            java.lang.Class<X.0Yzf> r0 = X.C896600Yzf.class
            java.lang.Object r2 = r7.LIZLLL(r0)
            X.0Yzf r2 = (X.C896600Yzf) r2
            if (r2 == 0) goto L8c
            com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r1 = r2.LIZIZ
        L45:
            com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene.HUBBLE_FULL_PAGE_GENERAL
            if (r1 == r0) goto L51
            if (r2 == 0) goto L4d
            com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r3 = r2.LIZIZ
        L4d:
            com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene.HUBBLE_NEW_FEED
            if (r3 != r0) goto L84
        L51:
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            if (r2 == 0) goto L66
            android.content.Context r0 = r7.LIZJ
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131167704(0x7f0709d8, float:1.794969E38)
            int r0 = r1.getDimensionPixelSize(r0)
            r2.height = r0
        L66:
            if (r5 == 0) goto L84
            android.view.ViewGroup$LayoutParams r3 = r5.getLayoutParams()
            if (r3 == 0) goto L84
            r0 = 48
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 1
            float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r3.height = r0
        L84:
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r6.h = r4
            return
        L8c:
            r1 = r3
            goto L45
        L8e:
            r5 = r3
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1207390hPq.<init>(com.ss.ugc.android.cachalot.core.CachalotContext, android.view.ViewGroup):void");
    }
}
