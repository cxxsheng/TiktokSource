package X;

import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508130pEu extends BaseBridgeHandler<ReadableMap, Object> {
    public final C1507990pEg LIZIZ = new C1507990pEg();
    public String LIZJ = "";

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler
    public final InterfaceC1508160pEx<ReadableMap, Object> LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler
    public final Object LIZIZ(int i, String message) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(message, "message");
        String str = this.LIZJ;
        if (Intrinsics.areEqual(str, "webcast")) {
            zAreEqual = true;
        } else {
            zAreEqual = Intrinsics.areEqual(str, "host");
        }
        if (zAreEqual) {
            HashMap map = new HashMap();
            map.put("__msg_type", "callback");
            map.put("eventId", 0);
            map.put("__callback_id", "0");
            map.put("code", Integer.valueOf(i));
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("msg", message);
            map.put("data", javaOnlyMap);
            JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(map);
            Intrinsics.checkNotNullExpressionValue(javaOnlyMapFrom, "from(hashMapOf<String, A…    })\n                })");
            return javaOnlyMapFrom;
        }
        HashMap map2 = new HashMap();
        map2.put("code", Integer.valueOf(i));
        map2.put("msg", message);
        JavaOnlyMap javaOnlyMapFrom2 = JavaOnlyMap.from(map2);
        Intrinsics.checkNotNullExpressionValue(javaOnlyMapFrom2, "from(hashMapOf<String, A…ssage)\n                })");
        return javaOnlyMapFrom2;
    }
}
