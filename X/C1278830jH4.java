package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.internal.Primitives;
import com.google.gson.stream.JsonReader;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jH4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278830jH4 implements IJsonConverter {
    public static final C1278830jH4 LIZ = new C1278830jH4();
    public static final Gson LIZIZ = new Gson();

    @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
    public final <T> String convertObjToJson(T t2) {
        String json = GsonProtectorUtils.toJson(LIZIZ, t2);
        Intrinsics.checkNotNullExpressionValue(json, "GSON_OBJ.toJson(`object`)");
        return json;
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
    public final <T> T convertJsonToObj(InputStream json, Class<T> cls) throws IOException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(cls, "cls");
        try {
            JsonReader jsonReader = new JsonReader(new InputStreamReader(json));
            T t2 = (T) Primitives.wrap(cls).cast(LIZIZ.fromJson(jsonReader, cls));
            jsonReader.close();
            json.close();
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.effectfetcher.EffectGsonConverter", "con1jtobj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
