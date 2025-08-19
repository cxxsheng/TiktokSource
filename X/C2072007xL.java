package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.07xL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2072007xL {
    public static final void LIZ(View view) {
        List list;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(R.id.w4x);
        if ((tag instanceof List) && (list = (List) tag) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        view.setTag(R.id.w4x, null);
    }

    public static final void LIZIZ(View view, Runnable runnable) {
        List arrayList;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Object tag = view.getTag(R.id.w4x);
        if (!TypeIntrinsics.isMutableList(tag) || (arrayList = (List) tag) == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(runnable);
        view.setTag(R.id.w4x, arrayList);
    }
}
