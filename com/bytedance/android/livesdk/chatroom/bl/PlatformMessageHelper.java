package com.bytedance.android.livesdk.chatroom.bl;

import X.AbstractC1602990rhu;
import X.C07F3;
import X.C21203317rY;
import X.C2285081EPn;
import X.C2536209q1;
import X.InterfaceC1546505um;
import X.InterfaceC2285071EPm;
import Y.AObjectS184S0100000_49;
import Y.ARunnableS76S0300000_3;
import Y.ARunnableS97S0300000_49;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class PlatformMessageHelper {
    public static final /* synthetic */ PlatformMessageHelper[] $VALUES;
    public static int DELAY_FOR_BLOCK_MESSAGE;
    public static int DELAY_FOR_FOLLOW_MESSAGE;
    public static final PlatformMessageHelper INSTANCE;
    public C2285081EPn bigGiftPlayStateEvent;
    public Runnable followGuideRunnable;
    public Handler mainHandler;
    public Queue<AbstractC1602990rhu> sMessageQueue;
    public List<InterfaceC1546505um> mMessageCallbackList = new ArrayList();
    public boolean sIsBusy = false;
    public boolean sIsRunning = false;
    public Map<String, InterfaceC2285071EPm> followGuideBarriers = new HashMap();

    public void onMessageFinish() {
        this.sIsBusy = false;
        LJ();
    }

    public static PlatformMessageHelper[] values() {
        return (PlatformMessageHelper[]) $VALUES.clone();
    }

    static {
        PlatformMessageHelper platformMessageHelper = new PlatformMessageHelper();
        INSTANCE = platformMessageHelper;
        $VALUES = new PlatformMessageHelper[]{platformMessageHelper};
        DELAY_FOR_BLOCK_MESSAGE = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        DELAY_FOR_FOLLOW_MESSAGE = LivePhotoEditExperiments.DEFAULT;
    }

    public void resume() {
        if (C21203317rY.LIZ.getValue().booleanValue()) {
            onMessageFinish();
        }
    }

    public void stop() {
        this.mMessageCallbackList.clear();
        this.sMessageQueue = null;
        this.sIsRunning = false;
        this.sIsBusy = false;
        Handler handler = this.mainHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        this.mainHandler = null;
        this.followGuideRunnable = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r4 = this;
            java.util.Queue<X.0rhu> r0 = r4.sMessageQueue
            if (r0 == 0) goto L6b
            int r0 = r0.size()
            r3 = 1
            if (r0 < r3) goto L6b
            java.util.List<X.05um> r0 = r4.mMessageCallbackList
            int r0 = r0.size()
            if (r0 == 0) goto L6b
            boolean r0 = r4.sIsRunning
            if (r0 == 0) goto L6b
            java.util.Queue<X.0rhu> r0 = r4.sMessageQueue
            java.lang.Object r2 = r0.poll()
            X.0rhu r2 = (X.AbstractC1602990rhu) r2
            boolean r0 = r2 instanceof X.C1924207Yv
            if (r0 == 0) goto L4f
            r0 = r2
            X.07Yv r0 = (X.C1924207Yv) r0
            boolean r0 = r0.b
            if (r0 == 0) goto L4f
            r1 = 1
        L2b:
            boolean r0 = r4.sIsBusy
            if (r0 != 0) goto L4c
            X.17rY r0 = X.C21203317rY.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L51
            X.06qT r0 = X.C1774606qT.LIZIZ()
            r0.getClass()
            boolean r0 = X.C1774606qT.LIZJ()
            r0 = r0 ^ 1
            if (r0 != 0) goto L51
        L4c:
            if (r1 != 0) goto L51
            return
        L4f:
            r1 = 0
            goto L2b
        L51:
            r4.sIsBusy = r3
            java.util.List<X.05um> r0 = r4.mMessageCallbackList
            java.util.Iterator r1 = r0.iterator()
        L59:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r1.next()
            X.05um r0 = (X.InterfaceC1546505um) r0
            if (r0 == 0) goto L59
            r0.onPlatformMessage(r2)
            goto L59
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper.LJ():void");
    }

    public static /* synthetic */ boolean LIZIZ(PlatformMessageHelper platformMessageHelper) {
        C2285081EPn c2285081EPn = platformMessageHelper.bigGiftPlayStateEvent;
        if (c2285081EPn != null && !c2285081EPn.LIZ) {
            return false;
        }
        return true;
    }

    public static PlatformMessageHelper valueOf(String str) {
        return (PlatformMessageHelper) Enum.valueOf(PlatformMessageHelper.class, str);
    }

    public void addMessageCallback(InterfaceC1546505um interfaceC1546505um) {
        if (interfaceC1546505um != null && !this.mMessageCallbackList.contains(interfaceC1546505um)) {
            this.mMessageCallbackList.add(interfaceC1546505um);
        }
    }

    public static boolean LIZLLL(Room room) {
        if (room == null) {
            return false;
        }
        long followStatus = room.getOwner().getFollowInfo().getFollowStatus();
        if (followStatus != 1 && followStatus != 2) {
            return false;
        }
        return true;
    }

    public void add(AbstractC1602990rhu abstractC1602990rhu) {
        Queue<AbstractC1602990rhu> queue;
        if (this.sIsRunning && abstractC1602990rhu != null && (queue = this.sMessageQueue) != null) {
            queue.offer(abstractC1602990rhu);
            LJ();
        }
    }

    public void start(InterfaceC1546505um interfaceC1546505um) {
        this.mMessageCallbackList.add(interfaceC1546505um);
        this.sMessageQueue = new ArrayDeque();
        this.sIsRunning = true;
        this.sIsBusy = false;
        C07F3.LIZLLL().LIZ.observeForever(new AObjectS184S0100000_49(this, 2));
    }

    public void setFollowGuideBarrier(String str, InterfaceC2285071EPm interfaceC2285071EPm) {
        this.followGuideBarriers.put(str, interfaceC2285071EPm);
    }

    public void addFollowGuideMessage(Room room, AbstractC1602990rhu abstractC1602990rhu) {
        if (!(abstractC1602990rhu instanceof C2536209q1)) {
            return;
        }
        if (LIZLLL(room)) {
            Handler handler = this.mainHandler;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
            this.followGuideRunnable = null;
            onMessageFinish();
            return;
        }
        C2536209q1 c2536209q1 = (C2536209q1) abstractC1602990rhu;
        if (this.sIsRunning && this.sMessageQueue != null) {
            if (this.mainHandler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlatformMessageHelper_addFollowGuideMessage_mainHandler");
                this.mainHandler = transmitHandler;
            }
            if (this.followGuideRunnable == null) {
                this.followGuideRunnable = new ARunnableS97S0300000_49(this, room, c2536209q1, 3);
            }
            for (InterfaceC2285071EPm interfaceC2285071EPm : this.followGuideBarriers.values()) {
                if (interfaceC2285071EPm != null && !interfaceC2285071EPm.LIZ()) {
                    this.mainHandler.postDelayed(new ARunnableS76S0300000_3(this, abstractC1602990rhu, room, 6), DELAY_FOR_BLOCK_MESSAGE);
                    return;
                }
            }
            this.mainHandler.postDelayed(this.followGuideRunnable, DELAY_FOR_FOLLOW_MESSAGE);
        }
    }

    public static /* synthetic */ void LIZJ(PlatformMessageHelper platformMessageHelper, Room room, C2536209q1 c2536209q1) {
        platformMessageHelper.getClass();
        if (!LIZLLL(room)) {
            platformMessageHelper.add(c2536209q1);
        }
        platformMessageHelper.followGuideRunnable = null;
    }

    public void setBigGiftPlayStateEvent(boolean z, boolean z2, EffectMessage effectMessage) {
        if (this.bigGiftPlayStateEvent == null) {
            this.bigGiftPlayStateEvent = new C2285081EPn(z2);
        }
        this.bigGiftPlayStateEvent.getClass();
        this.bigGiftPlayStateEvent.LIZ = z2;
        setFollowGuideBarrier("BigGiftPlay", new InterfaceC2285071EPm() { // from class: X.1EPl
            @Override // X.InterfaceC2285071EPm
            public final boolean LIZ() {
                return PlatformMessageHelper.LIZIZ(this.LIZ);
            }
        });
    }
}
