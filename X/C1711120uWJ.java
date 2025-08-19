package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.readedpage.DataCenter;
import com.ss.android.ugc.aweme.im.business.readedpage.ReadStateMarkDelegate;
import com.ss.android.ugc.aweme.im.business.readedpage.ReadStateSyncDelegate;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711120uWJ extends ViewModel implements InterfaceC282500AvV, InterfaceC534120KqN, InterfaceC1714450ubg, InterfaceC1713580uaH {
    public static final /* synthetic */ int d = 0;
    public final DataCenter a;
    public final ReadStateMarkDelegate b;
    public final ReadStateSyncDelegate c;

    @Override // X.InterfaceC1714450ubg
    public final void QZ0() {
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC1714450ubg
    public final void nP() {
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

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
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
    public final void onUpdateMessage(List<Message> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC1713580uaH
    public final void uD(Message message) {
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        C1711020uW9.onCreate(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        C1711020uW9.onPause(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        C1711020uW9.onResume(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        C1711020uW9.onStart(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        C1711020uW9.onStop(this);
    }

    @Override // X.InterfaceC1713580uaH
    public final void Vp0() {
        this.b.sendEmptyMessageDelayed(1001, 1000L);
    }

    @Override // X.InterfaceC282500AvV
    public final void onDestroy() {
        this.a.getClass();
        this.a.getClass();
    }

    public C1711120uWJ() {
        DataCenter dataCenter = new DataCenter();
        this.a = dataCenter;
        new LinkedHashSet();
        ReadStateMarkDelegate readStateMarkDelegate = new ReadStateMarkDelegate(dataCenter);
        QmiHandler.setName2(readStateMarkDelegate, "ReadStateViewModel_<init>_markDelegate");
        this.b = readStateMarkDelegate;
        ReadStateSyncDelegate readStateSyncDelegate = new ReadStateSyncDelegate(dataCenter);
        QmiHandler.setName2(readStateSyncDelegate, "ReadStateViewModel_<init>_syncDelegate");
        this.c = readStateSyncDelegate;
    }

    public final void Zk1(InterfaceC1703340uJl observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.LIZ().removeObserver(observer);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0159  */
    @Override // X.InterfaceC1714450ubg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p1(java.util.List<com.bytedance.im.core.model.Message> r13) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1711120uWJ.p1(java.util.List):void");
    }

    public final void Yk1(FragmentActivity fragmentActivity, InterfaceC1703340uJl observer) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C579310Mh4.LIZJ().getClass();
        LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(fragmentActivity);
        if (lifecycleOwnerLIZLLL != null) {
            this.a.LIZ().observe(lifecycleOwnerLIZLLL, observer, true);
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra extra) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetMessage: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        ReadStateMarkDelegate readStateMarkDelegate = this.b;
        readStateMarkDelegate.s = true;
        readStateMarkDelegate.sendEmptyMessageDelayed(1001, 2000L);
        ReadStateSyncDelegate readStateSyncDelegate = this.c;
        readStateSyncDelegate.getClass();
        IMLog2.LIZ(IMModuleTag.READ_STATE, "rsd onMessageInComing", null);
        readStateSyncDelegate.r.getClass();
    }
}
