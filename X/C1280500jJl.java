package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* renamed from: X.0jJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280500jJl implements IJsonConverter {
    public final Gson LIZ;

    public static C1280500jJl LIZ() {
        return new C1280500jJl(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson());
    }

    public C1280500jJl(Gson gson) {
        this.LIZ = gson;
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
    public final <T> String convertObjToJson(T t2) {
        if (t2 == null) {
            return null;
        }
        try {
            return GsonProtectorUtils.toJson(this.LIZ, t2);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.jso7", "con1objtj", "java/lang/NullPointerException", ProfileManager.VERSION);
            C1G59.LJI(C1DWT.LIZIZ, O.C("JsonConvertImpl convertObjToJson fail : ", e.toString()));
            return null;
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
    public final <T> T convertJsonToObj(InputStream inputStream, Class<T> cls) throws Throwable {
        JsonReader jsonReader;
        JsonReader jsonReader2 = null;
        try {
            try {
                jsonReader = new JsonReader(new InputStreamReader(inputStream));
            } catch (JsonSyntaxException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            T t2 = (T) this.LIZ.fromJson(jsonReader, cls);
            try {
                jsonReader.close();
                return t2;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.eff1.jso7", "con1jtobj", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return t2;
            }
        } catch (JsonSyntaxException e3) {
            e = e3;
            jsonReader2 = jsonReader;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.jso7", "con1jtobj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JsonConvertImpl convert fail : ");
            sb.append(e.toString());
            C1G59.LJI(c1dwt, StringBuilderCache.release(sb));
            throw e;
        } catch (Throwable th2) {
            th = th2;
            jsonReader2 = jsonReader;
            if (jsonReader2 != null) {
                try {
                    jsonReader2.close();
                    throw th;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.eff1.jso7", "con1jtobj", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    throw th;
                }
            }
            throw th;
        }
    }
}
