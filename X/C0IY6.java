package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IY6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IY6 {
    public static final /* synthetic */ int LIZ = 0;

    public static Bundle LIZ(long j, String jsFile, String result) {
        Intrinsics.checkNotNullParameter(jsFile, "jsFile");
        Intrinsics.checkNotNullParameter(result, "result");
        Bundle bundle = new Bundle();
        bundle.putString("phase", "on_js_loaded");
        bundle.putString("js_file", jsFile);
        bundle.putString("result_type", result);
        bundle.putLong("duration", j);
        bundle.putLong("timestamp", System.currentTimeMillis());
        return bundle;
    }
}
