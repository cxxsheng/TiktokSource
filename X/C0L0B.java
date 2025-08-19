package X;

import X.C0L0B;
import X.C1147850fro;
import X.C1788920wXn;
import X.C19362310iI;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.api.IMomentFeedApi;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS7S2400000_12;
import kotlin.jvm.internal.ALambdaS80S1000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0L0B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L0B implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "MomentMemoryInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        String path;
        String host2;
        String path2;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        StringBuilder sb = StringBuilderCache.get();
        if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
            host = uri4.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
            path = uri3.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        if (!Intrinsics.areEqual(StringBuilderCache.release(sb), "studio/moment/memory")) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                host2 = uri2.getHost();
            } else {
                host2 = null;
            }
            sb2.append(host2);
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path2 = uri.getPath();
            } else {
                path2 = null;
            }
            sb2.append(path2);
            if (!StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb2), "studio/moment/memory", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[PHI: r2
      0x0034: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:14:0x0032, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[PHI: r2
      0x003c: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:14:0x0032, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r8, com.bytedance.router.RouteIntent r9) {
        /*
            r7 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MomentMemoriesInterceptor  [onInterceptRoute] routeIntent?.uri = "
            r1.append(r0)
            r5 = 0
            if (r9 == 0) goto L6e
            android.net.Uri r0 = r9.getUri()
        L10:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.LIZ(r0)
            r6 = 1
            r4 = 0
            if (r8 == 0) goto L70
            if (r9 == 0) goto L6c
            android.net.Uri r1 = r9.getUri()
        L24:
            X.0jLC r3 = new X.0jLC
            if (r1 == 0) goto L30
            java.lang.String r0 = "enter_from"
            java.lang.String r2 = r1.getQueryParameter(r0)
            if (r2 != 0) goto L34
        L30:
            java.lang.String r2 = "studio/moment/memory"
            if (r1 == 0) goto L3c
        L34:
            java.lang.String r0 = "shoot_way"
            java.lang.String r1 = r1.getQueryParameter(r0)
            if (r1 != 0) goto L3e
        L3c:
            java.lang.String r1 = "MomentMemoriesInterceptor_onInterceptRoute"
        L3e:
            java.lang.String r0 = "密友时刻回忆"
            r3.<init>(r2, r1, r0)
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r1 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r4)
            java.lang.String r0 = "m.l.plugin.tools_plugin"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.reportPluginsTrigger(r0, r3)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r0.asyncSpi(r5)
            r2.withDialog(r8)
            r2.setSnapshot(r3)
            java.lang.String r0 = "/plugin/tools/shoot"
            r2.loadingRoute(r0)
            kotlin.jvm.internal.ALambdaS235S0300000_12 r1 = new kotlin.jvm.internal.ALambdaS235S0300000_12
            r0 = 14
            r1.<init>(r7, r9, r8, r0)
            r2.execute(r1)
            return r6
        L6c:
            r1 = r5
            goto L24
        L6e:
            r0 = r5
            goto L10
        L70:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 != 0) goto L79
            return r4
        L79:
            r7.LIZ(r9, r8, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0L0B.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }

    public final boolean LIZ(RouteIntent routeIntent, final Context context, final IExternalService iExternalService) {
        final String queryParameter;
        final String queryParameter2;
        Uri uri;
        Uri uri2;
        if (context == null) {
            return false;
        }
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            queryParameter = uri2.getQueryParameter("moment_memory_from");
        } else {
            queryParameter = null;
        }
        if (routeIntent == null || (uri = routeIntent.getUri()) == null || (queryParameter2 = uri.getQueryParameter("moment_memory_shoot_way")) == null) {
            queryParameter2 = "flash_mob_page_memory";
        }
        iExternalService.asyncService("moment_memories", new SimpleServiceLoadCallback() { // from class: X.0Kax
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(service, "service");
                AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
                if (FamiliarToolsToolsServiceImpl.LJIIIZ().LIZ() && queryParameter != null && C8284035j.LIZ()) {
                    final C0L0B c0l0b = this;
                    IExternalService iExternalService2 = iExternalService;
                    final String str = queryParameter;
                    final String str2 = queryParameter2;
                    final Context context2 = context;
                    c0l0b.getClass();
                    final MomentMemoryManager momentMemoryManager = new MomentMemoryManager(C500380Jd3.LIZ());
                    final long j2 = Long.parseLong(iExternalService2.accountService().getCurrentUserID());
                    final Ref.IntRef intRef = new Ref.IntRef();
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    if (Intrinsics.areEqual(str, "self")) {
                        intRef.element = 6;
                        objectRef.element = "moment_memory_homepage";
                    } else {
                        intRef.element = 0;
                        objectRef.element = "moment_memory_aggregation_page";
                    }
                    if (!NetworkUtils.isNetworkAvailable(context2)) {
                        momentMemoryManager.LJI(R.string.__res_0x7f112d30, C1280360jJX.LIZIZ(context2));
                        ToolsLogUtil.e(C521030KOs.LIZIZ, "closefriends.memories", "generateMemory network error");
                        C521000KOp c521000KOp = momentMemoryManager.LJ;
                        if (c521000KOp != null) {
                            c521000KOp.LIZ = System.currentTimeMillis();
                        }
                        C521000KOp c521000KOp2 = momentMemoryManager.LJ;
                        if (c521000KOp2 != null) {
                            c521000KOp2.LJIIIZ = System.currentTimeMillis();
                        }
                        C521000KOp c521000KOp3 = momentMemoryManager.LJ;
                        if (c521000KOp3 != null) {
                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                            c521000KOp3.LJIIL = str2;
                        }
                        C521000KOp c521000KOp4 = momentMemoryManager.LJ;
                        if (c521000KOp4 != null) {
                            c521000KOp4.LJIIJ = 0;
                            c521000KOp4.LJIIJJI = "network available";
                        }
                        momentMemoryManager.LJFF();
                        return;
                    }
                    momentMemoryManager.LJII(C1280360jJX.LIZIZ(context2));
                    AwemeAdRankUtilsKt.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment.interceptor.MomentMemoryInterceptor$generateMemory$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            IMomentFeedApi.LIZ.getClass();
                            C1147850fro.LIZIZ.fetchBasicUserResponse(30, intRef.element, 9223372036854775L, j2, 9223372036854775L, null, null, null, null, Integer.valueOf(C1788920wXn.LIZ.LIZ(MomentVersionScene.PATH_CF_FEED)), null, null, null, null, null, null, C19362310iI.LIZIZ.LJIIIIZZ(), CloseFriendsRelationService.LIZIZ.LIZLLL()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS7S2400000_12(momentMemoryManager, (MomentMemoryManager) str, (String) c0l0b, (C0L0B) context2, (Context) str2, (String) objectRef, (Ref.ObjectRef<String>) 0), 34));
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                C0L0B c0l0b2 = this;
                Context context3 = context;
                String str3 = queryParameter2;
                c0l0b2.getClass();
                C1404970mYW.LIZIZ(context3, new MomentPageEnterParamsBuilder(new ALambdaS80S1000000_29(str3, 2)), null);
            }
        });
        return false;
    }
}
