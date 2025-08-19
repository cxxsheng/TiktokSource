package X;

import com.bytedance.android.shopping.store.home.entity.Blcok;
import com.bytedance.android.shopping.store.home.entity.ECShopCartInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopModuleType;
import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NX8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NX8 {
    public static final ECShopCartInfo LIZ(C599670NXe c599670NXe) {
        List<Module> moduleList;
        Object next;
        Intrinsics.checkNotNullParameter(c599670NXe, "<this>");
        try {
            Blcok blcok = c599670NXe.LJFF;
            if (blcok != null && (moduleList = blcok.getModuleList()) != null) {
                Iterator<T> it = moduleList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Module) next).getName(), ECShopModuleType.SHOPCARTINFO.getType())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Module module = (Module) next;
                if (module != null) {
                    return (ECShopCartInfo) new Gson().fromJson(module.getData(), ECShopCartInfo.class);
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.ent1.ECStoreFloatAreaVOKt", "getCartInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
