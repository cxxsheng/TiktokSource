package com.bytedance.android.live.liveinteract.enlarge.dialog;

import X.C05F3;
import X.C297630Beo;
import X.C300510BjS;
import X.C309300Bxd;
import X.C309430Bxq;
import X.C310050Byq;
import X.C310080Byt;
import X.C310090Byu;
import X.C313420CAf;
import X.C313810CBs;
import X.C313830CBu;
import X.InterfaceC1162204Zt;
import X.InterfaceC297550Beg;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC310100Byv;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfoKt;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkEnlargeCancelOperateDialog extends CommonStandardBottomDialog {
    public static final C310050Byq Companion = new Object() { // from class: X.0Byq
    };
    public CompositeDisposable compositeDisposable;
    public long currRoomId;
    public String targetUserId;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a36;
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
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 110), 53))) != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void changeEnlargeForCancelSomeone() {
        C310090Byu c310090Byu = MultiLinkEnlargeSelectNewEnlargeUserDialog.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        long j = this.currRoomId;
        String targetUserId = this.targetUserId;
        c310090Byu.getClass();
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        MultiLinkEnlargeSelectNewEnlargeUserDialog multiLinkEnlargeSelectNewEnlargeUserDialog = new MultiLinkEnlargeSelectNewEnlargeUserDialog(context);
        multiLinkEnlargeSelectNewEnlargeUserDialog.currRoomId = j;
        multiLinkEnlargeSelectNewEnlargeUserDialog.targetUserId = targetUserId;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(multiLinkEnlargeSelectNewEnlargeUserDialog);
    }

    private final void initView() {
        long maxMemberExceptEnlarge;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sl4), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 106)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sl2), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 107)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sl1), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 108)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sl3), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 109)));
        Collection onlineUserList = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter().getOnlineUserList();
        Intrinsics.checkNotNullExpressionValue(onlineUserList, "getOnlineUserList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : onlineUserList) {
            if (!((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            maxMemberExceptEnlarge = value.getMaxMemberExceptEnlarge();
        } else {
            maxMemberExceptEnlarge = 0;
        }
        long j = size;
        if (j >= maxMemberExceptEnlarge) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.sl4));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.sl1));
        } else {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.sl2));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.sl1));
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 26 && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout() == 26 && j >= maxMemberExceptEnlarge) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.sl1));
        }
    }

    public final void cancelAllEnlargeUser() {
        long sourceUILayoutMaxMembers;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ;
        InterfaceC309820ByT interfaceC309820ByTLIZ;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        int size = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter().getOnlineUserList().size();
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            sourceUILayoutMaxMembers = value.getSourceUILayoutMaxMembers();
        } else {
            sourceUILayoutMaxMembers = 0;
        }
        if (size > sourceUILayoutMaxMembers) {
            C310080Byt c310080Byt = MultiLinkEnlargeSelectGuestDialog.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            long j = this.currRoomId;
            InterfaceC310100Byv interfaceC310100Byv = new InterfaceC310100Byv() { // from class: X.0Byi
                @Override // X.InterfaceC310100Byv
                public final void LIZ(List<String> selectedUserIdList, List<String> unSelectedUserIdList) {
                    IVoiceChatAdminService iVoiceChatAdminServiceLIZ2;
                    InterfaceC309820ByT interfaceC309820ByTLIZ2;
                    Intrinsics.checkNotNullParameter(selectedUserIdList, "selectedUserIdList");
                    Intrinsics.checkNotNullParameter(unSelectedUserIdList, "unSelectedUserIdList");
                    if (C309430Bxq.LJJI()) {
                        InterfaceC309910Byc.n2.getClass();
                        if (C313420CAf.LIZ() != null) {
                            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                            if (interfaceC309910BycLIZ != null) {
                                interfaceC309910BycLIZ.closeMultiEnlargePosition(this.LIZ.currRoomId, unSelectedUserIdList);
                                return;
                            }
                            return;
                        }
                        InterfaceC309820ByT.LJJJJL.getClass();
                        if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ2 = C313830CBu.LIZ()) == null) {
                            return;
                        }
                        interfaceC309820ByTLIZ2.closeMultiEnlargePosition(this.LIZ.currRoomId, unSelectedUserIdList);
                        return;
                    }
                    InterfaceC297550Beg.U3.getClass();
                    if (C297630Beo.LIZ() != null) {
                        InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                        if (interfaceC297550BegLIZ == null) {
                            return;
                        }
                        interfaceC297550BegLIZ.closeMultiEnlargePosition(this.LIZ.currRoomId, unSelectedUserIdList);
                        return;
                    }
                    IVoiceChatAdminService.Companion.getClass();
                    if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ2 = C313810CBs.LIZ()) == null) {
                        return;
                    }
                    iVoiceChatAdminServiceLIZ2.closeMultiEnlargePosition(this.LIZ.currRoomId, unSelectedUserIdList);
                }
            };
            c310080Byt.getClass();
            MultiLinkEnlargeSelectGuestDialog multiLinkEnlargeSelectGuestDialog = new MultiLinkEnlargeSelectGuestDialog(context);
            multiLinkEnlargeSelectGuestDialog.currRoomId = j;
            multiLinkEnlargeSelectGuestDialog.selectedResultListener = interfaceC310100Byv;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(multiLinkEnlargeSelectGuestDialog);
            return;
        }
        if (C309430Bxq.LJJI()) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() != null) {
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ == null) {
                    return;
                }
                interfaceC309910BycLIZ.closeMultiEnlargePosition(this.currRoomId, new ArrayList());
                return;
            }
            InterfaceC309820ByT.LJJJJL.getClass();
            if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ = C313830CBu.LIZ()) == null) {
                return;
            }
            interfaceC309820ByTLIZ.closeMultiEnlargePosition(this.currRoomId, new ArrayList());
            return;
        }
        InterfaceC297550Beg.U3.getClass();
        if (C297630Beo.LIZ() != null) {
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ == null) {
                return;
            }
            interfaceC297550BegLIZ.closeMultiEnlargePosition(this.currRoomId, new ArrayList());
            return;
        }
        IVoiceChatAdminService.Companion.getClass();
        if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ = C313810CBs.LIZ()) == null) {
            return;
        }
        iVoiceChatAdminServiceLIZ.closeMultiEnlargePosition(this.currRoomId, new ArrayList());
    }

    public final void cancelSingleEnlargeUser() {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        List<String> enlargedUserIdList;
        long maxMemberExceptEnlarge;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ;
        InterfaceC309820ByT interfaceC309820ByTLIZ;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk12;
        EnlargeGuestInfo value2;
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null && (enlargedUserIdList = EnlargeGuestInfoKt.getEnlargedUserIdList(value)) != null) {
            int size = enlargedUserIdList.size();
            if (size != 1) {
                if (size == 2) {
                    Collection onlineUserList = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter().getOnlineUserList();
                    Intrinsics.checkNotNullExpressionValue(onlineUserList, "getOnlineUserList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : onlineUserList) {
                        if (!((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                            arrayList.add(obj);
                        }
                    }
                    int size2 = arrayList.size();
                    C300510BjS.d.getClass();
                    C300510BjS c300510BjSLIZLLL2 = C309300Bxd.LIZLLL();
                    if (c300510BjSLIZLLL2 != null && (interfaceC1162204ZtZk12 = c300510BjSLIZLLL2.Zk1()) != null && (value2 = interfaceC1162204ZtZk12.getValue()) != null) {
                        maxMemberExceptEnlarge = value2.getMaxMemberExceptEnlarge();
                    } else {
                        maxMemberExceptEnlarge = 0;
                    }
                    if (size2 >= maxMemberExceptEnlarge) {
                        changeEnlargeForCancelSomeone();
                        return;
                    }
                    if (C309430Bxq.LJJI()) {
                        InterfaceC309910Byc.n2.getClass();
                        if (C313420CAf.LIZ() != null) {
                            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                            if (interfaceC309910BycLIZ != null) {
                                interfaceC309910BycLIZ.X1(this.currRoomId, this.targetUserId, false, "", null);
                                return;
                            }
                            return;
                        }
                        InterfaceC309820ByT.LJJJJL.getClass();
                        if (C313830CBu.LIZ() != null && (interfaceC309820ByTLIZ = C313830CBu.LIZ()) != null) {
                            interfaceC309820ByTLIZ.setCPosition(this.currRoomId, this.targetUserId, false, "");
                            return;
                        }
                        return;
                    }
                    InterfaceC297550Beg.U3.getClass();
                    if (C297630Beo.LIZ() != null) {
                        InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                        if (interfaceC297550BegLIZ != null) {
                            interfaceC297550BegLIZ.setCPosition(this.currRoomId, this.targetUserId, false, "");
                            return;
                        }
                        return;
                    }
                    IVoiceChatAdminService.Companion.getClass();
                    if (C313810CBs.LIZ() != null && (iVoiceChatAdminServiceLIZ = C313810CBs.LIZ()) != null) {
                        iVoiceChatAdminServiceLIZ.setCPosition(this.currRoomId, this.targetUserId, false, "");
                        return;
                    }
                    return;
                }
                return;
            }
            cancelAllEnlargeUser();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        observeEnlargeStatus();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkEnlargeCancelOperateDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.targetUserId = "";
        this.compositeDisposable = new CompositeDisposable();
    }
}
