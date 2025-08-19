package X;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320810Cb6 {
    public static final ISlice LIZ(String str, List list) {
        Object next;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ISlice) next).getSliceId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ISlice iSlice = (ISlice) next;
            if (iSlice != null) {
                return iSlice;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof SliceGroup) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ISlice iSliceLIZ = LIZ(str, ((SliceGroup) it2.next()).getSlices());
                if (iSliceLIZ != null) {
                    return iSliceLIZ;
                }
            }
        }
        return null;
    }
}
