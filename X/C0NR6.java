package X;

import com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NR6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NR6 {
    public static C0NR5 LIZ(C0NR7 dto) {
        boolean zBooleanValue;
        String strLIZJ;
        String strLIZ;
        Boolean boolLIZIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C0NR5 c0nr5 = new C0NR5();
        c0nr5.a = dto.LIZLLL();
        String strLJ = dto.LJ();
        Intrinsics.checkNotNullParameter(strLJ, "<set-?>");
        c0nr5.b = strLJ;
        c0nr5.c = dto.LJFF();
        c0nr5.d = dto.LIZIZ();
        c0nr5.e = dto.LIZJ();
        C0NR9 c0nr9LIZ = dto.LIZ();
        if (c0nr9LIZ != null && (boolLIZIZ = c0nr9LIZ.LIZIZ()) != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c0nr5.g = zBooleanValue;
        C0NR9 c0nr9LIZ2 = dto.LIZ();
        ShopRemoteStruct shopRemoteStruct = null;
        if (c0nr9LIZ2 != null) {
            strLIZJ = c0nr9LIZ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        c0nr5.i = strLIZJ;
        try {
            Gson gson = new Gson();
            C0NR9 c0nr9LIZ3 = dto.LIZ();
            if (c0nr9LIZ3 != null) {
                strLIZ = c0nr9LIZ3.LIZ();
            } else {
                strLIZ = null;
            }
            shopRemoteStruct = (ShopRemoteStruct) gson.fromJson(strLIZ, ShopRemoteStruct.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.rep.vo.StoreV2SortTypeVO$Companion", "transFromStoreV2SortTypeDTO", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("e");
        }
        c0nr5.h = shopRemoteStruct;
        return c0nr5;
    }
}
