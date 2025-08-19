package com.bytedance.android.live.broadcastgame.xplay;

import X.C07VH;
import X.C0ACE;
import X.C1261570ipE;
import X.C1448610ngu;
import X.C1459440nyN;
import X.C1461740o25;
import X.C1464610o6i;
import X.C1465310o7q;
import X.C1465390o7y;
import X.C1466420o9d;
import X.C1466440o9f;
import X.C1466460o9h;
import X.C1579260r5d;
import X.C1621630sBy;
import X.C1951107dq;
import X.C818860VxZ;
import X.InterfaceC1466430o9e;
import X.InterfaceC1466500o9l;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.util.LruCache;
import android.widget.TextView;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.control.report.ReportPicUploader;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlDialogManager;
import com.bytedance.android.live.broadcastgame.xplay.XplayControlService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.miniplay.SupportLiveScene;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.message.model.InteractControlMessage;
import com.bytedance.android.livesdk.wrds.interact.InteractControlSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayControlService implements C07VH, Observer<KVData>, InterfaceC1466500o9l {
    public final C1464610o6i a;
    public final C1465390o7y b;
    public C1466420o9d c;
    public final C1466460o9h d;
    public InteractControlSyncData.ClientOperation e;
    public final LinkedList<Pair<String, InteractControlSyncData.ClientOperation>> f;
    public final LinkedList<Pair<String, InteractControlSyncData.ClientOperation>> g;
    public final Lazy h;
    public final OpenCertificateManager i;
    public IMessageManager j;
    public final CompositeDisposable k;
    public final C1466440o9f l;

    public final class OpenCertificateManager {

        /* loaded from: classes23.dex */
        public final class CertificateDialog extends Dialog {
            public final TextView cancelButton;
            public final TextView confirmButton;
            public final /* synthetic */ OpenCertificateManager this$0;

            public void com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog__hide$___twin___() {
                super.hide();
            }

            public void com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog__onStart$___twin___() {
                INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            }

            public void com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog__onStop$___twin___() {
                super.onStop();
            }

            @Override // android.app.Dialog
            public void hide() {
                com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
            }

            @Override // android.app.Dialog
            public void onStart() {
                com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
            }

            @Override // android.app.Dialog
            public void onStop() {
                com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
            }

            public final TextView getCancelButton() {
                return this.cancelButton;
            }

            public final TextView getConfirmButton() {
                return this.confirmButton;
            }

            public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
                if (EnableUIActionAddFeMsgSetting.enable) {
                    UIActionUtil.INSTANCE.callStartDialog(dialog);
                }
                super.onStart();
            }

            public static void com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CertificateDialog certificateDialog) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(certificateDialog, false);
                }
                certificateDialog.com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog__hide$___twin___();
            }

            public static void com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CertificateDialog certificateDialog) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(certificateDialog, true);
                }
                certificateDialog.com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog__onStart$___twin___();
            }

            public static void com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CertificateDialog certificateDialog) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(certificateDialog, false);
                }
                certificateDialog.com_bytedance_android_live_broadcastgame_xplay_XplayControlService$OpenCertificateManager$CertificateDialog__onStop$___twin___();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CertificateDialog(OpenCertificateManager openCertificateManager, Context context) {
                super(context, R.style.__res_0x7f120bfa);
                Intrinsics.checkNotNullParameter(context, "context");
                this.this$0 = openCertificateManager;
                setCancelable(false);
                setCanceledOnTouchOutside(false);
                setContentView(R.layout.__res_0x7f0d394d);
                this.cancelButton = (TextView) findViewById(R.id._1a6_res_0x7f0ab1ee);
                this.confirmButton = (TextView) findViewById(R.id._1a7_res_0x7f0ab1ef);
            }
        }
    }

    public final void LIZJ() {
        Integer num;
        String strLIZ;
        C0ACE c0ace;
        InteractControlSyncData.ClientOperation clientOperation = this.e;
        if (clientOperation != null && (num = clientOperation.b) != null && num.intValue() == 3) {
            InteractControlSyncData.ClientOperation clientOperation2 = this.e;
            if (clientOperation2 != null && (c0ace = clientOperation2.c) != null) {
                strLIZ = c0ace.LIZ();
            } else {
                strLIZ = "unknown";
            }
            LIZ(strLIZ);
        }
        LJFF();
    }

    public final void LJFF() {
        Pair<String, InteractControlSyncData.ClientOperation> pairPop;
        if ((!this.f.isEmpty()) && (pairPop = this.f.pop()) != null) {
            LIZLLL(pairPop.getFirst(), pairPop.getSecond());
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        C1466420o9d c1466420o9d = this.c;
        if (c1466420o9d != null) {
            c1466420o9d.release();
        }
        this.f.clear();
        if (!this.g.isEmpty()) {
            Iterator<Pair<String, InteractControlSyncData.ClientOperation>> it = this.g.iterator();
            while (it.hasNext()) {
                Pair<String, InteractControlSyncData.ClientOperation> next = it.next();
                LIZLLL(next.getFirst(), next.getSecond());
            }
        }
        this.g.clear();
        DataCenter dataCenter = this.a.LJIIIIZZ;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.k.dispose();
        IMessageManager iMessageManager = this.j;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this.l);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        Observable<T> observable;
        Disposable disposableSubscribe;
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) this.h.getValue();
        if (middlewareRoomContext != null) {
            C1466420o9d c1466420o9d = (C1466420o9d) C1579260r5d.LIZ(C1461740o25.LJFF(middlewareRoomContext.getRoom().getValue().getRoomId(), middlewareRoomContext), AFLambdaS328S0000000_30.get$arr$(248));
            this.c = c1466420o9d;
            WRDSSettingItem wRDSSettingItem = (WRDSSettingItem) c1466420o9d.c.LIZ(c1466420o9d, C1466420o9d.d[0]);
            if (wRDSSettingItem != null && (observable = wRDSSettingItem.LJ) != 0 && (disposableSubscribe = observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 700), 309))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.k);
            }
        }
        DataCenter dataCenter = this.a.LJIIIIZZ;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.j = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.INTERACT_OPEN_PLATFORM_CONTROL_MESSAGE.getIntType(), this.l);
        }
        DataCenter dataCenter2 = this.a.LJIIIIZZ;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_live_mode", this);
        }
        DataCenter dataCenter3 = this.a.LJIIIIZZ;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_link_state", this);
        }
    }

    public final void LIZ(String reason) {
        if (!Intrinsics.areEqual(reason, "live_scene_limit") && !Intrinsics.areEqual(reason, "anchor_close")) {
            LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
            String appId = this.a.LJII.LIZIZ;
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            ReportPicUploader.LIZJ.put(appId, new C1459440nyN(reason, "barrage"));
        }
        C1465390o7y c1465390o7y = this.b;
        if (reason.length() == 0) {
            reason = "control";
        }
        c1465390o7y.LIZ(reason);
        C1448610ngu.LIZ(PluginType.SONIC_GAME, MapsKt__MapsKt.emptyMap());
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != 872172481) {
                if (iHashCode != 1691407041 || !key.equals("data_live_mode")) {
                    return;
                }
            } else if (!key.equals("data_link_state")) {
                return;
            }
            int iLIZ = C1951107dq.LIZ();
            if (this.a.LJII.LJIIL.contains(Integer.valueOf(iLIZ))) {
                return;
            }
            if (iLIZ == SupportLiveScene.AUDIO_SINGLE_BROADCAST.getValue()) {
                LIZ("live_scene_limit");
                return;
            }
            C0ACE c0ace = new C0ACE();
            if (this.a.LIZLLL) {
                c0ace.b = 3;
                c0ace.d = C1621630sBy.LJJIII(R.string.__res_0x7f11a881);
                c0ace.a = 3;
            } else {
                c0ace.d = C1621630sBy.LJJIII(R.string.__res_0x7f11a882);
                c0ace.a = 2;
            }
            c0ace.h = "live_scene_limit";
            c0ace.f = 45;
            c0ace.c = C1621630sBy.LJJIII(R.string.__res_0x7f11a883);
            c0ace.g = C1621630sBy.LJJIII(R.string.__res_0x7f11a87f);
            InteractControlSyncData.ClientOperation clientOperation = new InteractControlSyncData.ClientOperation();
            clientOperation.c = c0ace;
            clientOperation.a = this.a.LJII.LIZIZ;
            clientOperation.b = 3;
            clientOperation.e = 1;
            LIZLLL(String.valueOf(this.a.LIZIZ), clientOperation);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0o9h] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0o9f] */
    public XplayControlService(C1464610o6i newEnv, C1465390o7y xplayTerminateService) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayTerminateService, "xplayTerminateService");
        this.a = newEnv;
        this.b = xplayTerminateService;
        final Context context = newEnv.LIZ;
        this.d = new OpenControlDialogManager(context) { // from class: X.0o9h
            @Override // com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlDialogManager
            public final void LIZ() {
                super.LIZ();
                this.LIZLLL.LIZJ();
            }

            @Override // com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlDialogManager
            public final void LIZIZ() {
                super.LIZIZ();
                this.LIZLLL.LIZJ();
            }
        };
        this.f = new LinkedList<>();
        this.g = new LinkedList<>();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 435));
        this.i = new OpenCertificateManager();
        this.k = new CompositeDisposable();
        this.l = new OnMessageListener() { // from class: X.0o9f
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                List<InteractControlSyncData.ClientOperation> list;
                if (iMessage instanceof InteractControlMessage) {
                    XplayControlService xplayControlService = this.a;
                    InteractControlMessage interactControlMessage = (InteractControlMessage) iMessage;
                    String str = interactControlMessage.a;
                    if (xplayControlService.a.LIZLLL) {
                        list = interactControlMessage.c;
                    } else {
                        list = interactControlMessage.d;
                    }
                    xplayControlService.LIZIZ(str, list);
                }
            }
        };
    }

    public final void LIZIZ(String str, List<InteractControlSyncData.ClientOperation> list) {
        if (!Intrinsics.areEqual(String.valueOf(this.a.LIZIZ), str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enqueue operationList error dataRoomId:");
            sb.append(str);
            C1465310o7q.LJI(StringBuilderCache.release(sb), "");
            return;
        }
        if (list != null) {
            for (InteractControlSyncData.ClientOperation clientOperation : list) {
                Integer num = clientOperation.e;
                if (num != null) {
                    if (num.intValue() == 1) {
                        LIZLLL(str, clientOperation);
                    } else if (num.intValue() == 2) {
                        this.g.add(TuplesKt.to(str, clientOperation));
                    }
                }
            }
        }
    }

    public final void LIZLLL(String str, InteractControlSyncData.ClientOperation clientOperation) {
        String str2;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        C0ACE c0ace;
        C0ACE c0ace2;
        String strLIZ4 = null;
        if (Intrinsics.areEqual(String.valueOf(this.a.LIZIZ), str)) {
            String str3 = this.a.LJII.LIZIZ;
            if (clientOperation != null) {
                str2 = clientOperation.a;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str3, str2) && clientOperation.b != null && clientOperation.c != null) {
                Integer num = clientOperation.e;
                if (num != null && num.intValue() == 2) {
                    clientOperation.b = 1;
                }
                InterfaceC1466430o9e interfaceC1466430o9e = this.d.LIZIZ;
                if (interfaceC1466430o9e != null && interfaceC1466430o9e.isShowing()) {
                    InteractControlSyncData.ClientOperation clientOperation2 = this.e;
                    if (clientOperation2 != null && (c0ace2 = clientOperation2.c) != null) {
                        strLIZ2 = c0ace2.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    if (Intrinsics.areEqual(strLIZ2, "live_scene_limit")) {
                        InteractControlSyncData.ClientOperation clientOperation3 = this.e;
                        if (clientOperation3 != null && (c0ace = clientOperation3.c) != null) {
                            strLIZ3 = c0ace.LIZ();
                        } else {
                            strLIZ3 = null;
                        }
                        C0ACE c0ace3 = clientOperation.c;
                        if (c0ace3 != null) {
                            strLIZ4 = c0ace3.LIZ();
                        }
                        if (Intrinsics.areEqual(strLIZ3, strLIZ4)) {
                            return;
                        }
                    }
                    this.f.add(TuplesKt.to(str, clientOperation));
                    return;
                }
                this.i.getClass();
                this.e = clientOperation;
                C0ACE c0ace4 = clientOperation.c;
                if (c0ace4 != null) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(this, c0ace4, 61));
                }
                Integer num2 = clientOperation.b;
                if (num2 != null && num2.intValue() == 2) {
                    C0ACE c0ace5 = clientOperation.c;
                    if (c0ace5 != null) {
                        strLIZ = c0ace5.LIZ();
                    } else {
                        strLIZ = "unknown";
                    }
                    LIZ(strLIZ);
                    return;
                }
                return;
            }
        }
        LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process InteractControlData error dataRoomId:");
        sb.append(str);
        sb.append(", dataAppId:");
        if (clientOperation != null) {
            strLIZ4 = clientOperation.a;
        }
        sb.append(strLIZ4);
        C1465310o7q.LJI(StringBuilderCache.release(sb), "");
    }
}
