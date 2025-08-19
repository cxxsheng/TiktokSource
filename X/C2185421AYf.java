package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185421AYf extends C2185381AYb {
    public final String LJI;
    public final int LJII;
    public VideoItemParams LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2185421AYf(String videoItemId, String orderNumber) {
        super("", orderNumber);
        Intrinsics.checkNotNullParameter(videoItemId, "videoItemId");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        this.LJI = videoItemId;
        this.LJII = 1;
    }
}
