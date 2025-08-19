package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.18lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21421318lc {
    public static final String[] LJIIIIZZ = {"developer-sign.bytemaimg.com"};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;

    public int LIZ() {
        return 0;
    }

    public int LIZIZ() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21421318lc.toString():java.lang.String");
    }

    public AbstractC21421318lc(Uri uriData) {
        long jCurrentTimeMillis;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(uriData, "uriData");
        String queryParameter = uriData.getQueryParameter("accountName");
        this.LIZ = queryParameter == null ? "" : queryParameter;
        String queryParameter2 = uriData.getQueryParameter("appName");
        this.LIZIZ = queryParameter2 == null ? "" : queryParameter2;
        String queryParameter3 = uriData.getQueryParameter("appId");
        this.LIZJ = queryParameter3 == null ? "" : queryParameter3;
        String queryParameter4 = uriData.getQueryParameter("appIcon");
        if (queryParameter4 == null) {
            queryParameter4 = "";
        } else {
            String host = Uri.parse(queryParameter4).getHost();
            host = host == null ? "" : host;
            for (String str : LJIIIIZZ) {
                if (StringsKt__StringsJVMKt.endsWith$default(host, str, false, 2, null)) {
                    break;
                }
            }
            queryParameter4 = "";
        }
        this.LIZLLL = queryParameter4;
        String queryParameter5 = uriData.getQueryParameter("expireTime");
        if (queryParameter5 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter5)) != null) {
            jCurrentTimeMillis = longOrNull.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() + 36000000;
        }
        this.LJ = jCurrentTimeMillis;
        String queryParameter6 = uriData.getQueryParameter("randomKey");
        this.LJFF = queryParameter6 == null ? "" : queryParameter6;
        String queryParameter7 = uriData.getQueryParameter("version");
        this.LJI = queryParameter7 != null ? queryParameter7 : "";
        this.LJII = Boolean.parseBoolean(uriData.getQueryParameter("showNotPermission"));
    }
}
