package X;

import android.content.res.Resources;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.045C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C045C {
    public static int LIZ(TextView textView, ArrayList<Integer> arrayList, int i, int i2) {
        Resources resources = textView.getResources();
        Iterator<Integer> it = arrayList.iterator();
        int iMax = -1;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((int) textView.getPaint().measureText(resources.getString(it.next().intValue()))) + textView.getPaddingLeft() + textView.getPaddingRight());
        }
        if (iMax >= i) {
            i = iMax;
        }
        if (i <= i2) {
            return i;
        }
        return i2;
    }
}
