package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0UaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779010UaO {
    @JvmStatic
    public static final int[] LIZ() {
        int iLIZ = LiveOuterService.LLLLLLIL().LJJJJI().LIZ("homepage_follow");
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d0888);
        arrayList.add(numValueOf);
        arrayList.add(numValueOf);
        if (iLIZ != 0) {
            arrayList.add(Integer.valueOf(iLIZ));
        }
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11ca));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11d1));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11c7));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d11cd));
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }
}
