package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.153s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205009153s {
    public boolean LIZ;
    public final CopyOnWriteArrayList<C205010153t> LIZIZ = new CopyOnWriteArrayList<>();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memCollectEnable:");
        sb.append(this.LIZ);
        sb.append("memCollectStrategies:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static List LIZIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(i)");
            arrayList.add(strOptString);
        }
        return arrayList;
    }

    public final C205010153t LIZ(String str) {
        boolean z;
        CopyOnWriteArrayList<C205010153t> copyOnWriteArrayList = this.LIZIZ;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new C205010153t(null);
        }
        Iterator<C205010153t> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            C205010153t next = it.next();
            if ((!next.LIZ.isEmpty()) && next.LIZ.contains(str)) {
                return next;
            }
            if ((!next.LIZIZ.isEmpty()) && next.LIZIZ.contains(str)) {
                return next;
            }
            if ((!next.LIZJ.isEmpty()) && next.LIZJ.contains(str)) {
                return next;
            }
        }
        return new C205010153t(null);
    }

    public final boolean LIZJ(String str) {
        boolean z = false;
        if (!this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collectPage memCollectEnable is disable:");
            sb.append(str);
            LuckyDogLogger.i("PageMemCollectConfig", StringBuilderCache.release(sb));
            return false;
        }
        CopyOnWriteArrayList<C205010153t> copyOnWriteArrayList = this.LIZIZ;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<C205010153t> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                C205010153t next = it.next();
                if ((!next.LIZ.isEmpty()) && next.LIZ.contains(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("collectPage is in native path");
                    sb2.append(str);
                    LuckyDogLogger.i("PageMemCollectConfig", StringBuilderCache.release(sb2));
                    z = true;
                }
                if ((!next.LIZIZ.isEmpty()) && next.LIZIZ.contains(str)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("collectPage is in fe path");
                    sb3.append(str);
                    LuckyDogLogger.i("PageMemCollectConfig", StringBuilderCache.release(sb3));
                    z = true;
                }
                if ((!next.LIZJ.isEmpty()) && next.LIZJ.contains(str)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("collectPage is in router path");
                    sb4.append(str);
                    LuckyDogLogger.i("PageMemCollectConfig", StringBuilderCache.release(sb4));
                    z = true;
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("isTargetCollectPage :");
            sb5.append(str);
            sb5.append(z);
            LuckyDogLogger.i("PageMemCollectConfig", StringBuilderCache.release(sb5));
            return z;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("collectPage memCollectStrategies is empty");
        sb6.append(str);
        LuckyDogLogger.i("PageMemCollectConfig", StringBuilderCache.release(sb6));
        return false;
    }
}
