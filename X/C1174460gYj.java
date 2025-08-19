package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174460gYj {
    public static ECSearchFragment LIZ(ECSearchParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Bundle bundle = new Bundle();
        bundle.putSerializable("search_param", param);
        ECSearchFragment eCSearchFragment = new ECSearchFragment();
        eCSearchFragment.setArguments(bundle);
        Set<String> set = C0YR4.LIZ;
        C0YR4.LIZ(param.getSearchEnterParam());
        return eCSearchFragment;
    }
}
