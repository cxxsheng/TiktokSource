package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.impl.ECSearchInterceptor;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189790gxS implements ICommonSearchService {
    public static final C1189790gxS LIZIZ = new C1189790gxS();
    public static final IAccountUserService LIZJ = AccountService.LIZLLL().userService();

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean resumeMallAfterFinish() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchInterceptor LJ() {
        return new ECSearchInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZJ() {
        ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean forbidMallLoadInAbSchema() {
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).forbidMallLoadInAbSchema();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final String getUserId() {
        String curUserId;
        IAccountUserService iAccountUserService = LIZJ;
        if (iAccountUserService != null && (curUserId = iAccountUserService.getCurUserId()) != null) {
            return curUserId;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZ(C621330OIm holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).LIZ(holder);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZIZ(String str) {
        ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean isSearchNewAbSchema(String str) {
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).isSearchNewAbSchema(str);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchParam parseSearchParam(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).parseSearchParam(param);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean LIZLLL(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).LIZLLL(context, routeIntent);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).onInterceptRoute(context, routeIntent);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final Fragment getABFragment(ECSearchParam params, String schema, Fragment mallFragment, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mallFragment, "mallFragment");
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).getABFragment(params, schema, mallFragment, map);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void addFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).addFractionListener(listener, function2, function1, function12, function13, function14);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void removeFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).removeFractionListener(listener, function2, function1, function12, function13, function14);
    }
}
