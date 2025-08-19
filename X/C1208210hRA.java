package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelShowEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208210hRA {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(InterfaceC1206070hNi interfaceC1206070hNi) {
        AiCardClientDataHolder localData;
        SearchAiQueryData searchAiQueryDataLIZ = interfaceC1206070hNi.LIZ();
        if (searchAiQueryDataLIZ != null && (localData = searchAiQueryDataLIZ.getLocalData()) != null && interfaceC1206070hNi.LJIJJ(true)) {
            if (!localData.B) {
                return "typing";
            }
            return "typing_completed";
        }
        return "history";
    }

    public static void LIZIZ(InterfaceC1206070hNi queryOperator, String buttonType, AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(queryOperator, "queryOperator");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LIZJ(queryOperator, "long_press", buttonType, aiContainerScene);
    }

    public static void LIZLLL(InterfaceC1206070hNi queryOperator, String panelType, AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(queryOperator, "queryOperator");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        SearchAiQueryData searchAiQueryDataLIZ = queryOperator.LIZ();
        if (searchAiQueryDataLIZ != null) {
            searchAiQueryDataLIZ.getLocalData();
        }
        AiChatPanelShowEvent aiChatPanelShowEvent = new AiChatPanelShowEvent();
        aiChatPanelShowEvent.LJJIJIIJI("search_result");
        aiChatPanelShowEvent.LJJI("panel_position", "query");
        Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelShowEvent.LJJI("panel_state", LIZ(queryOperator));
        Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelShowEvent.LJJI("panel_type", panelType);
        Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        if (aiContainerScene == AiContainerScene.VISION_GENERAL_AI) {
            aiChatPanelShowEvent.LJJI("page_name", "general_search_scan");
            Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        } else {
            aiChatPanelShowEvent.LJJI("page_name", "ai_chat");
            Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        }
        aiChatPanelShowEvent.post();
    }

    public static void LIZJ(InterfaceC1206070hNi interfaceC1206070hNi, String str, String str2, AiContainerScene aiContainerScene) {
        AiChatPanelClickEvent aiChatPanelClickEvent = new AiChatPanelClickEvent();
        aiChatPanelClickEvent.LJJIJIIJI("search_result");
        aiChatPanelClickEvent.LJJI("panel_position", "query");
        Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelClickEvent.LJJI("panel_state", LIZ(interfaceC1206070hNi));
        Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelClickEvent.LJJI("panel_type", str);
        Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelClickEvent.LJJI("button_type", str2);
        if (aiContainerScene == AiContainerScene.VISION_GENERAL_AI) {
            aiChatPanelClickEvent.LJJI("page_name", "general_search_scan");
            Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        } else {
            aiChatPanelClickEvent.LJJI("page_name", "ai_chat");
            Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        }
        aiChatPanelClickEvent.post();
    }
}
