package com.bytedance.android.live.broadcast.bgbroadcast.game.headset;

import X.C08UR;
import X.C0CF8;
import X.C1451610nlk;
import X.C1452170nme;
import X.C1452940nnt;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1457430nv8;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC438620H1t;
import X.InterfaceC637990OtW;
import Y.ACListenerS30S0300000_30;
import Y.ADListenerS714S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.headset.HeadsetController;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class HeadsetController {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final C1451610nlk LIZJ;
    public final Room LIZLLL;
    public C1457430nv8 LJ;
    public RoomCenterDialog LJFF;
    public boolean LJI;
    public final AtomicInteger LJII;
    public InterfaceC637990OtW LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final C1452170nme LJIIJ;

    public final void LIZIZ(boolean z) {
        String str;
        int i;
        if (this.LJI) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("if_inner_record", str);
        RoomCenterDialog roomCenterDialog = this.LJFF;
        int i2 = R.string.__res_0x7f119a1a;
        if (roomCenterDialog == null) {
            Context context = this.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            C1456850nuC c1456850nuC = new C1456850nuC(context, 1);
            c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a90;
            c1456850nuC.LJI(R.string.__res_0x7f11ac48);
            if (z) {
                i = R.string.__res_0x7f119a1a;
            } else {
                i = R.string.__res_0x7f119a19;
            }
            c1456850nuC.LIZIZ(i);
            c1456850nuC.LIZ.LJII = 17;
            c1456850nuC.LJIIIIZZ(C1621630sBy.LJJIII(R.string.__res_0x7f119d62), new DialogInterface.OnClickListener() { // from class: X.0nmf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    dialogInterface.dismiss();
                }
            });
            C1456860nuD c1456860nuD = c1456850nuC.LIZ;
            c1456860nuD.LJIJI = false;
            c1456860nuD.LJIJJ = false;
            RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
            Intrinsics.checkNotNullExpressionValue(roomCenterDialogLIZ, "create(...)");
            roomCenterDialogLIZ.setCenterButtonListener(new ACListenerS30S0300000_30(this, roomCenterDialogLIZ, map, 1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(roomCenterDialogLIZ, new ADListenerS714S0100000_30(this, 3));
            this.LJFF = roomCenterDialogLIZ;
        }
        this.LIZJ.Yk1(6, this.LIZIZ, new AObjectS167S0100000_30(this, 1));
        C1457430nv8 c1457430nv8 = this.LJ;
        if (c1457430nv8 != null) {
            Context context2 = this.LIZ;
            if (!z) {
                i2 = R.string.__res_0x7f119a19;
            }
            c1457430nv8.LJI(1001, context2.getString(i2), true);
        }
        this.LJI = true;
        MessageSource messageSource = MessageSource.HEAD_SET;
        String string = this.LIZ.getString(R.string.__res_0x7f119a19);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1452940nnt.LIZJ(new C08UR(messageSource, string, "知道了", AFLambdaS328S0000000_30.get$arr$(113)));
        LIZ("livesdk_earphones_suggest_show", map);
    }

    public final void LIZ(String str, HashMap<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("anchor_id", this.LIZLLL.getOwnerUserIdString());
        map2.put("room_id", this.LIZLLL.getIdStr());
        if (map != null) {
            map2.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog(str, map2, new Object[0]);
        C0CF8.LJJIFFI(str, map2);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0nme] */
    public HeadsetController(FragmentActivity context, Fragment fragment, C1451610nlk dialogDispatcher, Room room) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dialogDispatcher, "dialogDispatcher");
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = dialogDispatcher;
        this.LIZLLL = room;
        this.LJII = new AtomicInteger(0);
        this.LJIIIZ = new ALambdaS861S0100000_30(this, 82);
        this.LJIIJ = new InterfaceC438620H1t() { // from class: X.0nme
            @Override // X.InterfaceC438620H1t
            public final void LIZ() {
                ALogger.d("AnchorVolumnOptiTAG", "onHeadsetUnPlug");
                HeadsetController headsetController = this.LIZ;
                if (headsetController.LJI) {
                    headsetController.LJI = false;
                    C1457430nv8 c1457430nv8 = headsetController.LJ;
                    if (c1457430nv8 != null) {
                        c1457430nv8.LJI(1001, null, false);
                    }
                    C1452940nnt.LIZIZ(MessageSource.HEAD_SET);
                    RoomCenterDialog roomCenterDialog = headsetController.LJFF;
                    if (roomCenterDialog != null) {
                        roomCenterDialog.dismiss();
                    }
                    headsetController.LIZJ.al1(6);
                }
                HeadsetController headsetController2 = this.LIZ;
                if (headsetController2.LJIIIIZZ != null) {
                    Function0<Unit> callback = headsetController2.LJIIIZ;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (Intrinsics.areEqual(AudioPlayBackCaptureManager.LJII, callback)) {
                        AudioPlayBackCaptureManager.LJII = null;
                    }
                }
                this.LIZ.LIZ("livesdk_anchor_cancel_earphones", null);
            }

            @Override // X.InterfaceC438620H1t
            public final void LIZIZ() {
                Boolean boolValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHeadsetPlug:");
                if (this.LIZ.LJIIIIZZ != null) {
                    boolValueOf = Boolean.valueOf(AudioPlayBackCaptureManager.LIZIZ.get());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
                if (C1452080nmV.LIZ.getValue().booleanValue()) {
                    if (this.LIZ.LJIIIIZZ == null || !AudioPlayBackCaptureManager.LIZIZ.get()) {
                        HeadsetController headsetController = this.LIZ;
                        headsetController.getClass();
                        ALogger.d("AnchorVolumnOptiTAG", "showHeadsetTip");
                        if (headsetController.LJII.incrementAndGet() <= 1) {
                            HashMap<String, String> map = new HashMap<>();
                            map.put("if_inner_record", "0");
                            ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).showInnerPush(10);
                            if (!C0JUG.LIZ(headsetController.LIZIZ.getContext())) {
                                C1457430nv8 c1457430nv8 = headsetController.LJ;
                                if (c1457430nv8 != null) {
                                    c1457430nv8.LJI(1001, headsetController.LIZ.getString(R.string.__res_0x7f119a1b), true);
                                }
                                MessageSource messageSource = MessageSource.HEAD_SET;
                                String string = headsetController.LIZ.getString(R.string.__res_0x7f119a1b);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                C1452940nnt.LIZJ(new C08UR(messageSource, string, "我知道了", AFLambdaS328S0000000_30.get$arr$(114)));
                            }
                            headsetController.LIZ("livesdk_earphones_suggest_show", map);
                        }
                    }
                } else if (this.LIZ.LJIIIIZZ != null && AudioPlayBackCaptureManager.LIZIZ.get()) {
                    this.LIZ.LIZ("livesdk_check_have_sound", null);
                    HeadsetController headsetController2 = this.LIZ;
                    if (headsetController2.LJIIIIZZ != null) {
                        Function0<Unit> callback = headsetController2.LJIIIZ;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        AudioPlayBackCaptureManager.LJII = callback;
                    }
                } else {
                    this.LIZ.LIZIZ(false);
                }
                this.LIZ.LIZ("livesdk_anchor_insert_earphones", null);
            }
        };
    }
}
