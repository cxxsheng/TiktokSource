package X;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.053d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13322053d {
    public final Context LIZ;
    public final ArrayList<C13320053b> LIZIZ;

    public C13322053d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ArrayList<>();
    }

    public final void LIZ(Integer num, CharSequence charSequence, Function0 function0) {
        int iIntValue;
        ArrayList<C13320053b> arrayList = this.LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        arrayList.add(new C13320053b(iIntValue, charSequence, function0));
    }
}
