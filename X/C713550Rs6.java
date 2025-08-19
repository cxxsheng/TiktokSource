package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713550Rs6 {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[effect_platform], ");
        sb.append(msg);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
    }
}
