package X;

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

/* renamed from: X.0jH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278850jH6 implements IJsonConverter {
    @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
    public final <T> String convertObjToJson(T t2) {
        return GsonProtectorUtils.toJson(new Gson(), t2);
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
    public final <T> T convertJsonToObj(InputStream json, Class<T> cls) throws IOException {
        Intrinsics.checkNotNullParameter(json, "json");
        Gson gson = new Gson();
        try {
            JsonReader jsonReader = new JsonReader(new InputStreamReader(json));
            T t2 = (T) Primitives.wrap(cls).cast(gson.fromJson(jsonReader, cls));
            jsonReader.close();
            json.close();
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.com.jso33", "con1jtobj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
