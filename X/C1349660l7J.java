package X;

import android.net.Uri;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.entertainment.mob.network.MobNetworkInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPreloadExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349660l7J {
    public static final void LIZ(IBuilder iBuilder, final Map apiMap) {
        Intrinsics.checkNotNullParameter(iBuilder, "<this>");
        Intrinsics.checkNotNullParameter(apiMap, "apiMap");
        iBuilder.addInterceptor(new Interceptor(apiMap) { // from class: X.0jiF
            public final Map<String, C09GN> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(apiMap, "apiMap");
                this.a = apiMap;
            }

            public final boolean LIZIZ(Long l) {
                if (l != null && l.longValue() > 0) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse<?> intercept(Interceptor.Chain chain) {
                Uri uri;
                String path = null;
                if (chain == null) {
                    return null;
                }
                Request request = chain.request();
                try {
                    SsResponse<?> ssResponseProceed = chain.proceed(request);
                    LIZJ(request, ssResponseProceed);
                    return ssResponseProceed;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.pe.ne.lvn", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    if (request != null) {
                        try {
                            String url = request.getUrl();
                            if (url != null && (uri = Uri.parse(url)) != null) {
                                path = uri.getPath();
                            }
                            C09GN c09gn = this.a.get(path);
                            if (c09gn != null && c09gn.LIZIZ(request)) {
                                C1295690jiG c1295690jiG = new C1295690jiG();
                                String p = c09gn.LIZ();
                                Intrinsics.checkNotNullParameter(p, "p");
                                c1295690jiG.LIZ = p;
                                c1295690jiG.LJFF.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, p);
                                c1295690jiG.LIZLLL = -1;
                                if (-1 != null) {
                                    c1295690jiG.LJFF.put("is_success", (Object) (-1));
                                }
                                String url2 = request.getUrl();
                                if (url2 != null) {
                                    c1295690jiG.LJII.put("error_url", url2);
                                }
                                String string = th.toString();
                                if (StringUtilsKt.isNonNullOrEmpty(string)) {
                                    c1295690jiG.LJ = string;
                                    if (string != null) {
                                        c1295690jiG.LJII.put("error_desc", string);
                                    }
                                }
                                CrashlyticsWrapper.log(6, "long_video_net", c1295690jiG.toString());
                                ApmAgent.monitorEvent("lvideo_net_monitor", c1295690jiG.LJFF, c1295690jiG.LJI, c1295690jiG.LJII);
                                EventBusWrapper.post(c1295690jiG);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.vi.pe.ne.lvn", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    throw th;
                }
            }

            public static C1295700jiH LIZ(C09GN c09gn, SsResponse ssResponse) {
                BaseResponse baseResponse;
                C1295700jiH c1295700jiH = new C1295700jiH();
                boolean zIsSuccessful = ssResponse.isSuccessful();
                Object objBody = ssResponse.body();
                if (objBody instanceof BaseResponse) {
                    baseResponse = (BaseResponse) objBody;
                } else {
                    baseResponse = null;
                }
                if (baseResponse == null ? zIsSuccessful : !(!zIsSuccessful || baseResponse.status_code != 0)) {
                    List<String> listLIZJ = c09gn.LIZJ(ssResponse);
                    if (!listLIZJ.isEmpty()) {
                        c1295700jiH.LIZ = 6;
                        c1295700jiH.LIZIZ = listLIZJ.toString();
                        return c1295700jiH;
                    }
                    c1295700jiH.LIZ = 0;
                    return c1295700jiH;
                }
                c1295700jiH.LIZ = 1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code: ");
                sb.append(ssResponse.code());
                sb.append(", msg: ");
                sb.append(ssResponse.message());
                c1295700jiH.LIZIZ = StringBuilderCache.release(sb);
                return c1295700jiH;
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(com.bytedance.retrofit2.client.Request r13, com.bytedance.retrofit2.SsResponse<java.lang.Object> r14) {
                /*
                    Method dump skipped, instructions count: 332
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1295680jiF.LIZJ(com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse):void");
            }
        });
        iBuilder.addInterceptor(new MobNetworkInterceptor());
    }

    public static final void LIZIZ(IBuilder iBuilder, int i) {
        Intrinsics.checkNotNullParameter(iBuilder, "<this>");
        if (LongVideoPreloadExperiment.LIZ()) {
            C1292890jdk c1292890jdk = new C1292890jdk(null);
            c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(i, 0, 2, null, 10));
            iBuilder.setCommonExtraInfo(c1292890jdk);
        }
    }
}
