package X;

import com.bytedance.android.live.network.LiveClient;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919980ZwH {
    @JvmStatic
    public static final LiveClient LIZ() {
        LiveClient liveClient = LiveClient.get();
        Intrinsics.checkNotNullExpressionValue(liveClient, "get(...)");
        return liveClient;
    }
}
