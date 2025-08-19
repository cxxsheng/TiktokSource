package com.bytedance.android.live.livepkaudience.rtc;

import X.C04YG;
import X.C0CLP;
import X.C0CN7;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702506eq;
import X.InterfaceC316240CLb;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestRtcLinkerWidget extends LiveWidget implements C0CN7 {
    public GuestRtcManager a;
    public Room b;
    public final CompositeDisposable c = new CompositeDisposable();
    public LinkerBattleConnectContent d;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0CN7
    public final GuestRtcManager LJLJLJ() {
        return this.a;
    }

    @Override // X.C0CN7
    public final LinkerBattleConnectContent getLinkerContentMap() {
        return this.d;
    }

    @Override // X.C0CN7
    public final InterfaceC316240CLb getLiveVideoClientFactory() {
        GuestRtcManager guestRtcManager = this.a;
        if (guestRtcManager != null) {
            return guestRtcManager.r;
        }
        return null;
    }

    @Override // X.C0CN7
    public final boolean isRtcEngineOn() {
        GuestRtcManager guestRtcManager = this.a;
        if (guestRtcManager != null) {
            return guestRtcManager.k;
        }
        return false;
    }

    @Override // X.C0CN7
    public final C0CLP createRtcData() {
        GuestRtcManager guestRtcManager = this.a;
        if (guestRtcManager != null) {
            C0CLP c0clp = new C0CLP(guestRtcManager.b, guestRtcManager.k, guestRtcManager.f5992t, guestRtcManager.c, false, guestRtcManager.d, 16);
            guestRtcManager.k = false;
            return c0clp;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r3 = this;
            super.onDestroy()
            io.reactivex.disposables.CompositeDisposable r0 = r3.c
            r0.dispose()
            com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager r2 = r3.a
            if (r2 == 0) goto L28
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L3a
            X.04NE r0 = r0.getInteractFloatWindowService()
            if (r0 == 0) goto L3a
            X.0CAZ r0 = (X.C0CAZ) r0
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L3a
        L25:
            r2.LIZJ(r0)
        L28:
            X.0BnK r0 = X.C302910BnK.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L39
            r0 = 0
            r3.widgetCallback = r0
        L39:
            return
        L3a:
            r0 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.rtc.GuestRtcLinkerWidget.onDestroy():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<Room> room;
        super.onCreate();
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        this.b = value;
        Object obj = this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ((Boolean) obj).booleanValue();
        Room room2 = this.b;
        if (room2 != null) {
            this.a = new GuestRtcManager(room2);
        }
        Pair pairLIZ = C183P.LIZ(GuestRtcLinkerWidget$onCreate$pair$1.INSTANCE);
        GuestRtcLinkerContext guestRtcLinkerContext = (GuestRtcLinkerContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) guestRtcLinkerContext.b.LIZ(guestRtcLinkerContext, GuestRtcLinkerContext.c[0])).LIZLLL(this);
        C183Q.LIZ("rtc__rev_guest_linker_service", (C1627510sLS) pairLIZ.getFirst());
        this.c.add((Disposable) pairLIZ.getSecond());
    }

    @Override // X.C0CN7
    public final void E0(LinkerBattleConnectContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.d = content;
    }

    @Override // X.C0CN7
    public final void u5(C0CLP rtcManagerData, InterfaceC316240CLb interfaceC316240CLb) {
        Intrinsics.checkNotNullParameter(rtcManagerData, "rtcManagerData");
        GuestRtcManager guestRtcManager = this.a;
        if (guestRtcManager != null) {
            guestRtcManager.r = interfaceC316240CLb;
            Client client = rtcManagerData.LIZ;
            guestRtcManager.b = client;
            guestRtcManager.c = rtcManagerData.LIZLLL;
            guestRtcManager.f5992t = rtcManagerData.LIZJ;
            guestRtcManager.k = rtcManagerData.LIZIZ;
            if (client != null) {
                client.LLJZ(guestRtcManager.q);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuestRtcManager.setClient map.size = ");
            sb.append(guestRtcManager.f5992t.size());
            sb.append(", isEngineOn = ");
            sb.append(guestRtcManager.k);
            ALogger.e("ttlive_pk", StringBuilderCache.release(sb));
            if (rtcManagerData.LIZ == null || interfaceC316240CLb == null) {
                ALogger.e("ttlive_pk", "GuestRtcManager.setClient mClient = null", new IllegalStateException());
            }
        }
    }
}
