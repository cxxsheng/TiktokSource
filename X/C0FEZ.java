package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FEZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transfer_owner: ");
        sb.append(msg);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static void LIZ(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th == null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transfer_owner: ");
            sb.append(msg);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("transfer_owner: ");
        sb2.append(msg);
        IMLog2.LIZLLL(iMModuleTag2, StringBuilderCache.release(sb2), th);
    }
}
