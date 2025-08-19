package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ros, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711550Ros {
    public static final void LIZ(Intent intent, CreationData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (intent != null && intent.hasExtra("preview_show_type")) {
            Map<String, String> passthoughMobParams = data.getEditReportModel().getPassthoughMobParams();
            String stringExtra = intent.getStringExtra("preview_show_type");
            if (stringExtra == null) {
                stringExtra = "";
            }
            passthoughMobParams.put("preview_show_type", stringExtra);
        }
    }
}
