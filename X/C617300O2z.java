package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0O2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617300O2z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BcmParams bcm, String str) {
        JSONObject jSONObjectLJ;
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        if (str != null && (jSONObjectLJ = C1027390cjW.LJ(str)) != null) {
            Iterator<String> itKeys = jSONObjectLJ.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObjectLJ.optString(next);
                Intrinsics.checkNotNull(next);
                bcm.put(next, strOptString);
            }
        }
    }
}
