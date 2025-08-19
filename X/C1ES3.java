package X;

import android.util.JsonReader;
import java.io.IOException;

/* renamed from: X.1ES3, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ES3 {
    public static final C2285571ERk LIZ = new AbstractC2285721ERz<C1ERI>() { // from class: X.1ERk
        @Override // X.AbstractC2285721ERz
        public final C1ERI LIZIZ(JsonReader jsonReader) throws IOException {
            jsonReader.beginObject();
            C2285681ERv c2285681ERv = new C2285681ERv();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                switch (strNextName.hashCode()) {
                    case 314070383:
                        if (!strNextName.equals("animations")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285681ERv.LIZJ = C1ES1.LIZ.LIZ(jsonReader);
                            break;
                        }
                    case 506361563:
                        if (!strNextName.equals("group_id")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285681ERv.LIZ = jsonReader.nextInt();
                            break;
                        }
                    case 1394981546:
                        if (!strNextName.equals("parent_group")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285681ERv.LIZIZ = jsonReader.nextInt();
                            break;
                        }
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            return new C1ERI(c2285681ERv.LIZ, c2285681ERv.LIZIZ, c2285681ERv.LIZJ);
        }
    };
}
