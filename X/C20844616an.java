package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ShoppingAIGuideAggrFragment;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.SessionScene;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.FeedbackOpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OpType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20844616an extends AbstractC20844716ao {
    public static final C20844616an LJIIIZ = new C20844616an();

    @Override // X.AbstractC20844716ao
    public final InterfaceC2325191FtC LIZJ() {
        throw new IllegalArgumentException("AggrAgent 不支持getSystemMsgMiddlewareFactory");
    }

    public C20844616an() {
        super("search_helper", "", "", "", OpType.DEFAULT, FeedbackOpType.DEFAULT, "", SessionScene.DEFAULT);
    }

    @Override // X.AbstractC20844716ao
    public final InterfaceC20739115ys LIZ(ECShoppingGuideFragmentParams params, InterfaceC2326571FvQ ability) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ability, "ability");
        ShoppingAIGuideAggrFragment shoppingAIGuideAggrFragment = new ShoppingAIGuideAggrFragment();
        shoppingAIGuideAggrFragment.e = true;
        params.setShowSwitchBtn(true);
        shoppingAIGuideAggrFragment.d = ability;
        shoppingAIGuideAggrFragment.c = params;
        return shoppingAIGuideAggrFragment;
    }

    @Override // X.AbstractC20844716ao
    public final InterfaceC2325711Fu2 LIZIZ(String str, OpType opType, String str2, Context context) {
        Intrinsics.checkNotNullParameter(opType, "opType");
        throw new IllegalArgumentException("AggrAgent createNetApi");
    }
}
