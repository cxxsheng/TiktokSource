package X;

import android.util.Pair;
import android.webkit.MimeTypeMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0jhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295480jhv {
    public static final C1295480jhv LIZ = new C1295480jhv();

    public static Triple LIZ(C0KYT c0kyt) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(new UrlBuilder(c0kyt.LIZ).build(), linkedHashMap);
        return new Triple(url.first, url.second, linkedHashMap);
    }

    public static List LIZIZ(C0KYT c0kyt) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap<String, String> linkedHashMap = c0kyt.LIZIZ;
        if (linkedHashMap != null) {
            for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        String str = c0kyt.LJFF;
        if (str != null) {
            arrayList.add(new Header("Content-Type", str));
        }
        return arrayList;
    }

    public static int LIZJ(String str) {
        if (str == null) {
            return 0;
        }
        try {
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "InternalErrorCode=", 0, false, 4, (Object) null);
            String strSubstring = str.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', iLastIndexOf$default, false, 4, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Integer.parseInt(strSubstring);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.ut.xn", "paint1ercod", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return ((Number) objCreateFailure).intValue();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.bytedance.retrofit2.mime.TypedByteArray] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.bytedance.retrofit2.mime.MultipartTypedOutput] */
    public static TypedOutput LIZLLL(C0KYT c0kyt) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LinkedHashMap<String, File> linkedHashMap = c0kyt.LJIIIZ;
        if (linkedHashMap != null && (!linkedHashMap.isEmpty())) {
            ?? multipartTypedOutput = new MultipartTypedOutput();
            Map<String, String> map = c0kyt.LIZLLL;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    multipartTypedOutput.addPart(entry.getKey(), new TypedString(entry.getValue()));
                }
            }
            for (Map.Entry<String, File> entry2 : linkedHashMap.entrySet()) {
                String key = entry2.getKey();
                File value = entry2.getValue();
                C1295480jhv c1295480jhv = LIZ;
                String path = value.getPath();
                c1295480jhv.getClass();
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(path);
                Intrinsics.checkNotNullExpressionValue(fileExtensionFromUrl, "getFileExtensionFromUrl(url)");
                multipartTypedOutput.addPart(key, new TypedFile(MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl), value));
            }
            objectRef.element = multipartTypedOutput;
        } else {
            byte[] bArr = c0kyt.LJ;
            if (bArr != null) {
                objectRef.element = new TypedByteArray(c0kyt.LJFF, bArr, new String[0]);
            }
        }
        return (TypedOutput) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011a A[Catch: all -> 0x021e, TRY_LEAVE, TryCatch #3 {all -> 0x021e, blocks: (B:4:0x0085, B:6:0x009c, B:8:0x00a4, B:9:0x00ac, B:21:0x00d2, B:29:0x011a, B:30:0x0127, B:32:0x012d, B:34:0x013b, B:35:0x013f, B:37:0x0149, B:38:0x014d, B:40:0x0153, B:43:0x016a, B:45:0x0173, B:47:0x0178, B:22:0x00e7, B:25:0x00ef, B:27:0x0104, B:12:0x00b8, B:14:0x00be), top: B:67:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0207 A[Catch: all -> 0x0222, TRY_LEAVE, TryCatch #1 {all -> 0x0222, blocks: (B:48:0x01b6, B:50:0x01bc, B:52:0x0207, B:30:0x0127, B:32:0x012d, B:34:0x013b, B:35:0x013f, B:37:0x0149, B:38:0x014d, B:40:0x0153, B:43:0x016a, B:45:0x0173), top: B:63:0x00b5, inners: #2, #4 }] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException, java.lang.Object, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0KTM LJ(com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod r27, X.C0KYT r28, com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend r29) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1295480jhv.LJ(com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod, X.0KYT, com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend):X.0KTM");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0153 A[Catch: all -> 0x02fb, PHI: r13
      0x0153: PHI (r13v5 com.bytedance.retrofit2.Call<java.lang.String>) = (r13v8 com.bytedance.retrofit2.Call<java.lang.String>), (r13v13 com.bytedance.retrofit2.Call<java.lang.String>) binds: [B:36:0x0151, B:31:0x011c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x02fb, blocks: (B:4:0x0063, B:6:0x0097, B:8:0x009f, B:9:0x00a7, B:23:0x00d0, B:37:0x0153, B:38:0x0159, B:40:0x015f, B:42:0x016d, B:44:0x0173, B:45:0x017b, B:46:0x017f, B:48:0x0189, B:49:0x018d, B:51:0x0193, B:54:0x019f, B:56:0x01ab, B:58:0x01b7, B:60:0x01c1, B:61:0x01eb, B:64:0x01fa, B:65:0x01fe, B:68:0x020d, B:69:0x0212, B:71:0x0217, B:24:0x00e5, B:26:0x00eb, B:27:0x0100, B:30:0x0108, B:33:0x0120, B:35:0x013b, B:12:0x00b3, B:14:0x00b9), top: B:92:0x0063, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e4 A[Catch: all -> 0x02ff, TRY_LEAVE, TryCatch #6 {all -> 0x02ff, blocks: (B:73:0x025c, B:77:0x0266, B:79:0x0299, B:81:0x02e4), top: B:95:0x00b0 }] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, java.lang.Object, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0KYU LJFF(com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod r26, X.C0KYT r27, com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend r28) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1295480jhv.LJFF(com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod, X.0KYT, com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend):X.0KYU");
    }
}
