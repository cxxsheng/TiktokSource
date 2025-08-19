package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomRightBanner;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionSuccess;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.model.LivePopMessage;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.shopping.live.api.pop_card.model.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624670OVi extends C15ZS implements IECWidgetType, IWidgetType, C0OX1 {
    public final InterfaceC2344371Gj2 a;
    public final C0OUN b;
    public final InterfaceC624660OVh c;
    public final C0OUA d;
    public boolean e;

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onHide() {
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onLoad() {
        this.e = true;
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onShow() {
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onUnload() {
        this.e = false;
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType
    public final IECWidgetType.ECExternalWidgetType LIZJ() {
        return IECWidgetType.ECExternalWidgetType.ECOMMERCE_POP_CARD;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.ECOMMERCE_POP_CARD;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final View getView() {
        return this.d.LJII;
    }

    @Override // X.C0OX1
    public final void load() {
        ECLiveEntranceMonitor.trace(TrackLoadSettingsAtom.TYPE, "BottomRightKMPWidget", false);
        InterfaceC624660OVh interfaceC624660OVh = this.c;
        if (interfaceC624660OVh != null) {
            interfaceC624660OVh.LIZIZ("enter_room", "");
        }
    }

    @Override // X.C0OX1
    public final void onDestroy() {
        C0OUA c0oua = this.d;
        c0oua.LJIIJJI = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0oua.LJII);
        ((C624810OVw) c0oua.LJIIJ.getValue()).clearDisposable();
        ((LinkedHashMap) c0oua.LJIILIIL).clear();
        c0oua.LJIILJJIL.getFirst().release();
        c0oua.LJIILJJIL.getSecond().destroy();
        ECLiveHybridUtil.unregisterJsEventSubscriber("closeExplainCard", c0oua.LJIIIIZZ);
        this.b.LJJJZ(null);
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C624680OVj.LIZ(this.d.LJII);
    }

    @Override // X.C0OX1
    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBottomCardVisible=");
        sb.append(z);
        sb.append(" hasLoaded=");
        sb.append(this.e);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "BottomRightKMPWidget", false);
        try {
            if (z) {
                if (!this.e) {
                    this.a.LJ(this, ECBottomRightBanner.INSTANCE);
                }
                OptCardUtil.debug(null, "call requestShow");
                this.a.LIZ(this);
                return;
            }
            this.a.LJII(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.bottom_right_kmp.BottomRightKMPWidget", "setBottomCardVisibility", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            ECLogService.INSTANCE.tag("BottomRightKMPWidget").e("setBottomCardVisibility error", e);
        }
    }

    public C624670OVi(final Context context, InterfaceC2344371Gj2 iLiveRoomViewHandler, C2346411GmK ecContext, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(iLiveRoomViewHandler, "iLiveRoomViewHandler");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.a = iLiveRoomViewHandler;
        C624550OUw c624550OUw = new C624550OUw(ecContext, roomContextController);
        final C0OUN c0ounLJJIIZ = roomContextController.LJJIIJ().LJJIIZ();
        this.b = c0ounLJJIIZ;
        final InterfaceC624660OVh interfaceC624660OVhLJJJI = c0ounLJJIIZ.LJJJI();
        this.c = interfaceC624660OVhLJJJI;
        if (interfaceC624660OVhLJJJI != null) {
            interfaceC624660OVhLJJJI.LIZ(roomContextController);
            final String strRoomId = c624550OUw.roomId();
            c0ounLJJIIZ.LJJJZ(new C0OUZ(context, strRoomId, interfaceC624660OVhLJJJI, c0ounLJJIIZ) { // from class: X.0OTF
                public final Context LIZ;
                public final String LIZIZ;
                public final InterfaceC624660OVh LIZJ;
                public final C0OUN LIZLLL;

                @Override // X.C0OUZ
                public final void LIZIZ(LiveMarketingMessage liveMarketingMessage) {
                    if (liveMarketingMessage != null) {
                        if (liveMarketingMessage.d != null) {
                            this.LIZJ.LIZIZ(MessageType.LIVE_MARKETING_MESSAGE.getValue(), GsonUtil.toJson(liveMarketingMessage));
                        }
                        ECV2AuctionSuccess eCV2AuctionSuccess = liveMarketingMessage.c;
                        if (eCV2AuctionSuccess != null && liveMarketingMessage.b == 5) {
                            C0OTE.LIZ(this.LIZ, eCV2AuctionSuccess);
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
                @Override // X.C0OUZ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage r5) {
                    /*
                        r4 = this;
                        java.lang.String r0 = "message"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
                        java.lang.String r0 = "ExplainCardKmpMessageListener"
                        com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r3 = r1.tag(r0)
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "Received refresh msg, isListShowing = "
                        r2.append(r0)
                        java.lang.String r1 = r4.LIZIZ
                        X.0OUN r0 = r4.LIZLLL
                        java.lang.String r0 = r0.LJJIIZI()
                        X.0OWG r0 = X.C623840OSd.LIZIZ(r1, r0)
                        if (r0 == 0) goto L45
                        boolean r1 = r0.isDialogShowing()
                        r0 = 1
                        if (r1 != r0) goto L45
                    L2b:
                        r2.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        r3.i(r0)
                        X.0OVh r2 = r4.LIZJ
                        com.bytedance.kmp.shopping.live.api.pop_card.model.MessageType r0 = com.bytedance.kmp.shopping.live.api.pop_card.model.MessageType.PRODUCT_REFRESH_MESSAGE
                        java.lang.String r1 = r0.getValue()
                        java.lang.String r0 = r5.LIZ()
                        r2.LIZIZ(r1, r0)
                        return
                    L45:
                        r0 = 0
                        goto L2b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0OTF.LIZ(com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage):void");
                }

                @Override // X.C0OUZ
                public final void LIZJ(LivePopMessage message) {
                    boolean z;
                    InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
                    ECLivePerformanceMonitor value;
                    Intrinsics.checkNotNullParameter(message, "message");
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardKmpMessageListener");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Received pop msg, isListShowing = ");
                    C0OWG c0owgLIZIZ = C623840OSd.LIZIZ(this.LIZIZ, this.LIZLLL.LJJIIZI());
                    if (c0owgLIZIZ != null && c0owgLIZIZ.isDialogShowing()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                    C2346411GmK c2346411GmKLJIILLIIL = this.LIZLLL.LJJIIJ().LJJII().LJIILLIIL();
                    if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
                        value.LJIILLIIL(this.LIZLLL.LJJIIJ().LJJIIJZLJL().LJJLIIIIJ(), this.LIZLLL.LJJIIJ().LJJIL(), true);
                    }
                    this.LIZJ.LIZIZ(MessageType.LIVE_POP_MESSAGE.getValue(), GsonUtil.toJson(message));
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(interfaceC624660OVhLJJJI, "kmpCardService");
                    Intrinsics.checkNotNullParameter(c0ounLJJIIZ, "explainCardController");
                    this.LIZ = context;
                    this.LIZIZ = strRoomId;
                    this.LIZJ = interfaceC624660OVhLJJJI;
                    this.LIZLLL = c0ounLJJIIZ;
                }
            });
        }
        C0OUA c0oua = new C0OUA(context, c624550OUw, interfaceC624660OVhLJJJI, roomContextController);
        c0oua.LJFF = this;
        this.d = c0oua;
    }
}
