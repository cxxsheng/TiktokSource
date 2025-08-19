package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.impl.ECSearchInterceptor;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189780gxR implements ICommonSearchService {
    public static final C1189780gxR LIZJ = new C1189780gxR();
    public final /* synthetic */ C1189790gxS LIZIZ = C1189790gxS.LIZIZ;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZ(C621330OIm holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LIZIZ.LIZ(holder);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZIZ(String str) {
        this.LIZIZ.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZJ() {
        this.LIZIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean LIZLLL(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.LIZLLL(context, routeIntent);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void addFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.addFractionListener(listener, function2, function1, function12, function13, function14);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean forbidMallLoadInAbSchema() {
        return this.LIZIZ.forbidMallLoadInAbSchema();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final Fragment getABFragment(ECSearchParam params, String schema, Fragment mallFragment, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mallFragment, "mallFragment");
        return this.LIZIZ.getABFragment(params, schema, mallFragment, map);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final String getUserId() {
        return this.LIZIZ.getUserId();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean isSearchNewAbSchema(String str) {
        return this.LIZIZ.isSearchNewAbSchema(str);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.onInterceptRoute(context, routeIntent);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchParam parseSearchParam(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZIZ.parseSearchParam(param);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void removeFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.removeFractionListener(listener, function2, function1, function12, function13, function14);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean resumeMallAfterFinish() {
        this.LIZIZ.getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchInterceptor LJ() {
        this.LIZIZ.getClass();
        return new ECSearchInterceptor();
    }
}
