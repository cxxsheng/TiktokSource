package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0yUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863670yUM {
    public static boolean LIZ;

    public static boolean LIZ() {
        if (!LIZ && !IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isInMessageList()) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        String strLJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (LIZ) {
            linkedHashMap.put("enter_method", "click_message_tab");
        } else if (IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isInMessageList() && (strLJI = PlatformAbility.LIZIZ.getGlobalPlane().LJI()) != null) {
            linkedHashMap.put("enter_method", strLJI);
        }
        linkedHashMap.put("exit_method", "leave_app");
        IMInternalProxy.get().getMobService().LJIIIZ(linkedHashMap);
    }

    @JvmStatic
    public static final void LIZJ(boolean z) {
        if (LIZ == z) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isToMessage:");
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (z) {
            IMInternalProxy.get().getMobService().LIZJ();
        } else {
            LIZIZ();
        }
        LIZ = z;
    }
}
