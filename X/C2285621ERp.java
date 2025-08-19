package X;

import android.util.JsonReader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1ERp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285621ERp {
    public static final C2285671ERu LIZ = new AbstractC2285721ERz<String>() { // from class: X.1ERu
        @Override // X.AbstractC2285721ERz
        public final String LIZIZ(JsonReader jsonReader) {
            return jsonReader.nextString();
        }
    };
    public static final C2285631ERq LIZIZ = new AbstractC2285721ERz<Float>() { // from class: X.1ERq
        @Override // X.AbstractC2285721ERz
        public final Float LIZIZ(JsonReader jsonReader) {
            return Float.valueOf((float) jsonReader.nextDouble());
        }
    };
    public static final C2285641ERr LIZJ = new AbstractC2285721ERz<List<Float>>() { // from class: X.1ERr
        @Override // X.AbstractC2285721ERz
        public final List<Float> LIZIZ(JsonReader jsonReader) {
            return C2285621ERp.LIZIZ.LIZ(jsonReader);
        }
    };
    public static final C2285651ERs LIZLLL = new AbstractC2285721ERz<List<List<Float>>>() { // from class: X.1ERs
        @Override // X.AbstractC2285721ERz
        public final List<List<Float>> LIZIZ(JsonReader jsonReader) {
            return C2285621ERp.LIZJ.LIZ(jsonReader);
        }
    };

    public static float[] LIZ(List<Float> list) {
        float[] fArr = new float[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            fArr[i] = list.get(i).floatValue();
        }
        return fArr;
    }

    public static float[][][] LIZIZ(JsonReader jsonReader) {
        ArrayList arrayList = (ArrayList) LIZLLL.LIZ(jsonReader);
        float[][][] fArr = new float[arrayList.size()][][];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            int size2 = ((List) arrayList.get(0)).size();
            float[][] fArr2 = new float[size2][];
            for (int i2 = 0; i2 < size2; i2++) {
                fArr2[i2] = LIZ((List) ((List) arrayList.get(i)).get(i2));
            }
            fArr[i] = fArr2;
        }
        return fArr;
    }
}
