package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.im.abtest.IMNetworkDowngradeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetMonitorInterceptor;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetSceneTagUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.netdowngrade.IMNetDowngradeInterceptor;
import com.ss.android.ugc.aweme.utils.netdowngrade.IMNetSceneTag;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248391Csc implements C15AS {
    public static final C2248391Csc LIZ = new C2248391Csc();
    public static final C958903iC LIZIZ = C533500KpN.LIZIZ;

    @Override // X.C15AS
    public final void LJI() {
    }

    @Override // X.C15AS
    public final C958903iC getType() {
        return LIZIZ;
    }

    @Override // X.C15AS
    public final int LJIIIZ() {
        return C20133913jS.LIZIZ();
    }

    @Override // X.C15AS
    public final long LJIIJ() {
        return NetworkUtils.getServerTimeMs();
    }

    @Override // X.C15AS
    public final int getServerTime() {
        return NetworkUtils.getServerTime();
    }

    @Override // X.C15AS
    public final int LIZIZ(Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return ObjectExtKt.getStatusCode(-1, error);
    }

    @Override // X.C15AS
    public final boolean LJIIJJI(Context context) {
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        return NetworkUtils.isNetworkAvailable(context);
    }

    @Override // X.C15AS
    public final boolean LJIIIIZZ(String path) {
        boolean z;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(path, "path");
        C19909212oJ c19909212oJ = (C19909212oJ) IMNetworkDowngradeSetting.LIZIZ.getValue();
        boolean z2 = false;
        if (c19909212oJ != null && c19909212oJ.LIZIZ()) {
            String strLIZ = ImNetSceneTagUtil.LIZ();
            IMNetSceneTag.Companion.getClass();
            IMNetSceneTag iMNetSceneTagLIZ = C2248361CsZ.LIZ(strLIZ);
            BDNetworkTagManager bDNetworkTagManager = BDNetworkTagManager.getInstance();
            if (!bDNetworkTagManager.LIZ()) {
                z = false;
            } else {
                z = bDNetworkTagManager.LIZLLL;
            }
            Pair pairLIZ = C2248341CsX.LIZ(iMNetSceneTagLIZ, path, z);
            if (pairLIZ.getFirst() != null) {
                z2 = true;
            }
            String strLIZLLL2 = null;
            if (z2) {
                IMModuleTag iMModuleTag = IMModuleTag.NETWORK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("drop request, sceneTag: ");
                sb.append(iMNetSceneTagLIZ);
                sb.append(", path: ");
                sb.append(path);
                sb.append(", config.id: ");
                C2248351CsY c2248351CsY = (C2248351CsY) pairLIZ.getFirst();
                if (c2248351CsY != null) {
                    strLIZLLL = c2248351CsY.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                sb.append(strLIZLLL);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
            if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
                C2248351CsY c2248351CsY2 = (C2248351CsY) pairLIZ.getFirst();
                if (c2248351CsY2 != null) {
                    strLIZLLL2 = c2248351CsY2.LIZLLL();
                }
                C2248341CsX.LIZIZ(iMNetSceneTagLIZ, z2, path, "", strLIZLLL2);
            }
        }
        return z2;
    }

    @Override // X.C15AS
    public final int LJ(FragmentActivity fragmentActivity, Throwable th) {
        return C2178201A6l.LIZ(fragmentActivity, th);
    }

    @Override // X.C15AS
    public final <T> T LIZ(Class<T> service, String baseUrl) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return (T) LJFF(service, baseUrl);
    }

    @Override // X.C15AS
    public final Object LJFF(Class service, String baseUrl) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return LIZLLL(service, baseUrl, new C2248401Csd(null, null, 30));
    }

    @Override // X.C15AS
    public final <T> T LIZJ(Class<T> service, String baseUrl, List<? extends Interceptor> list) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return (T) LIZLLL(service, baseUrl, new C2248401Csd(list, null, 23));
    }

    @Override // X.C15AS
    public final <T> T LJII(Class<T> service, String baseUrl, List<? extends Interceptor> list) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl);
        if (ImNetMonitorReportSettings.LIZ()) {
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((ArrayList) list).get(i) instanceof ImNetMonitorInterceptor) {
                        break;
                    }
                }
                iBuilderCreateBuilder.addInterceptor(new ImNetMonitorInterceptor());
            } else {
                iBuilderCreateBuilder.addInterceptor(new ImNetMonitorInterceptor());
            }
        }
        if (((C19909212oJ) IMNetworkDowngradeSetting.LIZIZ.getValue()).LIZIZ()) {
            iBuilderCreateBuilder.addInterceptor(new IMNetDowngradeInterceptor());
        }
        if (list != null && (!list.isEmpty())) {
            iBuilderCreateBuilder.addInterceptors(list);
        }
        return (T) iBuilderCreateBuilder.build().create(service);
    }

    @Override // X.C15AS
    public final <T> T LIZLLL(Class<T> service, String baseUrl, C2248401Csd params) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl);
        if (params.LIZ) {
            iBuilderCreateBuilder.useOkHttp(true);
        }
        if (ImNetMonitorReportSettings.LIZ()) {
            List<Interceptor> list = params.LIZIZ;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (list.get(i) instanceof ImNetMonitorInterceptor) {
                        break;
                    }
                }
                iBuilderCreateBuilder.addInterceptor(new ImNetMonitorInterceptor());
            } else {
                iBuilderCreateBuilder.addInterceptor(new ImNetMonitorInterceptor());
            }
        }
        if (((C19909212oJ) IMNetworkDowngradeSetting.LIZIZ.getValue()).LIZIZ()) {
            iBuilderCreateBuilder.addInterceptor(new IMNetDowngradeInterceptor());
        }
        if (params.LIZIZ != null && (!r0.isEmpty())) {
            iBuilderCreateBuilder.addInterceptors(params.LIZIZ);
        }
        List<Converter.Factory> list2 = params.LIZJ;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                iBuilderCreateBuilder.addConverterFactory((Converter.Factory) it.next());
            }
        }
        return (T) iBuilderCreateBuilder.build().create(service);
    }
}
