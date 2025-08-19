package X;

import O.O;
import android.content.Context;
import android.util.LruCache;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.bridge.ECLynxCardGetListDataBridge;
import com.bytedance.android.ec.hybrid.list.bridge.ECLynxCardSetListDataBridge;
import com.bytedance.android.ec.hybrid.list.bridge.SaasAuthenticationBridge;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.opt.session.ECPerfSessionManager;
import com.bytedance.android.ec.opt.session.model.StageType;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallBatchReportJsb;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallGetBCMFullChainJSB;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallOpenSchemaJsb;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallPreloadResourceJsb;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallReportJsb;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallSendDynamicRequestJsb;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallUpdateTabMallBubbleJSB;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.jsb.ECMallReportALogListJsb;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Mqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585390Mqs {
    public final C584940Mq9 LIZ;
    public final ECMallOpenSchemaJsb LIZIZ;
    public final C0N04 LIZJ;
    public final List<IDLXBridgeMethod> LIZLLL;

    public C585390Mqs(Context context, ECMallFeed mallFeed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mallFeed, "mallFeed");
        final C584940Mq9 c584940Mq9 = new C584940Mq9(context, mallFeed);
        this.LIZ = c584940Mq9;
        ECMallOpenSchemaJsb eCMallOpenSchemaJsb = new ECMallOpenSchemaJsb(c584940Mq9);
        this.LIZIZ = eCMallOpenSchemaJsb;
        this.LIZJ = new C0N04(c584940Mq9);
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new IDLXBridgeMethod[]{new SaasAuthenticationBridge(), new C0N0B(), new ECLynxCardSetListDataBridge(c584940Mq9.LIZIZ.LJJIL), new ECLynxCardGetListDataBridge(c584940Mq9.LIZIZ.LJJIL), new ECMallSendDynamicRequestJsb(c584940Mq9), new C0N07(c584940Mq9) { // from class: X.0N03
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.getCachedApiResponse";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
            /* JADX WARN: Type inference failed for: r13v0, types: [com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v3, types: [com.google.gson.Gson] */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r2v5 */
            /* JADX WARN: Type inference failed for: r2v6 */
            /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v8 */
            /* JADX WARN: Type inference failed for: r2v9 */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                /*
                    Method dump skipped, instructions count: 248
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0N03.LJI(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C0N07, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                /*
                    r10 = this;
                    java.lang.String r7 = ""
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r8 = r0.getMethodName()
                    com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r1 = r0.LIZLLL()
                    r0 = 0
                    r2.setCurrentJsbUrl(r8, r1, r0)
                    com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
                    boolean r0 = r5.enableJsbHook()
                    if (r0 != 0) goto L28
                    r10.LJI(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N03> r0 = X.C0N03.class
                    java.lang.String r6 = r0.getName()
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
                    if (r0 == 0) goto L46
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L43
                    r9 = r7
                L43:
                    java.lang.String r7 = "webview"
                    goto L6f
                L46:
                    com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
                    com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
                    if (r1 != r0) goto L5e
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L5b
                    r9 = r7
                L5b:
                    java.lang.String r7 = "lynx"
                    goto L6f
                L5e:
                    r1 = r7
                    goto L71
                L60:
                    r4 = move-exception
                    r9 = r7
                    goto L64
                L63:
                    r4 = move-exception
                L64:
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.ma.f.js.ecm60"
                    java.lang.String r0 = "com_bytedance_android_shopping_mall_feed_jsb_ECMallGetCachedApiResponse_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    r10.LJI(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L27
                    r5.removeJSBInfo()
                    return
                L87:
                    r1 = move-exception
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L91
                    r5.removeJSBInfo()
                L91:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0N03.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return C0N07.LJFF(this);
            }
        }, new ECMallReportJsb(c584940Mq9), new C0N07(c584940Mq9) { // from class: X.0Mq1
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.bffDataUpdate";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                HomePageBffDTO bff;
                ECHybridListDTO feed;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                if (mallJsbContext.LIZIZ.LIZIZ.isAttached() && !params.isEmpty() && params.get("data") != null) {
                    String json = GsonProtectorUtils.toJson(new Gson(), params.get("data"));
                    if (json != null) {
                        HomePageDTO homePageDTO = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), json, HomePageDTO.class);
                        ECHybridListEngine eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL;
                        if (homePageDTO != null && (bff = homePageDTO.getBff()) != null && (feed = bff.getFeed()) != null && eCHybridListEngine != null) {
                            ECHybridListDTO.Companion.getClass();
                            eCHybridListEngine.updateData(ECHybridListDTO.Companion.LIZLLL(feed, false, null));
                        }
                    }
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("container is not attached or params is empty or data is null");
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MtY
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallFeedScrollToTop";
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0105  */
            @Override // X.C0N07
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LJ(X.C584940Mq9 r9, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r10, java.util.Map<java.lang.String, ? extends java.lang.Object> r11, java.util.Map<java.lang.String, java.lang.Object> r12) {
                /*
                    Method dump skipped, instructions count: 344
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C587050MtY.LJ(X.0Mq9, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, java.util.Map):kotlin.Pair");
            }
        }, eCMallOpenSchemaJsb, new ECMallBatchReportJsb(c584940Mq9), new C0N07(c584940Mq9) { // from class: X.0MqW
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.negfeedback_click";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                if (mallJsbContext.LIZIZ.LIZIZ.isAttached() && !params.isEmpty()) {
                    mallJsbContext.LIZIZ.LJJLIIIJJI(params);
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("container is not attached or params is empty");
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqM
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.feedProductIds";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                ArrayList<ECHybridListItemVO> items;
                HashMap<String, Object> trackCommonData;
                ECHybridListVO data;
                ArrayList<ECHybridListSectionVO> sections;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                if (!mallJsbContext.LIZIZ.LIZIZ.isAttached()) {
                    return C0N07.LIZLLL("container is not attached");
                }
                ECHybridListEngine eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL;
                ECHybridListSectionVO eCHybridListSectionVO = null;
                if (eCHybridListEngine != null && (data = eCHybridListEngine.getData()) != null && (sections = data.getSections()) != null) {
                    Iterator<ECHybridListSectionVO> it = sections.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ECHybridListSectionVO next = it.next();
                        if (Intrinsics.areEqual(next.getSectionId(), "favorite_section")) {
                            eCHybridListSectionVO = next;
                            break;
                        }
                    }
                    eCHybridListSectionVO = eCHybridListSectionVO;
                }
                ArrayList arrayList = new ArrayList();
                if (eCHybridListSectionVO != null && (items = eCHybridListSectionVO.getItems()) != null) {
                    Iterator<ECHybridListItemVO> it2 = items.iterator();
                    while (it2.hasNext()) {
                        ECHybridListItemVO next2 = it2.next();
                        ECTrackDataVO trackData = next2.getTrackData();
                        if (trackData != null && (trackCommonData = trackData.getTrackCommonData()) != null && trackCommonData.containsKey("product_id")) {
                            ECTrackDataVO trackData2 = next2.getTrackData();
                            Intrinsics.checkNotNull(trackData2);
                            HashMap<String, Object> trackCommonData2 = trackData2.getTrackCommonData();
                            Intrinsics.checkNotNull(trackCommonData2);
                            arrayList.add(trackCommonData2.get("product_id"));
                        }
                    }
                }
                result.put("ids", arrayList);
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0N08
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallGetReportInfo";
            }

            public final void LJI(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, Object> globalProps = ECMallFeed.this.LIZIZ.getGlobalProps();
                if (globalProps != null) {
                    for (Map.Entry<String, Object> entry : globalProps.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                callback.invoke(linkedHashMap);
                LIZ(params, linkedHashMap);
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C0N07, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                /*
                    r10 = this;
                    java.lang.String r7 = ""
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r8 = r0.getMethodName()
                    com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r1 = r0.LIZLLL()
                    r0 = 0
                    r2.setCurrentJsbUrl(r8, r1, r0)
                    com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
                    boolean r0 = r5.enableJsbHook()
                    if (r0 != 0) goto L28
                    r10.LJI(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N08> r0 = X.C0N08.class
                    java.lang.String r6 = r0.getName()
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
                    if (r0 == 0) goto L46
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L43
                    r9 = r7
                L43:
                    java.lang.String r7 = "webview"
                    goto L6f
                L46:
                    com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
                    com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
                    if (r1 != r0) goto L5e
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L5b
                    r9 = r7
                L5b:
                    java.lang.String r7 = "lynx"
                    goto L6f
                L5e:
                    r1 = r7
                    goto L71
                L60:
                    r4 = move-exception
                    r9 = r7
                    goto L64
                L63:
                    r4 = move-exception
                L64:
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.ma.f.js.ECMallGetReportInfoJsb"
                    java.lang.String r0 = "com_bytedance_android_shopping_mall_feed_jsb_ECMallGetReportInfoJsb_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    r10.LJI(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L27
                    r5.removeJSBInfo()
                    return
                L87:
                    r1 = move-exception
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L91
                    r5.removeJSBInfo()
                L91:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0N08.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0N06
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "mall.getFeedData";
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C0N07, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                /*
                    r10 = this;
                    java.lang.String r7 = ""
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r8 = r0.getMethodName()
                    com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r1 = r0.LIZLLL()
                    r0 = 0
                    r2.setCurrentJsbUrl(r8, r1, r0)
                    com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
                    boolean r0 = r5.enableJsbHook()
                    if (r0 != 0) goto L28
                    r10.LJI(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N06> r0 = X.C0N06.class
                    java.lang.String r6 = r0.getName()
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
                    if (r0 == 0) goto L46
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L43
                    r9 = r7
                L43:
                    java.lang.String r7 = "webview"
                    goto L6f
                L46:
                    com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
                    com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
                    if (r1 != r0) goto L5e
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L5b
                    r9 = r7
                L5b:
                    java.lang.String r7 = "lynx"
                    goto L6f
                L5e:
                    r1 = r7
                    goto L71
                L60:
                    r4 = move-exception
                    r9 = r7
                    goto L64
                L63:
                    r4 = move-exception
                L64:
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.ma.f.js.ECMallGetFeedDataJsb"
                    java.lang.String r0 = "com_bytedance_android_shopping_mall_feed_jsb_ECMallGetFeedDataJsb_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    r10.LJI(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L27
                    r5.removeJSBInfo()
                    return
                L87:
                    r1 = move-exception
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L91
                    r5.removeJSBInfo()
                L91:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0N06.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            public final void LJI(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
                int iIntValue;
                ECHybridListVO data;
                ArrayList<ECHybridListSectionVO> sections;
                ECHybridListSectionVO eCHybridListSectionVO;
                ArrayList<ECHybridListItemVO> items;
                Integer num;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.containsKey("section") && params.containsKey("index") && params.containsKey("frontCount") && params.containsKey("followingCount")) {
                    ArrayList arrayList = new ArrayList();
                    Object obj = params.get("section");
                    if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    ECHybridListEngine eCHybridListEngine = this.c.LIZIZ.LJJIL;
                    if (eCHybridListEngine != null && (data = eCHybridListEngine.getData()) != null && (sections = data.getSections()) != null && iIntValue >= 0 && iIntValue < sections.size() && (eCHybridListSectionVO = sections.get(iIntValue)) != null && (items = eCHybridListSectionVO.getItems()) != null && (!items.isEmpty())) {
                        Object obj2 = params.get("index");
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue2 = ((Integer) obj2).intValue();
                        Object obj3 = params.get("frontCount");
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue3 = ((Integer) obj3).intValue();
                        Object obj4 = params.get("followingCount");
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                        List<ECHybridListItemVO> listSubList = items.subList(Math.max(iIntValue2 - iIntValue3, 0), Math.min(iIntValue2 + 1 + ((Integer) obj4).intValue(), items.size() - 1));
                        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                        Iterator<T> it = listSubList.iterator();
                        while (it.hasNext()) {
                            Map<String, Object> itemDataInMap = ((ECHybridListItemVO) it.next()).getItemDataInMap();
                            if (itemDataInMap == null) {
                                itemDataInMap = MapsKt__MapsKt.emptyMap();
                            }
                            arrayList2.add(Boolean.valueOf(arrayList.add(itemDataInMap)));
                        }
                    }
                    Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", arrayList))));
                    callback.invoke(mapMapOf);
                    LIZ(params, mapMapOf);
                    return;
                }
                callback.invoke(MapsKt__MapsKt.emptyMap());
                LIZ(params, MapsKt__MapsKt.emptyMap());
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MrF
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallAdReport";
            }

            /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
            @Override // X.C0N07
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LJ(X.C584940Mq9 r9, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r10, java.util.Map<java.lang.String, ? extends java.lang.Object> r11, java.util.Map<java.lang.String, java.lang.Object> r12) {
                /*
                    r8 = this;
                    java.lang.String r0 = "mallJsbContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = r9.LIZIZ
                    com.bytedance.android.ec.hybrid.list.ECHybridListEngine r4 = r0.LJJIL
                    java.lang.String r3 = "actionName"
                    boolean r0 = r11.containsKey(r3)
                    if (r0 == 0) goto Lf2
                    java.lang.String r7 = "section"
                    boolean r0 = r11.containsKey(r7)
                    if (r0 == 0) goto Lf2
                    java.lang.String r6 = "index"
                    boolean r0 = r11.containsKey(r6)
                    if (r0 == 0) goto Lf2
                    java.lang.Object r1 = r11.get(r7)
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto Lee
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    if (r1 == 0) goto Lee
                    int r1 = r1.intValue()
                    r5 = 1
                    if (r1 < 0) goto Lea
                    if (r4 == 0) goto Lea
                    com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO r0 = r4.getData()
                    if (r0 == 0) goto Lea
                    java.util.ArrayList r0 = r0.getSections()
                    if (r0 == 0) goto Lea
                    int r0 = r0.size()
                    if (r1 >= r0) goto Lea
                    if (r4 == 0) goto Ld8
                    com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO r0 = r4.getData()
                    if (r0 == 0) goto Ld8
                    java.util.ArrayList r2 = r0.getSections()
                    if (r2 == 0) goto Ld8
                    java.lang.Object r1 = r11.get(r7)
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto Le8
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    if (r1 == 0) goto Le8
                    int r0 = r1.intValue()
                L75:
                    java.lang.Object r0 = r2.get(r0)
                    com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO r0 = (com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO) r0
                    if (r0 == 0) goto Ld8
                    java.util.ArrayList r2 = r0.getItems()
                    if (r2 == 0) goto Ld8
                    boolean r0 = r2.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 != r5) goto Ld8
                    java.lang.Object r1 = r11.get(r6)
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto Le4
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    if (r1 == 0) goto Le4
                    int r1 = r1.intValue()
                    if (r1 < 0) goto Le0
                    int r0 = r2.size()
                    if (r1 >= r0) goto Le0
                    java.lang.Object r3 = r11.get(r3)
                    boolean r0 = r3 instanceof java.lang.String
                    if (r0 == 0) goto Laf
                    java.lang.String r3 = (java.lang.String) r3
                    if (r3 != 0) goto Lb1
                Laf:
                    java.lang.String r3 = ""
                Lb1:
                    java.lang.Object r0 = r2.get(r1)
                    com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = (com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO) r0
                    com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO r2 = r0.getTrackData()
                    java.lang.String r0 = "adExtraData"
                    java.lang.Object r1 = r11.get(r0)
                    boolean r0 = r1 instanceof java.util.Map
                    if (r0 == 0) goto Lc9
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 != 0) goto Lcd
                Lc9:
                    java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
                Lcd:
                    java.lang.Class<X.0MuZ> r0 = X.InterfaceC587680MuZ.class
                    java.lang.Object r0 = r4.getAbility(r0)
                    X.0MuZ r0 = (X.InterfaceC587680MuZ) r0
                    X.C591790N2w.LJFF(r2, r3, r1, r0)
                Ld8:
                    kotlin.collections.MapsKt.emptyMap()
                Ldb:
                    kotlin.Pair r0 = X.C0N07.LJFF(r8)
                    return r0
                Le0:
                    kotlin.collections.MapsKt.emptyMap()
                    goto Ldb
                Le4:
                    kotlin.collections.MapsKt.emptyMap()
                    goto Ldb
                Le8:
                    r0 = 0
                    goto L75
                Lea:
                    kotlin.collections.MapsKt.emptyMap()
                    goto Ldb
                Lee:
                    kotlin.collections.MapsKt.emptyMap()
                    goto Ldb
                Lf2:
                    kotlin.collections.MapsKt.emptyMap()
                    goto Ldb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C585620MrF.LJ(X.0Mq9, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, java.util.Map):kotlin.Pair");
            }
        }, new C0N04(c584940Mq9), new C0N07(c584940Mq9) { // from class: X.0N09
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallSendAction";
            }

            public final void LJI(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
                String str;
                Boolean bool;
                boolean zBooleanValue;
                boolean z;
                LinkedHashMap linkedHashMap;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Object obj = params.get("action");
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                Object obj2 = params.get("instant_or_wind");
                if (obj2 instanceof Boolean) {
                    bool = (Boolean) obj2;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("code", 0);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("err_message", "params is empty");
                    linkedHashMap.put("data", linkedHashMap2);
                } else {
                    this.c.LIZIZ.LJJIZ(str, null, zBooleanValue);
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("code", 1);
                }
                callback.invoke(linkedHashMap);
                LIZ(params, linkedHashMap);
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C0N07, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                /*
                    r10 = this;
                    java.lang.String r7 = ""
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r8 = r0.getMethodName()
                    com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r1 = r0.LIZLLL()
                    r0 = 0
                    r2.setCurrentJsbUrl(r8, r1, r0)
                    com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
                    boolean r0 = r5.enableJsbHook()
                    if (r0 != 0) goto L28
                    r10.LJI(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N09> r0 = X.C0N09.class
                    java.lang.String r6 = r0.getName()
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
                    if (r0 == 0) goto L46
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L43
                    r9 = r7
                L43:
                    java.lang.String r7 = "webview"
                    goto L6f
                L46:
                    com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
                    com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
                    if (r1 != r0) goto L5e
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L5b
                    r9 = r7
                L5b:
                    java.lang.String r7 = "lynx"
                    goto L6f
                L5e:
                    r1 = r7
                    goto L71
                L60:
                    r4 = move-exception
                    r9 = r7
                    goto L64
                L63:
                    r4 = move-exception
                L64:
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.ma.f.js.ECMallSendActionJsb"
                    java.lang.String r0 = "com_bytedance_android_shopping_mall_feed_jsb_ECMallSendActionJsb_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    r10.LJI(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L27
                    r5.removeJSBInfo()
                    return
                L87:
                    r1 = move-exception
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L91
                    r5.removeJSBInfo()
                L91:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0N09.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0N05
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallScrollToFavoriteCell";
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C0N07, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                /*
                    r10 = this;
                    java.lang.String r7 = ""
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r8 = r0.getMethodName()
                    com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r1 = r0.LIZLLL()
                    r0 = 0
                    r2.setCurrentJsbUrl(r8, r1, r0)
                    com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
                    boolean r0 = r5.enableJsbHook()
                    if (r0 != 0) goto L28
                    r10.LJI(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N05> r0 = X.C0N05.class
                    java.lang.String r6 = r0.getName()
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
                    if (r0 == 0) goto L46
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L43
                    r9 = r7
                L43:
                    java.lang.String r7 = "webview"
                    goto L6f
                L46:
                    com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
                    com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
                    if (r1 != r0) goto L5e
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L5b
                    r9 = r7
                L5b:
                    java.lang.String r7 = "lynx"
                    goto L6f
                L5e:
                    r1 = r7
                    goto L71
                L60:
                    r4 = move-exception
                    r9 = r7
                    goto L64
                L63:
                    r4 = move-exception
                L64:
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.ma.f.js.ECMallScrollToFavoriteSectionJsb"
                    java.lang.String r0 = "com_bytedance_android_shopping_mall_feed_jsb_ECMallScrollToFavoriteSectionJsb_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    r10.LJI(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L27
                    r5.removeJSBInfo()
                    return
                L87:
                    r1 = move-exception
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L91
                    r5.removeJSBInfo()
                L91:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0N05.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            public final void LJI(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
                String str;
                String str2;
                Integer num;
                int iIntValue;
                InterfaceC583550Mnu interfaceC583550Mnu;
                boolean zLIZ;
                boolean z;
                InterfaceC583550Mnu interfaceC583550Mnu2;
                InterfaceC587010MtU interfaceC587010MtU;
                Fragment fragmentWy;
                ECMallFragment eCMallFragment;
                ECHybridListEngine eCHybridListEngine;
                Integer num2;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (params.isEmpty()) {
                    linkedHashMap.put("code", 0);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("err_message", "params is empty");
                    linkedHashMap.put("data", linkedHashMap2);
                } else {
                    Object obj = params.get("sectionID");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    Object obj2 = params.get("itemID");
                    if (obj2 instanceof String) {
                        str2 = (String) obj2;
                    } else {
                        str2 = null;
                    }
                    Object obj3 = params.get("itemIndex");
                    if (obj3 instanceof Integer) {
                        num = (Integer) obj3;
                    } else {
                        num = null;
                    }
                    ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                    Object obj4 = params.get("offset");
                    if ((obj4 instanceof Integer) && (num2 = (Integer) obj4) != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int dp = eCDensityUtil.getDp(Integer.valueOf(iIntValue));
                    Object obj5 = params.get("animated");
                    if (!(obj5 instanceof Boolean)) {
                        obj5 = null;
                    }
                    Boolean bool = Boolean.TRUE;
                    boolean zAreEqual = Intrinsics.areEqual(obj5, bool);
                    Object obj6 = params.get("ignoreRepeatScroll");
                    if (!(obj6 instanceof Boolean)) {
                        obj6 = null;
                    }
                    boolean zAreEqual2 = Intrinsics.areEqual(obj6, bool);
                    Object obj7 = params.get("onlyWhenHeaderCardVisible");
                    if (!(obj7 instanceof Boolean)) {
                        obj7 = null;
                    }
                    boolean zAreEqual3 = Intrinsics.areEqual(obj7, bool);
                    if (str != null && str.length() != 0) {
                        ECMallFeed eCMallFeed = this.c.LIZIZ;
                        ECHybridListEngine eCHybridListEngine2 = eCMallFeed.LJJIL;
                        if (eCMallFeed.LIZIZ.nq()) {
                            C0N6B c0n6bLJ = C585360Mqp.LJ();
                            if (c0n6bLJ != null) {
                                fragmentWy = c0n6bLJ.Wy();
                            } else {
                                fragmentWy = null;
                            }
                            if ((fragmentWy instanceof ECMallFragment) && (eCMallFragment = (ECMallFragment) fragmentWy) != null && (eCHybridListEngine = eCMallFragment.P0) != null) {
                                eCHybridListEngine2 = eCHybridListEngine;
                            }
                        }
                        if (zAreEqual3 && eCHybridListEngine2 != null && (interfaceC587010MtU = (InterfaceC587010MtU) eCHybridListEngine2.getAbility(InterfaceC587010MtU.class)) != null && !interfaceC587010MtU.LIZ()) {
                            z = false;
                        } else if (str2 == null && num == null) {
                            if (eCHybridListEngine2 != null && (interfaceC583550Mnu2 = (InterfaceC583550Mnu) eCHybridListEngine2.getAbility(InterfaceC583550Mnu.class)) != null) {
                                zLIZ = interfaceC583550Mnu2.LIZIZ(str, dp, zAreEqual, new C587200Mtn(zAreEqual2));
                                z = true;
                                linkedHashMap.put("code", 1);
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                linkedHashMap3.put("is_success", Boolean.valueOf(zLIZ));
                                linkedHashMap3.put("scroll", Boolean.valueOf(z));
                                linkedHashMap.put("data", linkedHashMap3);
                            }
                            z = true;
                        } else {
                            if (eCHybridListEngine2 != null && (interfaceC583550Mnu = (InterfaceC583550Mnu) eCHybridListEngine2.getAbility(InterfaceC583550Mnu.class)) != null) {
                                zLIZ = interfaceC583550Mnu.LIZ(dp, str, str2, num, zAreEqual);
                                z = true;
                                linkedHashMap.put("code", 1);
                                LinkedHashMap linkedHashMap32 = new LinkedHashMap();
                                linkedHashMap32.put("is_success", Boolean.valueOf(zLIZ));
                                linkedHashMap32.put("scroll", Boolean.valueOf(z));
                                linkedHashMap.put("data", linkedHashMap32);
                            }
                            z = true;
                        }
                        zLIZ = false;
                        linkedHashMap.put("code", 1);
                        LinkedHashMap linkedHashMap322 = new LinkedHashMap();
                        linkedHashMap322.put("is_success", Boolean.valueOf(zLIZ));
                        linkedHashMap322.put("scroll", Boolean.valueOf(z));
                        linkedHashMap.put("data", linkedHashMap322);
                    } else {
                        linkedHashMap.put("code", 0);
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap4.put("err_message", "section_id is null or empty");
                        linkedHashMap.put("data", linkedHashMap4);
                    }
                }
                callback.invoke(linkedHashMap);
                LIZ(params, linkedHashMap);
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqU
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mall.getPageInfo";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                result.putAll(mallJsbContext.LIZIZ.LIZIZ.getPageInfo());
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MrE
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mall.getCardType";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                String str2;
                BaseViewHolder baseViewHolderFindViewHolderById;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("sectionID");
                Integer numValueOf = null;
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = params.get("itemID");
                if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                    ECHybridListEngine eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL;
                    if (eCHybridListEngine != null && (baseViewHolderFindViewHolderById = eCHybridListEngine.findViewHolderById(str, str2)) != null) {
                        numValueOf = Integer.valueOf(baseViewHolderFindViewHolderById.getItemViewType());
                    }
                    result.put("cardType", numValueOf);
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("itemID is nil.");
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MrG
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallSchemaMonitor";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                String str2;
                String str3;
                InterfaceC585640MrH iHybridHostECSchemaMonitorService;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get(Scene.SCENE_SERVICE);
                String str4 = null;
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = params.get("params");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str != null && str2 != null) {
                    Object obj3 = params.get("contextProvider");
                    if (obj3 instanceof String) {
                        str3 = (String) obj3;
                    } else {
                        str3 = null;
                    }
                    Object obj4 = params.get("scriptPath");
                    if (obj4 instanceof String) {
                        str4 = (String) obj4;
                    }
                    C591760N2t c591760N2t = C591760N2t.LIZIZ;
                    InterfaceC585640MrH iHybridHostECSchemaMonitorService2 = c591760N2t.getIHybridHostECSchemaMonitorService();
                    if (iHybridHostECSchemaMonitorService2 != null && iHybridHostECSchemaMonitorService2.LIZ(str4) != null && (iHybridHostECSchemaMonitorService = c591760N2t.getIHybridHostECSchemaMonitorService()) != null) {
                        iHybridHostECSchemaMonitorService.monitor(mallJsbContext.LIZ, str, str2, str3, str4);
                    }
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("scene or params is null");
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqI
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallCommonImpression";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                List list;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("impressionArray");
                if (obj instanceof List) {
                    list = (List) obj;
                } else {
                    list = null;
                }
                ECMallFeed eCMallFeed = mallJsbContext.LIZIZ;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        eCMallFeed.LIZIZ((Map) it.next());
                    }
                }
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mpx
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallGetRecommendParams";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                ECMallFeed eCMallFeed = mallJsbContext.LIZIZ;
                result.putAll(eCMallFeed.LJI(eCMallFeed.LJJJ, eCMallFeed.LJJJI, eCMallFeed.LJJJJJ, null, eCMallFeed.LJJJJJL));
                return C0N07.LJFF(this);
            }
        }, new C0N0A(c584940Mq9) { // from class: X.0Ms8
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.getRealRecommendInfo";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N0A
            public final void LJ(IBDXBridgeContext bridgeContext, C584940Mq9 mallJsbContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
                Boolean bool;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Object obj = params.get("recommendInfoPlaceholder");
                if (obj instanceof String) {
                    String str = (String) obj;
                    boolean zBooleanValue = false;
                    if (str != null && str.length() != 0) {
                        Object obj2 = params.get("isCacheData");
                        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                            zBooleanValue = bool.booleanValue();
                        }
                        String strXi = mallJsbContext.LIZIZ.LIZIZ.Xi(str, zBooleanValue);
                        if (strXi != null) {
                            LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recommendInfo", strXi)), callback);
                            return;
                        } else {
                            LJFF(MapsKt__MapsKt.emptyMap(), callback);
                            return;
                        }
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C0N0E.LIZIZ("recommendInfoPlaceholder is empty", linkedHashMap);
                LIZLLL(linkedHashMap, callback);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqO
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            @Override // X.C0N0E, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService == null || !iHybridHostServiceObtainECHostService.enableJsbAsync()) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.saveDataToStorage";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String jSONString;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("key");
                Object obj2 = params.get("value");
                if (obj2 != null) {
                    jSONString = ECHybridGsonUtilKt.toJSONString(obj2);
                } else {
                    jSONString = null;
                }
                if ((obj instanceof String) && jSONString != null) {
                    C583750MoE.LJI(mallJsbContext.LIZ, (String) obj, jSONString);
                }
                return C0N07.LJFF(this);
            }
        }, new ECMallUpdateTabMallBubbleJSB(c584940Mq9), new ECMallGetBCMFullChainJSB(c584940Mq9), new ECMallPreloadResourceJsb(c584940Mq9), new C0N07(c584940Mq9) { // from class: X.0N4a
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.readPerfSession";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                String str2;
                C592110N4c c592110N4cLIZIZ;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("session_id");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = params.get("stage");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                        c592110N4cLIZIZ = ECPerfSessionManager.LIZ.LIZJ(str, str2);
                    } else {
                        c592110N4cLIZIZ = ECPerfSessionManager.LIZ.LIZIZ(str);
                    }
                    if (c592110N4cLIZIZ == null) {
                        return TuplesKt.to(Boolean.FALSE, "no session info");
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(c592110N4cLIZIZ.LIZ);
                    linkedHashMap.put("common", linkedHashMap2);
                    LinkedList linkedList = new LinkedList();
                    Iterator<Map.Entry<String, C592120N4d>> it = c592110N4cLIZIZ.LIZJ.entrySet().iterator();
                    while (it.hasNext()) {
                        linkedList.add(it.next().getValue().LIZIZ());
                    }
                    linkedHashMap.put("stages", linkedList);
                    result.putAll(linkedHashMap);
                    return TuplesKt.to(Boolean.TRUE, null);
                }
                return TuplesKt.to(Boolean.FALSE, "invalid session id");
            }
        }, new C0N07(c584940Mq9) { // from class: X.0N4Z
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.writePerfSession";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                String str2;
                String str3;
                String str4;
                Map mapEmptyMap;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("session_id");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = params.get("stage");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    Object obj3 = params.get("timestamp");
                    if (!(obj3 instanceof String) || (str3 = (String) obj3) == null) {
                        str3 = "0";
                    }
                    Object obj4 = params.get("stage_type");
                    if (obj4 instanceof String) {
                        str4 = (String) obj4;
                    } else {
                        str4 = null;
                    }
                    Object obj5 = params.get("stage_data");
                    if (!(obj5 instanceof Map) || (mapEmptyMap = (Map) obj5) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    C592120N4d c592120N4d = new C592120N4d(str2, str3);
                    StageType.Companion.getClass();
                    StageType stageTypeLIZ = C592130N4e.LIZ(str4);
                    if (stageTypeLIZ == null) {
                        stageTypeLIZ = StageType.NORMAL;
                    }
                    Intrinsics.checkNotNullParameter(stageTypeLIZ, "<set-?>");
                    c592120N4d.LIZJ = stageTypeLIZ;
                    c592120N4d.LIZJ(mapEmptyMap);
                    ECPerfSessionManager.LIZ.LIZLLL(str, str2, c592120N4d);
                    return TuplesKt.to(Boolean.TRUE, null);
                }
                return TuplesKt.to(Boolean.FALSE, "invalid id or stage");
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mq7
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallClosePage";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                ECHybrid.INSTANCE.getClass();
                ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Ki6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("result", "back");
                            jSONObject.putOpt("page_name", "order_homepage");
                            jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
                            jSONObject.putOpt("type", "left_top_button");
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ecom_mall_user_back", jSONObject, "com.bytedance.android.shopping.mall.feed.jsb.ECMallClosePageJsb", "com.bytedance.android.shopping.mall.feed.jsb.ECMallClosePageJsb$handleCall$1", "run", "()V", "0");
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.js.ECMallClosePageJsb$handleCall$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
                mallJsbContext.LIZIZ.LIZIZ.closePage();
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqS
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.closeHalfMall";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                mallJsbContext.LIZIZ.LIZIZ.Yf();
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mqt
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.getHalfMallState";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                result.put("isExpand", Boolean.valueOf(mallJsbContext.LIZIZ.LIZIZ.mK()));
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqG
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallClickNotifyUG";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqK
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.getHomePageMallSource";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Integer numValueOf;
                IHybridECSdkService hybridECSdkService;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
                    numValueOf = Integer.valueOf(hybridECSdkService.getHomePageMallSource());
                } else {
                    numValueOf = null;
                }
                result.put("mallSourceType", numValueOf);
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mqv
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallTopTabSupported";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                result.put("isSupported", Boolean.valueOf(C591760N2t.LIZIZ.isMallTopTabSupported()));
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mq4
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "warmUpTTWeb";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                IHybridHostABService hostAB;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                if (!mallJsbContext.LIZIZ.LIZIZ.isAttached()) {
                    return C0N07.LIZLLL("container is not attached or params is empty or list is null");
                }
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && hostAB.LIZJ()) {
                    C591760N2t.LIZIZ.ttWebWarmUpAsync(mallJsbContext.LIZ);
                    return TuplesKt.to(Boolean.TRUE, "warm up success");
                }
                return C0N07.LIZLLL("not hit AB");
            }
        }, new ECMallReportALogListJsb(), new C0N07(c584940Mq9) { // from class: X.0MrC
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallUpdateFilters";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                List list;
                String string;
                Map map;
                String str;
                Map map2;
                LruCache lruCache;
                String str2;
                Integer num;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("type");
                if (obj == null) {
                    return TuplesKt.to(Boolean.FALSE, "type is need");
                }
                Object obj2 = params.get("filters");
                if (obj2 instanceof List) {
                    list = (List) obj2;
                } else {
                    list = null;
                }
                Object obj3 = params.get("tab_id");
                if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null) {
                    string = num.toString();
                } else {
                    string = null;
                }
                ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = mallJsbContext.LIZIZ.LJJJJLL;
                if (Intrinsics.areEqual(obj, (Object) 1)) {
                    if (list != null) {
                        for (Object obj4 : list) {
                            if ((obj4 instanceof String) && (str2 = (String) obj4) != null) {
                                eCMallFavoriteSectionHelper.LIZIZ(str2);
                                if (string != null) {
                                    eCMallFavoriteSectionHelper.LIZJ(string, string);
                                }
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(obj, (Object) 2)) {
                    if (list != null) {
                        for (Object obj5 : list) {
                            if ((obj5 instanceof String) && (str = (String) obj5) != null && str.length() > 0) {
                                eCMallFavoriteSectionHelper.LJIJJLI(str);
                                if (string != null && (map2 = (Map) ((LinkedHashMap) eCMallFavoriteSectionHelper.LJI).get(string)) != null && (lruCache = (LruCache) map2.get("filters")) != null) {
                                    lruCache.remove(string);
                                }
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(obj, (Object) 3)) {
                    eCMallFavoriteSectionHelper.getClass();
                    eCMallFavoriteSectionHelper.LIZLLL.remove("filters");
                    eCMallFavoriteSectionHelper.LJ.remove("filters");
                    if (string != null && (map = (Map) ((LinkedHashMap) eCMallFavoriteSectionHelper.LJI).get(string)) != null) {
                        map.remove("filters");
                    }
                } else if (Intrinsics.areEqual(obj, (Object) 4)) {
                    ((LinkedHashMap) eCMallFavoriteSectionHelper.LIZLLL).clear();
                    ((LinkedHashMap) eCMallFavoriteSectionHelper.LJ).clear();
                    ((LinkedHashMap) eCMallFavoriteSectionHelper.LJI).clear();
                    ((LinkedHashMap) eCMallFavoriteSectionHelper.LJII).clear();
                }
                return TuplesKt.to(Boolean.TRUE, null);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mpu
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallInstantAndWindVansEnd";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                List list;
                String str;
                InterfaceC584810Mpw interfaceC584810Mpw;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Lazy<C584280Mp5> lazy = ECMallGulPrefetch.LJII;
                Integer numLJ = ECMallGulPrefetch.Companion.LIZ().LJ();
                if (numLJ != null && numLJ.intValue() == 1) {
                    return TuplesKt.to(Boolean.TRUE, null);
                }
                Object obj = params.get("filters");
                if (obj instanceof List) {
                    list = (List) obj;
                } else {
                    list = null;
                }
                Object obj2 = params.get("last_action");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (Object obj3 : list) {
                        if (obj3 instanceof String) {
                            arrayList.add(obj3);
                        }
                    }
                }
                ECHybridListEngine eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL;
                if (eCHybridListEngine != null && (interfaceC584810Mpw = (InterfaceC584810Mpw) eCHybridListEngine.getAbility(InterfaceC584810Mpw.class)) != null) {
                    if (str == null) {
                        str = "";
                    }
                    interfaceC584810Mpw.GD(str, arrayList);
                }
                return TuplesKt.to(Boolean.TRUE, null);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MrD
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.controlMediaPlay";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                ECHybridListEngine eCHybridListEngine;
                ECHybridRecyclerView recyclerView;
                ECHybridRecyclerView recyclerView2;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("control");
                if ((obj instanceof String) && obj != null) {
                    if (Intrinsics.areEqual(obj, "play")) {
                        ECHybridListEngine eCHybridListEngine2 = mallJsbContext.LIZIZ.LJJIL;
                        if (eCHybridListEngine2 != null && (recyclerView2 = eCHybridListEngine2.getRecyclerView()) != null) {
                            recyclerView2.LJJJIL();
                        }
                    } else if (Intrinsics.areEqual(obj, "stop") && (eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
                        recyclerView.LJJJJZ();
                    }
                }
                return C0N07.LJFF(this);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mqq
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mall.updateGecko";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                final String str;
                final String str2;
                final String str3;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Object obj = params.get("channel");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = params.get("access_key");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(str2);
                Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str2, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(str))));
                OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                optionCheckUpdateParams.setLazyUpdate(false);
                optionCheckUpdateParams.setChannelUpdatePriority(3);
                final String str4 = "";
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (str != null) {
                    str4 = str;
                }
                optionCheckUpdateParams.setListener(new C02IH(str3, str4) { // from class: X.0MwF
                    @Override // X.C02IH
                    public final void LJIIIZ() {
                        booleanRef.element = false;
                        Lazy lazy = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, O.C("gecko update failed, channel:", str, ",ak:", str2));
                        String str5 = str;
                        String str6 = str2;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("channel_name", str5);
                            jSONObject.put("access_key", str6);
                            jSONObject.put("preload_status", "fail");
                            jSONObject.put("preload_type", "2");
                            C589050Mwm.LIZ(jSONObject);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.js.ECMallUpdateGecko$handleCall$optionCheckUpdateParams$1", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }

                    @Override // X.C02IH
                    public final void LJIIJ() {
                        booleanRef.element = true;
                        String str5 = str;
                        String str6 = str2;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("channel_name", str5);
                            jSONObject.put("access_key", str6);
                            jSONObject.put("preload_status", "success");
                            jSONObject.put("preload_type", "2");
                            C589050Mwm.LIZ(jSONObject);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.js.ECMallUpdateGecko$handleCall$optionCheckUpdateParams$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        Lazy lazy = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, O.C("gecko update success, channel:", str, ",ak:", str2));
                    }
                });
                if (geckoClientFromRegister != null) {
                    geckoClientFromRegister.checkUpdateMulti((String) null, mapMapOf, optionCheckUpdateParams);
                }
                if (booleanRef.element) {
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("gecko update failed");
            }
        }, new C0N07(c584940Mq9) { // from class: X.0MqA
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallInstantHandleEnd";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                ECMallFeed eCMallFeed = mallJsbContext.LIZIZ;
                eCMallFeed.LJJIJL(eCMallFeed.LJJZ);
                return TuplesKt.to(Boolean.TRUE, null);
            }
        }, new C0N07(c584940Mq9) { // from class: X.0Mr1
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.lynxCardRemoveByPosition";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Number number;
                Integer numValueOf;
                IDataResolver iDataResolver;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("position");
                if ((obj instanceof Number) && (number = (Number) obj) != null && (numValueOf = Integer.valueOf(number.intValue())) != null && numValueOf.intValue() >= 0) {
                    ECHybridListEngine eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL;
                    if (eCHybridListEngine != null && (iDataResolver = (IDataResolver) eCHybridListEngine.getAbility(IDataResolver.class)) != null) {
                        iDataResolver.removeItemAtPosition(numValueOf.intValue());
                    }
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("position is invalid");
            }
        }});
    }
}
