package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.ISearchXProvider;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.legacy.api.IC2HubbleService;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.LynxSearchHorizontalV2;
import com.ss.android.ugc.aweme.xsearch.horizontal.XSearchVideoHorizontalList;
import com.ss.android.ugc.aweme.xsearch.horizontallist.LynxSearchHorizontal;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalBounceView;
import com.ss.android.ugc.aweme.xsearch.latex.LynxSearchLatex;
import com.ss.android.ugc.aweme.xsearch.latex.LynxSearchLatexShadowNode;
import com.ss.android.ugc.aweme.xsearch.live.LynxSearchLive;
import com.ss.android.ugc.aweme.xsearch.livereplay.LynxSearchLiveReplay;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchEntMixVideoForLynx;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideo;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideoV2;
import com.ss.android.ugc.aweme.xsearch.music.LynxSearchMusic;
import com.ss.android.ugc.aweme.xsearch.photosalbum.LynxSearchPhotosAlbum;
import com.ss.android.ugc.aweme.xsearch.program.LynxSearchVS;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.infinite.XSearchInfiniteList;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.XSearchStackList;
import com.ss.android.ugc.aweme.xsearch.stacklist.LynxSearchStack;
import com.ss.android.ugc.aweme.xsearch.video.LynxSearchVideo;
import com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentLynxUI;
import com.ss.android.ugc.aweme.xsearch.virtualitem.SearchVirtualitem;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222540hoH implements ISearchXProvider {
    @Override // com.ss.android.ugc.aweme.search.ISearchXProvider
    public final List<AbstractC1559250qZM> getBehaviorWrappers(ContextProviderFactory contextProviderFactory) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchXProvider
    public final List<Behavior> getBehaviors(ContextProviderFactory contextProviderFactory) {
        List<Behavior> behaviors;
        try {
            List<Behavior> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.1Bo9
                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    return new LynxSearchLatexShadowNode();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchLatex(context);
                }
            }, new Behavior() { // from class: X.0hoG
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchVideo(context);
                }
            }, new Behavior() { // from class: X.0hoN
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchLongVideo(context);
                }
            }, new Behavior() { // from class: X.0hoU
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new LynxSearchLongVideoV2(lynxContext);
                }
            }, new Behavior() { // from class: X.0hoD
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchHorizontal(context);
                }
            }, new Behavior() { // from class: X.0hE4
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    ECSearchHybridService.LIZ.getClass();
                    ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                    if (eCSearchHybridServiceLIZ != null) {
                        return eCSearchHybridServiceLIZ.LJJIL(context);
                    }
                    return null;
                }
            }, new Behavior() { // from class: X.0hoI
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new XSearchList(context);
                }
            }, new Behavior() { // from class: X.0hoO
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new XSearchInfiniteList(context);
                }
            }, new Behavior() { // from class: X.0hoP
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new XSearchStackList(context);
                }
            }, new Behavior() { // from class: X.0hoJ
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new SearchHorizontalBounceView(context);
                }
            }, new Behavior() { // from class: X.0hoK
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchPhotosAlbum(context);
                }
            }, new Behavior() { // from class: X.0hoL
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchStack(context);
                }
            }, new Behavior() { // from class: X.0hoQ
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new XSearchVideoHorizontalList(lynxContext);
                }
            }, new Behavior() { // from class: X.0hoE
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new LynxSearchLive(lynxContext);
                }
            }, new Behavior() { // from class: X.0aXq
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new LynxSearchVS(lynxContext);
                }
            }, new Behavior() { // from class: X.0hoR
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new LynxSearchHorizontalV2(lynxContext);
                }
            }, new Behavior() { // from class: X.0hE3
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    ECSearchHybridService.LIZ.getClass();
                    ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                    if (eCSearchHybridServiceLIZ != null) {
                        return eCSearchHybridServiceLIZ.LJ(context);
                    }
                    return null;
                }
            }, new Behavior() { // from class: X.0hoM
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new SearchVirtualitem(context);
                }
            }, new Behavior() { // from class: X.0aXp
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchLiveReplay(context);
                }
            }, new Behavior() { // from class: X.0hoS
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new LynxSearchMusic(lynxContext);
                }
            }, new Behavior() { // from class: X.0hoT
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new SearchVideoComponentLynxUI(lynxContext);
                }
            }, new Behavior() { // from class: X.0aYE
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxSearchEntMixVideoForLynx(context);
                }
            });
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            List behaviors2 = null;
            if (ecommerceServiceLIZIZ != null) {
                behaviors = ecommerceServiceLIZIZ.getBehaviors(contextProviderFactory);
            } else {
                behaviors = null;
            }
            if (behaviors != null) {
                listMutableListOf.addAll(behaviors);
            }
            IC2HubbleService.LIZ.getClass();
            IC2HubbleService iC2HubbleService = (IC2HubbleService) ServiceManagerExt.getOrNull(IC2HubbleService.class);
            if (iC2HubbleService != null) {
                behaviors2 = iC2HubbleService.getBehaviors();
            }
            if (behaviors2 != null) {
                listMutableListOf.addAll(behaviors2);
            }
            return listMutableListOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sea361", "gbeh1", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = SearchTools.LIZ;
            SearchTools.LJJIFFI("SearchXProvider", e);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
