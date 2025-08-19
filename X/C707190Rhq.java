package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707190Rhq {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerSourceManager  ");
        sb.append(msg);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }
}
