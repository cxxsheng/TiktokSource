package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.IHybridMonitor;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GX9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GX9 {
    public final NavigationDataManager LIZ;
    public final TypedDataDispatcher LIZIZ;
    public final TypedDataDispatcher.DataType LIZJ;

    public final void LIZJ(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.LIZ(this.LIZJ, event, true);
    }

    public C1GX9(NavigationDataManager mNavigation) {
        Intrinsics.checkNotNullParameter(mNavigation, "mNavigation");
        this.LIZ = mNavigation;
        TypedDataDispatcher typedDataDispatcher = new TypedDataDispatcher();
        this.LIZIZ = typedDataDispatcher;
        TypedDataDispatcher.DataType dataType = TypedDataDispatcher.DataType.WEB_VIEW;
        this.LIZJ = dataType;
        InterfaceC2214281Beh interfaceC2214281Beh = new InterfaceC2214281Beh() { // from class: X.1GX8
            @Override // X.InterfaceC2214281Beh
            public final void LIZ(Object data) throws JSONException {
                String str;
                ContainerBase containerBaseByView;
                String str2;
                IHybridMonitor iHybridMonitor;
                Intrinsics.checkNotNullParameter(data, "data");
                String str3 = null;
                if (data instanceof CommonEvent) {
                    C1GX9 c1gx9 = this.LIZ;
                    CommonEvent commonEvent = (CommonEvent) data;
                    boolean zLIZ = c1gx9.LIZ(commonEvent);
                    if (!zLIZ && (!C1GWI.LIZ)) {
                        commonEvent.LIZJ();
                    } else {
                        C1563850qgm.LIZ(null, c1gx9.LIZ.LIZ.LIZLLL(), commonEvent.getNativeBase());
                        NavigationDataManager navigationDataManager = c1gx9.LIZ;
                        commonEvent.LJII = navigationDataManager.LJII;
                        commonEvent.LJI = JsonUtils.merge(commonEvent.LJI, navigationDataManager.LJ);
                        commonEvent.LJ.put("jsb_bid", c1gx9.LIZ.LIZLLL);
                        Map<String, Object> map = commonEvent.LJ;
                        IWebViewMonitorHelper.Config configLIZJ = c1gx9.LIZ.LIZ.LIZJ();
                        if (configLIZJ != null) {
                            str2 = configLIZJ.LJI;
                        } else {
                            str2 = null;
                        }
                        map.put("config_bid", str2);
                        commonEvent.LIZJ = c1gx9.LIZ.LIZ.LIZLLL;
                        c1gx9.LIZLLL(commonEvent);
                        if (!zLIZ) {
                            commonEvent.LIZJ();
                        } else if (Intrinsics.areEqual(commonEvent.getEventType(), "jsbPv")) {
                            Method method = C2337961GWx.LIZ;
                            C2337961GWx.LIZIZ(commonEvent, c1gx9.LIZIZ(commonEvent).getFirst());
                        } else {
                            TypedDataDispatcher typedDataDispatcher2 = DataReporter.LIZ;
                            IWebViewMonitorHelper.Config configLIZJ2 = c1gx9.LIZ.LIZ.LIZJ();
                            if (configLIZJ2 != null) {
                                iHybridMonitor = configLIZJ2.LIZJ;
                            } else {
                                iHybridMonitor = null;
                            }
                            DataReporter.LJ(commonEvent, iHybridMonitor, Boolean.FALSE);
                            if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"js_exception", "static", "nativeError"}).contains(commonEvent.getEventType())) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("session_id", commonEvent.LIZJ);
                                jSONObject.put("event_type", commonEvent.getEventType());
                                jSONObject.put("url", c1gx9.LIZ.LIZIZ);
                                MonitorLog.i("WebDataHandler", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            }
                        }
                    }
                }
                if (data instanceof CustomEvent) {
                    C1GX9 c1gx92 = this.LIZ;
                    CustomEvent customEvent = (CustomEvent) data;
                    boolean zLIZ2 = c1gx92.LIZ(customEvent);
                    if (!zLIZ2 && (!C1GWI.LIZ)) {
                        customEvent.LIZJ();
                        return;
                    }
                    IWebViewMonitorHelper.Config configLIZJ3 = c1gx92.LIZ.LIZ.LIZJ();
                    if (configLIZJ3 != null) {
                        str = configLIZJ3.LJII;
                    } else {
                        str = null;
                    }
                    String str4 = c1gx92.LIZ.LIZIZ;
                    JSONObject common = customEvent.getCustomInfo().getCommon();
                    JSONObject jSONObject2 = c1gx92.LIZ.LJ;
                    JsonUtils.safePut(common, "virtual_aid", str);
                    JsonUtils.safePut(common, "platform", 0);
                    C1563850qgm.LIZ(null, c1gx92.LIZ.LIZ.LIZLLL(), c1gx92.LIZ.LJI);
                    NavigationDataManager navigationDataManager2 = c1gx92.LIZ;
                    C1GWA c1gwa = navigationDataManager2.LJI;
                    WebView webViewLIZLLL = navigationDataManager2.LIZ.LIZLLL();
                    if (webViewLIZLLL == null || (containerBaseByView = ContainerDataCache.INSTANCE.getContainerBaseByView(webViewLIZLLL)) == null) {
                        containerBaseByView = null;
                    }
                    String url = customEvent.getCustomInfo().getUrl();
                    if (url == null || url.length() == 0) {
                        customEvent.getCustomInfo().setUrl(str4);
                    }
                    customEvent.LJI = jSONObject2;
                    JsonUtils.deepCopy(c1gwa.context, customEvent.getNativeBase().context);
                    customEvent.LJFF = c1gwa;
                    customEvent.LJII = containerBaseByView;
                    customEvent.LJ.put("jsb_bid", c1gx92.LIZ.LIZLLL);
                    Map<String, Object> map2 = customEvent.LJ;
                    IWebViewMonitorHelper.Config configLIZJ4 = c1gx92.LIZ.LIZ.LIZJ();
                    if (configLIZJ4 != null) {
                        str3 = configLIZJ4.LJI;
                    }
                    map2.put("config_bid", str3);
                    customEvent.LIZJ = c1gx92.LIZ.LIZ.LIZLLL;
                    c1gx92.LIZLLL(customEvent);
                    if (!zLIZ2) {
                        customEvent.LIZJ();
                    } else {
                        TypedDataDispatcher typedDataDispatcher3 = DataReporter.LIZ;
                        DataReporter.LJI(customEvent, Boolean.FALSE);
                    }
                }
            }
        };
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        typedDataDispatcher.LIZJ.put(dataType, interfaceC2214281Beh);
    }

    public final boolean LIZ(HybridEvent hybridEvent) throws JSONException {
        boolean zLIZ;
        boolean z = C1563800qgh.LIZJ;
        hybridEvent.LJIIJ = z;
        if (!z || Intrinsics.areEqual(hybridEvent.getEventType(), "jsbPv")) {
            return true;
        }
        hybridEvent.getNativeBase().addContext("pre_sample", ProfileManager.VERSION);
        boolean z2 = hybridEvent instanceof CommonEvent;
        if (z2 || (hybridEvent instanceof CustomEvent)) {
            Triple<String, String, BidInfo.BidConfig> tripleLIZIZ = LIZIZ(hybridEvent);
            String first = tripleLIZIZ.getFirst();
            String second = tripleLIZIZ.getSecond();
            BidInfo.BidConfig third = tripleLIZIZ.getThird();
            if (z2 && Intrinsics.areEqual(this.LIZ.LJIIJJI, BidInfo.DEFAULT)) {
                this.LIZ.LJIILJJIL.invoke(first, third, second);
            }
            hybridEvent.LJI(first);
            Intrinsics.checkNotNullParameter(second, "<set-?>");
            hybridEvent.LJIIL = second;
            if (z2) {
                zLIZ = ConvertUtil.isReportForWebSample(hybridEvent.getEventType(), third);
            } else if (hybridEvent instanceof CustomEvent) {
                TypedDataDispatcher typedDataDispatcher = DataReporter.LIZ;
                zLIZ = DataReporter.LIZ((CustomEvent) hybridEvent);
            } else {
                return false;
            }
            if (zLIZ) {
                hybridEvent.LJIIIZ = true;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL(HybridEvent hybridEvent) {
        IWebViewMonitorHelper.Config configLIZJ;
        String str;
        JSONObject jSONObject;
        IWebViewMonitorHelper.Config configLIZJ2 = this.LIZ.LIZ.LIZJ();
        if (configLIZJ2 != null && (jSONObject = configLIZJ2.LJIIJ) != null) {
            JsonUtils.merge(hybridEvent.getNativeBase().context, jSONObject);
        }
        NativeCommon nativeBase = hybridEvent.getNativeBase();
        IWebViewMonitorHelper.Config configLIZJ3 = this.LIZ.LIZ.LIZJ();
        String str2 = null;
        if (configLIZJ3 != null) {
            str2 = configLIZJ3.LJII;
        }
        nativeBase.virtualAid = str2;
        if (StringsKt__StringsKt.isBlank(this.LIZ.LIZ.LIZLLL) && (configLIZJ = this.LIZ.LIZ.LIZJ()) != null && (str = configLIZJ.LJIIIIZZ) != null && (!StringsKt__StringsKt.isBlank(str))) {
            hybridEvent.LJII = new ContainerBase((Map<String, ? extends Object>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("container_name", "AnnieX")));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple<java.lang.String, java.lang.String, com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo.BidConfig> LIZIZ(com.bytedance.android.monitorV2.event.HybridEvent r11) {
        /*
            r10 = this;
            java.lang.String r9 = ""
            boolean r0 = kotlin.text.StringsKt.isBlank(r9)
            java.lang.String r8 = "custom_bid"
            java.lang.String r4 = "event.customInfo.bid"
            java.lang.String r2 = "default_bid"
            if (r0 == 0) goto Lf6
            boolean r0 = r11 instanceof com.bytedance.android.monitorV2.event.CustomEvent
            if (r0 == 0) goto Lf6
            r1 = r11
            com.bytedance.android.monitorV2.event.CustomEvent r1 = (com.bytedance.android.monitorV2.event.CustomEvent) r1
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r0 = r0.getBid()
            if (r0 == 0) goto Lf6
            int r0 = r0.length()
            if (r0 == 0) goto Lf6
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r0 = r0.getMonitorId()
            if (r0 == 0) goto L35
            int r0 = r0.length()
            if (r0 != 0) goto Lf6
        L35:
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r3 = r0.getBid()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r5 = r8
        L41:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L4d
            com.bytedance.android.monitorV2.webview.NavigationDataManager r0 = r10.LIZ
            java.lang.String r3 = r0.LIZLLL
            java.lang.String r5 = "jsb_bid"
        L4d:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L8f
            com.bytedance.android.monitorV2.standard.ContainerDataCache r1 = com.bytedance.android.monitorV2.standard.ContainerDataCache.INSTANCE
            com.bytedance.android.monitorV2.webview.NavigationDataManager r0 = r10.LIZ
            com.bytedance.android.monitorV2.webview.WebViewDataManager r0 = r0.LIZ
            java.lang.String r0 = r0.LIZLLL
            java.util.concurrent.ConcurrentHashMap r7 = r1.ensureContainerBase(r0)
            java.lang.String r0 = "schema"
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r6 = java.lang.String.valueOf(r0)
            com.bytedance.android.monitorV2.webview.NavigationDataManager r0 = r10.LIZ
            java.lang.String r1 = r0.LIZIZ
            if (r1 == 0) goto L75
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 == 0) goto L7f
        L75:
            java.lang.String r0 = "url"
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L7f:
            X.14UH r0 = X.C14UH.LIZLLL
            X.14UG r1 = r0.LIZ(r1, r6)
            boolean r0 = r1.LIZIZ()
            if (r0 == 0) goto L8f
            java.lang.String r3 = r1.LIZ
            java.lang.String r5 = r1.LIZIZ
        L8f:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto La7
            com.bytedance.android.monitorV2.webview.NavigationDataManager r0 = r10.LIZ
            com.bytedance.android.monitorV2.webview.WebViewDataManager r0 = r0.LIZ
            com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper$Config r0 = r0.LIZJ()
            if (r0 == 0) goto La4
            java.lang.String r0 = r0.LJI
            if (r0 == 0) goto La4
            r9 = r0
        La4:
            java.lang.String r5 = "config_bid"
            r3 = r9
        La7:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto Lf4
            boolean r0 = r11 instanceof com.bytedance.android.monitorV2.event.CustomEvent
            if (r0 == 0) goto Lf4
            r1 = r11
            com.bytedance.android.monitorV2.event.CustomEvent r1 = (com.bytedance.android.monitorV2.event.CustomEvent) r1
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r0 = r0.getBid()
            if (r0 == 0) goto Lf4
            int r0 = r0.length()
            if (r0 == 0) goto Lf4
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r3 = r0.getBid()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        Lcf:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto Lf2
            java.lang.String r3 = com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo.DEFAULT
            java.lang.String r0 = "DEFAULT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        Ldc:
            r11.LJI(r3)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r11.LJIIL = r2
            kotlin.Triple r1 = new kotlin.Triple
            com.bytedance.android.monitorV2.util.ReportDataUtils r0 = com.bytedance.android.monitorV2.util.ReportDataUtils.INSTANCE
            com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo$BidConfig r0 = r0.determineBidConfig(r3)
            r1.<init>(r3, r2, r0)
            return r1
        Lf2:
            r2 = r8
            goto Ldc
        Lf4:
            r8 = r5
            goto Lcf
        Lf6:
            r3 = r9
            r5 = r2
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GX9.LIZIZ(com.bytedance.android.monitorV2.event.HybridEvent):kotlin.Triple");
    }
}
