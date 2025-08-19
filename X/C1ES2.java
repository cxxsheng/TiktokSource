package X;

import android.util.JsonReader;
import java.io.IOException;

/* renamed from: X.1ES2, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ES2 {
    public static final C2285561ERj LIZ = new AbstractC2285721ERz<C1ERV>() { // from class: X.1ERj
        @Override // X.AbstractC2285721ERz
        public final C1ERV LIZIZ(JsonReader jsonReader) throws IOException {
            jsonReader.beginObject();
            C2285701ERx c2285701ERx = new C2285701ERx();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (!strNextName.equals("start_frame")) {
                    if (!strNextName.equals("data")) {
                        jsonReader.skipValue();
                    } else {
                        c2285701ERx.LIZIZ = C2285621ERp.LIZ(C2285621ERp.LIZIZ.LIZ(jsonReader));
                    }
                } else {
                    c2285701ERx.LIZ = jsonReader.nextInt();
                }
            }
            jsonReader.endObject();
            return new C1ERV(c2285701ERx.LIZ, c2285701ERx.LIZIZ);
        }
    };
}
