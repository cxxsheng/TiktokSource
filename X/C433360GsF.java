package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.DataConvertKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433360GsF {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Context context, NewFaceStickerBean sticker, final String enterFrom) {
        boolean z;
        final String str;
        final Map<String, String> linkedHashMap;
        IAVShootMobService shootMobService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (ToolsDetailServiceImpl.LJJIJIIJI().LJIILJJIL(context, "prop_page")) {
            return;
        }
        FaceStickerBean.sCurPropSource = "favorite_prop";
        C1343360kx9 c1343360kx9LJIILL = ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILL(context, enterFrom, null);
        c1343360kx9LJIILL.LJIILIIL = "prop_auto";
        if (!C0GY1.LJIIIZ(sticker) && !C0GY1.LJIIJ(sticker)) {
            z = false;
        } else {
            z = true;
        }
        c1343360kx9LJIILL.LJJJJLL = z;
        if (C0GY1.LJII(sticker)) {
            c1343360kx9LJIILL.LJJ = true;
            c1343360kx9LJIILL.LJJI = true;
            c1343360kx9LJIILL.LJJIIZ = false;
        }
        c1343360kx9LJIILL.LJJJ = enterFrom;
        c1343360kx9LJIILL.LJJJLL = DataConvertKt.LIZIZ(sticker.extra, "effect_vid_features");
        if (ToolsDetailServiceImpl.LJJIJIIJI().LJFF(sticker.extra)) {
            str = sticker.effectId;
        } else {
            str = null;
        }
        IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
        if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin == null || (shootMobService = iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService()) == null || (linkedHashMap = shootMobService.getShootCommonParams()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        c1343360kx9LJIILL.LJIILJJIL = enterFrom;
        c1343360kx9LJIILL.LJIJI = new InterfaceC1343590kxW() { // from class: X.0GfB
            @Override // X.InterfaceC1343590kxW
            public final void LIZ(Effect effect, String str2) {
                String effectId = null;
                IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("creation_id", str2);
                eventMapBuilderNewBuilder.appendParam("shoot_way", enterFrom);
                if (effect != null) {
                    effectId = effect.getEffectId();
                }
                eventMapBuilderNewBuilder.appendParam("prop_id", effectId);
                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                eventMapBuilderNewBuilder.appendParamIfNotNull("customized_id", str);
                eventMapBuilderNewBuilder.appendParam(linkedHashMap);
                eventMapBuilderNewBuilder.appendParam("previous_page", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("previous_tab", enterFrom);
                iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
            }
        };
        List<String> list = sticker.children;
        if (list != null && !list.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>();
            List<String> list2 = sticker.children;
            Intrinsics.checkNotNull(list2);
            arrayList.addAll(list2);
            c1343360kx9LJIILL.LJJIIJZLJL(arrayList);
        } else {
            ArrayList<String> arrayList2 = new ArrayList<>();
            String str2 = sticker.id;
            if (str2 != null) {
                arrayList2.add(str2);
            }
            c1343360kx9LJIILL.LJJIII(arrayList2, null, true, false, false, C424370Gdk.LIZLLL(sticker), null, null);
        }
        C1067770dme.LJI(2, sticker.id, enterFrom, CollectionType.EffectTemplateCollectionType.getTabKeyWord());
        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_PROP.getType());
    }

    public static void LIZIZ(Context context, NewMvItem newMvItem, String tabName, String enterMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f116154).show();
            return;
        }
        long id = newMvItem.getId();
        if (newMvItem.isJianying()) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//lv/detail");
            smartRouteBuildRoute.withParam("template_id", String.valueOf(id));
            smartRouteBuildRoute.withParam("enter_from", "collection_mv");
            smartRouteBuildRoute.withParam("shoot_way", "collection_mv");
            smartRouteBuildRoute.withParam("enter_method", enterMethod);
            smartRouteBuildRoute.withParam("mv_source", "collection_mv");
            smartRouteBuildRoute.withParam("mv_type", newMvItem.getType());
            smartRouteBuildRoute.withParam("from_entrance", "personal_collection");
            smartRouteBuildRoute.withParam("diversion_enter_from", "personal_collection");
            smartRouteBuildRoute.open();
        } else {
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//movie/detail");
            smartRouteBuildRoute2.withParam("mv_id", String.valueOf(id));
            smartRouteBuildRoute2.withParam("shoot_way", "collection_mv");
            smartRouteBuildRoute2.withParam("enter_from", "collection_mv");
            smartRouteBuildRoute2.withParam("enter_method", enterMethod);
            smartRouteBuildRoute2.withParam("mv_type", newMvItem.getType());
            smartRouteBuildRoute2.withParam("mv_source", "collection_mv");
            smartRouteBuildRoute2.withParam("mv_loki_id", newMvItem.getLokiId());
            smartRouteBuildRoute2.withParam("extra_features_json", newMvItem.getVidFeatures());
            smartRouteBuildRoute2.open(10086);
        }
        C433370GsG.LIZIZ(newMvItem, "collection_mv", tabName);
        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_MV.getType());
    }

    public static void LIZJ(Context context, NewMvItem newMvItem, String enterFrom, String tabName, Function0 dataListToMvDetailActivityProvider, Function0 dataLoaderToMvDetailActivityProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(dataListToMvDetailActivityProvider, "dataListToMvDetailActivityProvider");
        Intrinsics.checkNotNullParameter(dataLoaderToMvDetailActivityProvider, "dataLoaderToMvDetailActivityProvider");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f116154).show();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("mv_source", "collection_mv");
        intent.putExtra("shoot_way", enterFrom);
        intent.putExtra("content_type", newMvItem.getContentType());
        intent.putExtra("mv_type", newMvItem.mvTypeStr());
        intent.putExtra("from_entrance", "personal_collection");
        intent.putExtra("diversion_enter_from", "personal_collection");
        String vidFeatures = newMvItem.getVidFeatures();
        if (vidFeatures != null && !StringsKt__StringsKt.isBlank(vidFeatures)) {
            intent.putExtra("extra_features_json", vidFeatures);
        }
        List list = (List) dataListToMvDetailActivityProvider.invoke();
        IToolsTemplateService iToolsTemplateService = (IToolsTemplateService) ServiceManagerExt.getOrNull(IToolsTemplateService.class);
        if (iToolsTemplateService != null) {
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (((NewMvItem) it.next()).getId() == newMvItem.getId()) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            IToolsTemplateService.DefaultImpls.routerMvDetailActivity$default(iToolsTemplateService, context, intent, list, i, (AbstractC423170Gbo) dataLoaderToMvDetailActivityProvider.invoke(), null, 32, null);
        }
        C433370GsG.LIZIZ(newMvItem, enterFrom, tabName);
        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_MV.getType());
    }
}
