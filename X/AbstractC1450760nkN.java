package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.AutoReplySettingDialog;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;

/* renamed from: X.0nkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1450760nkN {
    public final Room a;
    public final InterfaceC1452000nmN b;
    public final FragmentActivity c;
    public AutoReplySettingDialog d;

    public abstract boolean LIZ();

    public void LIZIZ() {
    }

    public abstract boolean LIZLLL();

    public abstract void LJI();

    public abstract void LJII();

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ();

    public abstract void onEvent(LiveEvent liveEvent);

    public void LJFF() {
        AutoReplySettingDialog autoReplySettingDialog = this.d;
        if (autoReplySettingDialog != null) {
            autoReplySettingDialog.dismiss();
        }
    }

    public void LJ() {
        C1673506aA.LIZJ().LIZJ(new C078W() { // from class: X.06Pw
            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1646106Pw.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C1646106Pw c1646106Pw, View view) {
                long id;
                String simpleName;
                AbstractC1450760nkN abstractC1450760nkN = c1646106Pw.a;
                if (abstractC1450760nkN.d == null) {
                    abstractC1450760nkN.d = new AutoReplySettingDialog(c1646106Pw.a.c);
                }
                if (!c1646106Pw.a.d.isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1646106Pw.a.d);
                }
                Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
                if (currentRoom != null) {
                    id = currentRoom.getId();
                } else {
                    id = -1;
                }
                HashMap map = new HashMap();
                map.put("event_belong", "live_function");
                map.put("event_type", "show");
                map.put("event_page", "live_take_detail");
                if (id != -1) {
                    map.put("room_id", String.valueOf(id));
                }
                C2359291HGy.LIZLLL().sendLog("auto_reply_show", map, new Object[0]);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1646106Pw.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.AbsUiStrategy$ToolbarAutoReplyBehavior", "com_bytedance_android_live_broadcast_bgbroadcast_AbsUiStrategy$ToolbarAutoReplyBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }, ToolbarButton.AUTO_REPLY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1450760nkN(Room room, InterfaceC1452000nmN interfaceC1452000nmN) {
        this.a = room;
        this.b = interfaceC1452000nmN;
        if (interfaceC1452000nmN != 0) {
            this.c = (FragmentActivity) ((Fragment) interfaceC1452000nmN).getActivity();
        } else {
            this.c = null;
        }
    }
}
