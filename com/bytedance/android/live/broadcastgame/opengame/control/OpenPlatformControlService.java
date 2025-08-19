package com.bytedance.android.live.broadcastgame.opengame.control;

import X.C0ACE;
import X.C1261570ipE;
import X.C1428370nAG;
import X.C1448610ngu;
import X.C1459440nyN;
import X.C1461740o25;
import X.C1465310o7q;
import X.C1465560o8F;
import X.C1466420o9d;
import X.C1466450o9g;
import X.C1466600o9v;
import X.C1579260r5d;
import X.C1621630sBy;
import X.C1951107dq;
import X.C267450ATk;
import X.C818860VxZ;
import X.InterfaceC1465010o7M;
import X.InterfaceC1466200o9H;
import X.InterfaceC1466430o9e;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466620o9x;
import X.InterfaceC1466690oA4;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.util.LruCache;
import android.widget.TextView;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.control.report.ReportPicUploader;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlDialogManager;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.wrds.interact.InteractControlSyncData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformControlService implements InterfaceC1466690oA4, InterfaceC1466620o9x, InterfaceC1466590o9u, Observer<KVData> {
    public final /* synthetic */ C1428370nAG a;
    public final PluginContext b;
    public final C1466420o9d c;
    public final C1466450o9g d;
    public InteractControlSyncData.ClientOperation e;
    public final LinkedList<Pair<String, InteractControlSyncData.ClientOperation>> f;
    public final LinkedList<Pair<String, InteractControlSyncData.ClientOperation>> g;
    public final Lazy h;
    public final OpenCertificateManager i;

    public final class OpenCertificateManager {
        public Disposable LIZ;
        public CertificateDialog LIZIZ;

        /* loaded from: classes23.dex */
        public final class CertificateDialog extends Dialog {
            public final TextView cancelButton;
            public final TextView confirmButton;
            public final /* synthetic */ OpenCertificateManager this$0;

            public void com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog__hide$___twin___() {
                super.hide();
            }

            public void com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog__onStart$___twin___() {
                INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            }

            public void com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog__onStop$___twin___() {
                super.onStop();
            }

            @Override // android.app.Dialog
            public void hide() {
                com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
            }

            @Override // android.app.Dialog
            public void onStart() {
                com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
            }

            @Override // android.app.Dialog
            public void onStop() {
                com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
            }

            public final TextView getCancelButton() {
                return this.cancelButton;
            }

            public final TextView getConfirmButton() {
                return this.confirmButton;
            }

            public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
                if (EnableUIActionAddFeMsgSetting.enable) {
                    UIActionUtil.INSTANCE.callStartDialog(dialog);
                }
                super.onStart();
            }

            public static void com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CertificateDialog certificateDialog) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(certificateDialog, false);
                }
                certificateDialog.com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog__hide$___twin___();
            }

            public static void com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CertificateDialog certificateDialog) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(certificateDialog, true);
                }
                certificateDialog.com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog__onStart$___twin___();
            }

            public static void com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CertificateDialog certificateDialog) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(certificateDialog, false);
                }
                certificateDialog.com_bytedance_android_live_broadcastgame_opengame_control_OpenPlatformControlService$OpenCertificateManager$CertificateDialog__onStop$___twin___();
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

        public OpenCertificateManager() {
        }
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCancel() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCreate() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelFromLockScreen() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelInternalDestroy() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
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
        LJ();
    }

    public final void LJ() {
        Pair<String, InteractControlSyncData.ClientOperation> pairPop;
        if ((!this.f.isEmpty()) && (pairPop = this.f.pop()) != null) {
            LIZLLL(pairPop.getFirst(), pairPop.getSecond());
        }
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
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
        DataCenter dataCenter = this.b.getDataCenter();
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a.LIZIZ();
    }

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        C1466420o9d c1466420o9d = this.c;
        if (c1466420o9d != null) {
            c1466420o9d.release();
        }
        this.f.clear();
        this.a.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0o9g] */
    public OpenPlatformControlService(PluginContext pluginContext) {
        Observable observableLIZ;
        Disposable disposableSubscribe;
        Observable<T> observable;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        C1428370nAG c1428370nAG = new C1428370nAG();
        this.a = c1428370nAG;
        this.b = pluginContext;
        final Context panelContext = pluginContext.getPanelContext();
        this.d = new OpenControlDialogManager(panelContext) { // from class: X.0o9g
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
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 340));
        this.h = lazy;
        this.i = new OpenCertificateManager();
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) lazy.getValue();
        if (middlewareRoomContext != null) {
            C1466420o9d c1466420o9d = (C1466420o9d) C1579260r5d.LIZ(C1461740o25.LJFF(middlewareRoomContext.getRoom().getValue().getRoomId(), middlewareRoomContext), AFLambdaS328S0000000_30.get$arr$(204));
            this.c = c1466420o9d;
            WRDSSettingItem wRDSSettingItem = (WRDSSettingItem) c1466420o9d.c.LIZ(c1466420o9d, C1466420o9d.d[0]);
            if (wRDSSettingItem != null && (observable = wRDSSettingItem.LJ) != 0 && (disposableSubscribe2 = observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 528), 237))) != null) {
                c1428370nAG.LIZ(disposableSubscribe2);
            }
        }
        InterfaceC1466200o9H messageChannel = pluginContext.getMessageChannel();
        if (messageChannel != null && (observableLIZ = messageChannel.LIZ(C267450ATk.class)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 529), 237), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(48), 237))) != null) {
            c1428370nAG.LIZ(disposableSubscribe);
        }
        DataCenter dataCenter = pluginContext.getDataCenter();
        if (dataCenter != null) {
            dataCenter.observe("data_live_mode", this);
        }
        DataCenter dataCenter2 = pluginContext.getDataCenter();
        if (dataCenter2 != null) {
            dataCenter2.observe("data_link_state", this);
        }
    }

    public final void LIZ(String reason) {
        if (!Intrinsics.areEqual(reason, "live_scene_limit") && !Intrinsics.areEqual(reason, "anchor_close")) {
            C1465310o7q.LJFF("OpenPlatformControlService", "add to black list, reason: ", reason, ", name: ", this.b.getPluginInfo().LIZIZ(this.b.isAnchor()), ", appid: ", this.b.getPluginInfo().LIZIZ);
            String gameTye = ((BootInfoService) this.b.getService(BootInfoService.class)).LJ();
            LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
            String appId = this.b.getPluginInfo().LIZIZ;
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(gameTye, "gameTye");
            ReportPicUploader.LIZJ.put(appId, new C1459440nyN(reason, gameTye));
        }
        InterfaceC1465010o7M runtime = this.b.getRuntime();
        if (reason.length() == 0) {
            reason = "control";
        }
        runtime.LIZIZ(reason);
        PluginType pluginType = this.b.getPluginType();
        if (pluginType != null) {
            C1448610ngu.LIZ(pluginType, MapsKt__MapsKt.emptyMap());
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C1466600o9v c1466600o9v;
        List<Integer> list;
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
            if (this.b.getPluginInfo().LJII == PluginType.MINI_APP) {
                return;
            }
            int iLIZ = C1951107dq.LIZ();
            C1465560o8F c1465560o8FLIZJ = ((BootInfoService) this.b.getService(BootInfoService.class)).LIZJ();
            if (c1465560o8FLIZJ == null || (c1466600o9v = c1465560o8FLIZJ.LIZIZ) == null || (list = c1466600o9v.LJ) == null || list.contains(Integer.valueOf(iLIZ))) {
                return;
            }
            C0ACE c0ace = new C0ACE();
            if (this.b.isAnchor()) {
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
            clientOperation.a = this.b.getPluginInfo().LIZIZ;
            clientOperation.b = 3;
            clientOperation.e = 1;
            LIZLLL(String.valueOf(this.b.getRoomId()), clientOperation);
        }
    }

    public final void LIZIZ(String str, List<InteractControlSyncData.ClientOperation> list) {
        if (!Intrinsics.areEqual(String.valueOf(this.b.getRoomId()), str)) {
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
        OpenCertificateManager.CertificateDialog certificateDialog;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        C0ACE c0ace;
        C0ACE c0ace2;
        String strLIZ4 = null;
        if (Intrinsics.areEqual(String.valueOf(this.b.getRoomId()), str)) {
            String str3 = this.b.getPluginInfo().LIZIZ;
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
                if ((interfaceC1466430o9e != null && interfaceC1466430o9e.isShowing()) || ((certificateDialog = this.i.LIZIZ) != null && certificateDialog.isShowing())) {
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
                this.e = clientOperation;
                C0ACE c0ace4 = clientOperation.c;
                if (c0ace4 != null) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS304S0300000_30(this, clientOperation, c0ace4, 5));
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
        LJ();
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
