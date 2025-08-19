package X;

import android.util.JsonReader;
import java.io.IOException;

/* renamed from: X.1ERf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285521ERf {
    public static C1ERS LIZ(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        C2285511ERe c2285511ERe = new C2285511ERe();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("color_start")) {
                if (!strNextName.equals("color_end")) {
                    jsonReader.skipValue();
                } else {
                    c2285511ERe.LIZIZ = C2285531ERg.LIZ(jsonReader);
                }
            } else {
                c2285511ERe.LIZ = C2285531ERg.LIZ(jsonReader);
            }
        }
        jsonReader.endObject();
        return new C1ERS(c2285511ERe.LIZ, c2285511ERe.LIZIZ);
    }
}
