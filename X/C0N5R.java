package X;

import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardUtil;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5R, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5R implements ECJsEventSubscriber {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ IKitView LIZIZ;

    @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
    public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
        Object value;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        Map<String, Object> params = jsEvent.getParams();
        if (params != null) {
            IKitView iKitView = this.LIZIZ;
            String str = this.LIZ;
            ECLynxCardUtil eCLynxCardUtil = ECLynxCardUtil.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(params.size()));
            Iterator<T> it = params.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                if (entry.getValue() == null) {
                    value = "";
                } else {
                    value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                }
                linkedHashMap.put(key, value);
            }
            eCLynxCardUtil.getClass();
            if (iKitView != null) {
                iKitView.updateGlobalPropsByIncrement(linkedHashMap);
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C591980N3p c591980N3p = C591980N3p.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update global props by increment ");
            sb.append(str);
            ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C587420Mu9 c587420Mu9 = C587420Mu9.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("receive js event ");
        sb2.append(jsEvent.LIZ);
        sb2.append(", schema : ");
        sb2.append(this.LIZ);
        ECMallLogUtil.LIZLLL(c587420Mu9, StringBuilderCache.release(sb2));
    }

    public C0N5R(IKitView iKitView, String str) {
        this.LIZ = str;
        this.LIZIZ = iKitView;
    }
}
