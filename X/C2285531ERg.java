package X;

import android.util.JsonReader;
import java.io.IOException;

/* renamed from: X.1ERg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285531ERg {
    public static C1ERR LIZ(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        C2285491ERc c2285491ERc = new C2285491ERc();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("timing_curves")) {
                if (!strNextName.equals("key_values")) {
                    jsonReader.skipValue();
                } else {
                    c2285491ERc.LIZ = C1ES4.LIZ.LIZ(jsonReader);
                }
            } else {
                c2285491ERc.LIZIZ = C2285621ERp.LIZIZ(jsonReader);
            }
        }
        jsonReader.endObject();
        return new C1ERR(c2285491ERc.LIZ, c2285491ERc.LIZIZ);
    }
}
