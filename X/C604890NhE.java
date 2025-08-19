package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604890NhE {
    public static StoreV2ProductItemVO LIZIZ(C604900NhF dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        StoreV2ProductItemVO storeV2ProductItemVO = new StoreV2ProductItemVO();
        LIZJ(dto, storeV2ProductItemVO);
        return storeV2ProductItemVO;
    }

    public static StoreV2ProductItemVO LIZLLL(C604900NhF dto) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        StoreV2ProductItemVO storeV2ProductItemVO = new StoreV2ProductItemVO();
        LIZJ(dto, storeV2ProductItemVO);
        C604890NhE c604890NhE = StoreV2ProductItemVO.R;
        C604950NhK c604950NhKLJIIJ = dto.LJIIJ();
        if (c604950NhKLJIIJ != null) {
            strLIZ = c604950NhKLJIIJ.LIZ();
        } else {
            strLIZ = null;
        }
        c604890NhE.getClass();
        storeV2ProductItemVO.f5325J = LIZ(strLIZ);
        return storeV2ProductItemVO;
    }

    public static Map LIZ(String str) {
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        try {
            Gson gson = GsonHelper.get();
            if (str == null) {
                str = "{}";
            }
            Object objFromJson = gson.fromJson(str, new TypeToken<Map<String, ? extends String>>() { // from class: X.01if
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                linkedHashMap.put(entry.getKey(), GsonHelper.get().fromJson((String) entry.getValue(), ECTagListDTO.class));
            }
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.rep.vo.sto55", "gtaglimafext3i", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("StoreV2ProductItemVO").e("transFromStoreV2ProductItemDTOWithTagListMap", e);
            return mapEmptyMap;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C604900NhF r5, com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO r6) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C604890NhE.LIZJ(X.0NhF, com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO):void");
    }
}
