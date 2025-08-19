package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.newmoment.NewMomentKV;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Teh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756200Teh {
    public static Set<String> LIZ;

    public static Set LIZ() {
        Set<String> set = LIZ;
        if (set == null) {
            Keva keva = NewMomentKV.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("now_camera_draft_list-");
            sb.append((String) NewMomentKV.LIZJ.getValue());
            String[] stringArray = NewMomentKV.LIZIZ.getStringArray(StringBuilderCache.release(sb), new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(ArraysKt___ArraysKt.toList(stringArray));
            LIZ = mutableSet;
            return mutableSet;
        }
        return set;
    }

    public static Set LIZIZ() {
        Integer numValueOf;
        C521030KOs c521030KOs = C521030KOs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get draft size: ");
        Set setLIZ = LIZ();
        if (setLIZ != null) {
            numValueOf = Integer.valueOf(setLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1G59.LJIILJJIL(c521030KOs, "moment_draft", StringBuilderCache.release(sb));
        Set setLIZ2 = LIZ();
        if (setLIZ2 == null) {
            return new LinkedHashSet();
        }
        return setLIZ2;
    }

    public static void LIZJ(String str) {
        Integer numValueOf;
        if (str == null) {
            return;
        }
        Set setLIZ = LIZ();
        if (setLIZ != null) {
            setLIZ.remove(str);
        }
        C521030KOs c521030KOs = C521030KOs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove draft key: ");
        sb.append(str);
        sb.append(", size: ");
        Set setLIZ2 = LIZ();
        if (setLIZ2 != null) {
            numValueOf = Integer.valueOf(setLIZ2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1G59.LJIILJJIL(c521030KOs, "moment_draft", StringBuilderCache.release(sb));
        Keva keva = NewMomentKV.LIZ;
        NewMomentKV.LIZ((String[]) LIZIZ().toArray(new String[0]));
    }
}
