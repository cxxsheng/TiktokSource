package X;

import android.util.JsonReader;
import android.util.JsonToken;
import com.amap.api.col.s.cj;
import com.bytedance.lottie.LottieComposition;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367851Hfo {
    public static void LIZIZ(List<? extends C2367131Hee<?>> list) {
        int i;
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            C2367131Hee c2367131Hee = (C2367131Hee) arrayList.get(i2);
            i2++;
            c2367131Hee.LJFF = Float.valueOf(((C2367131Hee) arrayList.get(i2)).LJ);
        }
        C2367131Hee c2367131Hee2 = (C2367131Hee) arrayList.get(i);
        if (c2367131Hee2.LIZIZ == 0) {
            arrayList.remove(c2367131Hee2);
        }
    }

    public static List LIZ(float f, JsonReader jsonReader, LottieComposition lottieComposition, InterfaceC2368111HgE interfaceC2368111HgE) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            lottieComposition.LIZ("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals(cj.k)) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(C2367861Hfp.LIZ(jsonReader, lottieComposition, f, interfaceC2368111HgE, false));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(C2367861Hfp.LIZ(jsonReader, lottieComposition, f, interfaceC2368111HgE, true));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(C2367861Hfp.LIZ(jsonReader, lottieComposition, f, interfaceC2368111HgE, false));
            }
        }
        jsonReader.endObject();
        LIZIZ(arrayList);
        return arrayList;
    }
}
