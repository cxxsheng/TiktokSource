package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614840NxH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ECLogService.INSTANCE.tag("STORE_AUTO_SIZE").d(info);
    }
}
