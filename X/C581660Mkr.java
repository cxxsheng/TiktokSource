package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupPFPExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581660Mkr {
    public static final Object LIZ = new Object();
    public static final LruCache<Long, Object> LIZIZ = new LruCache<>(30);

    public static boolean LIZIZ(SessionInfo sessionInfo) {
        GroupSessionInfo groupSessionInfo;
        if (!IMGroupPFPExp.LIZ() || sessionInfo == null || !sessionInfo.isGroupChat()) {
            return false;
        }
        String groupType = null;
        if ((sessionInfo instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo) != null) {
            groupType = groupSessionInfo.getGroupType();
        }
        if (!Intrinsics.areEqual(groupType, LiveAudienceAvatarConfig.DEFAULT)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(final Message currentMessage, int i, long j) {
        String str;
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if ((i != 111 && i != 116) || (((str = currentMessage.getLocalExt().get("s:change_picture_done")) != null && Intrinsics.areEqual(str, ProfileManager.VERSION)) || LIZIZ.get(Long.valueOf(j)) != null || (conversationLJII = C1723450uqC.LIZ().LJII(currentMessage.getConversationId())) == null)) {
            return false;
        }
        C1745320vPT.LIZ().LJFF(j, conversationLJII, new IRequestListener<Message>() { // from class: X.0Mkq
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message) {
                Message message2 = message;
                if (message2 != null && CommonExtKt.LJIILIIL(message2)) {
                    Object obj = C581660Mkr.LIZ;
                    Message message3 = currentMessage;
                    message3.addLocalExt("s:change_picture_done", ProfileManager.VERSION);
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    UpdateMessageParam updateMessageParam = UpdateMessageParam.LJIIJJI;
                    CommonExtKt.LJJLIIIJ(message3, updateMessageParam);
                    if (!ImAddOrUpdateMsgOptExperiment.LIZ()) {
                        CommonExtKt.LJJLIIIJ(currentMessage, updateMessageParam);
                    }
                }
            }
        });
        return true;
    }
}
