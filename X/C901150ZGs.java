package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901150ZGs {
    public static final String LIZ(AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "<this>");
        switch (C1207530hQ4.LIZ[aiContainerScene.ordinal()]) {
            case 1:
                return "main_bot";
            case 2:
                return "general_search";
            case 3:
                return "fullpage_general";
            case 4:
                return "hubble_new_feed";
            case 5:
                return "ai_chat_original_page";
            case 6:
                return "general_vision_ai";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
