package X;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HNH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNH implements C0IGS {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final Map<String, List<String>> LJFF;

    @Override // X.C0IGS
    public final String a() {
        return this.LIZ;
    }

    @Override // X.C0IGS
    public final int b() {
        return this.LIZIZ;
    }

    @Override // X.C0IGS
    public final int c() {
        return this.LIZJ;
    }

    @Override // X.C0IGS
    public final int d() {
        return this.LIZLLL;
    }

    public final String toString() {
        return C0HNH.class.getSimpleName() + '@' + hashCode() + "\ncontent = [" + this.LIZ + "]\nresponseSize = " + this.LIZIZ + "\nrequestSize = " + this.LIZJ + "\nresultCode = " + this.LIZLLL + "\nerrorMsg = " + this.LJ;
    }

    public C0HNH(HttpURLConnection httpURLConnection, String str, int i, int i2, int i3, String str2) {
        this.LIZ = "";
        this.LJ = "";
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
        HashMap map = new HashMap();
        this.LJFF = map;
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields != null) {
            map.putAll(headerFields);
        }
    }
}
