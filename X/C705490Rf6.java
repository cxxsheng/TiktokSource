package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;

/* renamed from: X.0Rf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705490Rf6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SensitiveApiManagement: call SensitiveApiAction: actionName: ");
        sb.append(str);
        sb.append(", params: ");
        sb.append(str2);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }
}
