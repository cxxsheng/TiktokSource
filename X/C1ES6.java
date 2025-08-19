package X;

import android.util.JsonReader;
import java.io.IOException;

/* renamed from: X.1ES6, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ES6 {
    public static final C2285611ERo LIZ = new AbstractC2285721ERz<C1ERT>() { // from class: X.1ERo
        @Override // X.AbstractC2285721ERz
        public final C1ERT LIZIZ(JsonReader jsonReader) throws IOException {
            jsonReader.beginObject();
            C2285691ERw c2285691ERw = new C2285691ERw();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (!strNextName.equals("start_frame")) {
                    if (!strNextName.equals("data")) {
                        jsonReader.skipValue();
                    } else {
                        c2285691ERw.LIZIZ = C2285621ERp.LIZ.LIZ(jsonReader);
                    }
                } else {
                    c2285691ERw.LIZ = jsonReader.nextInt();
                }
            }
            jsonReader.endObject();
            return new C1ERT(c2285691ERw.LIZ, c2285691ERw.LIZIZ);
        }
    };
}
