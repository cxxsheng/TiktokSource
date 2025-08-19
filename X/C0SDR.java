package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import java.io.File;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SDR, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDR {
    public static final C0SDR LIZ = new C0SDR();
    public static final HashMap<String, Boolean> LIZIZ = new HashMap<>(5);
    public static final String LIZJ = "lens_hdr";
    public static final String LIZLLL = "lens_hdrnight";
    public static final String LJ = DraftResourceType.TEMP_CUT.getNameSpace();

    public static boolean LJFF() {
        if (LJI(LIZJ) && LJI(LIZLLL)) {
            return true;
        }
        return false;
    }

    public static String[] LIZIZ() {
        if (AlgorithmRepository.LJI != null) {
            String strRealFindResourceUri = C0SDT.LIZ().LJ().realFindResourceUri(0, null, "lens_hdr");
            if (strRealFindResourceUri != null && !StringsKt__StringsKt.contains$default((CharSequence) strRealFindResourceUri, (CharSequence) "not_found", false, 2, (Object) null)) {
                String[] strArr = {strRealFindResourceUri};
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(new URI(strArr[0]));
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new File((URI) it.next()).getPath());
                }
                return (String[]) arrayList2.toArray(new String[0]);
            }
            return new String[0];
        }
        return new String[0];
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(DraftResourceType.MULTI_IMAGE));
        sb.append("image_buffer");
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str) {
        File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(DraftResourceType.MULTI_IMAGE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLIZLLL.getAbsolutePath());
        sb.append('/');
        sb.append(LJ);
        sb.append('/');
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file.getAbsolutePath());
        sb2.append("/CUT_FROM_ORIGIN_");
        sb2.append(UUID.randomUUID());
        sb2.append(".png");
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(java.lang.String r8) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch.LIZ()
            if (r0 == 0) goto L1b
            java.util.HashMap<java.lang.String, java.lang.Boolean> r0 = X.C0SDR.LIZIZ
            java.lang.Object r1 = r0.get(r8)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1b
            boolean r0 = r1.booleanValue()
            return r0
        L1b:
            com.ss.ugc.effectplatform.repository.AlgorithmRepository r0 = com.ss.ugc.effectplatform.repository.AlgorithmRepository.LJI
            r7 = 1
            r6 = 0
            if (r0 == 0) goto L6f
            r5 = 0
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L39
            com.ss.ugc.effectplatform.repository.AlgorithmRepository r1 = X.C0SDT.LIZ()     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "modelName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)     // Catch: java.lang.Exception -> L39
            X.1FcZ r0 = r1.LJ()     // Catch: java.lang.Exception -> L39
            java.lang.String r2 = r0.realFindResourceUri(r6, r5, r8)     // Catch: java.lang.Exception -> L39
            if (r2 != 0) goto L4a
            goto L48
        L39:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.uti.pat11"
            java.lang.String r2 = "isres2moddow3"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L48:
            java.lang.String r2 = ""
        L4a:
            java.lang.String r0 = X.C0SDR.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L64
            X.C720780S8z.LIZ = r2
        L54:
            int r0 = r2.length()
            if (r0 == 0) goto L6f
            r1 = 2
            java.lang.String r0 = "not_found"
            boolean r0 = kotlin.text.StringsKt.contains$default(r2, r0, r6, r1, r5)
            if (r0 != 0) goto L6f
            goto L70
        L64:
            java.lang.String r0 = X.C0SDR.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L54
            X.C720770S8y.LIZ = r2
            goto L54
        L6f:
            r7 = 0
        L70:
            boolean r0 = com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch.LIZ()
            if (r0 == 0) goto L7f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
            java.util.HashMap<java.lang.String, java.lang.Boolean> r0 = X.C0SDR.LIZIZ
            r0.put(r8, r1)
        L7f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SDR.LJI(java.lang.String):boolean");
    }

    public final String LJ(int i, String str) {
        String strRelease;
        File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(DraftResourceType.MULTI_IMAGE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLIZLLL);
        sb.append("synthetic_pic/");
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("yyyyMMdd_HHmmss_SSS_");
            sb2.append(i);
            String str2 = new SimpleDateFormat(StringBuilderCache.release(sb2)).format(Long.valueOf(jCurrentTimeMillis));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("IMG_");
            sb3.append(str2);
            sb3.append(".jpg");
            strRelease = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public static File LIZLLL(String str, String fileName, String originFilePath, String fileExt) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(originFilePath, "originFilePath");
        Intrinsics.checkNotNullParameter(fileExt, "fileExt");
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str);
        DraftResourceType draftResourceType = DraftResourceType.MULTI_IMAGE;
        File fileLIZLLL = draftPathServiceLJ.LIZLLL(draftResourceType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLIZLLL.getAbsolutePath());
        sb.append("/preview_");
        sb.append(fileName);
        sb.append('.');
        sb.append(fileExt);
        String multiImagePath = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(multiImagePath, "multiImagePath");
        File fileLIZLLL2 = C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(draftResourceType);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(fileLIZLLL2.getAbsolutePath());
        sb2.append('/');
        sb2.append(LJ);
        sb2.append('/');
        File file = new File(StringBuilderCache.release(sb2));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(file.getAbsolutePath());
        sb3.append("/CUT_FROM_ORIGIN_");
        sb3.append(new File(multiImagePath).getName());
        return new File(StringBuilderCache.release(sb3));
    }
}
