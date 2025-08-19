package com.bytedance.android.live.liveinteract.enlarge.dialog;

import X.C05F3;
import X.C297630Beo;
import X.C300510BjS;
import X.C309300Bxd;
import X.C309430Bxq;
import X.C310060Byr;
import X.C313420CAf;
import X.C313810CBs;
import X.C313830CBu;
import X.InterfaceC1162204Zt;
import X.InterfaceC297550Beg;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.CPositionToEnlargePosition;
import com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkEnlargeSelectEnlargePositionDialog extends CommonStandardBottomDialog {
    public static final C310060Byr Companion = new Object() { // from class: X.0Byr
    };
    public CompositeDisposable compositeDisposable;
    public long currRoomId;
    public String targetUserId;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a31;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.compositeDisposable.clear();
    }

    private final void observeEnlargeStatus() {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        Observable<EnlargeGuestInfo> observableOnValueChanged;
        Disposable disposableSubscribe;
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 117), 54))) != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
    }

    private final void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xs8), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 114)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.irn), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 115)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xj__res_0x7f0a9a0e), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 116)));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initData() {
        /*
            r7 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            if (r0 == 0) goto L40
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L40
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L1d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            boolean r0 = r0.isEnlarged()
            if (r0 == 0) goto L1d
            r3.add(r1)
            goto L1d
        L34:
            Y.AComparatorS57S0000000_3 r1 = new Y.AComparatorS57S0000000_3
            r0 = 7
            r1.<init>(r0)
            java.util.List r6 = kotlin.collections.CollectionsKt.sortedWith(r3, r1)
            if (r6 != 0) goto L45
        L40:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L45:
            int r1 = r6.size()
            r0 = 2
            if (r1 < r0) goto L8d
            r5 = 2131377227(0x7f0a3c4b, float:1.8374652E38)
            android.view.View r1 = r7.findViewById(r5)
            com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView r1 = (com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView) r1
            r4 = 0
            java.lang.Object r0 = r6.get(r4)
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            r1.E1(r0)
            android.view.View r0 = r7.findViewById(r5)
            com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView r0 = (com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView) r0
            r0.H1(r4)
            r3 = 2131401230(0x7f0a9a0e, float:1.8423336E38)
            android.view.View r2 = r7.findViewById(r3)
            com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView r2 = (com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView) r2
            r1 = 1
            java.lang.Object r0 = r6.get(r1)
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            r2.E1(r0)
            android.view.View r0 = r7.findViewById(r3)
            com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView r0 = (com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView) r0
            r0.H1(r4)
            android.view.View r0 = r7.findViewById(r5)
            com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView r0 = (com.bytedance.android.live.liveinteract.enlarge.widget.MultiEnlargeSelectView) r0
            r0.H1(r1)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.enlarge.dialog.MultiLinkEnlargeSelectEnlargePositionDialog.initData():void");
    }

    public final void sendEnlargeInvite() {
        long value;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ;
        InterfaceC309820ByT interfaceC309820ByTLIZ;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            if (((MultiEnlargeSelectView) findViewById(R.id.irn)).getSelectState()) {
                value = ((MultiEnlargeSelectView) findViewById(R.id.irn)).getSelectUserPosition();
            } else if (((MultiEnlargeSelectView) findViewById(R.id.xj__res_0x7f0a9a0e)).getSelectState()) {
                value = ((MultiEnlargeSelectView) findViewById(R.id.xj__res_0x7f0a9a0e)).getSelectUserPosition();
            } else {
                value = CPositionToEnlargePosition.Default.getValue();
            }
        } else if (((MultiEnlargeSelectView) findViewById(R.id.irn)).getSelectState()) {
            value = CPositionToEnlargePosition.Left.getValue();
        } else if (((MultiEnlargeSelectView) findViewById(R.id.xj__res_0x7f0a9a0e)).getSelectState()) {
            value = CPositionToEnlargePosition.Right.getValue();
        } else {
            value = CPositionToEnlargePosition.Default.getValue();
        }
        if (C309430Bxq.LJJI()) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() != null) {
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    interfaceC309910BycLIZ.De(this.currRoomId, this.targetUserId, value, "change", null);
                    return;
                }
                return;
            }
            InterfaceC309820ByT.LJJJJL.getClass();
            if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ = C313830CBu.LIZ()) == null) {
                return;
            }
            interfaceC309820ByTLIZ.updateMultiEnlargePosition(this.currRoomId, this.targetUserId, value, "change");
            return;
        }
        InterfaceC297550Beg.U3.getClass();
        if (C297630Beo.LIZ() != null) {
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ == null) {
                return;
            }
            interfaceC297550BegLIZ.updateMultiEnlargePosition(this.currRoomId, this.targetUserId, value, "change");
            return;
        }
        IVoiceChatAdminService.Companion.getClass();
        if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ = C313810CBs.LIZ()) == null) {
            return;
        }
        iVoiceChatAdminServiceLIZ.updateMultiEnlargePosition(this.currRoomId, this.targetUserId, value, "change");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
        observeEnlargeStatus();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkEnlargeSelectEnlargePositionDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.targetUserId = "";
        this.compositeDisposable = new CompositeDisposable();
    }
}
