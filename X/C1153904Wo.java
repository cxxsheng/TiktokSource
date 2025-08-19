package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1153904Wo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object injectObj, String injectObjKey) {
        InterfaceC1702406ep<C1627510sLS> interfaceC1702406epAl1;
        Intrinsics.checkNotNullParameter(injectObjKey, "injectObjKey");
        Intrinsics.checkNotNullParameter(injectObj, "injectObj");
        C1627510sLS value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            interfaceC1702406epAl1 = roomContextLIZLLL.Al1();
            if (interfaceC1702406epAl1 != null) {
                value = interfaceC1702406epAl1.getValue();
            }
        } else {
            interfaceC1702406epAl1 = null;
        }
        if (value instanceof C18B2) {
            C1627510sLS value2 = interfaceC1702406epAl1.getValue();
            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.android.livesdk.dispatch.DispatchContext");
            C18B2 c18b2 = (C18B2) value2;
            if (!c18b2.e) {
                c18b2.Zk1();
            }
            Lazy lazy = DispatchLogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("injectObjKey 是 ");
            sb.append(injectObjKey);
            sb.append(", obj 是 ");
            sb.append(injectObj);
            DispatchLogUtil.LIZ(StringBuilderCache.release(sb));
            for (AbstractC1154104Wq abstractC1154104Wq : ((LinkedHashMap) c18b2.c).values()) {
                Lazy lazy2 = DispatchLogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("当前扫描到的proxy 是 ");
                sb2.append(abstractC1154104Wq);
                DispatchLogUtil.LIZ(StringBuilderCache.release(sb2));
                Map<String, Function1<Object, Unit>> mapLIZIZ = abstractC1154104Wq.LIZIZ();
                if (mapLIZIZ != null && mapLIZIZ.containsKey(injectObjKey)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("找到了 proxy ");
                    sb3.append(abstractC1154104Wq);
                    sb3.append(" 当前注入的key是 ");
                    sb3.append(injectObjKey);
                    DispatchLogUtil.LIZ(StringBuilderCache.release(sb3));
                    Map<String, Function1<Object, Unit>> mapLIZIZ2 = abstractC1154104Wq.LIZIZ();
                    Intrinsics.checkNotNull(mapLIZIZ2);
                    Function1<Object, Unit> function1 = mapLIZIZ2.get(injectObjKey);
                    if (function1 != null) {
                        function1.invoke(injectObj);
                    }
                }
            }
        }
    }
}
