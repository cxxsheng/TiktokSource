package X;

import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.LottieComposition;
import com.amap.api.col.s.cj;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367821Hfl {
    public static <T> void LIZIZ(List<? extends C2367121Hed<T>> list) {
        int i;
        T t2;
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            if (C2368421Hgj.LIZJ.LJIIJ) {
                C2367121Hed c2367121Hed = (C2367121Hed) arrayList.get(i2);
                C2367121Hed c2367121Hed2 = (C2367121Hed) arrayList.get(i2 + 1);
                c2367121Hed.LJFF = Float.valueOf(c2367121Hed2.LJ);
                if (c2367121Hed.LIZJ == null && (t2 = c2367121Hed2.LIZIZ) != null) {
                    c2367121Hed.LIZJ = t2;
                    if (c2367121Hed instanceof C2367151Heg) {
                        ((C2367151Heg) c2367121Hed).LIZLLL();
                    }
                }
            } else {
                ((C2367121Hed) arrayList.get(i2)).LJFF = Float.valueOf(((C2367121Hed) arrayList.get(i2 + 1)).LJ);
            }
            i2++;
        }
        C2367121Hed c2367121Hed3 = (C2367121Hed) arrayList.get(i);
        if (C2368421Hgj.LIZJ.LJIIJ) {
            if ((c2367121Hed3.LIZIZ == null || c2367121Hed3.LIZJ == null) && arrayList.size() > 1) {
                arrayList.remove(c2367121Hed3);
                return;
            }
            return;
        }
        if (c2367121Hed3.LIZIZ != null) {
            return;
        }
        arrayList.remove(c2367121Hed3);
    }

    public static List LIZ(float f, JsonReader jsonReader, LottieComposition lottieComposition, InterfaceC2368101HgD interfaceC2368101HgD) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            lottieComposition.addWarning("Lottie doesn't support expressions.");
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
                    arrayList.add(C2367871Hfq.LIZ(jsonReader, lottieComposition, f, interfaceC2368101HgD, false));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(C2367871Hfq.LIZ(jsonReader, lottieComposition, f, interfaceC2368101HgD, true));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(C2367871Hfq.LIZ(jsonReader, lottieComposition, f, interfaceC2368101HgD, false));
            }
        }
        jsonReader.endObject();
        LIZIZ(arrayList);
        return arrayList;
    }
}
