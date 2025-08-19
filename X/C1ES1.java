package X;

import android.util.JsonReader;
import com.facebook.keyframes.model.KFAnimation;
import java.io.IOException;
import java.util.Locale;

/* renamed from: X.1ES1, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ES1 {
    public static final C2285541ERh LIZ = new AbstractC2285721ERz<KFAnimation>() { // from class: X.1ERh
        @Override // X.AbstractC2285721ERz
        public final KFAnimation LIZIZ(JsonReader jsonReader) throws IOException {
            jsonReader.beginObject();
            C2285501ERd c2285501ERd = new C2285501ERd();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                switch (strNextName.hashCode()) {
                    case -1530780935:
                        if (!strNextName.equals("timing_curves")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285501ERd.LIZJ = C2285621ERp.LIZIZ(jsonReader);
                            break;
                        }
                    case -1413299531:
                        if (!strNextName.equals("anchor")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285501ERd.LIZLLL = C2285621ERp.LIZ(C2285621ERp.LIZIZ.LIZ(jsonReader));
                            break;
                        }
                    case -993141291:
                        if (!strNextName.equals("property")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285501ERd.LIZ = KFAnimation.PropertyType.valueOf(jsonReader.nextString().toUpperCase(Locale.US));
                            break;
                        }
                    case 594928386:
                        if (!strNextName.equals("key_values")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285501ERd.LIZIZ = C1ES2.LIZ.LIZ(jsonReader);
                            break;
                        }
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            return new KFAnimation(c2285501ERd.LIZ, c2285501ERd.LIZIZ, c2285501ERd.LIZLLL, c2285501ERd.LIZJ);
        }
    };
}
