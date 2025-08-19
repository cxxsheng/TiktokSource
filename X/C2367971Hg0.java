package X;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* renamed from: X.1Hg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367971Hg0 {
    public static C2366811He8 LIZIZ(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new C2366811He8(C2367851Hfo.LIZ(1.0f, jsonReader, lottieComposition, new InterfaceC2368111HgE<Integer>() { // from class: X.1Hg7
            @Override // X.InterfaceC2368111HgE
            public final Integer LIZ(JsonReader jsonReader2, float f) {
                return Integer.valueOf(Math.round(C2367921Hfv.LIZLLL(jsonReader2) * f));
            }
        }));
    }

    public static C2366871HeE LIZJ(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new C2366871HeE(C2367851Hfo.LIZ(C2367381Hf3.LIZLLL(), jsonReader, lottieComposition, new InterfaceC2368111HgE<PointF>() { // from class: X.1Hfy
            @Override // X.InterfaceC2368111HgE
            public final PointF LIZ(JsonReader jsonReader2, float f) throws IOException {
                JsonToken jsonTokenPeek = jsonReader2.peek();
                if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                    return C2367921Hfv.LIZIZ(jsonReader2, f);
                }
                if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
                    return C2367921Hfv.LIZIZ(jsonReader2, f);
                }
                if (jsonTokenPeek == JsonToken.NUMBER) {
                    PointF pointF = new PointF(((float) jsonReader2.nextDouble()) * f, ((float) jsonReader2.nextDouble()) * f);
                    while (jsonReader2.hasNext()) {
                        jsonReader2.skipValue();
                    }
                    return pointF;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cannot convert json to point. Next token is ");
                sb.append(jsonTokenPeek);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }));
    }

    public static C2366781He5 LIZ(JsonReader jsonReader, LottieComposition lottieComposition, boolean z) {
        float fLIZLLL;
        if (z) {
            fLIZLLL = C2367381Hf3.LIZLLL();
        } else {
            fLIZLLL = 1.0f;
        }
        return new C2366781He5(C2367851Hfo.LIZ(fLIZLLL, jsonReader, lottieComposition, new InterfaceC2368111HgE<Float>() { // from class: X.1HgA
            @Override // X.InterfaceC2368111HgE
            public final Float LIZ(JsonReader jsonReader2, float f) {
                return Float.valueOf(C2367921Hfv.LIZLLL(jsonReader2) * f);
            }
        }));
    }
}
