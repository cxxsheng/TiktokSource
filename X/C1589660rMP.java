package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessageKt;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589660rMP {
    public final AbstractC1589770rMa LIZ;
    public final int LIZIZ;

    public final void LIZIZ() {
        AbstractC1589770rMa abstractC1589770rMa = this.LIZ;
        if (!((ArrayList) abstractC1589770rMa.LIZJ).isEmpty()) {
            CollectionsKt___CollectionsJvmKt.reverse(abstractC1589770rMa.LIZJ);
        }
    }

    public C1589660rMP(AbstractC1589770rMa strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = strategy;
        this.LIZIZ = 1000;
    }

    public final void LIZ(IBaseLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        AbstractC1589770rMa abstractC1589770rMa = this.LIZ;
        abstractC1589770rMa.getClass();
        ((ArrayList) abstractC1589770rMa.LIZJ).add(message);
    }

    public final void LIZJ(List<? extends IMessage> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!C1591610rPY.LIZ()) {
            return;
        }
        AbstractC1589770rMa abstractC1589770rMa = this.LIZ;
        abstractC1589770rMa.getClass();
        if (!list.isEmpty()) {
            int i = abstractC1589770rMa.LIZ;
            for (int size = list.size() - 1; -1 < size; size--) {
                if (list.get(size) instanceof ICommonChatMessage) {
                    if (i > 0) {
                        IMessage iMessage = list.get(size);
                        Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ICommonChatMessage");
                        ICommonChatMessage iCommonChatMessage = (ICommonChatMessage) iMessage;
                        iCommonChatMessage.setFirstFetchShowMessage(true);
                        IPublicAreaCommon publicAreaCommon = IPublicScreenMessageKt.getPublicAreaCommon(iCommonChatMessage);
                        if (publicAreaCommon == null || !publicAreaCommon.isFirstAggregateHistoryMessage()) {
                            i--;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
