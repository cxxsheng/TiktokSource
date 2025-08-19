package X;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.amap.api.col.s.cj;
import com.bytedance.lottie.LottieComposition;
import java.io.IOException;
import java.util.List;

/* renamed from: X.1Hfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367791Hfi {
    public static C2366461HdZ LIZ(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        boolean z;
        if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
            z = true;
            jsonReader.beginObject();
        } else {
            z = false;
        }
        C2367031HeU c2367031HeU = null;
        C2366791He6 c2366791He6 = null;
        C2366811He8 c2366811He8 = null;
        InterfaceC2367231Heo<PointF, PointF> interfaceC2367231HeoLIZIZ = null;
        C2366781He5 c2366781He5LIZ = null;
        C2366781He5 c2366781He5LIZ2 = null;
        C2366781He5 c2366781He5LIZ3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName.hashCode()) {
                case 97:
                    if (!strNextName.equals("a")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            if (jsonReader.nextName().equals(cj.k)) {
                                c2367031HeU = C2367811Hfk.LIZ(jsonReader, lottieComposition);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        break;
                    }
                case 111:
                    if (!strNextName.equals("o")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2366811He8 = C2367971Hg0.LIZIZ(jsonReader, lottieComposition);
                        break;
                    }
                case 112:
                    if (!strNextName.equals("p")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        interfaceC2367231HeoLIZIZ = C2367811Hfk.LIZIZ(jsonReader, lottieComposition);
                        break;
                    }
                case 114:
                    if (!strNextName.equals("r")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2366781He5LIZ = C2367971Hg0.LIZ(jsonReader, lottieComposition, false);
                        break;
                    }
                case 115:
                    if (!strNextName.equals("s")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2366791He6 = new C2366791He6((List<C2367131Hee<C2366471Hda>>) C2367851Hfo.LIZ(1.0f, jsonReader, lottieComposition, new InterfaceC2368111HgE<C2366471Hda>() { // from class: X.1Hg4
                            @Override // X.InterfaceC2368111HgE
                            public final C2366471Hda LIZ(JsonReader jsonReader2, float f) throws IOException {
                                boolean z2;
                                if (jsonReader2.peek() == JsonToken.BEGIN_ARRAY) {
                                    z2 = true;
                                    jsonReader2.beginArray();
                                } else {
                                    z2 = false;
                                }
                                float fNextDouble = (float) jsonReader2.nextDouble();
                                float fNextDouble2 = (float) jsonReader2.nextDouble();
                                while (jsonReader2.hasNext()) {
                                    jsonReader2.skipValue();
                                }
                                if (z2) {
                                    jsonReader2.endArray();
                                }
                                return new C2366471Hda((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
                            }
                        }));
                        break;
                    }
                case 3242:
                    if (!strNextName.equals("eo")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2366781He5LIZ3 = C2367971Hg0.LIZ(jsonReader, lottieComposition, false);
                        break;
                    }
                case 3656:
                    if (!strNextName.equals("rz")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        lottieComposition.LIZ("Lottie doesn't support 3D layers.");
                        c2366781He5LIZ = C2367971Hg0.LIZ(jsonReader, lottieComposition, false);
                        break;
                    }
                case 3676:
                    if (!strNextName.equals("so")) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2366781He5LIZ2 = C2367971Hg0.LIZ(jsonReader, lottieComposition, false);
                        break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (z) {
            jsonReader.endObject();
        }
        if (c2367031HeU == null) {
            c2367031HeU = new C2367031HeU();
        }
        if (c2366791He6 == null) {
            c2366791He6 = new C2366791He6(new C2366471Hda(1.0f, 1.0f));
        }
        if (c2366811He8 == null) {
            c2366811He8 = new C2366811He8();
        }
        return new C2366461HdZ(c2367031HeU, interfaceC2367231HeoLIZIZ, c2366791He6, c2366781He5LIZ, c2366811He8, c2366781He5LIZ2, c2366781He5LIZ3);
    }
}
