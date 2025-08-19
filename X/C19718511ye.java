package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19718511ye {
    public static final boolean LIZ() {
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff == null || !c19766412Ff.LIZIZ) {
            return false;
        }
        return true;
    }

    public static final void onV1Event(C19766412Ff c19766412Ff, String tag, String label, String refer, long j) {
        String str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (c19766412Ff != null && (str = c19766412Ff.LIZJ) != null) {
            C1556780qVN c1556780qVN = C19718311yc.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("refer", refer);
            jSONObject.put("log_extra", c19766412Ff.LJFF);
            if (j > 0) {
                jSONObject.put("duration", j);
            }
            c1556780qVN.onV1Event(tag, label, jSONObject, str, null);
        }
    }
}
