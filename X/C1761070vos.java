package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.editSticker.text.bean.NinePatchDiv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0vos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761070vos {
    public static C1761080vot LIZIZ() {
        C1761080vot c1761080vot = new C1761080vot();
        c1761080vot.LIZLLL = new int[0];
        c1761080vot.LIZJ = new Rect();
        c1761080vot.LIZIZ = new ArrayList();
        c1761080vot.LIZ = new ArrayList();
        return c1761080vot;
    }

    public static List LIZJ(List list, int i) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                NinePatchDiv ninePatchDiv = (NinePatchDiv) list.get(i2);
                if (i2 == 0) {
                    if (ninePatchDiv.getStart() != 0) {
                        arrayList.add(new NinePatchDiv(0, ninePatchDiv.getStart() - 1));
                    }
                } else if (i2 > 0) {
                    arrayList.add(new NinePatchDiv(((NinePatchDiv) list.get(i2 - 1)).getEnd(), ninePatchDiv.getStart() - 1));
                }
                arrayList.add(new NinePatchDiv(ninePatchDiv.getStart(), ninePatchDiv.getEnd() - 1));
                if (i2 == list.size() - 1 && ninePatchDiv.getEnd() < i) {
                    arrayList.add(new NinePatchDiv(ninePatchDiv.getEnd(), i - 1));
                }
            }
        }
        return arrayList;
    }

    public static void LIZ(C1761080vot c1761080vot, int i, int i2) {
        int[] iArr = new int[((ArrayList) LIZJ(c1761080vot.LIZ, i)).size() * ((ArrayList) LIZJ(c1761080vot.LIZIZ, i2)).size()];
        Arrays.fill(iArr, 1);
        c1761080vot.LIZLLL = iArr;
    }
}
