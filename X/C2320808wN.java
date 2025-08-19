package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.helper.OpenSearchMerchandiseVideoDetailHelper$handle$2;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.search.vision.OrderSearchMiddleActivity;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.08wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2320808wN {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(OrderSearchMiddleActivity orderSearchMiddleActivity, String str, Continuation continuation) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast(orderSearchMiddleActivity, R.string.network_unavailable).show();
            return Unit.INSTANCE;
        }
        if (!h.LIZ()) {
            return Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new OpenSearchMerchandiseVideoDetailHelper$handle$2(str, orderSearchMiddleActivity, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
