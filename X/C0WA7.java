package X;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WA7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WA7 implements C0WAR {
    public final /* synthetic */ WebResourceResponse LIZ;

    @Override // X.C0WAR
    public final LoadFrom LIZ() {
        return LoadFrom.Offline;
    }

    @Override // X.C0WAR
    public final String LIZIZ() {
        String encoding = this.LIZ.getEncoding();
        Intrinsics.checkNotNullExpressionValue(encoding, "response.encoding");
        return encoding;
    }

    @Override // X.C0WAR
    public final InputStream getData() {
        InputStream data = this.LIZ.getData();
        Intrinsics.checkNotNullExpressionValue(data, "response.data");
        return data;
    }

    @Override // X.C0WAR
    public final Map<String, String> getHeaders() {
        Map<String, String> responseHeaders = this.LIZ.getResponseHeaders();
        Intrinsics.checkNotNullExpressionValue(responseHeaders, "response.responseHeaders");
        return responseHeaders;
    }

    @Override // X.C0WAR
    public final String getMimeType() {
        String mimeType = this.LIZ.getMimeType();
        Intrinsics.checkNotNullExpressionValue(mimeType, "response.mimeType");
        return mimeType;
    }

    @Override // X.C0WAR
    public final String getReasonPhrase() {
        if (TextUtils.isEmpty(this.LIZ.getReasonPhrase())) {
            return "OK";
        }
        String reasonPhrase = this.LIZ.getReasonPhrase();
        Intrinsics.checkNotNullExpressionValue(reasonPhrase, "{\n                respon…easonPhrase\n            }");
        return reasonPhrase;
    }

    @Override // X.C0WAR
    public final int getStatusCode() {
        if (this.LIZ.getStatusCode() == 0) {
            return CameraPositionSearchWaitTime.DEFAULT;
        }
        return this.LIZ.getStatusCode();
    }

    public C0WA7(WebResourceResponse webResourceResponse) {
        this.LIZ = webResourceResponse;
    }
}
