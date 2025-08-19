package X;

import android.util.Range;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;

/* renamed from: X.0bi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC988090bi8 {
    void LIZ(NearbyC2CardState nearbyC2CardState);

    void LIZJ(long j, NearbyC2CardState nearbyC2CardState);

    /* synthetic */ void onCardDisplay(CardContextState cardContextState, C09HB c09hb);

    void onCardDisplayRange(CardContextState cardContextState, Range<Float> range);

    /* synthetic */ void onCardGone(CardContextState cardContextState);

    void onCardInvisiblePercent(CardContextState cardContextState, float f);

    void onCardVisiblePercent(CardContextState cardContextState, float f);
}
