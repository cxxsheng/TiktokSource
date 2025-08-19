package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelShowEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208220hRB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Fragment fragment, String panelType, String panelState, Map map) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        AiChatPanelShowEvent aiChatPanelShowEvent = new AiChatPanelShowEvent();
        aiChatPanelShowEvent.LJJ(map, false);
        aiChatPanelShowEvent.LJJI("panel_type", panelType);
        Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelShowEvent.LJJI("panel_state", panelState);
        Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelShowEvent.LJJI("panel_position", "text");
        Intrinsics.checkNotNull(aiChatPanelShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        aiChatPanelShowEvent.LJJIIZ(btmSDK.createReportParams("a1128.b91781.c32539", pageFinderVia));
        aiChatPanelShowEvent.post();
    }

    public static void LIZ(Map map, String panelType, String panelState, String buttonType, Fragment fragment) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        AiChatPanelClickEvent aiChatPanelClickEvent = new AiChatPanelClickEvent();
        aiChatPanelClickEvent.LJJ(map, false);
        aiChatPanelClickEvent.LJJI("panel_type", panelType);
        Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelClickEvent.LJJI("panel_state", panelState);
        Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelClickEvent.LJJI("panel_position", "text");
        Intrinsics.checkNotNull(aiChatPanelClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatPanelEvent");
        aiChatPanelClickEvent.LJJI("button_type", buttonType);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        aiChatPanelClickEvent.LJJIIZ(btmSDK.createReportParams("a1128.b91781.c32539", pageFinderVia));
        aiChatPanelClickEvent.post();
    }
}
