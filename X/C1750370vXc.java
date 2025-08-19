package X;

import Y.AConsumerS121S0100000_34;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.InfoOtherScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.ALambdaS3S2000100_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750370vXc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String conversationId) {
        long conversationShortId;
        String scene = InfoOtherScene.CONVERSATION_SETTINGS.getScene();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C1750360vXb.LIZ(conversationId) <= 0) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "canFetchGroupLink exp not support", null);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (!ConversationExtKt.LLIIII(conversationLJII)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "canFetchGroupLink isGroupStatusValid not support", null);
            return;
        }
        if (conversationLJII != null && ConversationExtKt.LLILZ(conversationLJII)) {
            if (ConversationExtKt.LJJIIJZLJL(conversationLJII) == 0) {
                int iLIZ = C1750360vXb.LIZ(conversationId);
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(conversationId);
                if (conversationLJII2 != null) {
                    conversationShortId = conversationLJII2.getConversationShortId();
                } else {
                    conversationShortId = 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                CommonNetApiUtil.LIZ.queryInfoOtherScene(scene, conversationShortId, iLIZ).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS3S2000100_34(scene, conversationId, jCurrentTimeMillis, 0), 87), new AConsumerS121S0100000_34(new ALambdaS3S2000100_34(scene, conversationId, jCurrentTimeMillis, 1), 87));
                return;
            }
            IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "canFetchGroupLink GroupInfoPermission not support", null);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_LINK, "canFetchGroupLink isPublicGroupCategory not support", null);
    }
}
