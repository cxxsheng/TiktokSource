package X;

import android.content.Context;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEW {
    public static final /* synthetic */ C0OEW LIZ = new C0OEW();
    public static final Pair<Integer, Integer> LIZIZ = new Pair<>(Integer.valueOf(R.string.__res_0x7f116aae), 0);
    public static final Pair<Integer, Integer> LIZJ = new Pair<>(Integer.valueOf(R.string.__res_0x7f116aab), 2);
    public static final Pair<Integer, Integer> LIZLLL = new Pair<>(Integer.valueOf(R.string.__res_0x7f116aac), 3);

    @JvmStatic
    public static List LIZ(Context context, int i, List scopes) {
        Pair<Integer, Integer> pair;
        boolean z;
        C0OES c0oes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scopes, 10));
        Iterator it = scopes.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        EnsureManager.ensureNotReachHere("un support search scope");
                        c0oes = null;
                        arrayList.add(c0oes);
                    } else {
                        pair = LIZLLL;
                    }
                } else {
                    pair = LIZJ;
                }
            } else {
                pair = LIZIZ;
            }
            if (iIntValue == i) {
                z = true;
            } else {
                z = false;
            }
            String string = context.getString(pair.getFirst().intValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0oes = new C0OES(string, pair.getSecond().intValue(), z);
            arrayList.add(c0oes);
        }
        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
    }
}
