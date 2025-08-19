package com.bytedance.android.live.broadcast.bgbroadcast.game.audiofocus;

import X.C1451070nks;
import X.C1451610nlk;
import X.C1457430nv8;
import X.C2359291HGy;
import X.InterfaceC1451230nl8;
import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audiofocus.AccessibilityController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.event.LiveAnchorAudioFocusGetEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AccessibilityController {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final C1451610nlk LIZJ;
    public final Room LIZLLL;
    public RoomCenterDialog LJ;
    public C1457430nv8 LJFF;
    public boolean LJI;
    public final TransmitHandler LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:44:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01bc  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.audiofocus.AccessibilityController.LIZIZ():void");
    }

    public static void LIZ(String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        HashMap map = new HashMap();
        map.put("action_name", actionName);
        map.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
    }

    public AccessibilityController(FragmentActivity context, Fragment fragment, C1451610nlk dialogDispatcher, Room room) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dialogDispatcher, "dialogDispatcher");
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = dialogDispatcher;
        this.LIZLLL = room;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AccessibilityController_<init>_mHandler");
        this.LJII = transmitHandler;
        LiveCore liveCore = C1451070nks.LIZ;
        InterfaceC1451230nl8 interfaceC1451230nl8 = new InterfaceC1451230nl8() { // from class: X.0nmU
            @Override // X.InterfaceC1451230nl8
            public final void LIZ() {
                this.LIZ.LJIIIZ = false;
                if (C1452080nmV.LIZ.getValue().booleanValue()) {
                    ALogger.d("AnchorVolumnOptiTAG", "onFocusLose");
                    RxBus.LIZJ().LIZ(new LiveAnchorAudioFocusGetEvent(false));
                }
                final AccessibilityController accessibilityController = this.LIZ;
                accessibilityController.LJII.post(new Runnable() { // from class: X.0nmT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AccessibilityController accessibilityController2 = accessibilityController;
                        if (!accessibilityController2.LJI && !C0HHZ.LIZ(accessibilityController2.LIZ)) {
                            accessibilityController.LIZIZ();
                        }
                    }
                });
                HashMap map = new HashMap();
                map.put("anchor_id", this.LIZ.LIZLLL.getOwnerUserIdString());
                map.put("room_id", this.LIZ.LIZLLL.getIdStr());
                C2359291HGy.LIZLLL().sendLog("livesdk_microphone_conflict", map, new Object[0]);
                C0CF8.LJJIFFI("livesdk_microphone_conflict", map);
            }

            @Override // X.InterfaceC1451230nl8
            public final void LIZIZ() {
                if (C1451190nl4.LIZ.getValue().booleanValue()) {
                    this.LIZ.LJIIIZ = true;
                    C1452940nnt.LIZIZ(MessageSource.MIC_ACCESSIBILITY);
                    C1457430nv8 c1457430nv8 = this.LIZ.LJFF;
                    if (c1457430nv8 != null) {
                        c1457430nv8.LJI(1000, null, false);
                    }
                    C1452940nnt.LIZIZ(MessageSource.MIC_NO_VOICE);
                    C1457430nv8 c1457430nv82 = this.LIZ.LJFF;
                    if (c1457430nv82 != null) {
                        c1457430nv82.LJI(1009, null, false);
                    }
                }
                if (C1452080nmV.LIZ.getValue().booleanValue()) {
                    ALogger.d("AnchorVolumnOptiTAG", "onFocusGet");
                    RxBus.LIZJ().LIZ(new LiveAnchorAudioFocusGetEvent(true));
                }
            }
        };
        if (C1451070nks.LJ) {
            ArrayList<InterfaceC1451230nl8> arrayList = C1451070nks.LJI;
            if (!arrayList.contains(interfaceC1451230nl8)) {
                arrayList.add(interfaceC1451230nl8);
            }
        }
    }
}
