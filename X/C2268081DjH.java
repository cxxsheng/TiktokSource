package X;

import com.GlobalProxyLancet;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* renamed from: X.1DjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268081DjH {
    public final OkHttpClient LIZ;
    public InterfaceC2268101DjJ LIZIZ;

    public C2268081DjH() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.connectTimeout(60000L, timeUnit);
        builder.readTimeout(60000L, timeUnit);
        builder.followRedirects(true);
        this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
    }
}
