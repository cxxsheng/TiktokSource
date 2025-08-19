package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0B8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287390B8c implements OnMessageListener {
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && iMessage.getIntType() == MessageType.COMMON_PUSH_MESSAGE.getIntType() && (iMessage instanceof LiveCommonPushMessage) && ServiceManager.getService(IMiddlewareHostAction.class) != null) {
            final LiveCommonPushMessage pushMessage = (LiveCommonPushMessage) iMessage;
            Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
            ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).showLiveCommonInnerPush(pushMessage, new C0B8Z() { // from class: X.0B8d
                @Override // X.C0B8Z
                public final void LIZ() {
                    C287410B8e.LIZ(pushMessage, "click");
                }

                @Override // X.C0B8Z
                public final void LIZIZ() {
                    C287410B8e.LIZ(pushMessage, "show");
                }
            });
        }
    }

    public final void LIZ(IMessageManager messageManager, AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        C1DGN.LIZ("room message service ready");
        if (C1611380rvR.LIZIZ()) {
            ArrayList<String> stringArrayList = roomSession.LIZIZ.getStringArrayList("live.intent.extra.DRAW_NEAR_UP_ROOM_ID_LIST");
            if (stringArrayList == null) {
                stringArrayList = new ArrayList<>();
            }
            ArrayList<String> stringArrayList2 = roomSession.LIZIZ.getStringArrayList("live.intent.extra.DRAW_NEAR_DOWN_ROOM_ID_LIST");
            if (stringArrayList2 == null) {
                stringArrayList2 = new ArrayList<>();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TextUtils.join("_", stringArrayList));
            sb.append('-');
            sb.append(TextUtils.join("_", stringArrayList2));
            String strRelease = StringBuilderCache.release(sb);
            long j = roomSession.LJIIL;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(Long.valueOf(j));
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(it.next());
                if (longOrNull != null) {
                    linkedHashSet.add(Long.valueOf(longOrNull.longValue()));
                }
            }
            Iterator<String> it2 = stringArrayList2.iterator();
            while (it2.hasNext()) {
                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(it2.next());
                if (longOrNull2 != null) {
                    linkedHashSet.add(Long.valueOf(longOrNull2.longValue()));
                }
            }
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) C280520AsJ.LIZ;
            copyOnWriteArraySet.clear();
            copyOnWriteArraySet.addAll(linkedHashSet);
            Iterator it3 = ((ConcurrentHashMap) C280520AsJ.LIZIZ).entrySet().iterator();
            while (it3.hasNext()) {
                if (!linkedHashSet.contains(((Map.Entry) it3.next()).getKey())) {
                    it3.remove();
                }
            }
            Iterator it4 = ((ConcurrentHashMap) C280520AsJ.LIZJ).entrySet().iterator();
            while (it4.hasNext()) {
                if (!linkedHashSet.contains(((Map.Entry) it4.next()).getKey())) {
                    it4.remove();
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject wrds preload params: ");
            sb2.append(strRelease);
            C1DGN.LIZ(StringBuilderCache.release(sb2));
            C1611380rvR.LJI(messageManager, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subscribe_rooms", strRelease)));
        }
        messageManager.addMessageListener(MessageType.COMMON_PUSH_MESSAGE.getIntType(), this);
    }
}
