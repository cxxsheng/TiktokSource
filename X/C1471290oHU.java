package X;

import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471290oHU extends AbstractC1471270oHS {
    public final String LIZIZ;
    public final String LIZJ;

    @Override // X.AbstractC1471270oHS
    public final boolean LIZ() {
        return IsNotNullOrEmptyKt.isNotNullOrEmpty(this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1471290oHU(String description, String reviewStatus, String customizedCoverUrl) {
        super(description);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(reviewStatus, "reviewStatus");
        Intrinsics.checkNotNullParameter(customizedCoverUrl, "customizedCoverUrl");
        this.LIZIZ = reviewStatus;
        this.LIZJ = customizedCoverUrl;
    }
}
