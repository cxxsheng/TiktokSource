package X;

import Y.AObjectS46S0000000_43;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172A, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C172A {
    public ViewGroup LIZ;
    public C17AU LIZIZ;
    public C17MI LIZJ;
    public InterfaceC20971716vI LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(350));

    public static String LIZIZ(IRoom iRoom) {
        Uri uri = Uri.parse(C20467714wC.LIZ.LIZ());
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        if (!queryParameterNames.contains("is_preview_stream")) {
            builderBuildUpon.appendQueryParameter("is_preview_stream", ProfileManager.VERSION);
        }
        C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return c17ai.appendFeedCommonParams(string, iRoom);
    }

    public static String LIZ(IRoom iRoom) {
        String queryParameter = Uri.parse(C20467714wC.LIZ.LIZ()).getQueryParameter("fallback_url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        return C1636420sZp.LIZJ(queryParameter, MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", String.valueOf(iRoom.getId())), TuplesKt.to("anchor_id", String.valueOf(C1639270seQ.LIZ(iRoom.getOwner()))), TuplesKt.to("user_id", String.valueOf(C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser())))));
    }

    public static void LIZJ(C17MI c17mi, final InterfaceC20971716vI interfaceC20971716vI) {
        if (c17mi != null) {
            C17NE<?> c17neM8 = c17mi.m8();
            if (c17neM8 != null) {
                c17neM8.registerMethod("getAnchorPkInfo", new BaseStatefulMethod.Provider() { // from class: X.1728
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AnonymousClass1720(C20901916k2.LJIIJ(), interfaceC20971716vI);
                    }
                });
            }
            C17NE<?> c17neM82 = c17mi.m8();
            if (c17neM82 != null) {
                c17neM82.registerMethod("revenue.getRevenueInteractData", new BaseStatefulMethod.Provider() { // from class: X.1729
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C210064172d(C20901916k2.LJIIJ(), interfaceC20971716vI);
                    }
                });
            }
            C17NE<?> c17neM83 = c17mi.m8();
            if (c17neM83 != null) {
                c17neM83.registerMethod("observeRevenueInteractData", new BaseStatefulMethod.Provider() { // from class: X.172C
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C210063172c(interfaceC20971716vI);
                    }
                });
            }
        }
    }

    public final void LIZLLL(View view, View view2, HybridType hybridType) {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup == null) {
            return;
        }
        if (hybridType == HybridType.H5) {
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.webkit.WebView");
            ((WebView) view2).setBackgroundColor(0);
        }
        if (viewGroup.indexOfChild(view) == -1) {
            viewGroup.addView(view);
        }
    }
}
