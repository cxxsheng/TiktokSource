package X;

import com.GlobalProxyLancet;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* renamed from: X.0IGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468030IGw {
    public static volatile C468030IGw LIZIZ;
    public final OkHttpClient LIZ;

    public C468030IGw() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(2L, timeUnit);
        builder.readTimeout(2L, timeUnit);
        builder.writeTimeout(2L, timeUnit);
        this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
    }

    public static C468030IGw LIZ() {
        if (LIZIZ == null) {
            synchronized (C468030IGw.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C468030IGw();
                }
            }
        }
        return LIZIZ;
    }
}
