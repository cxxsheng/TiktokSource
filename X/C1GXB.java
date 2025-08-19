package X;

import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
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

/* renamed from: X.1GXB, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXB {
    public final LynxViewNavigationDataManager LIZ;
    public final TypedDataDispatcher LIZIZ;
    public final TypedDataDispatcher.DataType LIZJ;

    public final void LIZIZ() {
        this.LIZIZ.LIZLLL();
    }

    public final void LIZJ(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.LIZ(this.LIZJ, event, true);
    }

    public C1GXB(LynxViewNavigationDataManager mNavigation) {
        Intrinsics.checkNotNullParameter(mNavigation, "mNavigation");
        this.LIZ = mNavigation;
        TypedDataDispatcher typedDataDispatcher = new TypedDataDispatcher();
        this.LIZIZ = typedDataDispatcher;
        TypedDataDispatcher.DataType dataType = TypedDataDispatcher.DataType.LYNX_VIEW;
        this.LIZJ = dataType;
        InterfaceC2214281Beh interfaceC2214281Beh = new InterfaceC2214281Beh() { // from class: X.1GXA
            @Override // X.InterfaceC2214281Beh
            public final void LIZ(Object data) throws JSONException {
                boolean z;
                String vid;
                String url;
                String strLIZ;
                String strLIZ2;
                String strLIZ3;
                String strLIZ4;
                boolean zLIZ;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data instanceof HybridEvent) {
                    LynxViewDataManager lynxViewDataManager = this.LIZ.LIZ.b;
                    LynxViewMonitorConfig lynxViewMonitorConfig = lynxViewDataManager.b;
                    C2338221GXx c2338221GXxLIZIZ = lynxViewDataManager.LIZIZ();
                    C1GXC c1gxc = this.LIZ.LIZ.p;
                    HybridEvent hybridEvent = (HybridEvent) data;
                    boolean z2 = !lynxViewMonitorConfig.LIZJ();
                    hybridEvent.LJIIIIZZ(z2, HybridEvent.TerminateType.SWITCH_OFF);
                    if (z2) {
                        return;
                    }
                    C1GXB c1gxb = this.LIZ;
                    c1gxb.getClass();
                    boolean z3 = C1563800qgh.LIZJ;
                    hybridEvent.LJIIJ = z3;
                    if (z3 && !Intrinsics.areEqual(hybridEvent.getEventType(), "jsbPv")) {
                        hybridEvent.getNativeBase().addContext("pre_sample", ProfileManager.VERSION);
                        boolean z4 = hybridEvent instanceof CommonEvent;
                        if (z4 || (hybridEvent instanceof CustomEvent)) {
                            Triple<String, String, BidInfo.BidConfig> tripleLIZ = c1gxb.LIZ(hybridEvent);
                            String first = tripleLIZ.getFirst();
                            String second = tripleLIZ.getSecond();
                            BidInfo.BidConfig third = tripleLIZ.getThird();
                            if (z4 && Intrinsics.areEqual(c1gxb.LIZ.l, BidInfo.DEFAULT)) {
                                c1gxb.LIZ.o.invoke(first, third, second);
                            }
                            hybridEvent.LJI(first);
                            Intrinsics.checkNotNullParameter(second, "<set-?>");
                            hybridEvent.LJIIL = second;
                            if (z4) {
                                zLIZ = ConvertUtil.isSampleForLynx(hybridEvent.getEventType(), third);
                            } else if (hybridEvent instanceof CustomEvent) {
                                TypedDataDispatcher typedDataDispatcher2 = DataReporter.LIZ;
                                zLIZ = DataReporter.LIZ((CustomEvent) hybridEvent);
                            }
                            if (zLIZ) {
                                hybridEvent.LJIIIZ = true;
                                z = true;
                            }
                        }
                        z = false;
                        if (!C1GWI.LIZ) {
                            hybridEvent.LIZJ();
                            return;
                        }
                    } else {
                        z = true;
                    }
                    hybridEvent.LJ.put("config_bid", lynxViewMonitorConfig.LIZ());
                    hybridEvent.LJ.put("jsb_bid", this.LIZ.LIZ.e);
                    hybridEvent.LJI = this.LIZ.LIZ.g;
                    c2338221GXxLIZIZ.virtualAid = lynxViewMonitorConfig.LIZJ;
                    JsonUtils.deepCopy(c2338221GXxLIZIZ.context, hybridEvent.getNativeBase().context);
                    hybridEvent.LJFF = c2338221GXxLIZIZ;
                    LynxViewNavigationDataManager lynxViewNavigationDataManager = this.LIZ.LIZ;
                    hybridEvent.LIZJ = lynxViewNavigationDataManager.f;
                    if (lynxViewNavigationDataManager.LIZJ() != null) {
                        hybridEvent.LJII = new ContainerBase((Map<String, ? extends Object>) c1gxc.LIZ);
                        NativeCommon nativeBase = hybridEvent.getNativeBase();
                        Intrinsics.checkNotNull(nativeBase, "null cannot be cast to non-null type com.bytedance.android.monitorV2.lynx.data.entity.LynxCommonData");
                        C2338221GXx c2338221GXx = (C2338221GXx) nativeBase;
                        String str = c2338221GXx.url;
                        if ((str == null || str.length() == 0) && (strLIZ = c1gxc.LIZ("url")) != null) {
                            hybridEvent.getNativeBase().url = strLIZ;
                        }
                        String str2 = c2338221GXx.nativePage;
                        if ((str2 == null || str2.length() == 0) && (strLIZ2 = c1gxc.LIZ("native_page")) != null) {
                            hybridEvent.getNativeBase().nativePage = strLIZ2;
                        }
                        if (c2338221GXx.LIZIZ.length() == 0 && (strLIZ4 = c1gxc.LIZ("page_version")) != null) {
                            NativeCommon nativeBase2 = hybridEvent.getNativeBase();
                            Intrinsics.checkNotNull(nativeBase2, "null cannot be cast to non-null type com.bytedance.android.monitorV2.lynx.data.entity.LynxCommonData");
                            C2338221GXx c2338221GXx2 = (C2338221GXx) nativeBase2;
                            c2338221GXx2.getClass();
                            c2338221GXx2.LIZIZ = strLIZ4;
                        }
                        String str3 = c2338221GXx.containerType;
                        if ((str3 == null || str3.length() == 0) && (strLIZ3 = c1gxc.LIZ("container_type")) != null) {
                            hybridEvent.getNativeBase().containerType = strLIZ3;
                        }
                    }
                    C1GXB c1gxb2 = this.LIZ;
                    if (StringsKt__StringsKt.isBlank(c1gxb2.LIZ.f)) {
                        String str4 = c1gxb2.LIZ.b.b.LJ;
                        if ((!StringsKt__StringsKt.isBlank(str4)) && str4 != null) {
                            hybridEvent.LJII = new ContainerBase((Map<String, ? extends Object>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("container_name", "AnnieX")));
                        }
                    }
                    if (!z) {
                        hybridEvent.LIZJ();
                        return;
                    }
                    if (data instanceof CommonEvent) {
                        if (Intrinsics.areEqual(hybridEvent.getEventType(), "jsbPv")) {
                            Method method = C2337961GWx.LIZ;
                            C2337961GWx.LIZIZ((CommonEvent) data, this.LIZ.LIZ(hybridEvent).getFirst());
                            return;
                        }
                        TypedDataDispatcher typedDataDispatcher3 = DataReporter.LIZ;
                        CommonEvent commonEvent = (CommonEvent) data;
                        DataReporter.LJ(commonEvent, null, Boolean.FALSE);
                        C1GXB c1gxb3 = this.LIZ;
                        c1gxb3.getClass();
                        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"js_exception", "static", "nativeError"}).contains(commonEvent.getEventType())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("session_id", commonEvent.LIZJ);
                            jSONObject.put("event_type", commonEvent.getEventType());
                            jSONObject.put("url", c1gxb3.LIZ.j);
                            MonitorLog.i("LynxEventHandler", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                        C1GXB c1gxb4 = this.LIZ;
                        c1gxb4.getClass();
                        if (Intrinsics.areEqual(commonEvent.getEventType(), "navigationStart")) {
                            c1gxb4.LIZ.b.LIZIZ().LIZLLL = true;
                            return;
                        }
                        return;
                    }
                    if (data instanceof CustomEvent) {
                        CustomEvent customEvent = (CustomEvent) data;
                        CustomInfo customInfo = customEvent.getCustomInfo();
                        C1GXB c1gxb5 = this.LIZ;
                        String vid2 = customInfo.getVid();
                        if (vid2 != null && vid2.length() != 0) {
                            vid = customInfo.getVid();
                        } else {
                            vid = c2338221GXxLIZIZ.virtualAid;
                        }
                        customInfo.setVid(vid);
                        String url2 = customInfo.getUrl();
                        if (url2 != null && url2.length() != 0) {
                            url = customInfo.getUrl();
                        } else {
                            url = c1gxb5.LIZ.j;
                        }
                        customInfo.setUrl(url);
                        JsonUtils.safePut(customInfo.getCommon(), "platform", 3);
                        TypedDataDispatcher typedDataDispatcher4 = DataReporter.LIZ;
                        DataReporter.LJI(customEvent, Boolean.FALSE);
                    }
                }
            }
        };
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        typedDataDispatcher.LIZJ.put(dataType, interfaceC2214281Beh);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple<java.lang.String, java.lang.String, com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo.BidConfig> LIZ(com.bytedance.android.monitorV2.event.HybridEvent r10) {
        /*
            r9 = this;
            java.lang.String r3 = ""
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            java.lang.String r8 = "custom_bid"
            java.lang.String r4 = "event.customInfo.bid"
            java.lang.String r2 = "default_bid"
            if (r0 == 0) goto Lea
            boolean r0 = r10 instanceof com.bytedance.android.monitorV2.event.CustomEvent
            if (r0 == 0) goto Lea
            r1 = r10
            com.bytedance.android.monitorV2.event.CustomEvent r1 = (com.bytedance.android.monitorV2.event.CustomEvent) r1
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r0 = r0.getBid()
            if (r0 == 0) goto Lea
            int r0 = r0.length()
            if (r0 == 0) goto Lea
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r0 = r0.getMonitorId()
            if (r0 == 0) goto L35
            int r0 = r0.length()
            if (r0 != 0) goto Lea
        L35:
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r3 = r0.getBid()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r5 = r8
        L41:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L4d
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r0 = r9.LIZ
            java.lang.String r3 = r0.e
            java.lang.String r5 = "jsb_bid"
        L4d:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L89
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r0 = r9.LIZ
            X.1GXC r0 = r0.p
            java.util.Map<java.lang.String, java.lang.Object> r7 = r0.LIZ
            java.lang.String r0 = "schema"
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r6 = java.lang.String.valueOf(r0)
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r0 = r9.LIZ
            java.lang.String r1 = r0.j
            if (r1 == 0) goto L6f
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 == 0) goto L79
        L6f:
            java.lang.String r0 = "url"
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L79:
            X.14UH r0 = X.C14UH.LIZLLL
            X.14UG r1 = r0.LIZ(r1, r6)
            boolean r0 = r1.LIZIZ()
            if (r0 == 0) goto L89
            java.lang.String r3 = r1.LIZ
            java.lang.String r5 = r1.LIZIZ
        L89:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L9b
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r0 = r9.LIZ
            com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager r0 = r0.b
            com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig r0 = r0.b
            java.lang.String r3 = r0.LIZ()
            java.lang.String r5 = "config_bid"
        L9b:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto Le8
            boolean r0 = r10 instanceof com.bytedance.android.monitorV2.event.CustomEvent
            if (r0 == 0) goto Le8
            r1 = r10
            com.bytedance.android.monitorV2.event.CustomEvent r1 = (com.bytedance.android.monitorV2.event.CustomEvent) r1
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r0 = r0.getBid()
            if (r0 == 0) goto Le8
            int r0 = r0.length()
            if (r0 == 0) goto Le8
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r1.getCustomInfo()
            java.lang.String r3 = r0.getBid()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        Lc3:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto Le6
            java.lang.String r3 = com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo.DEFAULT
            java.lang.String r0 = "DEFAULT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        Ld0:
            r10.LJI(r3)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r10.LJIIL = r2
            kotlin.Triple r1 = new kotlin.Triple
            com.bytedance.android.monitorV2.util.ReportDataUtils r0 = com.bytedance.android.monitorV2.util.ReportDataUtils.INSTANCE
            com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo$BidConfig r0 = r0.determineBidConfig(r3)
            r1.<init>(r3, r2, r0)
            return r1
        Le6:
            r2 = r8
            goto Ld0
        Le8:
            r8 = r5
            goto Lc3
        Lea:
            r5 = r2
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GXB.LIZ(com.bytedance.android.monitorV2.event.HybridEvent):kotlin.Triple");
    }
}
