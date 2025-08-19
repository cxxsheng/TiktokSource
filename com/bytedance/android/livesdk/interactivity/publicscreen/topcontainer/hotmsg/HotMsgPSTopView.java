package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg;

import X.AbstractC1597600rZD;
import X.C1597820rZZ;
import X.C1597850rZc;
import X.InterfaceC1591810rPs;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import com.bytedance.android.live.base.model.message.IHotGatherMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.NativePSTopViewType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class HotMsgPSTopView extends AbstractC1597600rZD<IHotGatherMessage> {
    public final C1597820rZZ LJIILIIL;
    public final C1597850rZc LJIILJJIL;
    public ManyAnimator.Controller LJIILL;
    public ManyAnimator.Controller LJIILLIIL;
    public boolean LJIIZILJ;

    public final long LJIILL() {
        return ((IHotGatherMessage) this.LJIIL).getSequenceId();
    }

    public final void LJIILLIIL(String str) {
        ALogger.i("HotMsgViewManager", str);
    }

    @Override // X.InterfaceC1597630rZG
    public final void LIZIZ(DiscardReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDiscard. reason=");
        sb.append(reason);
        LJIILLIIL(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final boolean LJI(InterfaceC1597630rZG view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof HotMsgPSTopView) && ((HotMsgPSTopView) view).LJIILL() == LJIILL()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowFinish. id=");
        sb.append(this.LIZ);
        LJIILLIIL(StringBuilderCache.release(sb));
        this.LJIILL = null;
        this.LJIILLIIL = null;
        return CleanStrategy.NONE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        if (r7 >= r11.LJIILJJIL.LIZIZ) goto L13;
     */
    @Override // X.InterfaceC1597630rZG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.InterfaceC1597590rZC r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.HotMsgPSTopView.LJII(X.0rZC):void");
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterrupt. id=");
        sb.append(this.LIZ);
        LJIILLIIL(StringBuilderCache.release(sb));
        this.LJIIZILJ = true;
        this.LJIILIIL.LIZIZ();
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
        InterfaceC1591810rPs roomContext = container.getRoomContext();
        if (roomContext != null) {
            roomContext.Rb(Boolean.FALSE);
        }
        return CleanStrategy.NONE;
    }

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final void LJIIIZ(PSTopContainer container, InterfaceC1597630rZG view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAssemble. id=");
        sb.append(this.LIZ);
        sb.append(" newId=");
        sb.append(view.getId());
        LJIILLIIL(StringBuilderCache.release(sb));
        if (view instanceof HotMsgPSTopView) {
            C1597820rZZ c1597820rZZ = this.LJIILIIL;
            IHotGatherMessage msg = (IHotGatherMessage) ((AbstractC1597600rZD) view).LJIIL;
            c1597820rZZ.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            List<Long> num = msg.getNum();
            if (!(num instanceof ArrayList) || (arrayList = (ArrayList) num) == null) {
                arrayList = new ArrayList();
            }
            List<Long> showDuration = msg.getShowDuration();
            if (!(showDuration instanceof ArrayList) || (arrayList2 = (ArrayList) showDuration) == null) {
                arrayList2 = new ArrayList();
            }
            if (arrayList.size() == arrayList2.size() && arrayList.size() != 0 && c1597820rZZ.h.size() != 0 && c1597820rZZ.k < c1597820rZZ.h.size() && c1597820rZZ.h.get(c1597820rZZ.k).longValue() <= ((Number) arrayList.get(0)).longValue()) {
                if (((Number) CollectionsKt___CollectionsKt.last((List) c1597820rZZ.h)).longValue() <= ((Number) arrayList.get(0)).longValue()) {
                    c1597820rZZ.h.addAll(arrayList);
                    c1597820rZZ.i.addAll(arrayList2);
                } else {
                    int size = c1597820rZZ.h.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        if (c1597820rZZ.h.get(i).longValue() > ((Number) arrayList.get(0)).longValue()) {
                            c1597820rZZ.h.addAll(i, arrayList);
                            c1597820rZZ.i.addAll(i, arrayList2);
                            break;
                        }
                        i++;
                    }
                }
                C1597850rZc c1597850rZc = c1597820rZZ.q;
                if (c1597850rZc != null) {
                    c1597850rZc.LIZIZ = ((Number) CollectionsKt___CollectionsKt.last((List) c1597820rZZ.h)).longValue();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotMsgPSTopView(IHotGatherMessage msg, C1597820rZZ hotMsgView, C1597850rZc showInfo) {
        super(String.valueOf(msg.getMessageId()), NativePSTopViewType.HotMsgGather, 0L, UserPublishActiveness.INVALID_VALUE, 0, 0, 0L, ConflictStrategy.DISCARD, ConflictStrategy.QUEUE, ConflictStrategy.INTERRUPT, true, msg.getHighlightAreaPriorityConfig(), msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(hotMsgView, "hotMsgView");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.LJIILIIL = hotMsgView;
        this.LJIILJJIL = showInfo;
    }
}
