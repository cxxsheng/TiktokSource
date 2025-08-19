package X;

import android.view.ViewConfiguration;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView;

/* renamed from: X.17st, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21211617st {
    public final int LIZ;
    public C1478970oTs LIZIZ = new C1478970oTs(0.0f, 0.0f);
    public C1478970oTs LIZJ = new C1478970oTs(0.0f, 0.0f);
    public final /* synthetic */ GiftEffectInfoDraggableView LIZLLL;

    public C21211617st(GiftEffectInfoDraggableView giftEffectInfoDraggableView) {
        this.LIZLLL = giftEffectInfoDraggableView;
        this.LIZ = ViewConfiguration.get(giftEffectInfoDraggableView.getContext()).getScaledTouchSlop();
    }
}
