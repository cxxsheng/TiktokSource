package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx.DynamicDocumentModuleConfig;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf;
import com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.ALambdaS1007S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Yxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895480Yxr extends BaseModule {
    public final DynamicDocumentModuleConfig d;
    public DynamicDocument e;

    public C895480Yxr() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        C0ZHL c0zhlB0;
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig = this.d;
        if (dynamicDocumentModuleConfig != null && dynamicDocumentModuleConfig.getRegisterLynxDataCenter() && (c0zhlB0 = B0()) != null && (fragment = c0zhlB0.LIZIZ) != null) {
            C876030YIc.LIZ.LIZ(fragment.hashCode());
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig = this.d;
        int iHashCode = 0;
        if (dynamicDocumentModuleConfig != null && dynamicDocumentModuleConfig.getRegisterLynxDataCenter()) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
                iHashCode = fragment.hashCode();
            }
            C876030YIc.LJ = iHashCode;
        }
    }

    public C895480Yxr(DynamicDocumentModuleConfig dynamicDocumentModuleConfig) {
        this.d = dynamicDocumentModuleConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0(List<FeedStructModel> list) {
        InterfaceC890160YpH interfaceC890160YpH;
        String strLIZJ;
        DynamicCardData dynamicCardData;
        JsonObject jsonObjectLIZ;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (FeedStructModel feedStructModel : list) {
                RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                Object objFromJson = null;
                if (renderInfoItem != null) {
                    strLIZJ = renderInfoItem.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null) {
                        objFromJson = businessDataItem.getData();
                    }
                    if (objFromJson instanceof LinkedTreeMap) {
                        Gson gson = RenderPipelineManager.INSTANCE.getGson();
                        objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, objFromJson), (Class<Object>) DynamicCardData.class);
                    }
                    if ((objFromJson instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) objFromJson) != null) {
                        RenderInfoItem renderInfoItem2 = feedStructModel.getRenderInfoItem();
                        if (renderInfoItem2 != null && (jsonObjectLIZ = renderInfoItem2.LIZ()) != null) {
                            C891880Ys3.LIZ(jsonObjectLIZ, dynamicCardData);
                        }
                        arrayList.add(new C893960YvP((IDynamicServerData) objFromJson, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 125));
                    }
                }
            }
        }
        DynamicDocument dynamicDocument = this.e;
        if (dynamicDocument != null && (interfaceC890160YpH = dynamicDocument.i) != null) {
            interfaceC890160YpH.LJ(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(final C0ZHL moduleContext) {
        Integer numLJIJJLI;
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig;
        String scene;
        DynamicDocument dynamicDocumentLIZ;
        C0Z4H c0z4h;
        IModule iModuleLIZ;
        a0 scrollStateManager;
        C0Z4H c0z4h2;
        DynamicDocument dynamicDocument;
        C893390YuU c893390YuU;
        AutoPlayModule autoPlayModule;
        C874120YAt c874120YAt;
        Function1<C893280YuJ, DynamicDocument> getDynagtmicDocument;
        InterfaceC897950Z4k interfaceC897950Z4k;
        InterfaceC897950Z4k interfaceC897950Z4k2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        String strLJFF = C897930Z4i.LJFF(moduleContext);
        if (strLJFF == null) {
            return;
        }
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig2 = this.d;
        boolean ensureLynxInitializedWhileCreate = true;
        boolean useServerRank = false;
        if ((dynamicDocumentModuleConfig2 != null && dynamicDocumentModuleConfig2.getSkipAB()) || C894520YwJ.LJ(strLJFF)) {
            ActivityResultCaller activityResultCaller = moduleContext.LIZIZ;
            C896080Yyp c896080Yyp = null;
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k2 = (InterfaceC897950Z4k) activityResultCaller) != null) {
                numLJIJJLI = interfaceC897950Z4k2.LJIJJLI();
            } else {
                numLJIJJLI = null;
            }
            String str = moduleContext.LJ.LIZ;
            Context context = moduleContext.LIZ;
            Fragment fragment = moduleContext.LIZIZ;
            ActivityResultCaller activityResultCaller2 = moduleContext.LIZIZ;
            if ((!(activityResultCaller2 instanceof InterfaceC897950Z4k) || (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller2) == null || (scene = interfaceC897950Z4k.getSearchScene()) == null) && ((dynamicDocumentModuleConfig = this.d) == null || (scene = dynamicDocumentModuleConfig.getScene()) == null)) {
                scene = strLJFF;
            }
            C881540YbN c881540YbN = new C881540YbN(moduleContext);
            DynamicDocumentModuleConfig dynamicDocumentModuleConfig3 = this.d;
            if (dynamicDocumentModuleConfig3 != null) {
                useServerRank = dynamicDocumentModuleConfig3.getUseServerRank();
            }
            DynamicDocumentModuleConfig dynamicDocumentModuleConfig4 = this.d;
            if (dynamicDocumentModuleConfig4 != null) {
                ensureLynxInitializedWhileCreate = dynamicDocumentModuleConfig4.getEnsureLynxInitializedWhileCreate();
            }
            C893280YuJ c893280YuJ = new C893280YuJ(str, strLJFF, scene, fragment, context, c881540YbN, useServerRank, ensureLynxInitializedWhileCreate, numLJIJJLI, 192);
            DynamicDocumentModuleConfig dynamicDocumentModuleConfig5 = this.d;
            if (dynamicDocumentModuleConfig5 == null || (getDynagtmicDocument = dynamicDocumentModuleConfig5.getGetDynagtmicDocument()) == null || (dynamicDocumentLIZ = getDynagtmicDocument.invoke(c893280YuJ)) == null) {
                dynamicDocumentLIZ = TabDynamicDocumentFactory.LIZ.LIZ(c893280YuJ);
            }
            this.e = dynamicDocumentLIZ;
            IModule iModuleLIZ2 = moduleContext.LIZLLL.LIZ("network");
            if (iModuleLIZ2 instanceof C0Z4H) {
                c0z4h = (C0Z4H) iModuleLIZ2;
            } else {
                c0z4h = null;
            }
            if (C229800nt.LIZ && c0z4h != null) {
                c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 277));
            }
            DynamicDocument dynamicDocument2 = this.e;
            Intrinsics.checkNotNull(dynamicDocument2);
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                iModuleLIZ = c874120YAt.LIZ("auto_play");
            } else {
                iModuleLIZ = null;
            }
            if ((iModuleLIZ instanceof AutoPlayModule) && (autoPlayModule = (AutoPlayModule) iModuleLIZ) != null) {
                scrollStateManager = autoPlayModule.getScrollStateManager();
            } else {
                scrollStateManager = null;
            }
            Intrinsics.checkNotNullParameter(dynamicDocument2, "<this>");
            dynamicDocument2.LIZIZ(scrollStateManager, "extra_value_auto_play_manager");
            IModule iModuleLIZ3 = moduleContext.LIZLLL.LIZ("network");
            if (iModuleLIZ3 instanceof C0Z4H) {
                c0z4h2 = (C0Z4H) iModuleLIZ3;
            } else {
                c0z4h2 = null;
            }
            if (C895490Yxs.LIZ && (dynamicDocument = this.e) != null && (c893390YuU = dynamicDocument.c) != null) {
                C1218920hiR c1218920hiR = SearchBulletSurlConf.LIZ;
                C896080Yyp c896080YypLIZ = SearchBulletSurlConf.LIZ(c893390YuU.LIZIZ);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = c893390YuU.LIZIZ;
                if (c896080YypLIZ == null) {
                    C896080Yyp c896080YypLIZ2 = SearchBulletSurlConf.LIZ(c893390YuU.LIZ);
                    if (c896080YypLIZ2 != null) {
                        ?? r0 = c893390YuU.LIZ;
                        Intrinsics.checkNotNull(r0);
                        objectRef.element = r0;
                        c896080Yyp = c896080YypLIZ2;
                    }
                    c896080YypLIZ = c896080Yyp;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkLynxTemplateResource: scene: ");
                sb.append((String) objectRef.element);
                sb.append(", config:");
                sb.append(c896080YypLIZ);
                sb.append(' ');
                CachalotALog.LIZIZ("DynamicDocumentConfig", StringBuilderCache.release(sb));
                if (c896080YypLIZ != null && c0z4h2 != null) {
                    c0z4h2.LJJJJJ(moduleContext.LIZIZ, new C085R<C1184720gpH<C898510Z6o>>() { // from class: X.0Yxz
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            SearchResultParam searchResultParam;
                            C1184720gpH result = (C1184720gpH) obj;
                            Intrinsics.checkNotNullParameter(result, "result");
                            RESPONSE_BODY response_body = result.LIZIZ;
                            if (response_body != 0) {
                                SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                                C0Z14 c0z14LIZ = C0YSH.LIZ(moduleContext.LIZIZ);
                                if (c0z14LIZ != null) {
                                    searchResultParam = c0z14LIZ.a;
                                } else {
                                    searchResultParam = null;
                                }
                                String scene2 = objectRef.element;
                                AFLambdaS434S0000000_21 resolvedAction = AFLambdaS434S0000000_21.get$arr$(9);
                                ALambdaS1007S0100000_21 aLambdaS1007S0100000_21 = new ALambdaS1007S0100000_21(this, 1);
                                Intrinsics.checkNotNullParameter(scene2, "scene");
                                Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
                                SearchDynamicTools.LIZJ(response_body, searchResultParam, scene2, resolvedAction, aLambdaS1007S0100000_21);
                            }
                        }
                    });
                }
            }
        }
    }
}
