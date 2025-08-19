package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.experiment.PublishPermissionDialogExtEnableExp;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.longvideoplus.service.LongVideoPlusServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.19nH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21686419nH implements IInterceptor {
    public static final C21686419nH a = new C21686419nH();
    public static final Map<String, InterfaceC851030XJy> b = new LinkedHashMap();
    public static final List<String> c = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"//aweme/detail", "//tuwen/detail", "//aweme/detaillist", "//detail", "//user/video"});

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "DetailHybridExtensionManager";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean LIZIZ(String str) {
        ILongVideoPlusService iLongVideoPlusServiceLJJJJJ;
        Object objLJJIII;
        if (str == null) {
            return false;
        }
        if (b.containsKey(str)) {
            return true;
        }
        switch (str.hashCode()) {
            case -1900996406:
                if (str.equals("teen_album")) {
                    Object teenAlbumHybridExConfig = ComplianceServiceProvider.teenModeService().getTeenAlbumHybridExConfig();
                    if (teenAlbumHybridExConfig instanceof InterfaceC851030XJy) {
                        LIZ("teen_album", (InterfaceC851030XJy) teenAlbumHybridExConfig);
                        return true;
                    }
                }
                return false;
            case -1699808632:
                if (str.equals("lv_detail_page")) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILongVideoPlusService.class, false);
                    if (serviceFromMap != null) {
                        iLongVideoPlusServiceLJJJJJ = (ILongVideoPlusService) serviceFromMap;
                    } else {
                        iLongVideoPlusServiceLJJJJJ = LongVideoPlusServiceImpl.LJJJJJ();
                    }
                    if (iLongVideoPlusServiceLJJJJJ != null && (objLJJIII = iLongVideoPlusServiceLJJJJJ.LJJIII()) != null && (objLJJIII instanceof InterfaceC851030XJy)) {
                        LIZ("lv_detail_page", (InterfaceC851030XJy) objLJJIII);
                        return true;
                    }
                }
                return false;
            case -198285130:
                if (str.equals("fans_like")) {
                    Object objLJI = C985103mQ.LIZ.LJI();
                    if (objLJI instanceof InterfaceC851030XJy) {
                        LIZ("fans_like", (InterfaceC851030XJy) objLJI);
                        return true;
                    }
                }
                return false;
            case 268026006:
                if (str.equals("nearby_inner")) {
                    Object objLJJII = C2401111IsM.LIZIZ.LJJII();
                    if (objLJJII instanceof InterfaceC851030XJy) {
                        LIZ("nearby_inner", (InterfaceC851030XJy) objLJJII);
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        String stringExtra;
        ILegouBizService iLegouBizService;
        InterfaceC851030XJy interfaceC851030XJy;
        Object publishPermissionDialogExtConfig = null;
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        if (uri == null || routeIntent.getExtra().getBooleanExtra("flag_start_from_hybrid_interceptor", false)) {
            return false;
        }
        List<String> list = c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (String strRelease : list) {
            if (!StringsKt__StringsJVMKt.startsWith$default(strRelease, "aweme://", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme:");
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            arrayList.add(strRelease);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String string = routeIntent.getUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(string, (String) next, false, 2, null)) {
                if (next == null || (stringExtra = routeIntent.getExtra().getStringExtra("detail_extension_key")) == null) {
                    return false;
                }
                if (AppContextManager.INSTANCE.isDouyinLite() && ((Boolean) PublishPermissionDialogExtEnableExp.LIZ.getValue()).booleanValue() && !b.containsKey("publish_permission_dialog")) {
                    IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
                    if (iGoldBoosterDialogLIZ != null) {
                        publishPermissionDialogExtConfig = iGoldBoosterDialogLIZ.getPublishPermissionDialogExtConfig();
                    }
                    if ((publishPermissionDialogExtConfig instanceof InterfaceC851030XJy) && (interfaceC851030XJy = (InterfaceC851030XJy) publishPermissionDialogExtConfig) != null) {
                        LIZ("publish_permission_dialog", interfaceC851030XJy);
                    }
                }
                ServiceManager serviceManager = ServiceManager.get();
                if (serviceManager != null && (iLegouBizService = (ILegouBizService) serviceManager.getService(ILegouBizService.class)) != null) {
                    iLegouBizService.LJIIIZ();
                }
                return LIZIZ(stringExtra);
            }
        }
        return false;
    }

    public static void LIZ(String configKey, InterfaceC851030XJy detailHybridExtensionConfig) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(detailHybridExtensionConfig, "detailHybridExtensionConfig");
        b.put(configKey, detailHybridExtensionConfig);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        InterfaceC851030XJy interfaceC851030XJy;
        if (context != null && routeIntent != null && routeIntent.getUri() != null && !routeIntent.getExtra().getBooleanExtra("flag_start_from_hybrid_interceptor", false)) {
            Uri uri = routeIntent.getUri();
            String stringExtra = routeIntent.getExtra().getStringExtra("detail_extension_key");
            if (!LIZIZ(stringExtra) || (interfaceC851030XJy = (InterfaceC851030XJy) ((LinkedHashMap) b).get(stringExtra)) == null) {
                return false;
            }
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            Intrinsics.checkNotNull(uri);
            interfaceC851030XJy.LIZ(uri, detailFeedRouterBuildRoute);
            detailFeedRouterBuildRoute.withParam("flag_start_from_hybrid_interceptor", true);
            routeIntent.getExtra().putExtras(detailFeedRouterBuildRoute.buildIntent());
        }
        return false;
    }
}
