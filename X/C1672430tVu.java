package X;

import android.app.Activity;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672430tVu {
    @JvmStatic
    public static void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d182f));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d1a1e));
        int i = 0;
        do {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d1a1c));
            i++;
        } while (i < 10);
        Nita nita = Nita.INSTANCE;
        C1300930jqi c1300930jqi = C1300930jqi.LIZ;
        NitaSchdulerType nitaSchdulerType = NitaSchdulerType.AT_ONCE;
        nita.getClass();
        C1672450tVw c1672450tVw = new C1672450tVw("RelationSelectActivity", c1300930jqi, nitaSchdulerType);
        c1672450tVw.b = activity;
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            c1672450tVw.LIZIZ(((Number) next).intValue());
        }
        c1672450tVw.LIZ();
    }
}
