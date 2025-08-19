package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196940h8z {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(C1189250gwa params, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (C1203760hJz.LJII(params)) {
                return -1;
            }
            if (!z && !AccountProxyService.userService().isLogin()) {
                return -1;
            }
            SseChunkStreamNetworkCore sseChunkStreamNetworkCore = new SseChunkStreamNetworkCore(new InterfaceC896750Yzu() { // from class: X.0ZCW
                @Override // X.InterfaceC896750Yzu
                public final Pair<Task<Object>, C1183890gnw> LIZ(RequestType requestType, Map<String, Object> params2, C0Z0P c0z0p) {
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    Intrinsics.checkNotNullParameter(params2, "params");
                    C1183680gnb c1183680gnb = new C1183680gnb();
                    Map<String, String> map = c1183680gnb.LIZLLL;
                    for (Map.Entry<String, Object> entry : params2.entrySet()) {
                        map.put(entry.getKey(), entry.getValue().toString());
                    }
                    C1183890gnw c1183890gnw = new C1183890gnw();
                    c1183890gnw.LIZ = System.currentTimeMillis();
                    Task taskLJ = SearchNiceRequestTools.LJ(SearchToken.LIZJ, c1183680gnb, new InterfaceC899940ZCb() { // from class: X.0ZCX
                        @Override // X.InterfaceC899940ZCb
                        public final Task<?> LIZIZ(Map<String, String> requestParamMap) {
                            Intrinsics.checkNotNullParameter(requestParamMap, "requestParamMap");
                            return SearchAiApi.LIZIZ(requestParamMap);
                        }

                        @Override // X.InterfaceC899940ZCb
                        public final Map<String, String> LIZ(AbstractSearchRequest<?> request) {
                            Intrinsics.checkNotNullParameter(request, "request");
                            if (request instanceof C1183680gnb) {
                                C1183680gnb c1183680gnb2 = (C1183680gnb) request;
                                if (!c1183680gnb2.LIZLLL.isEmpty()) {
                                    return c1183680gnb2.LIZLLL;
                                }
                                return null;
                            }
                            return null;
                        }
                    }, AFLambdaS379S0000000_21.get$arr$(106));
                    Intrinsics.checkNotNull(taskLJ, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                    return new Pair<>(taskLJ, c1183890gnw);
                }
            }, false);
            InterfaceC1197140h9J.A1.getClass();
            SseChunkStreamNetworkCore.LJFF(sseChunkStreamNetworkCore, RequestType.REFRESH, C1189240gwZ.LIZ(params), null, new HashSet(), new HashMap(), new HashSet(), false, 0, null, null, true, null, 3008);
            InterfaceC1197080h9D<?> interfaceC1197080h9D = sseChunkStreamNetworkCore.LJIILLIIL;
            if (interfaceC1197080h9D == null) {
                return -1;
            }
            String strValueOf = String.valueOf(params.LIZ);
            if (params.LJI) {
                str = "ai_request_from_router";
            } else {
                str = params.LIZJ;
            }
            C1197020h97.LIZLLL(strValueOf, interfaceC1197080h9D, str);
            return params.LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.pe.pre1.sea327", "preaistr1", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LIZLLL(e);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
            return -1;
        }
    }
}
