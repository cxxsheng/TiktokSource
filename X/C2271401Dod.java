package X;

import Y.ACallableS140S0200000_49;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.visionsearch.model.data.Data;
import com.ss.android.ugc.aweme.visionsearch.model.data.VisionSearchRsp;
import com.ss.android.ugc.aweme.visionsearch.model.repo.VisionSearchApi;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271401Dod {
    public static final VisionSearchApi LIZ;

    static {
        if (C2271821DpJ.LJII == null) {
            Intrinsics.throwUninitializedPropertyAccessException("networkApi");
        }
        InterfaceC1408920met interfaceC1408920met = C2271821DpJ.LJII;
        if (interfaceC1408920met == null) {
            Intrinsics.throwUninitializedPropertyAccessException("networkApi");
            interfaceC1408920met = null;
        }
        LIZ = (VisionSearchApi) interfaceC1408920met.LIZ(VisionSearchApi.class);
    }

    public static void LIZ(String aid, String vsSessionId, int i, final InterfaceC2271371Doa onRequestListener, int i2) {
        int i3 = 0;
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            i3 = 20;
        }
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(vsSessionId, "vsSessionId");
        Intrinsics.checkNotNullParameter(onRequestListener, "onRequestListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisionSearchInnerRepo->aid:");
        sb.append(aid);
        sb.append(",vsSessionId:");
        sb.append(vsSessionId);
        sb.append(",cursor:");
        sb.append(i);
        sb.append(",count:");
        sb.append(i3);
        sb.append('.');
        final String strRelease = StringBuilderCache.release(sb);
        InterfaceC2271391Doc interfaceC2271391DocLJ = C2271821DpJ.LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startToRequest:");
        sb2.append(strRelease);
        interfaceC2271391DocLJ.log(3, "VisionSearchHelper", StringBuilderCache.release(sb2));
        Call<VisionSearchRsp> callDoVisionSearchRequest = LIZ.doVisionSearchRequest(aid, i3, i);
        Intrinsics.checkNotNullExpressionValue(callDoVisionSearchRequest, "doVisionSearchRequest(...)");
        callDoVisionSearchRequest.enqueue(new Callback<VisionSearchRsp>() { // from class: X.1Dob
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<VisionSearchRsp> call, Throwable th) {
                if (th != null) {
                    C2271821DpJ.LIZIZ().LIZ(new ACallableS140S0200000_49(onRequestListener, th, 5));
                }
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<VisionSearchRsp> call, SsResponse<VisionSearchRsp> ssResponse) {
                String prompts;
                Integer offset;
                Boolean hasMore = null;
                if (ssResponse != null) {
                    try {
                        VisionSearchRsp visionSearchRspBody = ssResponse.body();
                        if (visionSearchRspBody != null) {
                            String str = strRelease;
                            InterfaceC2271371Doa<VisionSearchRsp> interfaceC2271371Doa = onRequestListener;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("received:");
                            sb3.append(str);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("\ncode:");
                            sb4.append(visionSearchRspBody.getStatusCode());
                            sb4.append(",msg:");
                            Data response = visionSearchRspBody.getResponse();
                            if (response != null) {
                                prompts = response.getPrompts();
                            } else {
                                prompts = null;
                            }
                            sb4.append(prompts);
                            sb4.append(",cursor:");
                            Data response2 = visionSearchRspBody.getResponse();
                            if (response2 != null) {
                                offset = response2.getOffset();
                            } else {
                                offset = null;
                            }
                            sb4.append(offset);
                            sb4.append(",hasMore:");
                            Data response3 = visionSearchRspBody.getResponse();
                            if (response3 != null) {
                                hasMore = response3.getHasMore();
                            }
                            sb4.append(hasMore);
                            sb3.append(StringBuilderCache.release(sb4));
                            C2271821DpJ.LJ().log(4, "VisionSearchHelper", StringBuilderCache.release(sb3));
                            C2271821DpJ.LIZIZ().LIZ(new ACallableS140S0200000_49(interfaceC2271371Doa, visionSearchRspBody, 6));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.mo.rep3.VisionSearchInnerRepo$doVisionSearchRequest$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        C2271821DpJ.LIZIZ().LIZ(new ACallableS140S0200000_49(onRequestListener, e, 7));
                    }
                }
            }
        });
        C2268161DjP c2268161DjP = (C2268161DjP) ((LinkedHashMap) C2271431Dog.LIZ).get(Integer.valueOf(VisionSearchSharedViewModel.g));
        if (c2268161DjP != null) {
            ((ArrayList) c2268161DjP.LIZJ).add(callDoVisionSearchRequest);
        }
    }
}
