package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291530jbY<T> extends AbstractC1291580jbd<T> {
    public static final Charset LIZJ = Charset.forName("UTF-8");
    public final Converter<T, TypedOutput> LIZ;
    public final Type LIZIZ;

    public C1291530jbY(Converter converter, Type type) {
        this.LIZ = converter;
        this.LIZIZ = type;
    }

    @Override // X.AbstractC1291580jbd
    public final void LIZ(C1291640jbj c1291640jbj, final T t2) {
        if (t2 != null) {
            c1291640jbj.LIZJ = "application/json; charset=UTF-8";
            c1291640jbj.LJI = new C12Z8() { // from class: X.0jbW
                @Override // X.C12Z8
                public final byte[] encode() {
                    C1291530jbY c1291530jbY = this.LIZ;
                    Object obj = t2;
                    c1291530jbY.getClass();
                    try {
                        if (obj instanceof JSONObject) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) obj).getBytes(Charset.forName("UTF-8"));
                        }
                        if (obj instanceof JSONArray) {
                            return ((JSONArray) obj).toString().getBytes(Charset.forName("UTF-8"));
                        }
                        Gson gsonProvideUploadLinkGson = ((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).provideUploadLinkGson();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                        JsonWriter jsonWriterNewJsonWriter = ((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).provideUploadLinkGson().newJsonWriter(new OutputStreamWriter(byteArrayOutputStream, C1291530jbY.LIZJ));
                        gsonProvideUploadLinkGson.getAdapter(TypeToken.get(c1291530jbY.LIZIZ)).write(jsonWriterNewJsonWriter, obj);
                        jsonWriterNewJsonWriter.close();
                        return byteArrayOutputStream.toByteArray();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.par14", "lam50", "java/lang/Exception", ProfileManager.VERSION);
                        throw new RuntimeException("Unable to convert " + obj + " to TypedOutput", e);
                    }
                }
            };
            return;
        }
        throw new IllegalArgumentException("Body parameter value must not be null.");
    }
}
