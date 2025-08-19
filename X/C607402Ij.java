package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategoryTabAnimationKeva;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C607402Ij {
    public static void LIZ(final String tabId) {
        final List<String> listLIZ;
        String[] stringArray;
        List mutableList;
        Lazy lazy = CategoryTabAnimationKeva.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Map<String, List<String>> map = CategoryTabAnimationKeva.LIZIZ;
        if (!map.containsKey(tabId)) {
            Keva keva = (Keva) CategoryTabAnimationKeva.LIZ.getValue();
            if (keva != null && (stringArray = keva.getStringArray(tabId, new String[0])) != null && (mutableList = ArraysKt___ArraysKt.toMutableList(stringArray)) != null) {
                listLIZ = C01YY.LIZ(mutableList);
            } else {
                return;
            }
        } else {
            Object obj = ((LinkedHashMap) map).get(tabId);
            if (obj != null) {
                listLIZ = (List) obj;
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        listLIZ.add(String.valueOf(jCurrentTimeMillis));
        map.put(tabId, listLIZ);
        ((ExecutorService) CategoryTabAnimationKeva.LIZLLL.getValue()).submit(new Runnable() { // from class: X.02Ii
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Keva keva2 = (Keva) CategoryTabAnimationKeva.LIZ.getValue();
                if (keva2 != null) {
                    keva2.storeStringArray(tabId, (String[]) listLIZ.toArray(new String[0]));
                }
            }
        });
    }
}
