package X;

import android.util.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* renamed from: X.1ERi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285551ERi {
    public static C2285481ERb LIZ(InputStream inputStream) throws IOException {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream));
        jsonReader.beginObject();
        C2285661ERt c2285661ERt = new C2285661ERt();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName.hashCode()) {
                case -1872643448:
                    if (!strNextName.equals("canvas_size")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2285661ERt.LJ = C2285621ERp.LIZ(C2285621ERp.LIZIZ.LIZ(jsonReader));
                        break;
                    }
                case -290659267:
                    if (!strNextName.equals("features")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2285661ERt.LIZJ = C1ES5.LIZ.LIZ(jsonReader);
                        break;
                    }
                case -270583694:
                    if (!strNextName.equals("frame_rate")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2285661ERt.LIZ = jsonReader.nextInt();
                        break;
                    }
                case 106079:
                    if (!strNextName.equals("key")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        jsonReader.nextInt();
                        break;
                    }
                case 511278831:
                    if (!strNextName.equals("animation_groups")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2285661ERt.LIZLLL = C1ES3.LIZ.LIZ(jsonReader);
                        break;
                    }
                case 1301359490:
                    if (!strNextName.equals("animation_frame_count")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2285661ERt.LIZIZ = jsonReader.nextInt();
                        break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new C2285481ERb(c2285661ERt.LIZ, c2285661ERt.LIZIZ, c2285661ERt.LIZJ, c2285661ERt.LIZLLL, c2285661ERt.LJ);
    }
}
