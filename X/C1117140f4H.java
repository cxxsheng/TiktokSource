package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117140f4H {
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.HOME");
        AppJumpEntry.startActivity(context, intent, TokenCert.Companion.with("bpea-familiar_jump_to_home"));
    }
}
