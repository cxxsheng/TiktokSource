package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.net.dynamic.DynamicRequestApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908310zeM {
    public static final /* synthetic */ C1908310zeM LIZ = new C1908310zeM();

    public static DynamicRequestApi LIZ(boolean z) {
        C16OE[] c16oeArrLJJIFFI;
        InterfaceC1903050zVs interfaceC1903050zVs;
        String strLJIIJ;
        InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ = HostServiceUtilsKt.LJJIJLIJ();
        String strLIZIZ = HostServiceUtilsKt.LJJIJLIJ().LIZIZ();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C16PI c16pi = C16PK.LIZ;
        if (c16pi == null || (c16oeArrLJJIFFI = c16pi.LJJIFFI()) == null) {
            c16oeArrLJJIFFI = new C16OE[0];
        }
        for (C16OE c16oe : c16oeArrLJJIFFI) {
            if (c16oe != null && (strLJIIJ = c16oe.LJIIJ()) != null && !StringsKt__StringsKt.isBlank(strLJIIJ)) {
                arrayList2.add(strLJIIJ);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            if (Intrinsics.areEqual(str, "/data/v2/life/trade_prepare/prepare_page_init/in_product_detail")) {
                interfaceC1903050zVs = new InterfaceC1903050zVs() { // from class: X.0zVq
                    @Override // X.InterfaceC1903050zVs
                    public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                        return true;
                    }

                    @Override // X.InterfaceC1903050zVs
                    public final void LIZ(C1014760cP9 poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                        Header firstHeader;
                        String value;
                        List listSplit$default;
                        Object obj;
                        List listSplit$default2;
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                        try {
                            Response responseRaw = ssResponse.raw();
                            long jLongValue = 0;
                            if (responseRaw != null && (firstHeader = responseRaw.getFirstHeader("server-timing")) != null && (value = firstHeader.getValue()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                                Iterator it2 = listSplit$default.iterator();
                                while (true) {
                                    obj = null;
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    Object next = it2.next();
                                    if (StringsKt__StringsJVMKt.startsWith$default(StringsKt__StringsKt.trim((CharSequence) next).toString(), "inner;", false, 2, null)) {
                                        obj = next;
                                        break;
                                    }
                                }
                                String str2 = (String) obj;
                                if (str2 != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() > 1) {
                                    try {
                                        objCreateFailure = Long.valueOf(Long.parseLong(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString()));
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.lo.pd.ne.GoodsDetailPrepareInitApiMonitorHandler", "hexber", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = 0L;
                                    }
                                    jLongValue = ((Number) objCreateFailure).longValue();
                                }
                            }
                            C1511780pKn.LIZ = Long.valueOf(jLongValue);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.pd.ne.GoodsDetailPrepareInitApiMonitorHandler", "hexber", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            } else {
                interfaceC1903050zVs = new InterfaceC1903050zVs(str) { // from class: X.0zVt
                    public final boolean LIZ;

                    @Override // X.InterfaceC1903050zVs
                    public final void LIZ(C1014760cP9 poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                        Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "mUriPath");
                        this.LIZ = true;
                    }

                    @Override // X.InterfaceC1903050zVs
                    public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                        return this.LIZ;
                    }
                };
            }
            arrayList.add(new C1903540zWf(interfaceC1903050zVs));
        }
        return (DynamicRequestApi) interfaceC1908420zeXLJJIJLIJ.LJIIIIZZ(strLIZIZ, z, DynamicRequestApi.class, arrayList, "goods_detail_page_dynamic", null, null);
    }
}
