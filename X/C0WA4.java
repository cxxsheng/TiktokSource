package X;

import android.webkit.WebResourceResponse;
import com.bytedance.pia.core.api.resource.LoadFrom;
import java.io.InputStream;
import java.util.Map;

/* renamed from: X.0WA4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WA4 implements C0WAR {
    public final /* synthetic */ WebResourceResponse LIZ;
    public final /* synthetic */ LoadFrom LIZIZ;

    @Override // X.C0WAR
    public final LoadFrom LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0WAR
    public final String LIZIZ() {
        return this.LIZ.getEncoding();
    }

    @Override // X.C0WAR
    public final InputStream getData() {
        return this.LIZ.getData();
    }

    @Override // X.C0WAR
    public final Map<String, String> getHeaders() {
        return this.LIZ.getResponseHeaders();
    }

    @Override // X.C0WAR
    public final String getMimeType() {
        return this.LIZ.getMimeType();
    }

    @Override // X.C0WAR
    public final int getStatusCode() {
        return this.LIZ.getStatusCode();
    }

    @Override // X.C0WAR
    public final String getReasonPhrase() {
        String reasonPhrase = this.LIZ.getReasonPhrase();
        if (reasonPhrase == null) {
            return "";
        }
        return reasonPhrase;
    }

    public C0WA4(WebResourceResponse webResourceResponse, LoadFrom loadFrom) {
        this.LIZ = webResourceResponse;
        this.LIZIZ = loadFrom;
    }
}
