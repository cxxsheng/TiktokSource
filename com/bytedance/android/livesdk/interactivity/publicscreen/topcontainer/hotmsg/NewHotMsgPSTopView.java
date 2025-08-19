package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg;

import X.AbstractC1597600rZD;
import X.C1597250rYe;
import X.C1610470rty;
import X.C1963307fo;
import X.C2430809Xr;
import X.InterfaceC1591810rPs;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.model.message.HotWord;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.NativePSTopViewType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class NewHotMsgPSTopView extends AbstractC1597600rZD<HotWord> {
    public final C1597250rYe LJIILIIL;
    public C2430809Xr LJIILJJIL;
    public ManyAnimator.Controller LJIILL;
    public ManyAnimator.Controller LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final C2430809Xr LIZJ() {
        return this.LJIILJJIL;
    }

    public final void LJIILL(String str) {
        ALogger.i("NewHotMsgViewManager", str);
    }

    @Override // X.InterfaceC1597630rZG
    public final void LIZIZ(DiscardReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDiscard. reason=");
        sb.append(reason);
        LJIILL(StringBuilderCache.release(sb));
        this.LJIILIIL.LIZLLL();
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowFinish. id=");
        sb.append(this.LIZ);
        LJIILL(StringBuilderCache.release(sb));
        this.LJIILL = null;
        this.LJIILLIIL = null;
        return CleanStrategy.NONE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final boolean LJI(InterfaceC1597630rZG view) {
        boolean z;
        Long switchDuration;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof NewHotMsgPSTopView) && Intrinsics.areEqual(((AbstractC1597600rZD) view).LIZ, this.LIZ) && (switchDuration = ((HotWord) this.LJIIL).getSwitchDuration()) != null && switchDuration.longValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can assemble:");
        sb.append(z);
        sb.append(", view.id = ");
        sb.append(view.getId());
        sb.append(",cur id = ");
        sb.append(this.LIZ);
        sb.append(", switchDuration = ");
        sb.append(((HotWord) this.LJIIL).getSwitchDuration());
        LJIILL(StringBuilderCache.release(sb));
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1597630rZG
    public final void LJII(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow. id=");
        sb.append(this.LIZ);
        LJIILL(StringBuilderCache.release(sb));
        if (this.LJIILIIL.getParent() == null) {
            container.LIZLLL(this, this.LJIILIIL, new FrameLayout.LayoutParams(-1, -1));
        }
        this.LJIILIIL.LJI((HotWord) this.LJIIL);
        this.LJIILIIL.setFinishAction(new ALambdaS557S0200000_32(this, container, 66));
        UtilityKotlinExtentionsKt.LJIJJ(this.LJIILIIL);
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(this, container, 239);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS505S0200000_32, C1610470rty.LIZ());
        controllerLIZIZ.LIZ.start();
        this.LJIILL = controllerLIZIZ;
        InterfaceC1591810rPs roomContext = container.getRoomContext();
        if (roomContext != null) {
            roomContext.Rb(Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHotMsgPSTopView(HotWord hotWord, C1597250rYe hotMsgView) {
        super(String.valueOf(hotWord.getMsgId()), NativePSTopViewType.NewHotMsg, 0L, UserPublishActiveness.INVALID_VALUE, 0, 0, 0L, ConflictStrategy.DISCARD, ConflictStrategy.QUEUE, ConflictStrategy.INTERRUPT, true, null, hotWord, 2048);
        Intrinsics.checkNotNullParameter(hotWord, "hotWord");
        Intrinsics.checkNotNullParameter(hotMsgView, "hotMsgView");
        this.LJIILIIL = hotMsgView;
    }

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final void LJIIIZ(PSTopContainer container, InterfaceC1597630rZG view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAssemble. id=");
        sb.append(this.LIZ);
        sb.append(" newId=");
        sb.append(view.getId());
        LJIILL(StringBuilderCache.release(sb));
        if (view instanceof NewHotMsgPSTopView) {
            C1597250rYe c1597250rYe = this.LJIILIIL;
            T t2 = ((AbstractC1597600rZD) view).LJIIL;
            if (t2 != 0) {
                ((ArrayList) c1597250rYe.b).add(t2);
            } else {
                c1597250rYe.getClass();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appendWaitingList: ");
            sb2.append(((ArrayList) c1597250rYe.b).size());
            C1597250rYe.LIZIZ(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterrupt. id=");
        sb.append(this.LIZ);
        LJIILL(StringBuilderCache.release(sb));
        this.LJIIZILJ = true;
        ManyAnimator.Controller controller = this.LJIILL;
        if (controller != null) {
            controller.LIZ();
            this.LJIILL = null;
        }
        ManyAnimator.Controller controller2 = this.LJIILLIIL;
        if (controller2 != null) {
            controller2.LIZ();
            this.LJIILLIIL = null;
        }
        this.LJIILIIL.LIZLLL();
        InterfaceC1591810rPs roomContext = container.getRoomContext();
        if (roomContext != null) {
            roomContext.Rb(Boolean.FALSE);
        }
        return CleanStrategy.NONE;
    }
}
