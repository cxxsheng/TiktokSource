package X;

import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21211217sp {
    public final /* synthetic */ GiftEffectInfoDraggableView LIZ;

    public C21211217sp(GiftEffectInfoDraggableView giftEffectInfoDraggableView) {
        this.LIZ = giftEffectInfoDraggableView;
    }

    public final void LIZ(C1478970oTs offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        GiftEffectInfoDraggableView giftEffectInfoDraggableView = this.LIZ;
        giftEffectInfoDraggableView.h = C21210417sh.LJ(giftEffectInfoDraggableView.h, offset);
        float fFloatValue = this.LIZ.h.LIZIZ().floatValue();
        float fFloatValue2 = this.LIZ.h.LIZJ().floatValue();
        if (this.LIZ.h.LIZIZ().floatValue() < 0.0f) {
            fFloatValue = 0.0f;
        } else {
            float fFloatValue3 = this.LIZ.h.LIZIZ().floatValue() + this.LIZ.getWidth();
            GiftEffectInfoDraggableView giftEffectInfoDraggableView2 = this.LIZ;
            int i = giftEffectInfoDraggableView2.c;
            if (fFloatValue3 > i) {
                fFloatValue = i - giftEffectInfoDraggableView2.getWidth();
            }
        }
        if (this.LIZ.h.LIZJ().floatValue() < this.LIZ.getTopMarginPx()) {
            fFloatValue2 = this.LIZ.getTopMarginPx();
        } else {
            float fFloatValue4 = this.LIZ.h.LIZJ().floatValue() + this.LIZ.getHeight();
            GiftEffectInfoDraggableView giftEffectInfoDraggableView3 = this.LIZ;
            if (fFloatValue4 > giftEffectInfoDraggableView3.d + giftEffectInfoDraggableView3.getStatusBarHeight()) {
                GiftEffectInfoDraggableView giftEffectInfoDraggableView4 = this.LIZ;
                fFloatValue2 = (giftEffectInfoDraggableView4.d + giftEffectInfoDraggableView4.getStatusBarHeight()) - this.LIZ.getHeight();
            }
        }
        GiftEffectInfoDraggableView giftEffectInfoDraggableView5 = this.LIZ;
        C1478970oTs c1478970oTs = new C1478970oTs(fFloatValue, fFloatValue2);
        giftEffectInfoDraggableView5.h = c1478970oTs;
        C21210517si.LJ(giftEffectInfoDraggableView5, c1478970oTs);
    }
}
