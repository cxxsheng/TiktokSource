package X;

import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029H {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, C029F rnSchemaBuilder) {
        String strLIZLLL;
        String strLIZLLL2;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(rnSchemaBuilder, "rnSchemaBuilder");
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = new HashMap<>();
        if (z) {
            strLIZLLL = rnSchemaBuilder.LIZLLL("loading_bgcolor_dark");
            strLIZLLL2 = rnSchemaBuilder.LIZLLL("bg_theme_dark");
            strLIZJ = rnSchemaBuilder.LIZJ("url", "loading_bgcolor_dark");
        } else {
            strLIZLLL = rnSchemaBuilder.LIZLLL("loading_bgcolor_light");
            strLIZLLL2 = rnSchemaBuilder.LIZLLL("bg_theme_light");
            strLIZJ = rnSchemaBuilder.LIZJ("url", "loading_bgcolor_light");
        }
        if (!TextUtils.isEmpty(strLIZLLL)) {
            Intrinsics.checkNotNull(strLIZLLL);
            map.put("loading_bgcolor", strLIZLLL);
        }
        if (!TextUtils.isEmpty(strLIZLLL2)) {
            Intrinsics.checkNotNull(strLIZLLL2);
            map.put("bg_theme", strLIZLLL2);
        }
        if (!TextUtils.isEmpty(strLIZJ)) {
            Intrinsics.checkNotNull(strLIZJ);
            map2.put("loading_bgcolor", strLIZJ);
        }
        rnSchemaBuilder.LJ("rn_schema", map);
        rnSchemaBuilder.LJ("url", map2);
    }
}
