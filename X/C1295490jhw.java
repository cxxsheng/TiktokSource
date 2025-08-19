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

/* renamed from: X.0jhw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295490jhw {
    public static final C1295490jhw LIZ = new C1295490jhw();

    public static Triple LIZ(C0KYY c0kyy) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(new UrlBuilder(c0kyy.LIZ).build(), linkedHashMap);
        return new Triple(url.first, url.second, linkedHashMap);
    }

    public static List LIZIZ(C0KYY c0kyy) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap<String, String> linkedHashMap = c0kyy.LIZIZ;
        if (linkedHashMap != null) {
            for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        String str = c0kyy.LJFF;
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
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "InternalErrorCode=", 0, false, 6, (Object) null);
            String strSubstring = str.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', iLastIndexOf$default, false, 4, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Integer.parseInt(strSubstring);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.ut.xn", "paint1ercod", "java/lang/Throwable", ProfileManager.VERSION);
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
    public static TypedOutput LIZLLL(C0KYY c0kyy) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LinkedHashMap<String, File> linkedHashMap = c0kyy.LJI;
        if (linkedHashMap != null && (!linkedHashMap.isEmpty())) {
            ?? multipartTypedOutput = new MultipartTypedOutput();
            Map<String, String> map = c0kyy.LIZLLL;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    multipartTypedOutput.addPart(entry.getKey(), new TypedString(entry.getValue()));
                }
            }
            for (Map.Entry<String, File> entry2 : linkedHashMap.entrySet()) {
                String key = entry2.getKey();
                File value = entry2.getValue();
                C1295490jhw c1295490jhw = LIZ;
                String path = value.getPath();
                c1295490jhw.getClass();
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(path);
                Intrinsics.checkNotNullExpressionValue(fileExtensionFromUrl, "getFileExtensionFromUrl(url)");
                multipartTypedOutput.addPart(key, new TypedFile(MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl), value));
            }
            objectRef.element = multipartTypedOutput;
        } else {
            byte[] bArr = c0kyy.LJ;
            if (bArr != null) {
                objectRef.element = new TypedByteArray(c0kyy.LJFF, bArr, new String[0]);
            }
        }
        return (TypedOutput) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e8 A[Catch: all -> 0x01eb, TRY_LEAVE, TryCatch #2 {all -> 0x01eb, blocks: (B:3:0x0049, B:5:0x007d, B:6:0x0085, B:13:0x00b7, B:19:0x00e8, B:20:0x00f5, B:22:0x00fb, B:24:0x0109, B:25:0x010d, B:27:0x0117, B:28:0x011b, B:30:0x0121, B:33:0x0138, B:35:0x0140, B:37:0x0145, B:39:0x0189, B:41:0x01d4, B:14:0x00cc, B:17:0x00d4), top: B:46:0x0049, inners: #3 }] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, java.lang.Object, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0KTL LJ(com.bytedance.ies.xbridge.base.runtime.network.RequestMethod r28, X.C0KYY r29, com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend r30) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1295490jhw.LJ(com.bytedance.ies.xbridge.base.runtime.network.RequestMethod, X.0KYY, com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend):X.0KTL");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013c A[Catch: all -> 0x027f, PHI: r1
      0x013c: PHI (r1v16 com.bytedance.retrofit2.Call<java.lang.String>) = (r1v32 com.bytedance.retrofit2.Call<java.lang.String>), (r1v37 com.bytedance.retrofit2.Call<java.lang.String>) binds: [B:31:0x013a, B:26:0x0109] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {all -> 0x027f, blocks: (B:4:0x0063, B:6:0x0078, B:7:0x0080, B:18:0x00c3, B:32:0x013c, B:33:0x0143, B:35:0x0149, B:37:0x0157, B:39:0x015d, B:40:0x0165, B:41:0x0169, B:43:0x0173, B:44:0x0177, B:46:0x017d, B:49:0x0193, B:50:0x0199, B:52:0x019e, B:19:0x00d6, B:21:0x00dc, B:22:0x00ef, B:25:0x00f7, B:28:0x010d, B:30:0x0126), top: B:73:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0266 A[Catch: all -> 0x027d, TRY_LEAVE, TryCatch #4 {all -> 0x027d, blocks: (B:3:0x0042, B:54:0x01e1, B:58:0x01ea, B:60:0x021d, B:62:0x0266, B:33:0x0143, B:35:0x0149, B:37:0x0157, B:39:0x015d, B:40:0x0165, B:41:0x0169, B:43:0x0173, B:44:0x0177, B:46:0x017d, B:49:0x0193, B:50:0x0199), top: B:71:0x0042, inners: #5 }] */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, java.lang.Object, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0KYZ LJFF(com.bytedance.ies.xbridge.base.runtime.network.RequestMethod r27, X.C0KYY r28, com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend r29) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1295490jhw.LJFF(com.bytedance.ies.xbridge.base.runtime.network.RequestMethod, X.0KYY, com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend):X.0KYZ");
    }
}
