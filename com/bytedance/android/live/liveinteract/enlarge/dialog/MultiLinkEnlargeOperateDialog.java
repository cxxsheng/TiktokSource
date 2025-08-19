package com.bytedance.android.live.liveinteract.enlarge.dialog;

import X.C05F3;
import X.C0C07;
import X.C1621630sBy;
import X.C289910BHu;
import X.C297630Beo;
import X.C300510BjS;
import X.C309300Bxd;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310070Bys;
import X.C313420CAf;
import X.C313810CBs;
import X.C313830CBu;
import X.InterfaceC1162204Zt;
import X.InterfaceC297550Beg;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkEnlargeOperateDialog extends CommonStandardBottomDialog {
    public static final C310070Bys Companion = new C310070Bys();
    public long currRoomId;
    public String targetUserId;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a32;
    }

    public final void updateMultiLinkEnlargeTipsClickStatus() {
        IRoom value;
        C300510BjS.d.getClass();
        if (C309300Bxd.LIZ("")) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                PluginProperty<MultiLinkEnlargeTipsConfig> pluginProperty = C0C07.LJ;
                MultiLinkEnlargeTipsConfig multiLinkEnlargeTipsConfigLIZ = pluginProperty.LIZ();
                multiLinkEnlargeTipsConfigLIZ.setHasClicked(true);
                C289910BHu.LJ(pluginProperty, multiLinkEnlargeTipsConfigLIZ);
                return;
            }
            PluginProperty<MultiLinkEnlargeTipsConfig> pluginProperty2 = C0C07.LIZLLL;
            MultiLinkEnlargeTipsConfig multiLinkEnlargeTipsConfigLIZ2 = pluginProperty2.LIZ();
            multiLinkEnlargeTipsConfigLIZ2.setHasClicked(true);
            C289910BHu.LJ(pluginProperty2, multiLinkEnlargeTipsConfigLIZ2);
        }
    }

    private final void initView() {
        IRoom value;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sl4), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 111)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.slx), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 112)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sl3), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 113)));
        int anchorManualUiLayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio() && Intrinsics.areEqual(this.targetUserId, C309430Bxq.LIZ())) {
            C300510BjS.d.getClass();
            if (C309300Bxd.LJ() == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Single.ordinal() && LinkMicUILayout.isVoiceChat1v8(anchorManualUiLayout)) {
                findViewById(R.id.sl4).setVisibility(8);
            }
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 26) {
            C300510BjS.d.getClass();
            if (C309300Bxd.LJ() == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal() && C309300Bxd.LJFF().size() == 1) {
                ((TextView) findViewById(R.id.slx)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11951d));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkEnlargeOperateDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.targetUserId = "";
    }

    public final void updateEnlargeUser(long j, String str, long j2, String str2) {
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ;
        InterfaceC309820ByT interfaceC309820ByTLIZ;
        if (C309430Bxq.LJJI()) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() != null) {
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    interfaceC309910BycLIZ.De(j, str, j2, str2, null);
                    return;
                }
                return;
            }
            InterfaceC309820ByT.LJJJJL.getClass();
            if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ = C313830CBu.LIZ()) == null) {
                return;
            }
            interfaceC309820ByTLIZ.updateMultiEnlargePosition(j, str, j2, str2);
            return;
        }
        InterfaceC297550Beg.U3.getClass();
        if (C297630Beo.LIZ() != null) {
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ == null) {
                return;
            }
            interfaceC297550BegLIZ.updateMultiEnlargePosition(j, str, j2, str2);
            return;
        }
        IVoiceChatAdminService.Companion.getClass();
        if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ = C313810CBs.LIZ()) == null) {
            return;
        }
        iVoiceChatAdminServiceLIZ.updateMultiEnlargePosition(j, str, j2, str2);
    }
}
