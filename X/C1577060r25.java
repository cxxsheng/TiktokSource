package X;

import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.comment.share.api.InteractivityShareApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577060r25 {
    public static final /* synthetic */ C1577060r25 LIZ = new C1577060r25();

    public static InteractivityShareApi LIZ() {
        Object service = LiveClient.get().getService(InteractivityShareApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return (InteractivityShareApi) service;
    }
}
