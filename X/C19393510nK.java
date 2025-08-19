package X;

import com.ss.android.ugc.aweme.friends.enums.FragmentType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10nK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19393510nK {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ() {
        FragmentType[] fragmentTypeArrValues = FragmentType.values();
        ArrayList arrayList = new ArrayList(fragmentTypeArrValues.length);
        for (FragmentType fragmentType : fragmentTypeArrValues) {
            arrayList.add(Integer.valueOf(fragmentType.getType()));
        }
        return arrayList;
    }

    public static List LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        FragmentType[] fragmentTypeArrValues = FragmentType.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int length = fragmentTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    FragmentType fragmentType = fragmentTypeArrValues[i];
                    if (Intrinsics.areEqual(fragmentType.getTabName(), obj)) {
                        arrayList.add(fragmentType);
                        break;
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }
}
