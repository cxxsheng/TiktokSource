package X;

import com.bytedance.android.livesdk.config.link.PkLinkABUtils;

/* renamed from: X.0COm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C317130COm {
    public final boolean LIZ() {
        return PkLinkABUtils.INSTANCE.canOpenAudienceLinkInPk();
    }

    public final boolean LIZIZ() {
        return PkLinkABUtils.INSTANCE.canStartPkWithAudience();
    }

    public final boolean LIZJ() {
        return PkLinkABUtils.INSTANCE.guestLinkLimitedByDevice();
    }
}
