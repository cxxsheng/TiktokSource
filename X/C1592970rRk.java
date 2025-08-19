package X;

import com.bytedance.live.richcontent.ResourceInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592970rRk {
    public static final List<ResourceInfo> LIZ(C1592980rRl c1592980rRl) {
        Intrinsics.checkNotNullParameter(c1592980rRl, "<this>");
        List<ResourceInfo> list = c1592980rRl.LJ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ResourceInfo) obj).LIZJ == ResourceInfo.State.FAILED) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static final boolean LIZIZ(C1592980rRl c1592980rRl) {
        Intrinsics.checkNotNullParameter(c1592980rRl, "<this>");
        List<ResourceInfo> list = c1592980rRl.LJ;
        if (list != null) {
            for (Object obj : list) {
                if (((ResourceInfo) obj).LIZJ == ResourceInfo.State.FAILED) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
