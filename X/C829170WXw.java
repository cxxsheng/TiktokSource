package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829170WXw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str, Cert cert) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) systemService, cert, ClipData.newPlainText(null, str));
    }
}
