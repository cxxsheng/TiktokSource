package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.router.ProxySchemaSettingsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966290b8y {

    @SerializedName("proxy_url")
    public final String LIZ;

    @SerializedName("proxy_schemas")
    public final String[] LIZIZ;

    @SerializedName("ignore_params")
    public final String[] LIZJ;

    @SerializedName("high_priority_params")
    public final String[] LIZLLL;

    public final String[] LIZ() {
        return this.LIZLLL;
    }

    public final String[] LIZIZ() {
        return this.LIZJ;
    }

    public final String[] LIZJ() {
        return this.LIZIZ;
    }

    public C966290b8y() {
        this("sslocal://router/proxy?_proxy_id_=luckycat_task_page", ProxySchemaSettingsKt.LIZ, ProxySchemaSettingsKt.LIZIZ, ProxySchemaSettingsKt.LIZJ);
    }

    public C966290b8y(String proxyUrl, String[] proxySchemas, String[] ignoreParams, String[] highPriorityParams) {
        Intrinsics.checkNotNullParameter(proxyUrl, "proxyUrl");
        Intrinsics.checkNotNullParameter(proxySchemas, "proxySchemas");
        Intrinsics.checkNotNullParameter(ignoreParams, "ignoreParams");
        Intrinsics.checkNotNullParameter(highPriorityParams, "highPriorityParams");
        this.LIZ = proxyUrl;
        this.LIZIZ = proxySchemas;
        this.LIZJ = ignoreParams;
        this.LIZLLL = highPriorityParams;
    }
}
