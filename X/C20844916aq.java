package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.sug.SystemAIMsgMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.IGuideAINetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.SessionScene;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.FeedbackOpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20844916aq extends AbstractC20844716ao {
    public static final C20844916aq LJIIIZ = new C20844916aq();

    @Override // X.AbstractC20844716ao
    public final InterfaceC2325191FtC LIZJ() {
        return new InterfaceC2325191FtC() { // from class: X.1FuQ
            @Override // X.InterfaceC2325191FtC
            public final InterfaceC2325201FtD LIZ(ShoppingGuideViewModel shoppingGuideViewModel, Context context, Fragment fragment, HistoryMsgAIMiddleware historyOperator, InterfaceC2325711Fu2 neiApi, C2326511FvK snowFlake) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
                Intrinsics.checkNotNullParameter(neiApi, "neiApi");
                Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
                return new SystemAIMsgMiddleware(shoppingGuideViewModel, context, fragment, historyOperator, neiApi, snowFlake);
            }
        };
    }

    public C20844916aq() {
        super("ai_helper", "shopping_guide_ai_bot", "a1.b258041", "a1.b258041", OpType.GIFT, FeedbackOpType.GIFT, "commerce_llm_shopping_guide_main_ai_helper", SessionScene.GIFT);
    }

    @Override // X.AbstractC20844716ao
    public final InterfaceC2325711Fu2 LIZIZ(String str, OpType opType, String str2, Context context) {
        Intrinsics.checkNotNullParameter(opType, "opType");
        IGuideAINetAPI.LIZ.getClass();
        return C19854312fS.LIZ(str, opType, str2, context);
    }
}
