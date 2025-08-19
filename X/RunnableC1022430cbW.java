package X;

import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1022430cbW implements Runnable {
    public static final RunnableC1022430cbW a = new RunnableC1022430cbW();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        Object next;
        String str;
        if (C1022420cbV.LIZIZ.get() != RSState.IDLE) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (RSState rSState : RSState.values()) {
                Iterator it = ((ArrayList) C1022420cbV.LIZJ).iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (((C1022440cbX) next).LIZ != rSState);
                C1022440cbX c1022440cbX = (C1022440cbX) next;
                if (c1022440cbX != null && (str = c1022440cbX.LIZJ) != null) {
                    String strName = rSState.name();
                    Locale ENGLISH = Locale.ENGLISH;
                    Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                    String lowerCase = strName.toLowerCase(ENGLISH);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    linkedHashMap.put(lowerCase, str);
                }
            }
            String strName2 = C1022420cbV.LIZIZ.get().name();
            Locale ENGLISH2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
            String lowerCase2 = strName2.toLowerCase(ENGLISH2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            linkedHashMap.put("final_state", lowerCase2);
            List<C1022440cbX> list = C1022420cbV.LIZJ;
            linkedHashMap.put("chain", CollectionsKt___CollectionsKt.joinToString$default(list, "｜", null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(69), 30, null));
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() >= 2) {
                j = ((C1022440cbX) CollectionsKt___CollectionsKt.last((List) list)).LIZIZ - ((C1022440cbX) CollectionsKt___CollectionsKt.first((List) list)).LIZIZ;
            } else {
                j = 0;
            }
            linkedHashMap.put("total_duration", String.valueOf(j));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1022440cbX c1022440cbX2 = (C1022440cbX) it2.next();
                if (!c1022440cbX2.LIZLLL.isEmpty()) {
                    linkedHashMap.putAll(c1022440cbX2.LIZLLL);
                }
            }
            C1002310c54.LIZJ("life_mall_nine_page_chain_tech", linkedHashMap);
            C1022420cbV.LIZIZ.set(RSState.IDLE);
            ((ArrayList) C1022420cbV.LIZJ).clear();
            QmiHandler.removeCallbacks2(C1022420cbV.LIZLLL, C1022420cbV.LJ);
        }
    }
}
