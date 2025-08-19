package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.HistoryMessageFetchParams;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592070rQI extends AbstractC1589770rMa {
    @Override // X.AbstractC1589770rMa
    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public C1592070rQI(IRoom iRoom) {
        super(iRoom);
    }

    @Override // X.AbstractC1589770rMa
    public final void LIZIZ(final IMessageManager messageManager, final C1589620rML onHistoryCallBack) {
        IMessageManagerV2 iMessageManagerV2;
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(onHistoryCallBack, "onHistoryCallBack");
        ALogger.i("HISTORY_COMMENT_TAG", "start load history comment v3...");
        if (C1591610rPY.LIZJ() && (!((ArrayList) this.LIZJ).isEmpty())) {
            ArrayList arrayList = new ArrayList(this.LIZJ);
            ((ArrayList) this.LIZJ).clear();
            onHistoryCallBack.LIZ(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch history comment ");
            sb.append(arrayList.size());
            sb.append(" from preload v3 cache, hasMore:");
            sb.append(this.LIZIZ);
            ALogger.i("HISTORY_COMMENT_TAG", StringBuilderCache.release(sb));
            return;
        }
        if ((messageManager instanceof IMessageManagerV2) && (iMessageManagerV2 = (IMessageManagerV2) messageManager) != null) {
            iMessageManagerV2.fetchHistoryMessage(HistoryMessageFetchParams.Companion.loadMore(), new OnHistoryMessageListener() { // from class: X.0rQJ
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener
                public final void onFetchHistoryMessageFailed(Throwable error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    ((C1589620rML) onHistoryCallBack).LIZ(new ArrayList());
                    this.LIZIZ = false;
                    ALogger.e("HISTORY_COMMENT_TAG", "fetch history comment error");
                }

                @Override // com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener
                public final void onFetchHistoryMessageSuccess(List<? extends IMessage> messages, boolean z) {
                    Intrinsics.checkNotNullParameter(messages, "messages");
                    if (messages.isEmpty()) {
                        ((C1589620rML) onHistoryCallBack).LIZ(new ArrayList());
                    } else {
                        IMessageManager iMessageManager = messageManager;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : messages) {
                            if (!C1592040rQF.LIZ((IMessage) obj, iMessageManager)) {
                                arrayList2.add(obj);
                            }
                        }
                        List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : listReversed) {
                            if (obj2 instanceof IBaseLiveMessage) {
                                arrayList3.add(obj2);
                            }
                        }
                        ((C1589620rML) onHistoryCallBack).LIZ(arrayList3);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetch history comment ");
                        sb2.append(arrayList3.size());
                        sb2.append(", hasMore:");
                        sb2.append(z);
                        ALogger.i("HISTORY_COMMENT_TAG", StringBuilderCache.release(sb2));
                    }
                    this.LIZIZ = z;
                }
            });
        }
    }
}
