package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoCardLayoutInflateOptimize;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.0XyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870200XyB {
    public static Collection<Integer> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d1178));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d30fd));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d118c));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d117d));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d117e));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d1180));
        if (SearchMixVideoCardLayoutInflateOptimize.LIZ()) {
            CommentService.LIZ.getClass();
            arrayList.addAll(CommentServiceImpl.LLLL().LJJZZI());
        }
        if (C860140Xhx.LIZ()) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d30f4));
        }
        return arrayList;
    }
}
