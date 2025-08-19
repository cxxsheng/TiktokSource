package X;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* renamed from: X.1Hfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367941Hfx implements InterfaceC2368101HgD<PointF> {
    public static final C2367941Hfx LIZ = new C2367941Hfx();

    @Override // X.InterfaceC2368101HgD
    public final PointF LIZ(JsonReader jsonReader, float f) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
            return C2367911Hfu.LIZIZ(jsonReader, f);
        }
        if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
            return C2367911Hfu.LIZIZ(jsonReader, f);
        }
        if (jsonTokenPeek == JsonToken.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot convert json to point. Next token is ");
        sb.append(jsonTokenPeek);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
