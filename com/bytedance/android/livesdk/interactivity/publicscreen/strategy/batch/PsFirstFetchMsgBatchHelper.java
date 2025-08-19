package com.bytedance.android.livesdk.interactivity.publicscreen.strategy.batch;

import X.AbstractC1587520rIx;
import X.AbstractC1589960rMt;
import X.C1590050rN2;
import X.C1590140rNB;
import X.C1591610rPY;
import X.InterfaceC1587830rJS;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PsMsgAggregateABUtils;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PsFirstFetchMsgBatchHelper {
    public Long LIZIZ;
    public DataCenter LIZLLL;
    public final ArrayList<Long> LIZ = new ArrayList<>();
    public int LIZJ = -1;
    public final String LJ = "PsAggregateBatchHelper";

    public static String LIZIZ(IMessage iMessage) {
        InterfaceC1587830rJS interfaceC1587830rJS;
        String content;
        RoomMessage roomMessage;
        String content2;
        IChatMessage iChatMessage;
        String chatContent;
        Intrinsics.checkNotNullParameter(iMessage, "<this>");
        if (!(iMessage instanceof IChatMessage) || (iChatMessage = (IChatMessage) iMessage) == null || (chatContent = iChatMessage.getChatContent()) == null) {
            if (!(iMessage instanceof RoomMessage) || (roomMessage = (RoomMessage) iMessage) == null || (content2 = roomMessage.getContent()) == null) {
                if (!(iMessage instanceof InterfaceC1587830rJS) || (interfaceC1587830rJS = (InterfaceC1587830rJS) iMessage) == null || (content = interfaceC1587830rJS.getContent()) == null) {
                    return String.valueOf(iMessage.getMessageMethod());
                }
                return content;
            }
            return content2;
        }
        return chatContent;
    }

    public final void LIZ(AbstractC1589960rMt updater, int i) {
        int i2;
        DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV2;
        DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV22;
        Intrinsics.checkNotNullParameter(updater, "updater");
        if (PsMsgAggregateABUtils.LIZJ(this.LIZLLL)) {
            if ((updater instanceof DynamicSpeedMessageUpdaterV2) && (dynamicSpeedMessageUpdaterV22 = (DynamicSpeedMessageUpdaterV2) updater) != null) {
                if (i == 0) {
                    RxBus.LIZJ().LIZ(new C1590050rN2());
                    dynamicSpeedMessageUpdaterV22.LIZJ();
                    return;
                }
                dynamicSpeedMessageUpdaterV22.LJIJJ = i;
                QmiHandler.removeCallbacksAndMessages2(dynamicSpeedMessageUpdaterV22.LIZIZ, null);
                dynamicSpeedMessageUpdaterV22.LIZ();
                TransmitHandler transmitHandler = dynamicSpeedMessageUpdaterV22.LIZIZ;
                BaseTimingUpdater.Companion.HandlerMessage handlerMessage = BaseTimingUpdater.Companion.HandlerMessage.UPDATE;
                transmitHandler.sendEmptyMessageDelayed(handlerMessage.ordinal(), dynamicSpeedMessageUpdaterV22.LIZIZ());
                dynamicSpeedMessageUpdaterV22.LIZIZ.sendEmptyMessageDelayed(handlerMessage.ordinal(), dynamicSpeedMessageUpdaterV22.LIZIZ());
                return;
            }
            return;
        }
        if (!PsMsgAggregateABUtils.LIZLLL(this.LIZLLL) || (i2 = this.LIZJ) < 0 || !(updater instanceof DynamicSpeedMessageUpdaterV2) || (dynamicSpeedMessageUpdaterV2 = (DynamicSpeedMessageUpdaterV2) updater) == null) {
            return;
        }
        dynamicSpeedMessageUpdaterV2.LJIL = i2 + 1;
        dynamicSpeedMessageUpdaterV2.LJIJJLI = i;
    }

    public final void LIZLLL(DataCenter dataCenter, List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (!PsMsgAggregateABUtils.LIZ(dataCenter)) {
            return;
        }
        this.LIZLLL = dataCenter;
        if (PsMsgAggregateABUtils.LIZLLL(dataCenter)) {
            this.LIZ.clear();
            ArrayList<Long> arrayList = this.LIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messages, 10));
            Iterator it = messages.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((IMessage) it.next()).getMessageId()));
            }
            arrayList.addAll(arrayList2);
        }
        ALogger.d(this.LJ, CollectionsKt___CollectionsKt.joinToString$default(messages, "\n", null, null, 0, null, new ALambdaS916S0100000_32(this, 850), 30, null));
        int i = 0;
        for (Object obj : messages) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            IMessage iMessage = (IMessage) obj;
            if (iMessage instanceof IPublicScreenMessage) {
                IPublicScreenMessage iPublicScreenMessage = (IPublicScreenMessage) iMessage;
                if (!iPublicScreenMessage.getOrInitPublicAreaCommon().isFirstAggregateHistoryMessage() || C1591610rPY.LIZ()) {
                    if (PsMsgAggregateABUtils.LIZJ(dataCenter)) {
                        iPublicScreenMessage.getOrInitPublicAreaCommon().setFirstFetchBatchMsg(true);
                    } else if (PsMsgAggregateABUtils.LIZLLL(dataCenter) && iPublicScreenMessage.getOrInitPublicAreaCommon().getBatchRefresh()) {
                        if (this.LIZIZ == null) {
                            this.LIZIZ = Long.valueOf(iMessage.getMessageId());
                            this.LIZJ = i;
                        }
                        iPublicScreenMessage.getOrInitPublicAreaCommon().setFirstFetchPartialBatchMsg(true);
                    }
                }
            }
            i = i2;
        }
    }

    public final void LIZJ(AbstractC1589960rMt updater, C1590140rNB updateInfo, int i, List<AbstractC1587520rIx<?>> messageList) {
        int iNextIndex;
        DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV2;
        DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV22;
        Intrinsics.checkNotNullParameter(updater, "updater");
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        if (updateInfo.LIZLLL) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS863S0100000_32(updater, 309));
        }
        if ((!this.LIZ.isEmpty()) && this.LIZJ >= 0 && i > 0) {
            ALogger.i(this.LJ, CollectionsKt___CollectionsKt.joinToString$default(messageList, "\n", null, null, 0, null, new ALambdaS916S0100000_32(this, 849), 30, null));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messageList, 10));
            Iterator<T> it = messageList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((AbstractC1587520rIx) it.next()).LIZIZ.getMessageId()));
            }
            ArrayList<Long> arrayList2 = this.LIZ;
            ListIterator<Long> listIterator = arrayList2.listIterator(arrayList2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (arrayList.contains(Long.valueOf(listIterator.previous().longValue()))) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(iNextIndex);
            int iIntValue = numValueOf.intValue();
            if (iIntValue != -1 && iIntValue < this.LIZJ) {
                int iIntValue2 = (this.LIZJ - numValueOf.intValue()) - 1;
                String str = this.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unconsumedPartialMsgCount:");
                sb.append(iIntValue2);
                sb.append(", firstFetchPartialBatchMsgCount:");
                sb.append(i);
                ALogger.i(str, StringBuilderCache.release(sb));
                if ((updater instanceof DynamicSpeedMessageUpdaterV2) && (dynamicSpeedMessageUpdaterV22 = (DynamicSpeedMessageUpdaterV2) updater) != null) {
                    dynamicSpeedMessageUpdaterV22.LJIL = iIntValue2;
                    dynamicSpeedMessageUpdaterV22.LJIJJLI = i;
                    return;
                }
            }
            if ((messageList instanceof Collection) && messageList.isEmpty()) {
                return;
            }
            Iterator<T> it2 = messageList.iterator();
            while (it2.hasNext()) {
                if (!((AbstractC1587520rIx) it2.next()).LJJIIJZLJL()) {
                    DataCenter dataCenter = this.LIZLLL;
                    Lazy lazy = PsMsgAggregateABUtils.LIZ;
                    if (dataCenter != null && PsMsgAggregateABUtils.LJ(dataCenter) && PsMsgAggregateABUtils.LIZIZ().LIZ()) {
                        ALogger.i(this.LJ, "上屏的消息不在首刷中，下一刷直接展示局部批量刷新的消息");
                        if ((updater instanceof DynamicSpeedMessageUpdaterV2) && (dynamicSpeedMessageUpdaterV2 = (DynamicSpeedMessageUpdaterV2) updater) != null) {
                            dynamicSpeedMessageUpdaterV2.LJIL = 0;
                            dynamicSpeedMessageUpdaterV2.LJIJJLI = i;
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }
}
