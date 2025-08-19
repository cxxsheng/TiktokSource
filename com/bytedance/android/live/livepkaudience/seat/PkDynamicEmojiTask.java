package com.bytedance.android.live.livepkaudience.seat;

import X.AbstractC316930CNs;
import X.C0CO7;
import X.C0COQ;
import X.C316910CNq;
import X.C317090COi;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkDynamicEmojiTask extends AbstractC316930CNs {
    public final C0COQ LIZIZ;
    public final DynamicEmojiView LIZJ;
    public final HSImageView LIZLLL;

    @Override // X.AbstractC316930CNs
    public final void LIZ(C317090COi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0CO7) {
            this.LIZIZ.LIZ(SeatAnimTaskState.DYNAMIC_EMOJI);
            HSImageView hSImageView = this.LIZLLL;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            DynamicEmojiView dynamicEmojiView = this.LIZJ;
            if (dynamicEmojiView != null) {
                dynamicEmojiView.LIZIZ(((C0CO7) event).LIZ, new ALambdaS531S0200000_6(this, event, 26));
                return;
            }
            return;
        }
        AbstractC316930CNs abstractC316930CNs = this.LIZ;
        if (abstractC316930CNs == null) {
            return;
        }
        abstractC316930CNs.LIZ(event);
    }

    public PkDynamicEmojiTask(C316910CNq taskStateListener, DynamicEmojiView dynamicEmojiView, HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(taskStateListener, "taskStateListener");
        this.LIZIZ = taskStateListener;
        this.LIZJ = dynamicEmojiView;
        this.LIZLLL = hSImageView;
    }
}
