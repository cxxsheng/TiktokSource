package X;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.common.util.NetworkUtils;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.MediaType;

/* renamed from: X.0jKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281160jKp {
    public static String LIZ(Response response) throws IOException {
        String value;
        TypedInput body = response.getBody();
        if (body != null) {
            InputStream inputStreamIn = response.getBody().in();
            Header firstHeader = response.getFirstHeader("Content-Type");
            try {
                MediaType mediaType = MediaType.parse(body.mimeType());
                String strName = null;
                if (mediaType != null) {
                    value = mediaType.toString();
                } else if (firstHeader == null) {
                    value = null;
                } else {
                    value = firstHeader.getValue();
                }
                if (value == null) {
                    value = "";
                }
                boolean zTestIsSSBinary = NetworkUtils.testIsSSBinary(value);
                if (body.length() > 2147483647L) {
                    return null;
                }
                if (mediaType != null && mediaType.charset() != null) {
                    strName = mediaType.charset().name();
                }
                if (strName == null) {
                    strName = "UTF-8";
                }
                return NetworkUtils.response2String(false, zTestIsSSBinary, 0, inputStreamIn, strName);
            } finally {
                inputStreamIn.reset();
            }
        }
        throw new IllegalArgumentException("HTTP body may not be null");
    }
}
