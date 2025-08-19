package X;

import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16j2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20895716j2 {
    public static final List<C20896316j8> LIZ(List<? extends IBattleDataScore> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends IBattleDataScore> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C20896316j8(it.next(), null, null, null));
        }
        return arrayList;
    }
}
