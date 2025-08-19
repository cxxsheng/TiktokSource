package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0v3I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731570v3I extends IMAwemeIdBaseProvider implements InterfaceC534120KqN {
    public final String o;
    public final Message p;
    public C1731880v3n q;

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onAddMessage(int i, Message message) {
        C529980Kjh.LIZJ(this, i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
        C529980Kjh.LJI(this, message, map, map2);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
        C529980Kjh.LJIIL(this, list, i, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRecallMessage(Message message) {
        C529980Kjh.LJIILIIL(this, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onUpdateMessage(List list, int i) {
        C529980Kjh.LJIJ(this, list, i);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider, com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void unregister() {
        super.unregister();
        C1731880v3n c1731880v3n = this.q;
        if (c1731880v3n != null) {
            c1731880v3n.LJFF();
        }
        EventBusWrapper.unregister(this);
        C1720350ulC.LIZ = "";
        C1866710yZG.onEventV3("chat_video_leave");
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider, com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZIZ(long j) {
        Object next;
        C1731680v3T.LJIIIZ(this.f10640m, j, this.o);
        this.f10640m = j;
        Iterator<T> it = LJIJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Message) next).getIndex() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1720350ulC.LIZ((Message) next);
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider, com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJ(InterfaceC1731670v3S callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LJ(callback);
        C1731880v3n c1731880v3nLIZ = C1730580v1h.LIZ(7, this.o, this.l);
        c1731880v3nLIZ.LIZ(this);
        c1731880v3nLIZ.LIZIZ().addAll(this.n);
        this.q = c1731880v3nLIZ;
        C1731680v3T.LJFF(this.p);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider, com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIIJ(String uuid) {
        List<Message> listLIZIZ;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C1731880v3n c1731880v3n = this.q;
        Object obj = null;
        if (c1731880v3n == null || (listLIZIZ = c1731880v3n.LIZIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Message) next).getUuid(), uuid)) {
                obj = next;
                break;
            }
        }
        return (Message) obj;
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider
    public final void LJIJ(List<Message> cacheMessages) {
        Intrinsics.checkNotNullParameter(cacheMessages, "cacheMessages");
        if (!cacheMessages.isEmpty()) {
            C2264421DdN c2264421DdNLJIJJLI = LJIJJLI(cacheMessages, true, false);
            InterfaceC1731670v3S interfaceC1731670v3S = this.f;
            if (interfaceC1731670v3S != null) {
                interfaceC1731670v3S.onIMLoadOlderResult(c2264421DdNLJIJJLI);
                return;
            }
            return;
        }
        if (this.i) {
            this.g = 2;
            C1731880v3n c1731880v3n = this.q;
            if (c1731880v3n == null) {
                return;
            }
            c1731880v3n.LJIIIIZZ();
            return;
        }
        InterfaceC1731670v3S interfaceC1731670v3S2 = this.f;
        if (interfaceC1731670v3S2 == null) {
            return;
        }
        interfaceC1731670v3S2.onIMLoadOlderResult(LJIJJLI(null, false, false));
    }

    @Subscribe
    public final void onAwemeStatus(C1731610v3M videoStatus) {
        Intrinsics.checkNotNullParameter(videoStatus, "videoStatus");
        long j = this.f10640m;
        String conversationId = this.o;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (j == C1731680v3T.LJ(conversationId).LJFF) {
            int i = videoStatus.LIZ;
            if (i != 5) {
                if (i == 6) {
                    C1731680v3T.LJIIJJI(j, conversationId);
                    return;
                }
                return;
            }
            C1731680v3T.LJIIL(j, conversationId);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider
    public final void LJIIZILJ(List<Message> msgListFromCache) {
        Intrinsics.checkNotNullParameter(msgListFromCache, "msgListFromCache");
        boolean z = true;
        if (C775680UOd.LIZIZ) {
            if (!msgListFromCache.isEmpty()) {
                C2264421DdN c2264421DdNLJIJJLI = LJIJJLI(msgListFromCache, true, false);
                InterfaceC1731670v3S interfaceC1731670v3S = this.f;
                if (interfaceC1731670v3S != null) {
                    interfaceC1731670v3S.onIMLoadNewerResult(c2264421DdNLJIJJLI);
                    return;
                }
                return;
            }
            if (this.j) {
                this.g = 3;
                C1731880v3n c1731880v3n = this.q;
                if (c1731880v3n == null) {
                    return;
                }
                c1731880v3n.LJII();
                return;
            }
            InterfaceC1731670v3S interfaceC1731670v3S2 = this.f;
            if (interfaceC1731670v3S2 == null) {
                return;
            }
            interfaceC1731670v3S2.onIMLoadNewerResult(LJIJJLI(null, false, false));
            return;
        }
        if (!(!msgListFromCache.isEmpty()) || !(!LJIJI().isEmpty()) || this.h == ((Message) CollectionsKt___CollectionsKt.last((List) msgListFromCache)).getIndex()) {
            z = false;
        }
        C2264421DdN c2264421DdNLJIJJLI2 = LJIJJLI(msgListFromCache, z, false);
        InterfaceC1731670v3S interfaceC1731670v3S3 = this.f;
        if (interfaceC1731670v3S3 == null) {
            return;
        }
        interfaceC1731670v3S3.onIMLoadNewerResult(c2264421DdNLJIJJLI2);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        boolean z2;
        Integer numValueOf = null;
        if (this.g != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadMore: !LOAD_STATUS_LOAD_NEWER ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            sb.append(numValueOf);
            sb.append(", ");
            sb.append(LJIJI().size());
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLoadNewer: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf);
        sb2.append(", ");
        sb2.append(LJIJI().size());
        IMLog.i(StringBuilderCache.release(sb2));
        if (list != null && !list.isEmpty() && list.size() >= 7) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        List<Integer> list2 = C575280MaZ.LIZ;
        List<Message> listLIZ = C575280MaZ.LIZ(list, this.l, null);
        if (listLIZ != null && !listLIZ.isEmpty()) {
            LJIJI().addAll(listLIZ);
            this.h = ((Message) CollectionsKt___CollectionsKt.last((List) LJIJI())).getIndex();
        }
        InterfaceC1731670v3S interfaceC1731670v3S = this.f;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMLoadNewerResult(LJIJJLI(listLIZ, this.j, false));
        }
        this.g = 0;
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        boolean z2;
        Integer numValueOf = null;
        if (this.g != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadMore: !LOAD_STATUS_LOAD_OLDER ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            sb.append(numValueOf);
            sb.append(", ");
            sb.append(LJIJI().size());
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLoadMore: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf);
        sb2.append(", ");
        sb2.append(LJIJI().size());
        IMLog.i(StringBuilderCache.release(sb2));
        if (list != null && !list.isEmpty() && list.size() >= 7) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.i = z2;
        List<Integer> list2 = C575280MaZ.LIZ;
        List<Message> listReversed = CollectionsKt___CollectionsKt.reversed(C575280MaZ.LIZ(list, this.l, null));
        if (listReversed != null && !listReversed.isEmpty()) {
            LJIJI().addAll(0, listReversed);
            this.h = ((Message) CollectionsKt___CollectionsKt.last((List) LJIJI())).getIndex();
        }
        InterfaceC1731670v3S interfaceC1731670v3S = this.f;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMLoadOlderResult(LJIJJLI(listReversed, this.i, false));
        }
        this.g = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1731570v3I(FragmentActivity activity, String sessionId, Message startMessage, List<Message> originMessages, boolean z, boolean z2, int[] iArr) {
        super(startMessage, originMessages, iArr, z2, z);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(startMessage, "startMessage");
        Intrinsics.checkNotNullParameter(originMessages, "originMessages");
        this.o = sessionId;
        this.p = startMessage;
    }
}
