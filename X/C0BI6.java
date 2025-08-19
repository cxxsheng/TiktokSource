package X;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0BI6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BI6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        Object obj = extras.get("live.intent.extra.PULL_SHARE_URL");
        if ((obj instanceof String) && !TextUtils.isEmpty((CharSequence) obj)) {
            extras.remove("live.intent.extra.PULL_SHARE_URL");
            C445490HSe.LIZIZ(extras, "live.intent.extra.PULL_SHARE_URL", new BinderC280170Ark(obj));
            intent.putExtras(extras);
        }
    }
}
