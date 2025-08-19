package X;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1ERz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2285721ERz<T> {
    public abstract T LIZIZ(JsonReader jsonReader);

    public final List<T> LIZ(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(LIZIZ(jsonReader));
        }
        jsonReader.endArray();
        return arrayList;
    }
}
