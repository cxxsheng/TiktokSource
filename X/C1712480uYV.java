package X;

import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712480uYV extends AbstractC1712730uYu {
    public static final C1712480uYV LIZIZ = new C1712480uYV();
    public static final HashMap<String, Message> LIZJ = new HashMap<>();

    @Override // X.AbstractC1712730uYu
    public final void LIZJ() {
        LIZJ.clear();
        super.LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1712730uYu
    public final void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        if (!(sessionInfo instanceof ThreadSessionInfo)) {
            return;
        }
        ThreadSessionInfo threadSessionInfo = (ThreadSessionInfo) sessionInfo;
        final String rootMsgId = threadSessionInfo.getRootMsgId();
        String attachedConversationId = threadSessionInfo.getAttachedConversationId();
        if (rootMsgId != null && rootMsgId.length() != 0 && attachedConversationId != null && attachedConversationId.length() != 0) {
            Long lSafeToLong = ExtKt.safeToLong(rootMsgId);
            if (lSafeToLong != null) {
                C1745320vPT.LIZ().LIZLLL(attachedConversationId, CollectionsKt__CollectionsKt.arrayListOf(Long.valueOf(lSafeToLong.longValue())), new IRequestListener<List<? extends Message>>() { // from class: X.0KqM
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Message> list) {
                        Object objFirstOrNull;
                        List<? extends Message> list2 = list;
                        if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                            String str = rootMsgId;
                            C1712480uYV.LIZIZ.getClass();
                            C1712480uYV.LIZJ.put(str, objFirstOrNull);
                        }
                    }
                });
            }
            super.LJFF(sessionInfo, preloadScene);
        }
    }
}
