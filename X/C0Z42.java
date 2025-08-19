package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiSchemaConfig;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Z42, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z42 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        String strLIZ = ((C1204020hKP) SearchAiSchemaConfig.LIZIZ.getValue()).LIZ();
        if (str != null && str.length() != 0 && strLIZ != null && strLIZ.length() != 0) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strLIZ, false, 2, (Object) null)) {
                return true;
            }
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) C1203720hJv.LIZJ, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
