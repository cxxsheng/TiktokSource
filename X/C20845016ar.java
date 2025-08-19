package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingGuideFragmentV2;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.SessionScene;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.IGuideNetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.FeedbackOpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20845016ar extends AbstractC20844716ao {
    public static final C20845016ar LJIIIZ = new C20845016ar();

    @Override // X.AbstractC20844716ao
    public final InterfaceC2325191FtC LIZJ() {
        return new InterfaceC2325191FtC() { // from class: X.1FuR
            @Override // X.InterfaceC2325191FtC
            public final InterfaceC2325201FtD LIZ(ShoppingGuideViewModel shoppingGuideViewModel, Context context, Fragment fragment, HistoryMsgAIMiddleware historyOperator, InterfaceC2325711Fu2 neiApi, C2326511FvK snowFlake) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
                Intrinsics.checkNotNullParameter(neiApi, "neiApi");
                Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
                return new SystemMsgMiddleware(shoppingGuideViewModel, context, fragment, historyOperator, neiApi, snowFlake);
            }
        };
    }

    public C20845016ar() {
        super("search_helper", "search_order_center_guide_bot", "a1.b797357", "a1.b797357", OpType.DEFAULT, FeedbackOpType.DEFAULT, "commerce_llm_shopping_guide_main_search_helper", SessionScene.DEFAULT);
    }

    @Override // X.AbstractC20844716ao
    public final InterfaceC20739115ys LIZ(ECShoppingGuideFragmentParams params, InterfaceC2326571FvQ ability) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Bundle bundle = new Bundle();
        bundle.putSerializable("params", params);
        ShoppingGuideFragmentV2 shoppingGuideFragmentV2 = new ShoppingGuideFragmentV2();
        shoppingGuideFragmentV2.setArguments(bundle);
        shoppingGuideFragmentV2.F = ability;
        return shoppingGuideFragmentV2;
    }

    @Override // X.AbstractC20844716ao
    public final InterfaceC2325711Fu2 LIZIZ(String str, OpType opType, String str2, Context context) {
        Intrinsics.checkNotNullParameter(opType, "opType");
        IGuideNetAPI.LIZ.getClass();
        return C20845116as.LIZ(str, opType, str2, context);
    }
}
