package X;

import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "收藏业务的工具方法全部在CollectUtil类中维护")
/* renamed from: X.163D, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163D {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DitoViewModel ditoViewModel) {
        Bundle bundleLIZLLL;
        if (ditoViewModel != null && (bundleLIZLLL = C207528162p.LIZLLL(ditoViewModel)) != null) {
            return Intrinsics.areEqual(bundleLIZLLL.get("is_my_profile"), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZIZ(DitoViewModel ditoViewModel) {
        Bundle bundleLIZLLL;
        if (ditoViewModel != null && (bundleLIZLLL = C207528162p.LIZLLL(ditoViewModel)) != null) {
            return Intrinsics.areEqual(bundleLIZLLL.get("is_as_profile_sub_tab"), Boolean.TRUE);
        }
        return false;
    }
}
