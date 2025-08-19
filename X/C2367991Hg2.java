package X;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* renamed from: X.1Hg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367991Hg2 implements InterfaceC2368101HgD<C2366481Hdb> {
    public static final C2367991Hg2 LIZ = new C2367991Hg2();

    @Override // X.InterfaceC2368101HgD
    public final C2366481Hdb LIZ(JsonReader jsonReader, float f) throws IOException {
        boolean z;
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            z = true;
            jsonReader.beginArray();
        } else {
            z = false;
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new C2366481Hdb((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }
}
