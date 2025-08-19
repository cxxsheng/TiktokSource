package X;

import com.bytedance.pia.core.api.resource.LoadFrom;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1GC5, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GC5 implements C0WAR {
    public static final String LJII = Charset.defaultCharset().name();
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final LoadFrom LJFF;
    public final InputStream LJI;

    @Override // X.C0WAR
    public final LoadFrom LIZ() {
        return this.LJFF;
    }

    @Override // X.C0WAR
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0WAR
    public final InputStream getData() {
        return this.LJI;
    }

    @Override // X.C0WAR
    public final Map<String, String> getHeaders() {
        return this.LJ;
    }

    @Override // X.C0WAR
    public final String getMimeType() {
        return this.LIZ;
    }

    @Override // X.C0WAR
    public final String getReasonPhrase() {
        return this.LIZLLL;
    }

    @Override // X.C0WAR
    public final int getStatusCode() {
        return this.LIZJ;
    }

    public C1GC5(String str, String str2, int i, String str3, Map<String, String> map, LoadFrom loadFrom, InputStream inputStream) {
        this.LIZ = (str == null || str.isEmpty()) ? "text/html" : str;
        this.LIZIZ = (str2 == null || str2.isEmpty()) ? LJII : str2;
        this.LIZJ = i;
        this.LIZLLL = (str3 == null || str3.isEmpty()) ? "" : str3;
        if (map == null) {
            this.LJ = new HashMap();
        } else {
            this.LJ = map;
        }
        this.LJFF = loadFrom;
        this.LJI = inputStream;
    }
}
