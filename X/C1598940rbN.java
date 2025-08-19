package X;

import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598940rbN {
    public final IMediaLinkOutService LIZ;

    public final boolean LIZ() {
        return this.LIZ.isMediaLinkOn();
    }

    public final void LIZIZ() {
        this.LIZ.onClickLinkIcon();
    }

    public C1598940rbN(IMediaLinkOutService real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }
}
