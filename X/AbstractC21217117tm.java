package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21217117tm implements InterfaceC21216217td<String> {
    public final InterfaceC21216617th a;
    public final boolean b;

    public AbstractC21217117tm(InterfaceC21216617th mFileCacheFactory) {
        Intrinsics.checkNotNullParameter(mFileCacheFactory, "mFileCacheFactory");
        this.a = mFileCacheFactory;
        this.b = ((Boolean) C21201317rE.LJ.getValue(null, C21201317rE.LIZ[3])).booleanValue();
    }

    public final String LIZIZ(C21215217tT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C21128117fQ c21128117fQ = (C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class);
        if (c21128117fQ.LJIIJ().getEnable()) {
            String strLIZ = c21128117fQ.LIZ(request);
            new File(strLIZ).mkdirs();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0HIU.LIZ(strLIZ));
            sb.append(C0HG6.LIZIZ(request.LIZJ));
            return StringBuilderCache.release(sb);
        }
        String strLIZ2 = C0HIU.LIZ(this.a.LIZIZ(request));
        Intrinsics.checkNotNullExpressionValue(strLIZ2, "appendFileSeparateForPath(...)");
        File file = new File(strLIZ2);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZ2);
        sb2.append(C0HG6.LIZIZ(request.LIZIZ[0]));
        return StringBuilderCache.release(sb2);
    }

    public static void LIZJ(C21215217tT request, long j, long j2, long j3, String url, double d, int i, String strErrorMsg, String cdnType, int i2) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(strErrorMsg, "strErrorMsg");
        Intrinsics.checkNotNullParameter(cdnType, "cdnType");
        if (request instanceof C21128817fX) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j4 = request.LJIIIZ;
            long j5 = j2 - j4;
            long j6 = jCurrentTimeMillis - j2;
            long j7 = jCurrentTimeMillis - j4;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append("");
            linkedHashMap.put("fileLength", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j6);
            sb2.append("");
            linkedHashMap.put("downTime", StringBuilderCache.release(sb2));
            linkedHashMap.put("realTime", String.valueOf(j3));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(request.LIZ);
            sb3.append("");
            linkedHashMap.put("asset_id", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(d);
            sb4.append("");
            linkedHashMap.put("speed", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(j5);
            sb5.append("");
            linkedHashMap.put("out_duration", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(j6);
            sb6.append("");
            linkedHashMap.put("in_duration", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(j7);
            sb7.append("");
            linkedHashMap.put("total_duration", StringBuilderCache.release(sb7));
            linkedHashMap.put("download_url", url);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(i);
            sb8.append("");
            linkedHashMap.put("errorCode", StringBuilderCache.release(sb8));
            linkedHashMap.put("errorMsg", strErrorMsg);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(request.LIZLLL);
            sb9.append("");
            linkedHashMap.put("source", StringBuilderCache.release(sb9));
            linkedHashMap.put("status", "0");
            linkedHashMap.put("cdnType", cdnType);
            linkedHashMap.put("cdn_state", String.valueOf(i2));
            ((C21128817fX) request).LJIIL = linkedHashMap;
        }
    }
}
