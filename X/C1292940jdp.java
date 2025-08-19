package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.SsHttpCall;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.ttnet.http.RequestContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0jdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292940jdp implements SsHttpCall.IRequestFlagHandler {
    public static volatile C1292940jdp LIZJ;
    public final List<C1292950jdq> LIZ = new CopyOnWriteArrayList();
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static C1292940jdp LIZ() {
        if (LIZJ == null) {
            synchronized (C1292940jdp.class) {
                if (LIZJ == null) {
                    LIZJ = new C1292940jdp();
                    SsHttpCall.setRequestFlagHandler(LIZJ);
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IRequestFlagHandler
    public final int getPriorityInContext(Request request) {
        if (request.getExtraInfo() instanceof BaseRequestContext) {
            return ((BaseRequestContext) request.getExtraInfo()).priorityLevel;
        }
        return -999;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IRequestFlagHandler
    public final boolean shouldBypassInterceptor(Request request) {
        if (!(request.getExtraInfo() instanceof BaseRequestContext)) {
            return false;
        }
        int i = ((BaseRequestContext) request.getExtraInfo()).request_type_flags;
        if ((i & 1024) <= 0 && (i & 2048) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IRequestFlagHandler
    public final boolean shouldUseCustomInterceptor(Request request) {
        if (!(request.getExtraInfo() instanceof BaseRequestContext) || (((BaseRequestContext) request.getExtraInfo()).request_type_flags & 8192) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IRequestFlagHandler
    public final Request handleFlag(Request request) {
        boolean z;
        boolean z2;
        if (request != null && this.LIZIZ.get()) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                C1292950jdq c1292950jdq = (C1292950jdq) it.next();
                Iterator it2 = ((ArrayList) c1292950jdq.LIZJ).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (UrlUtils.matchPattern(request.getHost(), (String) it2.next())) {
                            List<String> list = c1292950jdq.LIZLLL;
                            if (list != null) {
                                Iterator it3 = ((ArrayList) list).iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        String str = (String) it3.next();
                                        if (request.getPath() != null && request.getPath().startsWith(str)) {
                                            if (request.getExtraInfo() == null) {
                                                Request.Builder builderNewBuilder = request.newBuilder();
                                                builderNewBuilder.setExtraInfo(new RequestContext());
                                                request = builderNewBuilder.build();
                                            }
                                            if (request.getExtraInfo() instanceof BaseRequestContext) {
                                                BaseRequestContext baseRequestContext = (BaseRequestContext) request.getExtraInfo();
                                                baseRequestContext.request_flag |= c1292950jdq.LIZ;
                                                baseRequestContext.request_type_flags = c1292950jdq.LIZIZ | baseRequestContext.request_type_flags;
                                                Request.Builder builderNewBuilder2 = request.newBuilder();
                                                builderNewBuilder2.setExtraInfo(baseRequestContext);
                                                request = builderNewBuilder2.build();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (request.getExtraInfo() instanceof BaseRequestContext) {
                int i = ((BaseRequestContext) request.getExtraInfo()).request_type_flags;
                if ((i & 2048) > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i & 4096) <= 0) {
                    z = false;
                }
                if (z2 || z) {
                    Request.Builder builderNewBuilder3 = request.newBuilder();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(request.getHeaders());
                    if (z2) {
                        arrayList.add(new Header("x-metasec-bypass-ttnet-features", ProfileManager.VERSION));
                    }
                    if (z) {
                        arrayList.add(new Header("x-tt-bypass-dp", ProfileManager.VERSION));
                    }
                    builderNewBuilder3.headers(arrayList);
                    return builderNewBuilder3.build();
                }
            }
        }
        return request;
    }
}
