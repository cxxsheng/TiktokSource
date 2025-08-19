package X;

import com.GlobalProxyLancet;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* renamed from: X.0IGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468040IGx {
    public static volatile C468040IGx LIZIZ;
    public final OkHttpClient LIZ;

    public C468040IGx() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(2L, timeUnit);
        builder.readTimeout(2L, timeUnit);
        builder.writeTimeout(2L, timeUnit);
        this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
    }

    public static C468040IGx LIZ() {
        if (LIZIZ == null) {
            synchronized (C468040IGx.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C468040IGx();
                }
            }
        }
        return LIZIZ;
    }
}
