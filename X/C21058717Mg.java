package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.scope.ScopeManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.17Mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21058717Mg extends AbstractC21067417Pp implements InterfaceC1648060ssb, C07VH {
    public final INetworkService a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    @Override // X.C07VH
    public final void onStart() {
        this.a.LJIJJ(INetworkService.Biz.Revenue, this);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.LJJJ(INetworkService.Biz.Revenue, this);
    }

    public C21058717Mg(INetworkService networkService) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        this.a = networkService;
        this.b = "/webcast/";
        this.c = "/webcast/openapi/v2/";
        this.d = "livesdk_gift_core_interface_param_error";
        this.e = "ttlive_gift_core_interface_param_error";
        this.f = 1;
    }

    public final String LJIIZILJ(String str) {
        ReadOnlyProperty readOnlyProperty = C0Q64.LIZIZ;
        KProperty<?>[] kPropertyArr = C0Q64.LIZ;
        if (((Map) readOnlyProperty.getValue(null, kPropertyArr[0])).isEmpty()) {
            return null;
        }
        Set setKeySet = ((Map) readOnlyProperty.getValue(null, kPropertyArr[0])).keySet();
        if (!StringsKt__StringsJVMKt.startsWith$default(str, this.b, false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, this.c, false, 2, null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, this.c, false, 2, null)) {
                str = StringsKt__StringsKt.removePrefix(str, (CharSequence) this.c);
            }
        } else {
            str = StringsKt__StringsKt.removePrefix(str, (CharSequence) this.b);
        }
        if (!setKeySet.contains(str)) {
            return null;
        }
        return str;
    }

    @Override // X.InterfaceC1648060ssb
    public final void I(String path, Map<String, String> requestParams) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        String strLJIIZILJ = LJIIZILJ(path);
        if (strLJIIZILJ == null) {
            return;
        }
        LJIJ(strLJIIZILJ, requestParams);
    }

    @Override // X.AbstractC21067417Pp
    public final C21067617Pr LJIILIIL(String path, C21067617Pr originalRequest) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        String strLJIIZILJ = LJIIZILJ(path);
        if (strLJIIZILJ == null) {
            return originalRequest;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(originalRequest.LIZIZ);
        linkedHashMap.putAll(originalRequest.LIZJ);
        linkedHashMap.putAll(originalRequest.LIZLLL);
        LJIJ(strLJIIZILJ, linkedHashMap);
        return originalRequest;
    }

    public final void LJIJ(String str, Map<String, String> map) throws JSONException {
        String str2;
        List list = (List) ((Map) C0Q64.LIZIZ.getValue(null, C0Q64.LIZ[0])).get(str);
        if (list == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
        for (Object obj : linkedHashMap2.keySet()) {
            if (list.contains(obj) && (str2 = (String) linkedHashMap2.get(obj)) != null && (StringsKt__StringsKt.isBlank(str2) || Intrinsics.areEqual(str2, "0"))) {
                linkedHashMap.put(obj, str2);
            }
        }
        if (!linkedHashMap.isEmpty()) {
            String str3 = this.d;
            C1148580fsz c1148580fsz = new C1148580fsz();
            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
            c1148680ft9.LIZ("error_interface", str);
            c1148680ft9.LIZ("error_params", linkedHashMap.toString());
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(map);
            c1148680ft9.LIZ("request_params", linkedHashMap3.toString());
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str3, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                String str4 = this.e;
                C1640980shB c1640980shB = new C1640980shB();
                C1641780siT c1641780siT = c1640980shB.LIZLLL;
                c1641780siT.LIZ(EventModule.LIVE_GIFT);
                c1641780siT.LIZJ(this.f);
                new C406200FpX(c1640980shB.LIZ).LIZ("error_interface", str);
                C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
                c406200FpX.LIZ("error_params", linkedHashMap);
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.putAll(map);
                c406200FpX.LIZ("request_params", linkedHashMap4);
                InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
                interfaceC1639920sfT.vi(str4, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}
