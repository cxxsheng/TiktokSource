package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideFragment;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.SessionScene;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.FeedbackOpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OpType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20844716ao {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final OpType LJ;
    public final FeedbackOpType LJFF;
    public final String LJI;
    public final SessionScene LJII;

    public abstract InterfaceC2325711Fu2 LIZIZ(String str, OpType opType, String str2, Context context);

    public abstract InterfaceC2325191FtC LIZJ();

    public InterfaceC20739115ys LIZ(ECShoppingGuideFragmentParams params, InterfaceC2326571FvQ ability) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Bundle bundle = new Bundle();
        bundle.putSerializable("params", params);
        ShoppingAIGuideFragment shoppingAIGuideFragment = new ShoppingAIGuideFragment();
        shoppingAIGuideFragment.setArguments(bundle);
        shoppingAIGuideFragment.F = ability;
        return shoppingAIGuideFragment;
    }

    public AbstractC20844716ao(String agentName, String pageName, String btm, String kevaName, OpType chatOpType, FeedbackOpType feedbackOpType, String dbName, SessionScene sessionScene) {
        Intrinsics.checkNotNullParameter(agentName, "agentName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(kevaName, "kevaName");
        Intrinsics.checkNotNullParameter(chatOpType, "chatOpType");
        Intrinsics.checkNotNullParameter(feedbackOpType, "feedbackOpType");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        Intrinsics.checkNotNullParameter(sessionScene, "sessionScene");
        this.LIZ = agentName;
        this.LIZIZ = pageName;
        this.LIZJ = btm;
        this.LIZLLL = kevaName;
        this.LJ = chatOpType;
        this.LJFF = feedbackOpType;
        this.LJI = dbName;
        this.LJII = sessionScene;
    }
}
