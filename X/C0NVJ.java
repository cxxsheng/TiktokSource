package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.shopping.store.home.event.ECShopApiEmptyParamsErrorEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NVJ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVJ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Pair... pairArr) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (Pair pair : pairArr) {
            Object second = pair.getSecond();
            if (second == null || !(second instanceof String) || (str = (String) second) == null || str.length() == 0) {
                arrayList.add(pair);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(arrayList), Constants.ACCEPT_TIME_SEPARATOR_SERVER, null, null, 0, null, null, 62, null);
    }

    public static void LIZ(String path, String secShopId) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        if (StringsKt__StringsKt.isBlank(secShopId)) {
            if (ECAppInfoService.INSTANCE.isDebug()) {
                ECLocalError eCLocalError = ECLocalError.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("店铺网络接口[");
                sb.append(path);
                sb.append("]检验失败，secShopId为空");
                ECLocalError.i$default(eCLocalError, "SHOP_API_MONITOR_HELPER_TOAST", StringBuilderCache.release(sb), null, null, 12, null);
                return;
            }
            ECShopApiEmptyParamsErrorEvent eCShopApiEmptyParamsErrorEvent = new ECShopApiEmptyParamsErrorEvent();
            eCShopApiEmptyParamsErrorEvent.setApiPath(path);
            eCShopApiEmptyParamsErrorEvent.setEmptyParams(LIZIZ(TuplesKt.to("sec_shop_id", secShopId)));
        }
    }
}
