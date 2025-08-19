package X;

import Y.AObjectS46S0000000_43;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172B, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C172B {
    public ViewGroup LIZ;
    public C17AT LIZIZ;
    public C17MI LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(266));

    public static String LIZ(IRoom iRoom) {
        String queryParameter = Uri.parse(C20467714wC.LIZ.LIZ()).getQueryParameter("fallback_url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        return C1636420sZp.LIZJ(queryParameter, MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", String.valueOf(iRoom.getId())), TuplesKt.to("anchor_id", String.valueOf(C1639270seQ.LIZ(iRoom.getOwner()))), TuplesKt.to("user_id", String.valueOf(C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser())))));
    }

    public static String LIZIZ(IRoom iRoom) {
        Uri uri = Uri.parse(C20467714wC.LIZ.LIZ());
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        if (!queryParameterNames.contains("is_preview_stream")) {
            builderBuildUpon.appendQueryParameter("is_preview_stream", ProfileManager.VERSION);
        }
        if (!queryParameterNames.contains("enable_hide_score")) {
            builderBuildUpon.appendQueryParameter("enable_hide_score", ProfileManager.VERSION);
        }
        C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return c17ai.appendFeedCommonParams(string, iRoom);
    }

    public final void LIZJ(View view, View view2, HybridType hybridType) {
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
