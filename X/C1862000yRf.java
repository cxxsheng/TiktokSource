package X;

import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.service.experiment.ABMessageTabUnreadOptExpr2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862000yRf {
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static final boolean LIZLLL = ABMessageTabUnreadOptExpr2.LIZ().LIZIZ();

    public static Pair LJI() {
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, UnReadCountInfo> mapLJIJ = C1723450uqC.LIZ().LJIJ();
        int iLIZ = 0;
        if (!mapLJIJ.isEmpty()) {
            iLIZ = 0;
            for (Map.Entry<String, UnReadCountInfo> entry : mapLJIJ.entrySet()) {
                UnReadCountInfo value = entry.getValue();
                if (value != null && (i = (int) value.LIZ) > 0) {
                    iLIZ += i;
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(entry.getKey());
                    if (conversationLJII == null) {
                        LIZLLL(i, linkedHashMap);
                    } else if (conversationLJII.isGroupChat()) {
                        if (!Intrinsics.areEqual("6-无效消息", C563670Lww.LIZ(conversationLJII))) {
                            LIZIZ(conversationLJII, i, linkedHashMap);
                        }
                    } else if (!Intrinsics.areEqual("6-无效消息", C563670Lww.LIZ(conversationLJII))) {
                        LIZJ(i, linkedHashMap);
                    }
                }
            }
            if (!LIZLLL) {
                LIZ(linkedHashMap);
            }
        }
        if (LIZLLL) {
            iLIZ += LIZ(linkedHashMap);
        }
        return new Pair(linkedHashMap, Integer.valueOf(iLIZ));
    }

    public static int LJFF(Conversation conversion) {
        Intrinsics.checkNotNullParameter(conversion, "conversion");
        if (conversion.isGroupChat()) {
            return LJ(conversion);
        }
        return 99001;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJ(com.bytedance.im.core.model.Conversation r1) {
        /*
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJIJIIJIL(r1)
            if (r1 == 0) goto L24
            java.lang.String r0 = "-1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1f
            r0 = 99
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L14:
            if (r0 == 0) goto L24
            int r1 = r0.intValue()
        L1a:
            r0 = 99100(0x1831c, float:1.38869E-40)
            int r1 = r1 + r0
            return r1
        L1f:
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r1)
            goto L14
        L24:
            r1 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1862000yRf.LJ(com.bytedance.im.core.model.Conversation):int");
    }

    public static int LIZ(Map map) {
        int iIntValue;
        AtomicInteger atomicInteger = LIZ;
        if (atomicInteger.get() > 0) {
            Integer num = (Integer) ((LinkedHashMap) map).get(99001);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            map.put(99001, Integer.valueOf(iIntValue + atomicInteger.get()));
        }
        int i = LIZIZ.get() + LIZJ.get();
        if (i > 0) {
            map.put(99003, Integer.valueOf(i));
        }
        return atomicInteger.get() + i;
    }

    public static void LIZJ(int i, Map map) {
        int iIntValue;
        Integer num = (Integer) ((LinkedHashMap) map).get(99001);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(99001, Integer.valueOf(iIntValue + i));
    }

    public static void LIZLLL(int i, Map map) {
        int iIntValue;
        Integer num = (Integer) ((LinkedHashMap) map).get(99900);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(99900, Integer.valueOf(iIntValue + i));
    }

    public static void LIZIZ(Conversation conversation, int i, Map map) {
        int iIntValue;
        int iLJ = LJ(conversation);
        Integer num = (Integer) ((LinkedHashMap) map).get(Integer.valueOf(iLJ));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(Integer.valueOf(iLJ), Integer.valueOf(iIntValue + i));
    }
}
