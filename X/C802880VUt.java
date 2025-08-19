package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802880VUt {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        C0VM6 hMRegion = AccountProxyService.userService().getHMRegion();
        Intrinsics.checkNotNullExpressionValue(hMRegion, "getHMRegion(...)");
        if (!AppContextManager.INSTANCE.isDouyinOS() && hMRegion.LIZ != 2) {
            return false;
        }
        return true;
    }
}
