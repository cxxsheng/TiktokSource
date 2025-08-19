package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat;

import X.AbstractC667770Q1c;
import X.C1384805Nj;
import X.C307210BuG;
import X.C307220BuH;
import X.InterfaceC667780Q1d;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ThemedCompetitionSeatAnimTask extends AbstractC667770Q1c {
    public final InterfaceC667780Q1d LIZIZ;
    public final HSImageView LIZJ;

    @Override // X.AbstractC667770Q1c
    public final void LIZIZ(C307220BuH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C307210BuG) {
            String str = ((C307210BuG) event).LIZIZ;
            if (str != null) {
                this.LIZIZ.LIZ(SeatAnimTaskState.THEMED_COMPETITION_ANIM);
                HSImageView hSImageView = this.LIZJ;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView);
                }
                HSImageView hSImageView2 = this.LIZJ;
                if (hSImageView2 != null) {
                    C1384805Nj.LIZ(hSImageView2, str, new ALambdaS846S0100000_15(this, 142));
                    return;
                }
                return;
            }
            return;
        }
        AbstractC667770Q1c abstractC667770Q1c = this.LIZ;
        if (abstractC667770Q1c == null) {
            return;
        }
        abstractC667770Q1c.LIZIZ(event);
    }

    public ThemedCompetitionSeatAnimTask(InterfaceC667780Q1d taskStateListener, HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(taskStateListener, "taskStateListener");
        this.LIZIZ = taskStateListener;
        this.LIZJ = hSImageView;
    }
}
