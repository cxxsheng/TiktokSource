package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693490R2a extends RecyclerView.ViewHolder {
    public final Function1<C693490R2a, Unit> a;
    public final RecyclerView b;
    public final C703340Rbd c;

    public final void h2(CommonUiState uiState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        this.c.setState((Enum) uiState);
        int[] iArr = C0MAE.LIZ;
        uiState.ordinal();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C693490R2a(View itemView, Function1<? super C693490R2a, Unit> retryClick) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(retryClick, "retryClick");
        this.a = retryClick;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0gd_res_0x7f0aac66);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0f2_res_0x7f0aac57);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS371S0000000_16.get$arr$(CameraPositionSearchWaitTime.DEFAULT)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS475S0200000_2(viewGroup, this, 52)));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, new FrameLayout.LayoutParams(-1, -1, 17));
        viewGroup.addView(c703340Rbd);
        this.c = c703340Rbd;
    }
}
