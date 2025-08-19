package com.bytedance.android.live.messagewindow.service;

import X.AbstractC1625090sHY;
import X.C06NX;
import X.C07YQ;
import X.C1616760s47;
import X.C1623590sF8;
import X.C1623620sFB;
import X.C1624930sHI;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623990sFm;
import X.InterfaceC1625280sHr;
import X.InterfaceC1625470sIA;
import com.bytedance.android.live.messagewindow.framework.list.CardRecordManager;
import com.bytedance.android.live.messagewindow.framework.manager.AbsWindowManager;
import com.bytedance.android.live.messagewindow.framework.schedule.CardActionScheduler;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PlatformCardService implements IPlatformCardService {
    @Override // com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService
    public InterfaceC1623900sFd cardMonitor() {
        return C07YQ.LIZ;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService
    public C06NX newCardBuilder() {
        return new C1624930sHI();
    }

    public PlatformCardService() {
        ServiceManager.registerService(IPlatformCardService.class, this);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService
    public InterfaceC1623990sFm newCardManager(final InterfaceC1625280sHr msgWindowCtx) {
        Intrinsics.checkNotNullParameter(msgWindowCtx, "msgWindowCtx");
        return new AbsWindowManager(msgWindowCtx) { // from class: X.0sI2
            public final InterfaceC1625280sHr b;

            @Override // com.bytedance.android.live.messagewindow.framework.manager.AbsWindowManager
            public final InterfaceC1625280sHr Zk1() {
                return this.b;
            }

            {
                Intrinsics.checkNotNullParameter(msgWindowCtx, "msgWindowCtx");
                this.b = msgWindowCtx;
            }

            @Override // com.bytedance.android.live.messagewindow.framework.manager.AbsWindowManager
            public final boolean al1(AbstractC1625090sHY msgWindow) {
                Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
                boolean zAl1 = super.al1(msgWindow);
                InterfaceC1623900sFd interfaceC1623900sFdMonitor = this.b.monitor();
                if (zAl1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("card of [");
                    sb.append(msgWindow.b);
                    sb.append("] wanna dismiss but intercepted, it is not in the records");
                    String strRelease = StringBuilderCache.release(sb);
                    if (interfaceC1623900sFdMonitor != null) {
                        CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                        cardAlogParamsBuilder.LIZJ(strRelease);
                        interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                    }
                    C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_manager_intercept_dismiss_card");
                    c07yyLIZIZ.LIZ(msgWindow.b);
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ != null) {
                        interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                    }
                } else {
                    C07YY c07yyLIZIZ2 = C1623960sFj.LIZIZ("card_manager_request_dismiss_card");
                    c07yyLIZIZ2.LIZ(msgWindow.b);
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ2 != null) {
                        interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ2));
                        return zAl1;
                    }
                }
                return zAl1;
            }

            @Override // com.bytedance.android.live.messagewindow.framework.manager.AbsWindowManager
            public final boolean bl1(InterfaceC1625070sHW msgWindow) {
                AbstractC1625090sHY abstractC1625090sHY;
                Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
                boolean zBl1 = super.bl1(msgWindow);
                InterfaceC1623900sFd interfaceC1623900sFdMonitor = this.b.monitor();
                if (zBl1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("card of [");
                    sb.append(msgWindow.getIdentity());
                    sb.append("] wanna show but intercepted, it is already showing");
                    String strRelease = StringBuilderCache.release(sb);
                    if (interfaceC1623900sFdMonitor != null) {
                        CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                        cardAlogParamsBuilder.LIZJ(strRelease);
                        interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                    }
                    C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_manager_intercept_show_card");
                    c07yyLIZIZ.LIZ(msgWindow.getIdentity());
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ != null) {
                        interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                    }
                    if ((msgWindow instanceof AbstractC1625090sHY) && (abstractC1625090sHY = (AbstractC1625090sHY) msgWindow) != null) {
                        abstractC1625090sHY.LJIIZILJ(new AbstractC1625410sI4() { // from class: X.0sI3
                        });
                    }
                } else {
                    C07YY c07yyLIZIZ2 = C1623960sFj.LIZIZ("card_manager_request_show_card");
                    c07yyLIZIZ2.LIZ(msgWindow.getIdentity());
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ2 != null) {
                        interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ2));
                        return zBl1;
                    }
                }
                return zBl1;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService
    public InterfaceC1625470sIA newCardScheduler(InterfaceC1625280sHr msgWindowCtx) {
        Intrinsics.checkNotNullParameter(msgWindowCtx, "msgWindowCtx");
        return new CardActionScheduler(msgWindowCtx);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService
    public InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> newRecordManager(C1616760s47<C1623590sF8> recordState) {
        Intrinsics.checkNotNullParameter(recordState, "recordState");
        return new CardRecordManager(recordState);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[PHI: r2
      0x001c: PHI (r2v2 X.0sHb) = (r2v0 X.0sHb), (r2v3 X.0sHb) binds: [B:7:0x001a, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC1625120sHb newCardAbilityImpl(X.AbstractC1625090sHY r4) {
        /*
            r3 = this;
            java.lang.String r0 = "cardWindow"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Class<com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService> r0 = com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService r1 = (com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService) r1
            if (r1 == 0) goto L15
            X.0sHb r2 = r1.cardAbilityImpl(r4)
            if (r2 != 0) goto L1c
        L15:
            com.bytedance.android.live.messagewindow.framework.ability.CardAbilityPlatformImpl r2 = new com.bytedance.android.live.messagewindow.framework.ability.CardAbilityPlatformImpl
            r2.<init>(r4)
            if (r1 == 0) goto L31
        L1c:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.getDataCenter()
            X.0sHr r0 = r1.middlewareCardCtx(r0)
            if (r0 == 0) goto L31
            X.0rPs r1 = r0.getRoomContext()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.getDataCenter()
            r2.LJIILIIL(r1, r0)
        L31:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.messagewindow.service.PlatformCardService.newCardAbilityImpl(X.0sHY):X.0sHb");
    }
}
