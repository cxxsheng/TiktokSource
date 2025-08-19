package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1834810xjo {
    public static void LIZ(IMLog2 iMLog2, String message) {
        Intrinsics.checkNotNullParameter(iMLog2, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        IMModuleTag iMModuleTag = IMModuleTag.OPEN_GROUP_SCHEMA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImLog, ");
        sb.append(message);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
    }
}
