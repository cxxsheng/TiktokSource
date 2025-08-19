package X;

import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.pin.PublicScreenPinType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588370rKK extends AbstractC1588240rK7 {
    public static final /* synthetic */ int c = 0;
    public final DataCenter b;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        C1589570rMG.LIZ("HoverMessagePublicScreenPlugin unload");
    }

    public C1588370rKK(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0rKO] */
    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        C1589570rMG.LIZ("HoverMessagePublicScreenPlugin load");
        LJIILIIL(C1588390rKM.LIZIZ, C1588390rKM.LIZ);
        ?? r1 = new InterfaceC1588440rKR() { // from class: X.0rKO
            @Override // X.InterfaceC1588440rKR
            public final C1587080rIF LIZ(IBaseLiveMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                final C1587080rIF c1587080rIF = null;
                if (message instanceof IPublicAreaHoverMessage) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive hover message. scene=");
                    IPublicAreaHoverMessage iPublicAreaHoverMessage = (IPublicAreaHoverMessage) message;
                    sb.append(iPublicAreaHoverMessage.getScene());
                    C1589570rMG.LIZ(StringBuilderCache.release(sb));
                    if (!Intrinsics.areEqual(iPublicAreaHoverMessage.getScene(), "consumption_manager_hover") || !DataCenterMiddlewareExKt.isMiddlewareAnchor(this.LIZ.b, false)) {
                        c1587080rIF = new C1587080rIF(iPublicAreaHoverMessage);
                        if (C1589180rLd.LIZIZ) {
                            c1587080rIF.LIZLLL = new InterfaceC1590650rO0(c1587080rIF) { // from class: X.0rKd
                                public final C1587080rIF LIZ;
                                public final PublicScreenPinType LIZIZ;
                                public final int LIZJ;
                                public Long LIZLLL;
                                public AbstractC1587520rIx<?> LJ;
                                public boolean LJFF;
                                public final boolean LJI;

                                @Override // X.InterfaceC1590650rO0
                                public final void LIZ() {
                                    this.LJFF = true;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final boolean LIZIZ() {
                                    return this.LJI;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final boolean LJ() {
                                    return this.LJFF;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final AbstractC1587520rIx<?> getMessage() {
                                    return this.LJ;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final int getPriority() {
                                    return this.LIZJ;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final Long getShowTimestamp() {
                                    return this.LIZLLL;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final PublicScreenPinType getType() {
                                    return this.LIZIZ;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final long LJIIIIZZ() {
                                    Long l = this.LIZLLL;
                                    if (l == null) {
                                        return -1L;
                                    }
                                    if ((C1589180rLd.LIZLLL * 1000) - (SystemClock.elapsedRealtime() - l.longValue()) < PageSessionHandleDelay.DEFAULT) {
                                        return -1L;
                                    }
                                    return C1589180rLd.LIZJ * 1000;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final void LIZJ(Long l) {
                                    this.LIZLLL = l;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final void LJI(AbstractC1587520rIx<?> abstractC1587520rIx) {
                                    Intrinsics.checkNotNullParameter(abstractC1587520rIx, "<set-?>");
                                    this.LJ = abstractC1587520rIx;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final long LJII(C1588970rLI updatePinContext) {
                                    Intrinsics.checkNotNullParameter(updatePinContext, "updatePinContext");
                                    return 0L;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final void LIZLLL(C0ZPB unpinContext) {
                                    Intrinsics.checkNotNullParameter(unpinContext, "unpinContext");
                                    C1589570rMG.LIZ("ConsumptionProposePinHandler onUnpin");
                                }

                                {
                                    Intrinsics.checkNotNullParameter(c1587080rIF, "messageModel");
                                    this.LIZ = c1587080rIF;
                                    this.LIZIZ = PublicScreenPinType.HOVER_MESSAGE;
                                    this.LIZJ = c1587080rIF.LJII.getHoverPriority();
                                    this.LJ = new C1588430rKQ(new C0AD7(), c1587080rIF);
                                    this.LJI = true;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final View LJIIIZ(C1589430rM2 inflater) throws Throwable {
                                    InterfaceC1585630rFu value;
                                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                                    View viewLIZ = inflater.LIZ(R.layout.__res_0x7f0d3ebf);
                                    AbstractC1587520rIx<?> abstractC1587520rIx = this.LJ;
                                    InterfaceC1588880rL9 interfaceC1588880rL9LLJI = null;
                                    InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
                                    if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null) {
                                        interfaceC1588880rL9LLJI = value.LLJI();
                                    }
                                    C1588470rKU.LJFF(C1588470rKU.LIZ(false, abstractC1587520rIx, interfaceC1588880rL9LLJI), viewLIZ);
                                    return viewLIZ;
                                }

                                @Override // X.InterfaceC1590650rO0
                                public final void LJFF(C1588980rLJ pinContext) {
                                    TextView textView;
                                    HSImageView hSImageView;
                                    Intrinsics.checkNotNullParameter(pinContext, "pinContext");
                                    C1589570rMG.LIZ("ConsumptionProposePinHandler onPin");
                                    View view = pinContext.LIZIZ;
                                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
                                    if (textView2 == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg)) == null || (hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_icon)) == null) {
                                        return;
                                    }
                                    int i = C1588400rKN.e;
                                    C1588570rKe.LIZ(view, textView2, textView, hSImageView, this.LIZ);
                                    DataCenter dataCenter = pinContext.LIZJ;
                                    if (Intrinsics.areEqual(this.LIZ.LJII.getScene(), "consumption_manager_hover")) {
                                        HashMap map = new HashMap();
                                        map.put("anchor_id", DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getOwnerUserIdString());
                                        map.put("channel_type", "common_screen");
                                        MiddlewareLiveLogger.inst().sendLog("livesdk_consumer_assistant_animation_show", map, IRoom.class, C274780Aj3.class);
                                    }
                                }
                            };
                        }
                    }
                }
                return c1587080rIF;
            }
        };
        InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
        if (interfaceC1588250rK8 != 0) {
            interfaceC1588250rK8.Sa1(r1);
        }
    }
}
