package X;

import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.PinCommentApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595160rVH {
    public static final /* synthetic */ C1595160rVH LIZ = new C1595160rVH();

    public static PinCommentApi LIZ() {
        Object service = LiveClient.get().getService(PinCommentApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return (PinCommentApi) service;
    }
}
