package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.pendant.safe_zone.SafeZoneArea;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129900fOr extends AbstractC1130440fPj {
    public final SafeZoneArea c;
    public final SafeZoneArea d;

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1129900fOr(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        super(pendant, bContext);
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        Float fValueOf = Float.valueOf(VideoPendantPosition.LIZ());
        Float fValueOf2 = Float.valueOf(VideoPendantPosition.LIZ());
        Float fValueOf3 = Float.valueOf(0.0f);
        this.c = new SafeZoneArea(fValueOf, fValueOf2, fValueOf3, fValueOf3);
        this.d = new SafeZoneArea(null, null, null, null);
    }
}
