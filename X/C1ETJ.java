package X;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETJ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETJ {
    public final SpannableStringBuilder LIZ = new SpannableStringBuilder();
    public final List<C1ETN> LIZIZ = new ArrayList();

    public final void LIZ(CharSequence charSequence, Object... spans) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        Intrinsics.checkNotNullParameter(spans, "spans");
        this.LIZ.append(charSequence);
        final String str = (String) charSequence;
        int length = this.LIZ.length() - str.length();
        for (Object obj : spans) {
            this.LIZ.setSpan(obj, length, str.length() + length, 17);
        }
        List<C1ETN> list = this.LIZIZ;
        final List list2 = ArraysKt___ArraysKt.toList(spans);
        ((ArrayList) list).add(new Object(str, list2) { // from class: X.1ETN
            public final List<Object> LIZ;

            {
                Intrinsics.checkNotNullParameter(str, "charSequence");
                Intrinsics.checkNotNullParameter(list2, "listSpan");
                this.LIZ = list2;
            }
        });
    }
}
