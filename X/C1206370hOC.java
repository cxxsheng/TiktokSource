package X;

import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hOC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206370hOC {
    public static final AiContainerScene LIZ(CachalotContext cachalotContext) {
        AiContainerScene aiContainerScene;
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        C896600Yzf c896600Yzf = (C896600Yzf) cachalotContext.LIZLLL(C896600Yzf.class);
        if (c896600Yzf == null || (aiContainerScene = c896600Yzf.LIZIZ) == null) {
            return AiContainerScene.MAIN_BOT;
        }
        return aiContainerScene;
    }

    public static final AiContainerScene LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Intrinsics.areEqual(str, "ai_chat")) {
            return AiContainerScene.MAIN_BOT;
        }
        if (Intrinsics.areEqual(str, "general_search")) {
            if (NewHubbleHomePageSearchPlan.LIZ()) {
                return AiContainerScene.HUBBLE_FULL_PAGE_GENERAL;
            }
            return AiContainerScene.GENERAL;
        }
        if (Intrinsics.areEqual(str, "homepage_search_result")) {
            return AiContainerScene.HUBBLE_NEW_FEED;
        }
        if (Intrinsics.areEqual(str, "ai_chat_original_page")) {
            return AiContainerScene.AI_ORIGINAL_PAGE;
        }
        if (Intrinsics.areEqual(str, "general_vision_ai")) {
            return AiContainerScene.VISION_GENERAL_AI;
        }
        return AiContainerScene.MAIN_BOT;
    }
}
