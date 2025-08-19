package X;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.LottieComposition;
import com.amap.api.col.s.cj;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.1Hfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367801Hfj {
    public static C2367021HeT LIZ(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new C2367151Heg(lottieComposition, C2367871Hfq.LIZ(jsonReader, lottieComposition, C2367371Hf2.LIZLLL(), C2368081HgB.LIZ, z)));
            }
            jsonReader.endArray();
            C2367821Hfl.LIZIZ(arrayList);
        } else {
            arrayList.add(new C2367121Hed(C2367911Hfu.LIZIZ(jsonReader, C2367371Hf2.LIZLLL())));
        }
        return new C2367021HeT(arrayList);
    }

    public static InterfaceC2367221Hen<PointF, PointF> LIZIZ(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        jsonReader.beginObject();
        C2367021HeT c2367021HeTLIZ = null;
        final C2366901HeH c2366901HeHLIZ = null;
        final C2366901HeH c2366901HeHLIZ2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName.hashCode()) {
                case 107:
                    if (!strNextName.equals(cj.k)) {
                        jsonReader.skipValue();
                        break;
                    } else {
                        c2367021HeTLIZ = LIZ(jsonReader, lottieComposition);
                        break;
                    }
                case 120:
                    if (!strNextName.equals("x")) {
                        jsonReader.skipValue();
                        break;
                    } else if (jsonReader.peek() == JsonToken.STRING) {
                        jsonReader.skipValue();
                        z = true;
                        break;
                    } else {
                        c2366901HeHLIZ = C2367961Hfz.LIZ(jsonReader, lottieComposition, true);
                        break;
                    }
                case BuildConfig.VERSION_CODE /* 121 */:
                    if (!strNextName.equals("y")) {
                        jsonReader.skipValue();
                        break;
                    } else if (jsonReader.peek() == JsonToken.STRING) {
                        jsonReader.skipValue();
                        z = true;
                        break;
                    } else {
                        c2366901HeHLIZ2 = C2367961Hfz.LIZ(jsonReader, lottieComposition, true);
                        break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            lottieComposition.addWarning("Lottie doesn't support expressions.");
        }
        if (c2367021HeTLIZ != null) {
            return c2367021HeTLIZ;
        }
        return new InterfaceC2367221Hen<PointF, PointF>(c2366901HeHLIZ, c2366901HeHLIZ2) { // from class: X.1Hd6
            public final C2366901HeH LIZ;
            public final C2366901HeH LIZIZ;

            @Override // X.InterfaceC2367221Hen
            public final AbstractC2367111Hec<PointF, PointF> LIZ() {
                final C2366971HeO c2366971HeO = (C2366971HeO) this.LIZ.LIZ();
                final C2366971HeO c2366971HeO2 = (C2366971HeO) this.LIZIZ.LIZ();
                return new AbstractC2367111Hec<PointF, PointF>(c2366971HeO, c2366971HeO2) { // from class: X.1HdM
                    public final PointF LJIIJ;
                    public final AbstractC2367111Hec<Float, Float> LJIIJJI;
                    public final AbstractC2367111Hec<Float, Float> LJIIL;

                    @Override // X.AbstractC2367111Hec
                    public final PointF LJI() {
                        return this.LJIIJ;
                    }

                    @Override // X.AbstractC2367111Hec
                    public final void LJIIIZ(float f) {
                        this.LJIIJJI.LJIIIZ(f);
                        this.LJIIL.LJIIIZ(f);
                        this.LJIIJ.set(this.LJIIJJI.LJI().floatValue(), this.LJIIL.LJI().floatValue());
                        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
                            ((C1HXM) ((ArrayList) this.LIZ).get(i)).onValueChanged();
                        }
                    }

                    @Override // X.AbstractC2367111Hec
                    public final PointF LJII(C2367121Hed<PointF> c2367121Hed, float f) {
                        return this.LJIIJ;
                    }

                    {
                        super(Collections.emptyList());
                        this.LJIIJ = new PointF();
                        this.LJIIJJI = c2366971HeO;
                        this.LJIIL = c2366971HeO2;
                        LJIIIZ(this.LJ);
                    }
                };
            }

            {
                this.LIZ = c2366901HeHLIZ;
                this.LIZIZ = c2366901HeHLIZ2;
            }
        };
    }
}
