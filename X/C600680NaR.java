package X;

import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.shopping.store.home.entity.Blcok;
import com.bytedance.android.shopping.store.home.entity.ECShopBlockInfoDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopModuleType;
import com.bytedance.android.shopping.store.home.entity.ECShopToolsInfo;
import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600680NaR {
    public static C600840Nah LIZ(ECShopBlockInfoDTO response) {
        List<Module> moduleList;
        Intrinsics.checkNotNullParameter(response, "response");
        Gson gson = new Gson();
        C600840Nah c600840Nah = new C600840Nah();
        Blcok block = response.getBlock();
        if (block != null && (moduleList = block.getModuleList()) != null) {
            for (Module module : moduleList) {
                try {
                    String name = module.getName();
                    if (Intrinsics.areEqual(name, ECShopModuleType.SHOP_SHARE_CARD_INFO.getType())) {
                        c600840Nah.LIZ = (ECShopShareQrCodeInfo) gson.fromJson(module.getData(), ECShopShareQrCodeInfo.class);
                    } else if (Intrinsics.areEqual(name, ECShopModuleType.SHOP_TOOLS_INFO.getType())) {
                        c600840Nah.LIZIZ = (ECShopToolsInfo) gson.fromJson(module.getData(), ECShopToolsInfo.class);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.ent1.ECShopBlockInfoVO$Companion", "fromResponse", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return c600840Nah;
    }
}
