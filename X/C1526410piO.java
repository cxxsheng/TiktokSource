package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import com.bytedance.ies.bullet.service.schema.ISchemaMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0piO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526410piO {
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fa, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r14, X.C1526400piN r15, int r16) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1526410piO.LIZIZ(java.lang.String, X.0piN, int):void");
    }

    public static C1526400piN LIZ(Uri url, List interceptors, ISchemaMonitor schemaMonitor, boolean z) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(schemaMonitor, "schemaMonitor");
        C1526400piN c1526400piN = new C1526400piN(url, schemaMonitor, z);
        c1526400piN.LJIIIIZZ = System.currentTimeMillis();
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "url.toString()");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "://", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            c1526400piN.LIZLLL(true);
            c1526400piN.LIZ.log("invalid url");
            return c1526400piN;
        }
        int length = string.length();
        String strSubstring2 = string.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        c1526400piN.LIZLLL = strSubstring2;
        int i = iIndexOf$default + 3;
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, '?', i, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            String strSubstring3 = string.substring(i, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            c1526400piN.LJ = strSubstring3;
        } else {
            String strSubstring4 = string.substring(i, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            c1526400piN.LJ = strSubstring4;
            int i2 = iIndexOf$default2 + 1;
            int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) string, '#', i2, false, 4, (Object) null);
            if (iIndexOf$default3 == -1) {
                strSubstring = string.substring(i2, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = string.substring(i2, iIndexOf$default3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring5 = string.substring(iIndexOf$default3 + 1, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                c1526400piN.LJFF = strSubstring5;
            }
            LIZIZ(strSubstring, c1526400piN, 0);
        }
        c1526400piN.LIZLLL(false);
        Iterator it = interceptors.iterator();
        while (it.hasNext()) {
            ISchemaInterceptor iSchemaInterceptor = (ISchemaInterceptor) it.next();
            String name = iSchemaInterceptor.getName();
            Intrinsics.checkNotNullParameter(name, "name");
            c1526400piN.LJIIJ.put(name, Long.valueOf(System.currentTimeMillis()));
            boolean zConvert = iSchemaInterceptor.convert(c1526400piN);
            String name2 = iSchemaInterceptor.getName();
            Intrinsics.checkNotNullParameter(name2, "name");
            Long l = (Long) ((LinkedHashMap) c1526400piN.LJIIJ).get(name2);
            if (l != null) {
                c1526400piN.LJIIJ.put(name2, Long.valueOf(System.currentTimeMillis() - l.longValue()));
            }
            if (!zConvert) {
                String name3 = iSchemaInterceptor.getName();
                String message = iSchemaInterceptor.errorMessage();
                Intrinsics.checkNotNullParameter(name3, "name");
                Intrinsics.checkNotNullParameter(message, "message");
                c1526400piN.LJIIJJI.put(name3, message);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iSchemaInterceptor.getName());
                sb.append(':');
                sb.append(iSchemaInterceptor.errorMessage());
                String message2 = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(message2, "message");
                c1526400piN.LIZ.log(message2);
            }
        }
        if (!c1526400piN.LJI) {
            c1526400piN.LJ();
        }
        return c1526400piN;
    }
}
