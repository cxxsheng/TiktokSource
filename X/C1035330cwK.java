package X;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0cwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035330cwK {
    public static final List<Integer> LIZ;
    public static final List<Integer> LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(5);
        arrayList.add(6);
        arrayList.add(7);
        arrayList.add(8);
        arrayList.add(111);
        LIZ = arrayList;
        LIZIZ = new ArrayList();
    }

    @JvmStatic
    public static final void LIZ(int i, Fragment fragment) {
        if (!(fragment instanceof AbstractC1060640db9) && (fragment instanceof InterfaceC1057810dWa)) {
            if (!((ArrayList) LIZ).contains(Integer.valueOf(i))) {
                throw new RuntimeException("新增的评论tab，不可以直接继承 ICommentListPageItem，请使用 AbsCommentPageItemFragment ");
            }
        }
    }
}
