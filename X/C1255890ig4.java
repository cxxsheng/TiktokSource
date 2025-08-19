package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.hook.api.TimonNetworkDropException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: X.0ig4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255890ig4 extends AbstractC1249970iWW<Request, Response> {
    public final Response LJIIIIZZ(Response response) {
        Object objCreateFailure;
        AbstractC1249960iWV<?> abstractC1249960iWV;
        String strLJFF;
        MediaType mediaTypeContentType;
        Map<String, List<String>> requestHeaders;
        List<String> list;
        Map<String, List<String>> requestHeaders2;
        List<String> list2;
        if (!this.LIZJ) {
            return response;
        }
        Object obj = null;
        try {
            Response.Builder builderNewBuilder = response.newBuilder();
            Set<String> set = this.LIZIZ.LJII;
            if (set != null) {
                for (String str : set) {
                    AbstractC1249960iWV<?> abstractC1249960iWV2 = this.LIZ;
                    if (abstractC1249960iWV2 != null && (requestHeaders2 = abstractC1249960iWV2.getRequestHeaders()) != null && (list2 = requestHeaders2.get(str)) != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            builderNewBuilder.addHeader(str, (String) it.next());
                        }
                    }
                }
            }
            Set<String> set2 = this.LIZIZ.LJIIIIZZ;
            if (set2 != null) {
                Iterator<T> it2 = set2.iterator();
                while (it2.hasNext()) {
                    builderNewBuilder.removeHeader((String) it2.next());
                }
            }
            Set<String> set3 = this.LIZIZ.LJIIIZ;
            if (set3 != null) {
                for (String str2 : set3) {
                    AbstractC1249960iWV<?> abstractC1249960iWV3 = this.LIZ;
                    if (abstractC1249960iWV3 != null && (requestHeaders = abstractC1249960iWV3.getRequestHeaders()) != null && (list = requestHeaders.get(str2)) != null) {
                        for (String str3 : list) {
                            builderNewBuilder.removeHeader(str2);
                            builderNewBuilder.addHeader(str2, str3);
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(this.LIZIZ.LJIIL, Boolean.TRUE) && (abstractC1249960iWV = this.LIZ) != null && (strLJFF = abstractC1249960iWV.LJFF()) != null) {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    mediaTypeContentType = responseBodyBody.contentType();
                } else {
                    mediaTypeContentType = null;
                }
                builderNewBuilder.body(ResponseBody.create(mediaTypeContentType, strLJFF));
            }
            objCreateFailure = builderNewBuilder.build();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ok.v2.OkHttpModifier", "newResponse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Response response2 = (Response) obj;
        if (response2 != null) {
            return response2;
        }
        return response;
    }

    public final Request LJII(Request request) throws TimonNetworkDropException {
        Object objCreateFailure;
        Set<String> set;
        Set<String> set2;
        Map<String, List<String>> requestHeaders;
        List<String> list;
        Map<String, List<String>> requestHeaders2;
        List<String> list2;
        AbstractC1249960iWV<?> abstractC1249960iWV;
        Map<String, List<String>> mapLJII;
        String str;
        if (!this.LIZJ) {
            return request;
        }
        if (!Intrinsics.areEqual(this.LIZIZ.LIZ, Boolean.TRUE)) {
            Object obj = null;
            try {
                Request.Builder builderNewBuilder = request.newBuilder();
                if (((this.LIZIZ.LIZIZ != null && (!r0.isEmpty())) || (((set = this.LIZIZ.LIZLLL) != null && (!set.isEmpty())) || ((set2 = this.LIZIZ.LIZJ) != null && (!set2.isEmpty())))) && (abstractC1249960iWV = this.LIZ) != null && (mapLJII = abstractC1249960iWV.LJII()) != null) {
                    AbstractC1249960iWV<?> abstractC1249960iWV2 = this.LIZ;
                    if (abstractC1249960iWV2 != null) {
                        str = abstractC1249960iWV2.LJIIIIZZ;
                    } else {
                        str = null;
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    builderBuildUpon.clearQuery();
                    for (Map.Entry<String, List<String>> entry : mapLJII.entrySet()) {
                        List<String> value = entry.getValue();
                        if (value != null) {
                            Iterator<T> it = value.iterator();
                            while (it.hasNext()) {
                                builderBuildUpon.appendQueryParameter(entry.getKey(), (String) it.next());
                            }
                        }
                    }
                    if (builderNewBuilder != null) {
                        builderNewBuilder.url(builderBuildUpon.build().toString());
                    }
                }
                if (Intrinsics.areEqual(this.LIZIZ.LJIIJ, Boolean.TRUE)) {
                    builderNewBuilder.removeHeader("Cookie");
                }
                Set<String> set3 = this.LIZIZ.LJ;
                if (set3 != null) {
                    for (String str2 : set3) {
                        builderNewBuilder.removeHeader(str2);
                        AbstractC1249960iWV<?> abstractC1249960iWV3 = this.LIZ;
                        if (abstractC1249960iWV3 != null && (requestHeaders2 = abstractC1249960iWV3.getRequestHeaders()) != null && (list2 = requestHeaders2.get(str2)) != null) {
                            Iterator<T> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                builderNewBuilder.addHeader(str2, (String) it2.next());
                            }
                        }
                    }
                }
                Set<String> set4 = this.LIZIZ.LJFF;
                if (set4 != null) {
                    Iterator<T> it3 = set4.iterator();
                    while (it3.hasNext()) {
                        builderNewBuilder.removeHeader((String) it3.next());
                    }
                }
                Set<String> set5 = this.LIZIZ.LJI;
                if (set5 != null) {
                    for (String str3 : set5) {
                        builderNewBuilder.removeHeader(str3);
                        AbstractC1249960iWV<?> abstractC1249960iWV4 = this.LIZ;
                        if (abstractC1249960iWV4 != null && (requestHeaders = abstractC1249960iWV4.getRequestHeaders()) != null && (list = requestHeaders.get(str3)) != null) {
                            Iterator<T> it4 = list.iterator();
                            while (it4.hasNext()) {
                                builderNewBuilder.addHeader(str3, (String) it4.next());
                            }
                        }
                    }
                }
                if (builderNewBuilder == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = builderNewBuilder.build();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ok.v2.OkHttpModifier", "newRequest", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Request request2 = (Request) obj;
            if (request2 != null) {
                return request2;
            }
            return request;
        }
        throw new TimonNetworkDropException();
    }
}
