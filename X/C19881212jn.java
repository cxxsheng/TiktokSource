package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* renamed from: X.12jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19881212jn {
    public static final char[] LJIIJJI = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String LIZ;
    public final HttpUrl LIZIZ;
    public String LIZJ;
    public HttpUrl.Builder LIZLLL;
    public final Request.Builder LJ = new Request.Builder();
    public final Headers.Builder LJFF;
    public MediaType LJI;
    public final boolean LJII;
    public final MultipartBody.Builder LJIIIIZZ;
    public final FormBody.Builder LJIIIZ;
    public RequestBody LJIIJ;

    public final void LIZ(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.LJI = MediaType.get(str2);
                return;
            } catch (IllegalArgumentException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Malformed content type: ");
                sb.append(str2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
            }
        }
        this.LJFF.add(str, str2);
    }

    public final void LIZIZ(String str, String str2, boolean z) {
        String str3 = this.LIZJ;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.LIZIZ.newBuilder(str3);
            this.LIZLLL = builderNewBuilder;
            if (builderNewBuilder != null) {
                this.LIZJ = null;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Malformed URL. Base: ");
                sb.append(this.LIZIZ);
                sb.append(", Relative: ");
                sb.append(this.LIZJ);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        if (z) {
            this.LIZLLL.addEncodedQueryParameter(str, str2);
        } else {
            this.LIZLLL.addQueryParameter(str, str2);
        }
    }

    public C19881212jn(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z, boolean z2, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = httpUrl;
        this.LIZJ = str2;
        this.LJI = mediaType;
        this.LJII = z;
        if (headers != null) {
            this.LJFF = headers.newBuilder();
        } else {
            this.LJFF = new Headers.Builder();
        }
        if (z2) {
            this.LJIIIZ = new FormBody.Builder();
        } else {
            if (!z3) {
                return;
            }
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.LJIIIIZZ = builder;
            builder.setType(MultipartBody.FORM);
        }
    }
}
