package X;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.amap.api.col.s.cj;
import com.bytedance.lottie.LottieComposition;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.1Hfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367811Hfk {
    public static C2367031HeU LIZ(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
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
                arrayList.add(new C2367141Hef(lottieComposition, C2367861Hfp.LIZ(jsonReader, lottieComposition, C2367381Hf3.LIZLLL(), new InterfaceC2368111HgE<PointF>() { // from class: X.1HgC
                    @Override // X.InterfaceC2368111HgE
                    public final PointF LIZ(JsonReader jsonReader2, float f) {
                        return C2367921Hfv.LIZIZ(jsonReader2, f);
                    }
                }, z)));
            }
            jsonReader.endArray();
            C2367851Hfo.LIZIZ(arrayList);
        } else {
            arrayList.add(new C2367131Hee(C2367921Hfv.LIZIZ(jsonReader, C2367381Hf3.LIZLLL())));
        }
        return new C2367031HeU(arrayList);
    }

    public static InterfaceC2367231Heo<PointF, PointF> LIZIZ(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        jsonReader.beginObject();
        C2367031HeU c2367031HeULIZ = null;
        final C2366781He5 c2366781He5LIZ = null;
        final C2366781He5 c2366781He5LIZ2 = null;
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
                        c2367031HeULIZ = LIZ(jsonReader, lottieComposition);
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
                        c2366781He5LIZ = C2367971Hg0.LIZ(jsonReader, lottieComposition, true);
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
                        c2366781He5LIZ2 = C2367971Hg0.LIZ(jsonReader, lottieComposition, true);
                        break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            lottieComposition.LIZ("Lottie doesn't support expressions.");
        }
        if (c2367031HeULIZ != null) {
            return c2367031HeULIZ;
        }
        return new InterfaceC2367231Heo<PointF, PointF>(c2366781He5LIZ, c2366781He5LIZ2) { // from class: X.1HdI
            public final C2366781He5 LIZ;
            public final C2366781He5 LIZIZ;

            @Override // X.InterfaceC2367231Heo
            public final AbstractC2367101Heb<PointF, PointF> LIZ() {
                final C2366831HeA c2366831HeA = (C2366831HeA) this.LIZ.LIZ();
                final C2366831HeA c2366831HeA2 = (C2366831HeA) this.LIZIZ.LIZ();
                return new AbstractC2367101Heb<PointF, PointF>(c2366831HeA, c2366831HeA2) { // from class: X.1HdN
                    public final PointF LJI;
                    public final AbstractC2367101Heb<Float, Float> LJII;
                    public final AbstractC2367101Heb<Float, Float> LJIIIIZZ;

                    @Override // X.AbstractC2367101Heb
                    public final PointF LJ() {
                        return this.LJI;
                    }

                    @Override // X.AbstractC2367101Heb
                    public final void LJII(float f) {
                        this.LJII.LJII(f);
                        this.LJIIIIZZ.LJII(f);
                        this.LJI.set(this.LJII.LJ().floatValue(), this.LJIIIIZZ.LJ().floatValue());
                        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
                            ((InterfaceC2366281HdH) ((ArrayList) this.LIZ).get(i)).onValueChanged();
                        }
                    }

                    @Override // X.AbstractC2367101Heb
                    public final PointF LJFF(C2367131Hee<PointF> c2367131Hee, float f) {
                        return this.LJI;
                    }

                    {
                        super(Collections.emptyList());
                        this.LJI = new PointF();
                        this.LJII = c2366831HeA;
                        this.LJIIIIZZ = c2366831HeA2;
                        LJII(this.LIZLLL);
                    }
                };
            }

            {
                this.LIZ = c2366781He5LIZ;
                this.LIZIZ = c2366781He5LIZ2;
            }
        };
    }
}
