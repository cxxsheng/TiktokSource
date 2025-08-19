package X;

import com.bytedance.keva.Keva;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LPF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPF {
    public final Keva LIZ;
    public final int LIZIZ;

    public final int LIZ(String str) {
        long days = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis());
        if (days > this.LIZ.getLong("show_guide_last_day", 0L)) {
            this.LIZ.storeLong("show_guide_last_day", days);
            this.LIZ.storeStringArray("show_guide_ids_today", (String[]) CollectionsKt__CollectionsKt.emptyList().toArray(new String[0]));
        }
        String[] stringArray = this.LIZ.getStringArray("show_guide_ids_today", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ArraysKt___ArraysKt.toList(stringArray));
        if (str != null && str.length() != 0 && !mutableList.contains(str) && mutableList.size() < this.LIZIZ) {
            mutableList.add(str);
            this.LIZ.storeStringArray("show_guide_ids_today", (String[]) mutableList.toArray(new String[0]));
        }
        return mutableList.size();
    }

    public C0LPF(Keva kevaRepo, int i) {
        Intrinsics.checkNotNullParameter(kevaRepo, "kevaRepo");
        this.LIZ = kevaRepo;
        this.LIZIZ = i;
    }
}
