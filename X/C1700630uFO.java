package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700630uFO extends C09CB implements InterfaceC1700700uFV {
    public final Fragment d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.49f;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.51f;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25e5;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C945400abH;
    }

    public C1700630uFO(Fragment fragment, C2272741Dqn focusScroller) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(focusScroller, "focusScroller");
        this.d = fragment;
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new C942210aW8(itemView, card, getDispatcher());
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        InterfaceC945330abA interfaceC945330abA;
        AbstractViewOnClickListenerC945310ab8 abstractViewOnClickListenerC945310ab8;
        if ((c2Model instanceof InterfaceC945330abA) && (interfaceC945330abA = (InterfaceC945330abA) c2Model) != null && (c2ItemViewHolder instanceof AbstractViewOnClickListenerC945310ab8) && (abstractViewOnClickListenerC945310ab8 = (AbstractViewOnClickListenerC945310ab8) c2ItemViewHolder) != null) {
            abstractViewOnClickListenerC945310ab8.j2(interfaceC945330abA);
        }
        PageMonitor.LIZIZ(c2Model);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCardDisplay(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState r10, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r11) {
        /*
            r9 = this;
            java.lang.String r0 = "contextState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.onCardDisplay(r10, r11)
            r1 = 0
            if (r11 == 0) goto Lf
            com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r1 = r11.getMCurrentData()
        Lf:
            boolean r0 = r1 instanceof X.C945400abH
            if (r0 == 0) goto L4c
            X.0abH r1 = (X.C945400abH) r1
            if (r1 == 0) goto L4c
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r1.a
            if (r3 == 0) goto L4c
            com.ss.ugc.aweme.ChanFeedLiveStruct r0 = r3.chanFeedLive
            r1 = 0
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.title
            if (r0 == 0) goto L54
            int r0 = r0.length()
            if (r0 <= 0) goto L54
            com.ss.ugc.aweme.ChanFeedLiveStruct r0 = r3.chanFeedLive
            if (r0 == 0) goto L32
            java.lang.String r6 = r0.title
            if (r6 != 0) goto L34
        L32:
            java.lang.String r6 = ""
        L34:
            X.0M4N r0 = r9.getDispatcher()
            if (r0 == 0) goto L4c
            X.1B5o r2 = new X.1B5o
            java.lang.String r4 = "homepage_mediumvideo"
            int r5 = r11.getAdapterPosition()
            com.ss.android.ugc.aweme.o.focusplay.common.CardContextState$TriggerReason r7 = r10.LIZIZ
            androidx.fragment.app.Fragment r8 = r9.d
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.Ej0(r2, r1)
        L4c:
            X.1BUW r1 = X.C1BUW.LIZIZ
            java.lang.String r0 = "homepage_mediumvideo"
            r1.LIZLLL(r0)
            return
        L54:
            com.ss.ugc.aweme.ChanFeedLiveStruct r0 = r3.chanFeedLive
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r0 = r0.replay
            if (r0 == 0) goto L32
            java.lang.String r6 = r0.title
            if (r6 != 0) goto L34
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1700630uFO.onCardDisplay(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }
}
