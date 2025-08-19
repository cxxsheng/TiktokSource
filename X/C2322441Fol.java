package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS956S0100000_19;

/* renamed from: X.1Fol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322441Fol {
    public static TemplateBundle LIZ(byte[] bArr) {
        try {
            TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bArr);
            if (templateBundleFromTemplate != null) {
                if (templateBundleFromTemplate.isValid()) {
                    return templateBundleFromTemplate;
                }
            }
            return null;
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.abi.hun10", "byt6", "java/lang/Error", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZJ(final String str, final Function2 function2, int i) {
        final String str2;
        Map<String, LruCache<C2062407vn, C781210Udw>> map = HunterDecodeBundleAbility.e;
        if ((i & 2) != 0) {
            str2 = "default_business_scope";
        } else {
            str2 = null;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1Fok
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str;
                String str4 = str2;
                Function2 function22 = function2;
                System.currentTimeMillis();
                try {
                    Map<String, LruCache<C2062407vn, C781210Udw>> map2 = HunterDecodeBundleAbility.e;
                    C2322441Fol.LIZIZ(str3, str4, new ALambdaS886S0100000_2(function22, (Function2<? super String, Object, Unit>) 158), new ALambdaS956S0100000_19(function22, (Function2<? super TemplateBundle, ? super Long, Unit>) 5));
                } catch (Error e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.hu.abi.hun10", "pretembunasy4", "java/lang/Error", ProfileManager.VERSION);
                    if (function22 != null) {
                        function22.invoke(null, 0L);
                    }
                }
            }
        });
    }

    public static void LIZLLL(C2062407vn c2062407vn, C781210Udw c781210Udw, String str) {
        Map<String, LruCache<C2062407vn, C781210Udw>> map = HunterDecodeBundleAbility.e;
        LruCache<C2062407vn, C781210Udw> lruCache = map.get(str);
        if (lruCache == null) {
            if (str != null) {
                lruCache = new LruCache<>(10);
                map.put(str, lruCache);
            } else {
                return;
            }
        }
        lruCache.put(c2062407vn, c781210Udw);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r11, java.lang.String r12, final kotlin.jvm.functions.Function1 r13, kotlin.jvm.functions.Function2 r14) {
        /*
            java.lang.String r0 = "onSuccess"
            r8 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "onFail"
            r9 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r11 != 0) goto L19
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "getTemplateBundleAsync failed, msg=url is null"
            r1.<init>(r0)
            r9.invoke(r1)
            return
        L19:
            java.lang.System.currentTimeMillis()
            android.net.Uri r3 = android.net.Uri.parse(r11)
            java.lang.String r2 = "url"
            java.lang.String r4 = "surl"
            r1 = 0
            if (r3 == 0) goto L9d
            java.lang.String r0 = "channel"
            java.lang.String r5 = r3.getQueryParameter(r0)
            if (r5 == 0) goto L35
            int r0 = r5.length()
            if (r0 != 0) goto L4b
        L35:
            java.lang.String r0 = r3.getQueryParameter(r4)
            if (r0 != 0) goto L3f
            java.lang.String r0 = r3.getQueryParameter(r2)
        L3f:
            kotlin.Pair r0 = X.C1523540pdl.LIZ(r0)
            if (r0 == 0) goto L9d
            java.lang.Object r5 = r0.getFirst()
            java.lang.String r5 = (java.lang.String) r5
        L4b:
            java.lang.String r1 = ""
            if (r5 != 0) goto L50
            r5 = r1
        L50:
            if (r3 == 0) goto L78
            java.lang.String r0 = "bundle"
            java.lang.String r6 = r3.getQueryParameter(r0)
            if (r6 == 0) goto L60
            int r0 = r6.length()
            if (r0 != 0) goto L76
        L60:
            java.lang.String r0 = r3.getQueryParameter(r4)
            if (r0 != 0) goto L6a
            java.lang.String r0 = r3.getQueryParameter(r2)
        L6a:
            kotlin.Pair r0 = X.C1523540pdl.LIZ(r0)
            if (r0 == 0) goto L78
            java.lang.Object r6 = r0.getFirst()
            java.lang.String r6 = (java.lang.String) r6
        L76:
            if (r6 != 0) goto L79
        L78:
            r6 = r1
        L79:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 != 0) goto L9f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 != 0) goto L9f
            com.bytedance.ies.hunter.utils.HunterForestLoader r1 = com.bytedance.ies.hunter.utils.HunterForestLoader.LIZ
            kotlin.jvm.internal.ALambdaS9S3200000_50 r4 = new kotlin.jvm.internal.ALambdaS9S3200000_50
            r10 = 1
            r7 = r12
            r4.<init>(r5, r6, r7, r8, r9, r10)
            com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility$Companion$getTemplateBundle$cost$1$2 r0 = new com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility$Companion$getTemplateBundle$cost$1$2
            r0.<init>()
            r1.getClass()
            com.bytedance.ies.hunter.utils.HunterForestLoader.LIZ(r11, r4, r0)
            java.lang.System.currentTimeMillis()
            return
        L9d:
            r5 = r1
            goto L4b
        L9f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "getTemplateBundleAsync failed, msg=channel or bundle is null"
            r1.<init>(r0)
            r9.invoke(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2322441Fol.LIZIZ(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2):void");
    }
}
