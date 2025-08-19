package X;

import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335030Cy2 {
    public static AnchorV4Param LIZ(String sessionId, V4NativeParams nativeParams) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        return new AnchorV4Param(sessionId, nativeParams);
    }
}
