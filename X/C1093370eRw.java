package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093370eRw {
    public static HashMap<String, Object> LIZ = new HashMap<>();

    public static void LIZIZ(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ.clear();
        LIZ = params;
    }

    public static void LIZ(SharePanelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String string = config.getSharePackage().getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        if (config.getSchemeType() != -1 && string.length() != 0) {
            LIZ.put("schema_type", Integer.valueOf(config.getSchemeType()));
            LIZ.put("enter_from", string);
        }
    }
}
