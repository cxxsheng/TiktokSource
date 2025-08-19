package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IIT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IIT {
    public static final C0IIT LIZ = new C0IIT();

    public static String LIZIZ(String str) throws UnsupportedEncodingException {
        try {
            String strEncode = URLEncoder.encode(str, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "{\n            URLEncoder…ENCODING_UTF_8)\n        }");
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.bdfoundation.req8", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    public static List LIZJ(C0IIU c0iiu) {
        ArrayList arrayList = new ArrayList();
        Map<String, String> map = c0iiu.LJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r10, java.util.Map r11) throws java.io.UnsupportedEncodingException {
        /*
            r6 = r10
            if (r11 != 0) goto L4
            return r6
        L4:
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto Lb
            return r6
        Lb:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.util.Set r1 = r11.keySet()
            boolean r0 = r1.isEmpty()
            r8 = 0
            java.lang.String r2 = ""
            if (r0 != 0) goto L66
            java.util.Iterator r4 = r1.iterator()
        L21:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = LIZIZ(r0)
            java.lang.Object r1 = r11.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L44
            X.0IIT r0 = X.C0IIT.LIZ
            r0.getClass()
            java.lang.String r1 = LIZIZ(r1)
            if (r1 != 0) goto L45
        L44:
            r1 = r2
        L45:
            int r0 = r5.length()
            if (r0 <= 0) goto L50
            java.lang.String r0 = "&"
            r5.append(r0)
        L50:
            r5.append(r3)
            java.lang.String r0 = "="
            r5.append(r0)
            r5.append(r1)
            goto L21
        L5c:
            java.lang.String r2 = r5.toString()
            java.lang.String r0 = "result.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        L66:
            int r0 = r6.length()
            if (r0 != 0) goto L6d
            return r2
        L6d:
            r7 = 63
            r10 = 6
            r11 = 0
            r9 = r8
            int r0 = kotlin.text.StringsKt.indexOf$default(r6, r7, r8, r9, r10, r11)
            if (r0 < 0) goto L8c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r0 = 38
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L8c:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r7)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IIT.LIZ(java.lang.String, java.util.Map):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C0IIU r19, kotlin.Triple r20, java.util.List r21, kotlin.jvm.functions.Function2 r22) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IIT.LIZLLL(X.0IIU, kotlin.Triple, java.util.List, kotlin.jvm.functions.Function2):void");
    }
}
