package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg;

import X.AbstractC1597600rZD;
import X.C1603590ris;
import X.C1608130rqC;
import X.C1610530ru4;
import X.C268590AXu;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.NativePSTopViewType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LikeEggPSTopView extends AbstractC1597600rZD<C268590AXu> {
    public final DataCenter LJIILIIL;
    public final C1610530ru4 LJIILJJIL;
    public CompositeImagePreviewDialog LJIILL;

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeEggPSTopView onShowFinish id=");
        sb.append(this.LIZ);
        C1603590ris.LIZIZ(StringBuilderCache.release(sb));
        return CleanStrategy.REMOVE_WRAP_VIEW;
    }

    @Override // X.InterfaceC1597630rZG
    public final void LIZIZ(DiscardReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeEggPSTopView onDiscard due to ");
        sb.append(reason);
        sb.append(" id=");
        sb.append(this.LIZ);
        C1603590ris.LIZIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1597630rZG
    public final void LJII(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeEggPSTopView onShow id=");
        sb.append(this.LIZ);
        C1603590ris.LIZIZ(StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sequence_type", "like_scene");
        C1608130rqC.LIZIZ("livesdk_live_message_collection_show", linkedHashMap);
        this.LJIILJJIL.setFinishAction(new ALambdaS505S0200000_32(container, this, ReportExperiment.MASK_REPORT));
        this.LJIILJJIL.LIZJ((C268590AXu) this.LJIIL);
        container.LIZLLL(this, this.LJIILJJIL, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
        String id;
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeEggPSTopView onInterrupt by ");
        if (interfaceC1597630rZG != null) {
            id = interfaceC1597630rZG.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(" id=");
        sb.append(this.LIZ);
        C1603590ris.LIZIZ(StringBuilderCache.release(sb));
        this.LJIILJJIL.setFinishAction(null);
        this.LJIILJJIL.LIZLLL();
        return CleanStrategy.REMOVE_WRAP_VIEW;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LikeEggPSTopView(C268590AXu msg, long j, DataCenter dataCenter, C1610530ru4 likeEggView) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(likeEggView, "likeEggView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("like_egg_");
        ICommonMessageData iCommonMessageData = msg.a;
        if (iCommonMessageData != null) {
            objValueOf = Long.valueOf(iCommonMessageData.getMessageId());
        } else {
            objValueOf = Integer.valueOf(msg.hashCode());
        }
        sb.append(objValueOf);
        String strRelease = StringBuilderCache.release(sb);
        NativePSTopViewType nativePSTopViewType = NativePSTopViewType.LikeEgg;
        ConflictStrategy conflictStrategy = ConflictStrategy.DISCARD;
        super(strRelease, nativePSTopViewType, j, UserPublishActiveness.INVALID_VALUE, 0, 0, 0L, conflictStrategy, conflictStrategy, ConflictStrategy.INTERRUPT, false, msg.l, msg);
        this.LJIILIIL = dataCenter;
        this.LJIILJJIL = likeEggView;
    }
}
