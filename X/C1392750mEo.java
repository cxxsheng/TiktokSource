package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0mEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392750mEo {
    public static final C0TM5 LIZ(String tabName, String categoryName, List list) {
        Object next;
        List<ComposerBeauty> childList;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            ComposerBeauty composerBeauty = (ComposerBeauty) obj;
            if (composerBeauty.getAdd2Nodes() || ((childList = composerBeauty.getChildList()) != null && (!childList.isEmpty()))) {
                arrayList3.add(obj);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            ComposerBeauty composerBeauty2 = (ComposerBeauty) it.next();
            if (composerBeauty2.getChildList() != null && (!r0.isEmpty())) {
                Iterator<T> it2 = composerBeauty2.getChildList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((ComposerBeauty) next).getAdd2Nodes()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ComposerBeauty composerBeauty3 = (ComposerBeauty) next;
                if (composerBeauty3 != null) {
                    LIZIZ(arrayList, arrayList2, booleanRef, composerBeauty3);
                }
            } else {
                LIZIZ(arrayList, arrayList2, booleanRef, composerBeauty2);
            }
        }
        return new C0TM5(tabName, categoryName, booleanRef.element, arrayList, arrayList2, "", "");
    }

    public static final void LIZIZ(ArrayList<String> arrayList, ArrayList<Integer> arrayList2, Ref.BooleanRef booleanRef, ComposerBeauty composerBeauty) {
        if (!Intrinsics.areEqual(composerBeauty.getEffect().getName(), CukaieManifest.LIZ().getString(R.string.__res_0x7f116306)) && composerBeauty.getProgressValue() > 0) {
            arrayList.add(composerBeauty.getEffect().getName());
            arrayList2.add(Integer.valueOf(composerBeauty.getProgressValue()));
            if (composerBeauty.getProgressValue() != composerBeauty.getDefaultProgress()) {
                booleanRef.element = true;
            }
        }
    }
}
