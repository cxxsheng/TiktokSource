package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.C0BVB;
import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C294320BYt;
import X.C297810Bf6;
import X.C306630BtK;
import X.C307660Buz;
import X.C308510BwM;
import X.C309430Bxq;
import X.InterfaceC306620BtJ;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AdjustGuestPositionFunctionPanel extends BaseLiveDialog implements View.OnClickListener {
    public TextView hintText;
    public TextView mAdjustGuestPosition;
    public TextView mAdjustTeamFight;
    public TextView mCancel;
    public int mHintPosition;
    public boolean mIsEnlarged;
    public final IRoom mRoom;
    public TextView mSetPositionName;
    public final int mTargetPosition;
    public boolean mTargetPositionIsAnchor;
    public int targetCamp;
    public int updateType;
    public final String userId;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final int getTargetCamp() {
        return this.targetCamp;
    }

    public final int getUpdateType() {
        return this.updateType;
    }

    private final boolean notEqualRoom() {
        if (!C309430Bxq.LJJIJIL() || C309430Bxq.LJIIZILJ()) {
            if (C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(this.mRoom)) {
                return true;
            }
            return false;
        }
        return true;
    }

    private final void setTeamFightStatus() {
        int iLIZIZ;
        int i;
        String strLJJIII;
        String str = this.userId;
        if (str != null) {
            iLIZIZ = C308510BwM.LIZJ(str);
        } else {
            iLIZIZ = C308510BwM.LIZIZ(this.mTargetPosition);
        }
        int i2 = 2;
        if (iLIZIZ == 1) {
            i = 2;
        } else {
            i = 1;
        }
        this.targetCamp = i;
        if (this.userId != null) {
            i2 = 1;
        }
        this.updateType = i2;
        TextView textView = this.mAdjustTeamFight;
        if (textView != null) {
            if (iLIZIZ == 1) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119362);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119363);
            }
            textView.setText(strLJJIII);
        }
    }

    private final void showAdjustGuestPositionPanel() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            int iIntValue = numLJI.intValue();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdjustGuestPositionDialog(context, C309430Bxq.LJ(), iIntValue, this.mRoom, this.mTargetPosition));
            dismiss();
        }
    }

    private final void initViews() {
        Integer numLJI;
        int i;
        int iIntValue;
        boolean z;
        TextView textView;
        this.mSetPositionName = (TextView) findViewById(R.id.xv9);
        this.mAdjustGuestPosition = (TextView) findViewById(R.id._7f_res_0x7f0a058e);
        this.mAdjustTeamFight = (TextView) findViewById(R.id._7j_res_0x7f0a0592);
        this.mCancel = (TextView) findViewById(R.id.b5b);
        this.hintText = (TextView) findViewById(R.id.hint);
        Integer numLJI2 = C309430Bxq.LJI();
        if ((numLJI2 != null && numLJI2.intValue() == 28) || ((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 30)) {
            TextView textView2 = this.mSetPositionName;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View viewFindViewById = findViewById(R.id.ot6);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
        TextView textView3 = this.mSetPositionName;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        }
        TextView textView4 = this.mAdjustGuestPosition;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, this);
        }
        TextView textView5 = this.mAdjustTeamFight;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        }
        TextView textView6 = this.mCancel;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, this);
        }
        if (notEqualRoom()) {
            this.mHintPosition++;
        }
        if (C309430Bxq.LJJIJIL() && !C309430Bxq.LJIIZILJ()) {
            i = this.mHintPosition;
        } else {
            i = this.mHintPosition + 1;
        }
        TextView textView7 = this.hintText;
        if (textView7 != null) {
            textView7.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a0e3, String.valueOf(i)));
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.LJIIJ(IInteractService.class);
        Integer numLJI3 = C309430Bxq.LJI();
        if (numLJI3 != null) {
            iIntValue = numLJI3.intValue();
        } else {
            iIntValue = 0;
        }
        if (iInteractService.isVoiceMultiEnlargeSeat(iIntValue, this.mHintPosition) && (textView = this.hintText) != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0e2));
        }
        if (!C307660Buz.LIZLLL() && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().supportAdminEditMicName()) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.xv9));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ot6));
        }
        Integer numLJI4 = C309430Bxq.LJI();
        if (numLJI4 != null && numLJI4.intValue() == 28) {
            z = true;
        } else {
            z = false;
        }
        if (!C297810Bf6.LJ() && ((!this.mIsEnlarged || z) && !C297810Bf6.LIZIZ(this.mTargetPosition) && !C0BVB.LIZ())) {
            if (this.mTargetPositionIsAnchor && C297810Bf6.LIZ()) {
                IRoom iRoom = this.mRoom;
                if (iRoom != null && iRoom.isLiveTypeAudio()) {
                    if (C0Q6W.LIZJ() && C297810Bf6.LJII()) {
                        TextView textView8 = this.mAdjustGuestPosition;
                        if (textView8 != null) {
                            textView8.setVisibility(0);
                        }
                    } else {
                        TextView textView9 = this.mAdjustGuestPosition;
                        if (textView9 != null) {
                            textView9.setVisibility(8);
                        }
                    }
                } else if (C297810Bf6.LIZJ()) {
                    TextView textView10 = this.mAdjustGuestPosition;
                    if (textView10 != null) {
                        textView10.setVisibility(8);
                    }
                } else {
                    TextView textView11 = this.mAdjustGuestPosition;
                    if (textView11 != null) {
                        textView11.setVisibility(0);
                    }
                }
            } else if (C309430Bxq.LJJJJLI() && this.mTargetPositionIsAnchor) {
                TextView textView12 = this.mAdjustGuestPosition;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
            } else {
                TextView textView13 = this.mAdjustGuestPosition;
                if (textView13 != null) {
                    textView13.setVisibility(0);
                }
            }
        } else {
            TextView textView14 = this.mAdjustGuestPosition;
            if (textView14 != null) {
                textView14.setVisibility(8);
            }
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJ()) {
            String ownerUserIdString = null;
            if (C308510BwM.LJI(null)) {
                String str = this.userId;
                if (str == null || C308510BwM.LIZJ(str) == -1) {
                    String strLJJJJZI = C309430Bxq.LJJJJZI();
                    IRoom iRoom2 = this.mRoom;
                    if (iRoom2 != null) {
                        ownerUserIdString = iRoom2.getOwnerUserIdString();
                    }
                    if (!Intrinsics.areEqual(strLJJJJZI, ownerUserIdString) || C308510BwM.LIZJ(C309430Bxq.LJJJJZI()) == -1) {
                        return;
                    }
                }
                View viewFindViewById2 = findViewById(R.id._7j_res_0x7f0a0592);
                if (viewFindViewById2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById2);
                }
                View viewFindViewById3 = findViewById(R.id.os9);
                if (viewFindViewById3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById3);
                }
            }
        }
    }

    public final void setTargetCamp(int i) {
        this.targetCamp = i;
    }

    public final void setUpdateType(int i) {
        this.updateType = i;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3909, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
        setTeamFightStatus();
    }

    public void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel__onClick$___twin___(View view) {
        Integer numValueOf;
        boolean zLJJJJLI = C309430Bxq.LJJJJLI();
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.xv9) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(context, this.mTargetPosition, this.mRoom, "", true, true));
                dismiss();
                C294320BYt.LIZ("name", true, true, zLJJJJLI, this.mTargetPosition);
                return;
            }
            if (numValueOf.intValue() == R.id._7f_res_0x7f0a058e) {
                showAdjustGuestPositionPanel();
                C294320BYt.LIZ("order", true, true, zLJJJJLI, this.mTargetPosition);
                return;
            }
            if (numValueOf.intValue() == R.id._7j_res_0x7f0a0592) {
                TeamFightContext.j.getClass();
                if (C306630BtK.LJ()) {
                    InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
                    if (interfaceC306620BtJLIZLLL != null) {
                        interfaceC306620BtJLIZLLL.updateTeamFightCamp(this.updateType, this.targetCamp, this.mTargetPosition, this.userId);
                    }
                } else {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119364));
                }
                dismiss();
                return;
            }
            if (numValueOf.intValue() != R.id.b5b) {
                return;
            }
            dismiss();
        }
    }

    public static void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AdjustGuestPositionFunctionPanel adjustGuestPositionFunctionPanel, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(adjustGuestPositionFunctionPanel, view);
        } else {
            OperateMonitor.onClick(view, adjustGuestPositionFunctionPanel.getClass().getName());
            com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(adjustGuestPositionFunctionPanel, view);
        }
    }

    public static void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AdjustGuestPositionFunctionPanel adjustGuestPositionFunctionPanel, View view) {
        String simpleName;
        adjustGuestPositionFunctionPanel.com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(adjustGuestPositionFunctionPanel.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.di.AdjustGuestPositionFunctionPanel", "com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionFunctionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustGuestPositionFunctionPanel(Context context, IRoom iRoom, int i, boolean z, boolean z2, int i2, String str) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        this.userId = str;
        this.mRoom = iRoom;
        this.mTargetPosition = i;
        this.mHintPosition = i2;
        this.mIsEnlarged = z;
        this.mTargetPositionIsAnchor = z2;
        this.targetCamp = -1;
    }
}
