package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IMatchHotMessage;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.NativePSTopViewType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.HotMsgType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.MatchLogHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616190s3C extends AbstractC1597600rZD<IMatchHotMessage> {
    public final ViewGroup LJIILIIL;
    public final InterfaceC1616170s3A LJIILJJIL;
    public long LJIILL;
    public C1616200s3D LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchHotPSTopView onShowFinish. id=");
        sb.append(this.LIZ);
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
        LJIILL(container);
        return CleanStrategy.NONE;
    }

    @Override // X.InterfaceC1597630rZG
    public final void LIZIZ(DiscardReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchHotPSTopView onDiscard. id=");
        sb.append(this.LIZ);
        sb.append(" reason=");
        sb.append(reason);
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final boolean LJI(InterfaceC1597630rZG view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof C1616190s3C) && ((IMatchHotMessage) this.LJIIL).getTriggerTimestamp() == ((IMatchHotMessage) ((AbstractC1597600rZD) view).LJIIL).getTriggerTimestamp()) {
            return true;
        }
        return false;
    }

    public final void LJIILL(InterfaceC1597590rZC interfaceC1597590rZC) {
        long jCurrentTimeMillis;
        this.LJIILJJIL.LIZIZ(this);
        if (this.LJIIZILJ) {
            this.LJIILIIL.setPadding(0, C1621630sBy.LIZJ(4.0f), 0, 0);
            Boolean bool = MatchLogHelper.LIZ;
            HotMsgType hotMsgType = HotMsgType.AggregateMsg;
            DataCenter dataCenter = interfaceC1597590rZC.getDataCenter();
            C1616200s3D c1616200s3D = this.LJIILLIIL;
            if (this.LJIILL != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LJIILL;
                this.LJIILL = 0L;
            } else {
                jCurrentTimeMillis = 0;
            }
            MatchLogHelper.LJ(hotMsgType, dataCenter, false, c1616200s3D, jCurrentTimeMillis);
        }
        C1616200s3D c1616200s3D2 = this.LJIILLIIL;
        if (c1616200s3D2 != null) {
            c1616200s3D2.h = null;
            c1616200s3D2.F = false;
            c1616200s3D2.I = c1616200s3D2.G;
            c1616200s3D2.A = null;
            c1616200s3D2.z = null;
            TimonTransmit.android_view_View_removeCallbacks(c1616200s3D2, c1616200s3D2.f3502m);
            TimonTransmit.android_view_View_removeCallbacks(c1616200s3D2, c1616200s3D2.l);
            TimonTransmit.android_view_View_removeCallbacks(c1616200s3D2, c1616200s3D2.n);
            TimonTransmit.android_view_View_removeCallbacks(c1616200s3D2, c1616200s3D2.o);
            TimonTransmit.android_view_View_removeCallbacks(c1616200s3D2, c1616200s3D2.p);
            C1616200s3D.LIZIZ(c1616200s3D2.B);
            C1616200s3D.LIZIZ(c1616200s3D2.C);
            C1616200s3D.LIZIZ(c1616200s3D2.E);
            C1616200s3D.LIZIZ(c1616200s3D2.D);
            ViewGroup viewGroup = c1616200s3D2.d;
            if (viewGroup != null) {
                viewGroup.clearAnimation();
            }
            c1616200s3D2.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJIILIIL, c1616200s3D2);
            this.LJIILLIIL = null;
        }
        C1587390rIk.LIZ(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01be  */
    @Override // X.InterfaceC1597630rZG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final X.InterfaceC1597590rZC r13) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1616190s3C.LJII(X.0rZC):void");
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchHotPSTopView onInterrupt. id=");
        sb.append(this.LIZ);
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
        LJIILL(container);
        return CleanStrategy.NONE;
    }

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final void LJIIIZ(PSTopContainer container, InterfaceC1597630rZG view) {
        AbstractC1597600rZD abstractC1597600rZD;
        IMatchHotMessage iMatchHotMessage;
        C1616200s3D c1616200s3D;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(container, "container");
        C1616160s39.LIZIZ("onAssemble");
        if ((view instanceof C1616190s3C) && (abstractC1597600rZD = (AbstractC1597600rZD) view) != null && (iMatchHotMessage = (IMatchHotMessage) abstractC1597600rZD.LJIIL) != null && (c1616200s3D = this.LJIILLIIL) != null) {
            c1616200s3D.LIZLLL(iMatchHotMessage);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1616190s3C(ViewGroup rootView, IMatchHotMessage msg, C1616100s33 listener) {
        super(String.valueOf(msg.getMessageId()), NativePSTopViewType.MatchDynamicHotMsg, msg.getTriggerTimestamp(), UserPublishActiveness.INVALID_VALUE, 0, 0, 0L, ConflictStrategy.DISCARD, ConflictStrategy.QUEUE, ConflictStrategy.INTERRUPT, true, null, msg, 2048);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILIIL = rootView;
        this.LJIILJJIL = listener;
    }
}
