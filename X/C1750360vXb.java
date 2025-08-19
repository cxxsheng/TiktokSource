package X;

import Y.AConsumerS121S0100000_34;
import com.bd.im.model.group.dispatch.GroupLinkInfo;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.InfoOtherScene;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S1100100_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750360vXb {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return ((Number) C531960Kmt.LIZ.LIZIZ(conversationId, GroupOwnerABConstantsKt.LJIILIIL)).intValue();
    }

    public static void LIZIZ(C1750440vXj params) {
        long conversationShortId;
        String shareLinkDesc;
        Intrinsics.checkNotNullParameter(params, "params");
        IMKevaConfig.Companion.getClass();
        GroupLinkInfo imGroupLinkInfo = C1750190vXK.LIZ().getImGroupLinkInfo(params.LIZ);
        if (imGroupLinkInfo != null && (shareLinkDesc = imGroupLinkInfo.getShareLinkDesc()) != null && shareLinkDesc.length() > 0) {
            Function1<? super GroupLinkInfo, Unit> function1 = params.LIZIZ;
            if (function1 != null) {
                function1.invoke(imGroupLinkInfo);
                return;
            }
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LIZ);
        int iLIZ = LIZ(params.LIZ);
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        String scene = InfoOtherScene.GROUP_LINK.getScene();
        long jCurrentTimeMillis = System.currentTimeMillis();
        CommonNetApiUtil.LIZ.queryInfoOtherScene(scene, conversationShortId, iLIZ).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS26S1100100_34(params, scene, jCurrentTimeMillis, 2), 86), new AConsumerS121S0100000_34(new ALambdaS26S1100100_34(params, scene, jCurrentTimeMillis, 3), 86));
    }
}
