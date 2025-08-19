package X;

import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.TipShowMoment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845840y1b implements ITipParams {
    public final String LIZ;
    public Integer LIZIZ;

    @Override // com.ss.android.ugc.aweme.sharer.ui.ITipParams
    public final Integer LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.ITipParams
    public final void LIZIZ(Integer num) {
        this.LIZIZ = num;
    }

    public C1845840y1b(String text) {
        Integer numValueOf = Integer.valueOf(TipShowMoment.ON_SHARE_START.getValue());
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = numValueOf;
    }
}
