package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826880WPb {
    static {
        TokenCert.with("bpea-clipprimaryutil_clipboard");
    }

    public static void LIZ(CharSequence charSequence, TokenCert tokenCert) {
        ClipData clip = ClipData.newPlainText(charSequence, charSequence);
        Intrinsics.checkNotNullParameter(clip, "clip");
        Object systemService = HostProxy.getHostService().getHostContext().getAppContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardEntry.Companion.setPrimaryClip((ClipboardManager) systemService, clip, tokenCert);
    }
}
