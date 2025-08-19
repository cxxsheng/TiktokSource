package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import java.util.Map;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0F9M, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F9M {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Map map) {
        ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
        if (iCommonSubscribePlatformService != null) {
            iCommonSubscribePlatformService.LJJJJI(str, map);
        }
    }

    public static void LIZIZ(Object obj, String str, Map map) {
        if (obj != null) {
            map.put(str, obj);
        }
    }
}
