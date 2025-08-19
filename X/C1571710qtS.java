package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.android.base.runtime.depend.INetworkDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;

/* renamed from: X.0qtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571710qtS implements INetworkDepend {
    public static Triple LIZ(C1561650qdE c1561650qdE) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(new UrlBuilder(c1561650qdE.LIZ).build(), linkedHashMap);
        return new Triple(url.first, url.second, linkedHashMap);
    }

    public static List LIZIZ(C1561650qdE c1561650qdE) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap<String, String> linkedHashMap = c1561650qdE.LIZIZ;
        if (linkedHashMap != null) {
            for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        String str = c1561650qdE.LJFF;
        if (str != null) {
            arrayList.add(new Header("Content-Type", str));
        }
        return arrayList;
    }

    public static TypedOutput LIZJ(C1561650qdE c1561650qdE) {
        LinkedHashMap<String, File> linkedHashMap = c1561650qdE.LJI;
        LinkedHashMap<String, kotlin.Pair<byte[], String>> linkedHashMap2 = c1561650qdE.LJII;
        if (linkedHashMap2 == null && linkedHashMap == null) {
            byte[] bArr = c1561650qdE.LJ;
            if (bArr == null) {
                return null;
            }
            return new TypedByteArray(c1561650qdE.LJFF, bArr, new String[0]);
        }
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        Map<String, String> map = c1561650qdE.LIZLLL;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                multipartTypedOutput.addPart(entry.getKey(), new TypedString(entry.getValue()));
            }
        }
        if (linkedHashMap != null) {
            for (Map.Entry<String, File> entry2 : linkedHashMap.entrySet()) {
                multipartTypedOutput.addPart(entry2.getKey(), new TypedFile(null, entry2.getValue()));
            }
        }
        if (linkedHashMap2 != null) {
            for (Map.Entry<String, kotlin.Pair<byte[], String>> entry3 : linkedHashMap2.entrySet()) {
                String key = entry3.getKey();
                kotlin.Pair<byte[], String> value = entry3.getValue();
                multipartTypedOutput.addPart(key, new TypedByteArray(null, value.getFirst(), value.getSecond()));
            }
        }
        return multipartTypedOutput;
    }

    public static void LIZLLL(InputStream inputStream, WeakReference weakReference) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.baseruntime.NetworkDependCompat", "releaseConnection", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (weakReference != null) {
            try {
                Call call = (Call) weakReference.get();
                if (call != null && !call.isCanceled()) {
                    call.cancel();
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.ad.sd.im.baseruntime.NetworkDependCompat", "releaseConnection", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ec A[Catch: all -> 0x01d0, PHI: r1
      0x00ec: PHI (r1v10 com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput>) = 
      (r1v19 com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput>)
      (r1v24 com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput>)
     binds: [B:26:0x00ea, B:21:0x00b9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x01d0, blocks: (B:4:0x0058, B:6:0x006c, B:7:0x0074, B:16:0x008a, B:27:0x00ec, B:28:0x00f5, B:30:0x00fb, B:32:0x0109, B:33:0x010d, B:35:0x0115, B:36:0x0119, B:38:0x011f, B:41:0x0135, B:43:0x013b, B:45:0x013f, B:17:0x009f, B:20:0x00a7, B:23:0x00bd, B:25:0x00d6), top: B:57:0x0058, inners: #3 }] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.ref.WeakReference] */
    @Override // com.bytedance.ies.android.base.runtime.depend.INetworkDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1561630qdC requestForStream(com.bytedance.ies.android.base.runtime.network.RequestMethod r25, X.C1561650qdE r26) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1571710qtS.requestForStream(com.bytedance.ies.android.base.runtime.network.RequestMethod, X.0qdE):X.0qdC");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ec A[Catch: all -> 0x01c1, PHI: r13
      0x00ec: PHI (r13v5 com.bytedance.retrofit2.Call) = (r13v6 com.bytedance.retrofit2.Call), (r13v11 com.bytedance.retrofit2.Call) binds: [B:25:0x00ea, B:20:0x00b9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x01c1, blocks: (B:3:0x0036, B:5:0x006c, B:6:0x0074, B:15:0x008a, B:26:0x00ec, B:27:0x00f1, B:29:0x00f7, B:31:0x0103, B:32:0x0107, B:34:0x010f, B:35:0x0113, B:37:0x0119, B:40:0x012f, B:41:0x0135, B:43:0x0139, B:45:0x016e, B:47:0x01aa, B:16:0x009f, B:19:0x00a7, B:22:0x00bd, B:24:0x00d6), top: B:52:0x0036, inners: #1, #2 }] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException, java.lang.Object, java.lang.Throwable] */
    @Override // com.bytedance.ies.android.base.runtime.depend.INetworkDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1518490pVc requestForString(com.bytedance.ies.android.base.runtime.network.RequestMethod r27, X.C1561650qdE r28) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1571710qtS.requestForString(com.bytedance.ies.android.base.runtime.network.RequestMethod, X.0qdE):X.0pVc");
    }
}
