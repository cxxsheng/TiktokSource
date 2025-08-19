package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.headercard.HeaderCardViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N04, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N04 extends C0N07 {
    public final String d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N04(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = "ec.mallGetCardPosition";
    }

    public final Map LJII(IBDXBridgeContext iBDXBridgeContext, Map map) {
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        Pair pair;
        BaseViewHolder baseViewHolderLIZ;
        View view;
        View viewTryFindElementByName;
        BaseViewHolder baseViewHolderFindViewHolderById;
        View view2;
        int iIntValue;
        float f;
        float f2;
        View engineView;
        Integer num2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = map.get("target");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = map.get("sectionID");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        Object obj3 = map.get("itemID");
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        Object obj4 = map.get("index");
        if (obj4 instanceof Integer) {
            num = (Integer) obj4;
        } else {
            num = null;
        }
        Set<String> set = C589000Mwh.LIZ;
        Set<String> set2 = C589000Mwh.LIZ;
        if (!CollectionsKt___CollectionsKt.contains(set2, str) && (str2 == null || (str3 == null && num == null))) {
            linkedHashMap.put("code", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("target=");
            sb.append(str);
            sb.append(",sectionID=");
            sb.append(str2);
            sb.append(", itemID=");
            sb.append(str3);
            sb.append(",index=");
            sb.append(num);
            linkedHashMap.put("data", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("err_message", StringBuilderCache.release(sb))));
            return linkedHashMap;
        }
        Object obj5 = map.get("elementName");
        if (!(obj5 instanceof String) || (str4 = (String) obj5) == null) {
            str4 = "";
        }
        ECMallFeed eCMallFeed = this.c.LIZIZ;
        InterfaceC586110Ms2 interfaceC586110Ms2 = eCMallFeed.LIZIZ;
        ECHybridListEngine eCHybridListEngine = eCMallFeed.LJJIL;
        if (CollectionsKt___CollectionsKt.contains(set2, str)) {
            viewTryFindElementByName = interfaceC586110Ms2.af(str, str3, str4);
        } else {
            if (str3 != null) {
                if (eCHybridListEngine != null) {
                    baseViewHolderFindViewHolderById = eCHybridListEngine.findViewHolderById(str2, str3);
                    if (baseViewHolderFindViewHolderById != null) {
                        view2 = baseViewHolderFindViewHolderById.itemView;
                    }
                    pair = TuplesKt.to(baseViewHolderFindViewHolderById, view2);
                } else {
                    baseViewHolderFindViewHolderById = null;
                }
                view2 = null;
                pair = TuplesKt.to(baseViewHolderFindViewHolderById, view2);
            } else if (num != null) {
                if (eCHybridListEngine != null) {
                    baseViewHolderLIZ = eCHybridListEngine.LIZ(num.intValue(), str2);
                    if (baseViewHolderLIZ != null) {
                        view = baseViewHolderLIZ.itemView;
                    }
                    pair = TuplesKt.to(baseViewHolderLIZ, view);
                } else {
                    baseViewHolderLIZ = null;
                }
                view = null;
                pair = TuplesKt.to(baseViewHolderLIZ, view);
            } else {
                pair = TuplesKt.to(null, null);
            }
            BaseViewHolder baseViewHolder = (BaseViewHolder) pair.getFirst();
            viewTryFindElementByName = (View) pair.getSecond();
            if (str4.length() > 0 && (baseViewHolder instanceof ECLynxCardHolder)) {
                viewTryFindElementByName = baseViewHolder != null ? baseViewHolder.tryFindElementByName(str4) : null;
            } else if (str4.length() > 0 && (baseViewHolder instanceof HeaderCardViewHolder)) {
                viewTryFindElementByName = baseViewHolder.tryFindElementByName(str4);
            }
        }
        float f3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        if (f3 > 0.0f && viewTryFindElementByName != null) {
            Object obj6 = map.get("coordinate");
            if ((obj6 instanceof Integer) && (num2 = (Integer) obj6) != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewTryFindElementByName, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = viewTryFindElementByName.getWidth() + i;
            int height = viewTryFindElementByName.getHeight() + i2;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            float f4 = i / f3;
            linkedHashMap2.put("left", String.valueOf(f4));
            float f5 = i2 / f3;
            linkedHashMap2.put("top", String.valueOf(f5));
            float f6 = width / f3;
            linkedHashMap2.put("right", String.valueOf(f6));
            float f7 = height / f3;
            linkedHashMap2.put("bottom", String.valueOf(f7));
            linkedHashMap.put("code", 1);
            if (iIntValue != 0) {
                int[] iArr2 = new int[2];
                if (iBDXBridgeContext != null && (engineView = iBDXBridgeContext.getEngineView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(engineView, iArr2);
                    f2 = iArr2[0] / f3;
                    f = iArr2[1] / f3;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                }
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("left", String.valueOf(f4 - f2));
                linkedHashMap2.put("top", String.valueOf(f5 - f));
                linkedHashMap2.put("right", String.valueOf(f6 - f2));
                linkedHashMap2.put("bottom", String.valueOf(f7 - f));
            }
            linkedHashMap.put("data", linkedHashMap2);
            return linkedHashMap;
        }
        linkedHashMap.put("code", 1);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("err_message", "can't find view");
        linkedHashMap.put("data", linkedHashMap3);
        return linkedHashMap;
    }

    public final void LJI(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        Map<String, ? extends Object> mapLJII;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 0);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("err_message", "params is empty");
            linkedHashMap.put("data", linkedHashMap2);
            mapLJII = linkedHashMap;
        } else {
            mapLJII = LJII(bridgeContext, params);
        }
        callback.invoke(mapLJII);
        LIZ(params, mapLJII);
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
            java.lang.Class<X.0N04> r0 = X.C0N04.class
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
            java.lang.String r1 = "c.b.a.sh.ma.f.js.ECMallGetCardPositionJsb"
            java.lang.String r0 = "com_bytedance_android_shopping_mall_feed_jsb_ECMallGetCardPositionJsb_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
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
        throw new UnsupportedOperationException("Method not decompiled: X.C0N04.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }

    @Override // X.C0N07
    public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        return C0N07.LJFF(this);
    }
}
