package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.impl.LynxKitInitParamWrapper;
import com.bytedance.lynx.service.model.ILynxKitInitParam;
import com.lynx.tasm.LynxGroup;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0NAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593810NAq implements C0NB7 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C593810NAq() {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_lynx_screen_size_opt", num)) != 0) {
            num = value;
        }
        this.LIZ = num.intValue() == 1;
        this.LIZIZ = "share_group";
        this.LIZJ = "group";
        this.LIZLLL = "enable_canvas";
        this.LJ = "enable_canvas_optimization";
        this.LJFF = "enable_dynamic_v8";
    }

    @Override // X.C0NB7
    public final ILynxKitInitParam LIZ(C593830NAs param, ILynxKitService lynxKitService) throws NumberFormatException {
        boolean z;
        int i;
        String queryParameter;
        String queryParameter2;
        C592360N5b c592360N5bLIZIZ;
        LynxGroup lynxGroupLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(lynxKitService, "lynxKitService");
        ILynxKitInitParam lynxKitInitParamsInstance = lynxKitService.getLynxKitInitParamsInstance();
        if (lynxKitInitParamsInstance instanceof LynxKitInitParamWrapper) {
            ((LynxKitInitParamWrapper) lynxKitInitParamsInstance).LIZLLL.LJII = new C593940NBd(param.LJIILL, param.LJIILLIIL, param.LJIIJ);
        }
        Integer num = param.LIZ;
        if (num != null) {
            lynxKitInitParamsInstance.LJI(Integer.valueOf(num.intValue()));
        }
        Integer num2 = param.LIZIZ;
        if (num2 != null) {
            lynxKitInitParamsInstance.LJII(Integer.valueOf(num2.intValue()));
        }
        lynxKitInitParamsInstance.setCacheScreenSize(true);
        lynxKitInitParamsInstance.setLoadUri(param.LJIIIIZZ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        lynxKitInitParamsInstance.setInitDataFromString(param.LIZJ);
        List<String> list = param.LIZLLL;
        if (list != null) {
            int size = list.size();
            for (int i2 = 1; i2 < size; i2++) {
                lynxKitInitParamsInstance.LJFF(list.get(i2));
            }
        }
        Map<String, ? extends Object> map = param.LJ;
        if (map != null) {
            lynxKitInitParamsInstance.updateInitDataFromMap(map);
        }
        C593910NBa c593910NBa = param.LJIIJ;
        if (c593910NBa != null) {
            c593910NBa.onTransDataTime(jCurrentTimeMillis, System.currentTimeMillis());
        }
        C593820NAr.LIZ.getClass();
        lynxKitInitParamsInstance.LJIILJJIL();
        C590420Myz c590420Myz = C590420Myz.LIZ;
        String str = param.LJII;
        Map<String, Object> map2 = param.LJFF;
        Map<String, Object> map3 = param.LJI;
        c590420Myz.getClass();
        lynxKitInitParamsInstance.setGlobalProps(C590420Myz.LIZIZ(str, map2, map3));
        lynxKitInitParamsInstance.addLynxClientDelegate(new C0NBZ(param.LJIIJ, param.LJII, param.LJIIIZ, param.LJIILIIL));
        List<Object> list2 = param.LJIIJJI;
        if (list2 != null) {
            lynxKitInitParamsInstance.LJIILIIL(list2);
        }
        Uri uri = param.LJIIIIZZ;
        boolean z2 = param.LJIIL;
        boolean z3 = param.LJIIZILJ;
        boolean z4 = param.LJIJ;
        String queryParameter3 = uri.getQueryParameter("enable_lynx_strict_mode");
        if (queryParameter3 != null) {
            z = Boolean.parseBoolean(queryParameter3);
        } else {
            z = false;
        }
        String queryParameter4 = uri.getQueryParameter("thread_strategy");
        if (queryParameter4 != null) {
            i = Integer.parseInt(queryParameter4);
        } else {
            i = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("setEnableAirStrictMode", CollectionsKt__CollectionsJVMKt.listOf(Boolean.TRUE));
        }
        if (z2 || i == 3) {
            linkedHashMap.put("setEnableSyncFlush", CollectionsKt__CollectionsJVMKt.listOf(Boolean.TRUE));
        }
        Boolean bool = Boolean.TRUE;
        linkedHashMap.put("setEnablePreUpdateData", CollectionsKt__CollectionsJVMKt.listOf(bool));
        if (z3) {
            linkedHashMap.put("setEnableVSyncAlignedMessageLoop", CollectionsKt__CollectionsJVMKt.listOf(bool));
        }
        linkedHashMap.put("setEnablePendingJsTask", CollectionsKt__CollectionsJVMKt.listOf(Boolean.valueOf(z4)));
        Uri loadUri = lynxKitInitParamsInstance.getLoadUri();
        if (loadUri != null && (queryParameter = loadUri.getQueryParameter(this.LIZJ)) != null && (queryParameter2 = loadUri.getQueryParameter(this.LIZIZ)) != null) {
            String queryParameter5 = loadUri.getQueryParameter(this.LIZLLL);
            String str2 = "false";
            if (queryParameter5 == null) {
                queryParameter5 = "false";
            }
            String queryParameter6 = loadUri.getQueryParameter(this.LJFF);
            if (queryParameter6 == null) {
                queryParameter6 = "false";
            }
            String queryParameter7 = loadUri.getQueryParameter(this.LJ);
            if (queryParameter7 != null) {
                str2 = queryParameter7;
            }
            if ((lynxKitInitParamsInstance instanceof LynxKitInitParamWrapper) && (c592360N5bLIZIZ = ECLynxBuildUtilKt.LIZIZ()) != null && c592360N5bLIZIZ.LIZIZ() && (lynxGroupLIZIZ = C595790NIg.LIZIZ(queryParameter, Intrinsics.areEqual(queryParameter2, "true"), Intrinsics.areEqual(queryParameter5, "true"), Intrinsics.areEqual(queryParameter6, "true"), Intrinsics.areEqual(str2, "true"))) != null) {
                Map<String, Object> map4 = param.LJI;
                if (TypeIntrinsics.isMutableMap(map4) && map4 != null) {
                    map4.put("sharedLynxGroupID", queryParameter);
                }
                C1562610qem c1562610qem = ((LynxKitInitParamWrapper) lynxKitInitParamsInstance).LIZLLL;
                c1562610qem.LIZJ = queryParameter;
                c1562610qem.LIZIZ = lynxGroupLIZIZ;
                linkedHashMap.put("setLynxGroup", CollectionsKt__CollectionsJVMKt.listOf(lynxGroupLIZIZ));
            } else {
                lynxKitInitParamsInstance.LJIIIZ(queryParameter, Intrinsics.areEqual(queryParameter2, "true"), Intrinsics.areEqual(queryParameter5, "true"), Intrinsics.areEqual(queryParameter6, "true"), Intrinsics.areEqual(str2, "true"));
                Map<String, Object> map5 = param.LJI;
                if (TypeIntrinsics.isMutableMap(map5) && map5 != null) {
                    map5.put("sharedLynxGroupID", queryParameter);
                }
            }
        }
        if (this.LIZ) {
            linkedHashMap.put("setScreenSize", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(param.LJIJI), Integer.valueOf(param.LJIJJ)}));
        }
        if (!linkedHashMap.isEmpty()) {
            lynxKitInitParamsInstance.LIZIZ(linkedHashMap);
        }
        return lynxKitInitParamsInstance;
    }
}
