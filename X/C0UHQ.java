package X;

import com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardControllerComponent;

/* renamed from: X.0UHQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UHQ {
    public PureCardControllerComponent.BlockState LIZ = PureCardControllerComponent.BlockState.DEFAULT;
    public final /* synthetic */ PureCardControllerComponent LIZIZ;

    public final void LIZ() {
        if (this.LIZ == PureCardControllerComponent.BlockState.DEFAULT && !this.LIZIZ.k) {
            return;
        }
        this.LIZ = PureCardControllerComponent.BlockState.values()[(this.LIZ.ordinal() + 1) % PureCardControllerComponent.BlockState.values().length];
    }

    public C0UHQ(PureCardControllerComponent pureCardControllerComponent) {
        this.LIZIZ = pureCardControllerComponent;
    }
}
