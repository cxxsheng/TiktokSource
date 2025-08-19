package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032090cr6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        ECLogService.INSTANCE.tag(tag).d(desc);
    }
}
