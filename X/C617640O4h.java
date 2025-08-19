package X;

import android.view.View;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617640O4h {
    public final Map<String, List<View>> LIZ = new LinkedHashMap();

    public final <T extends View> T LIZ(InterfaceC617650O4i<T> item) {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
            List list = (List) ((LinkedHashMap) this.LIZ).get(item.type());
            if (list != null) {
                if (list.size() <= 8) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((View) next).getParent() == null) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    T t2 = (T) next;
                    if (t2 != null) {
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("WidgetItemManager");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hit cache ");
                        sb.append(item.type());
                        sb.append(", cache size: ");
                        sb.append(list.size());
                        eCLoggerTag.i(StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.livecommerce.promotion.WidgetItemManager.getItem");
                        return t2;
                    }
                } else {
                    ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("WidgetItemManager");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(item.type());
                    sb2.append(" cache full");
                    eCLoggerTag2.i(StringBuilderCache.release(sb2));
                }
            }
            T tCreate = item.create();
            ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("WidgetItemManager");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("no cache ");
            sb3.append(item.type());
            sb3.append(", create new");
            eCLoggerTag3.i(StringBuilderCache.release(sb3));
            Map<String, List<View>> map = this.LIZ;
            String strType = item.type();
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object arrayList = linkedHashMap.get(strType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strType, arrayList);
            }
            ((List) arrayList).add(tCreate);
            return tCreate;
        }
        return item.create();
    }
}
