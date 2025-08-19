package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABImRefreshOptExp;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ueB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1716000ueB implements InterfaceC534120KqN {
    public final InterfaceC1716020ueD b;
    public final AbstractC1714740uc9 c;
    public final InterfaceC534120KqN d;
    public final long e;
    public final InterfaceC534120KqN g;
    public final C1715000ucZ h;
    public final String a = getClass().getSimpleName();
    public boolean f = false;

    public void LIZ(List<Message> list) {
        throw null;
    }

    public void LIZIZ() {
        throw null;
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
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
    public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    public final void LIZJ() {
        boolean zLJIIL;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshData preload list notempty hasQueryMessage=");
        sb.append(this.f);
        IMLog.i(str, StringBuilderCache.release(sb));
        if (!this.f) {
            List<Message> listLIZLLL = this.c.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MessageLoadPresenter.refreshData.preload.v2 success, list size is ");
            sb2.append(listLIZLLL.size());
            sb2.append("isSdkOk=");
            if (!C195800iP.LIZ) {
                zLJIIL = false;
            } else {
                zLJIIL = this.c.LJIIL();
            }
            sb2.append(zLJIIL);
            IMLog.i(StringBuilderCache.release(sb2));
            onQueryMessage(listLIZLLL, 1, "MessageLoadPresenter.refreshData");
            return;
        }
        List<Message> listLIZLLL2 = this.c.LIZLLL();
        String str2 = this.a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mMessageHandle == null || hasQueryMessage, message size is ");
        sb3.append(listLIZLLL2.size());
        IMLog.i(str2, StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadFrom(String str) {
        this.b.setLoadMoreMsgFrom(str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(message);
        this.b.refresh(arrayList, 3, "MessageHandle.onDelMessage");
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(message);
        this.b.refresh(arrayList, 7, "onRecallMessage");
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
        if (list != null && !list.isEmpty()) {
            this.b.refresh(list, 4, MiPushClient.COMMAND_REGISTER);
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(message);
        this.b.refresh(arrayList, 1, "MessageHandle.onAddMessage");
        this.g.onAddMessage(i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClearMessage needNotify=");
        sb.append(z);
        IMLog.i(str2, StringBuilderCache.release(sb));
        this.b.clear();
        this.g.onClearMessage(str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
        if (z) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(message);
            this.b.refresh(arrayList, 0, "MessageHandle.onSendMessageAsyncResp");
        }
        this.d.onSendMessageAsyncResp(message, z);
        this.g.onSendMessageAsyncResp(message, z);
    }

    @Override // X.InterfaceC534120KqN
    public final void registerCallbackOnPush(String str, boolean z) {
        if (str != null) {
            C1737730vDE c1737730vDE = ImPerfMonitor.LJIJ(str).LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
                if (c1728100uxh.LJIILL == 0) {
                    c1728100uxh.LJIILJJIL = true;
                    c1728100uxh.LJIILLIIL = z;
                    c1728100uxh.LJIILL = System.currentTimeMillis();
                }
            }
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        String strRelease;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MessageHandle.onLoadNewer");
            sb.append("Success");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MessageHandle.onLoadNewer");
            sb2.append("Failed");
            strRelease = StringBuilderCache.release(sb2);
        }
        C1715990ueA c1715990ueA = (C1715990ueA) this;
        if (list == null) {
            String str = c1715990ueA.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("paging onLoadNewerInternal with null list success = ");
            sb3.append(z);
            IMLog.i(str, StringBuilderCache.release(sb3));
        } else {
            String str2 = c1715990ueA.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("paging onLoadNewerInternal with ");
            sb4.append(list.size());
            sb4.append(", success = ");
            sb4.append(z);
            IMLog.i(str2, StringBuilderCache.release(sb4));
        }
        c1715990ueA.n = strRelease;
        C1715990ueA.LIZLLL(list, z, c1715990ueA.k);
        this.g.onLoadNewer(list, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateMessage: ");
        sb.append(list);
        IMLog.i(str, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ReceiveMsgExtra receiveMsgExtra = new ReceiveMsgExtra();
        receiveMsgExtra.LIZJ = i;
        this.b.refresh(list, 6, "MessageHandle.onUpdateMessage", receiveMsgExtra);
        C20348514cy c20348514cy = C20348514cy.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("messageHandle.refresh cost=");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(" messageHandle=");
        sb2.append(this.b);
        c20348514cy.monitorMainThreadOp("MessageLoadPresenter_onUpdateMessage", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        String strRelease;
        if (((Number) ABImRefreshOptExp.LIZ.getValue()).intValue() == 1 && (list == null || list.isEmpty())) {
            IMLog.i(this.a, "onLoadOlder list is null or empty");
            return;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MessageHandle.onLoadOlder");
            sb.append("Success");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MessageHandle.onLoadOlder");
            sb2.append("Failed");
            strRelease = StringBuilderCache.release(sb2);
        }
        C1715990ueA c1715990ueA = (C1715990ueA) this;
        if (list == null) {
            String str = c1715990ueA.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("paging onLoadOlderInternal with null list success = ");
            sb3.append(z);
            IMLog.i(str, StringBuilderCache.release(sb3));
        } else {
            String str2 = c1715990ueA.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("paging onLoadOlderInternal with ");
            sb4.append(list.size());
            sb4.append(", success = ");
            sb4.append(z);
            IMLog.i(str2, StringBuilderCache.release(sb4));
        }
        c1715990ueA.f3702m = strRelease;
        C1715990ueA.LIZLLL(list, z, c1715990ueA.j);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetModifyPropertyMsg msg=");
        sb.append(message);
        IMLog.i(str, StringBuilderCache.release(sb));
        this.d.onGetModifyPropertyMsg(message, map, map2);
        this.g.onGetModifyPropertyMsg(message, map, map2);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
        this.f = true;
        C1715990ueA c1715990ueA = (C1715990ueA) this;
        if (!TextUtils.equals(str, MiPushClient.COMMAND_REGISTER)) {
            c1715990ueA.l = str;
            C1715990ueA.LIZLLL(list, true, c1715990ueA.i);
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(message);
        this.b.refresh(arrayList, 0, "MessageHandle.onSendMessage");
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> msgList, int i, ReceiveMsgExtra receiveMsgExtra) {
        C1715000ucZ c1715000ucZ = this.h;
        c1715000ucZ.getClass();
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        ((ArrayList) c1715000ucZ.LIZ).addAll(msgList);
        Iterator<Message> it = msgList.iterator();
        while (it.hasNext()) {
            it.next().toSimpleString();
        }
        receiveMsgExtra.LIZJ = i;
        this.b.refresh(msgList, 2, "MessageHandle.onGetMessage", receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN
    public final void initMsgCallbackOnPush(String str, String str2, boolean z) {
        if (TextUtils.equals(str2, "ImPreloadHelper onCreateActivity") && str != null) {
            C1737730vDE c1737730vDE = ImPerfMonitor.LJIJ(str).LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
                if (c1728100uxh.LJIJI == 0) {
                    c1728100uxh.LJIILJJIL = true;
                    c1728100uxh.LJIJJ = z;
                    c1728100uxh.LJIJI = System.currentTimeMillis();
                }
            }
        }
        if (TextUtils.equals(str2, "MessageLoadPresenter.refreshData")) {
            if (str != null) {
                C1737730vDE c1737730vDE2 = ImPerfMonitor.LJIJ(str).LIZIZ;
                if (c1737730vDE2.LIZJ > 0) {
                    C1728100uxh c1728100uxh2 = c1737730vDE2.LJIIZILJ;
                    if (c1728100uxh2.LJIIZILJ == 0) {
                        c1728100uxh2.LJIILJJIL = true;
                        c1728100uxh2.LJIJ = z;
                        c1728100uxh2.LJIIZILJ = System.currentTimeMillis();
                    }
                }
            }
            this.b.onInitMsgFromOutSidePush(z);
        }
    }

    public C1716000ueB(InterfaceC1716020ueD interfaceC1716020ueD, C1715000ucZ c1715000ucZ, AbstractC1714740uc9 abstractC1714740uc9, long j, C1714670uc2 c1714670uc2) {
        this.b = interfaceC1716020ueD;
        this.d = c1714670uc2;
        this.c = abstractC1714740uc9;
        this.e = j;
        this.g = interfaceC1716020ueD.getComponentMessageObserver();
        this.h = c1715000ucZ;
    }
}
