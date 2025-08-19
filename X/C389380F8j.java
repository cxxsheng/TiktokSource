package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.DisturbStatus;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.PermissionControl;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* renamed from: X.0F8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389380F8j {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJI(SubscribeChannel subscribeChannel) {
        if (subscribeChannel != null && subscribeChannel.LIZLLL == SubscribeStatus.SUB.getValue()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(ServiceAccount serviceAccount) {
        PermissionControl permissionControl;
        if (serviceAccount != null && (permissionControl = serviceAccount.LJ) != null && permissionControl.LJ == SubscribeStatus.SUB.getValue()) {
            return true;
        }
        return false;
    }

    public static boolean LJII(Integer num) {
        int value = SubscribeStatus.SUB.getValue();
        if (num != null && num.intValue() == value) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ(ServiceAccount serviceAccount) {
        PermissionControl permissionControl;
        if (serviceAccount != null && (permissionControl = serviceAccount.LJ) != null && permissionControl.LJFF == DisturbStatus.UN_DISTURB.getValue()) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Subcategory subcategory) {
        ArrayList<SubscribeChannel> arrayList;
        if (subcategory != null && (arrayList = subcategory.LJFF) != null && !arrayList.isEmpty()) {
            Iterator<SubscribeChannel> it = arrayList.iterator();
            while (it.hasNext()) {
                if (LJI(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static InterfaceC387190Ezy LIZLLL(InterfaceC387190Ezy interfaceC387190Ezy, Integer num) {
        C0F8P c0f8pLIZ;
        Intrinsics.checkNotNullParameter(interfaceC387190Ezy, "<this>");
        if (num != null && num.intValue() == 1) {
            c0f8pLIZ = C388840F6h.LIZ(6);
        } else {
            c0f8pLIZ = C388840F6h.LIZ;
        }
        return C0F3T.LIZ(C388980F6v.LIZ(C389390F8k.LIZ, interfaceC387190Ezy, new C0F4U(C389390F8k.LIZIZ), c0f8pLIZ), c0f8pLIZ);
    }

    public static void LIZIZ(String key, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            str = "";
        }
        map.put(key, str);
    }

    public static void LIZJ(String key, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Json.Default r2 = Json.Default;
            r2.getSerializersModule();
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            LIZIZ(key, r2.encodeToString(new LinkedHashMapSerializer(stringSerializer, stringSerializer), map2), map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeExtensions", "appar", "java/lang/Exception", ProfileManager.VERSION);
            CoroutineScope coroutineScope = C0F81.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendParam: [");
            sb.append(key);
            sb.append(", ");
            sb.append(map2);
            sb.append("] encodeToString error. ");
            sb.append(e.getMessage());
            C0F81.LIZIZ(StringBuilderCache.release(sb), false);
        }
    }

    public static void LIZ(Object obj, String key, Map map) {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            if (obj instanceof String) {
                LIZIZ(key, (String) obj, map);
                return;
            }
            if (obj instanceof Integer) {
                LIZIZ(key, String.valueOf(((Number) obj).intValue()), map);
                return;
            }
            if (obj instanceof Long) {
                LIZIZ(key, String.valueOf(((Number) obj).longValue()), map);
                return;
            }
            try {
                ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                if (iCommonSubscribePlatformService != null) {
                    strEncodeToString = iCommonSubscribePlatformService.LJIIJJI(obj);
                } else {
                    Json.Default r2 = Json.Default;
                    strEncodeToString = r2.encodeToString(SerializersKt.noCompiledSerializer(r2.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class)), obj);
                }
                LIZIZ(key, strEncodeToString, map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeExtensions", "appar", "java/lang/Exception", ProfileManager.VERSION);
                CoroutineScope coroutineScope = C0F81.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appendParam: [");
                sb.append(key);
                sb.append(", ");
                sb.append(obj);
                sb.append("] encodeToString error. ");
                sb.append(e.getMessage());
                C0F81.LIZIZ(StringBuilderCache.release(sb), false);
            }
        }
    }
}
