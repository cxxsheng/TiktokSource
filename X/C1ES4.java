package X;

import android.util.JsonReader;
import com.GlobalProxyLancet;
import java.io.IOException;

/* renamed from: X.1ES4, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ES4 {
    public static final C2285601ERn LIZ = new AbstractC2285721ERz<C1ERZ>() { // from class: X.1ERn
        @Override // X.AbstractC2285721ERz
        public final C1ERZ LIZIZ(JsonReader jsonReader) throws IOException {
            jsonReader.beginObject();
            C1ES0 c1es0 = new C1ES0();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (!strNextName.equals("start_frame")) {
                    if (!strNextName.equals("data")) {
                        jsonReader.skipValue();
                    } else {
                        c1es0.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jsonReader.nextString());
                    }
                } else {
                    c1es0.LIZ = jsonReader.nextInt();
                }
            }
            jsonReader.endObject();
            return new C1ERZ(c1es0.LIZ, c1es0.LIZIZ);
        }
    };
}
