package X;

import Y.ACListenerS16S0200000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0quV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572360quV extends AbstractC1572350quU {
    public final boolean LJ;

    @Override // X.AbstractC1572370quW
    public final int LIZJ() {
        return R.layout.__res_0x7f0d1100;
    }

    public C1572360quV(boolean z) {
        this.LJ = z;
    }

    public final void LJIIIIZZ(Aweme aweme) {
        C0YSZ.LIZ(aweme, "othershow", "support_area", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sub_refer", "new_marketing_card")));
    }

    @Override // X.AbstractC1572370quW
    public final void LJFF(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LJ) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }

    @Override // X.AbstractC1572350quU, X.AbstractC1572370quW
    public final void LJ(ViewGroup viewContainer, JSONObject componentData, Aweme aweme, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        super.LJ(viewContainer, componentData, aweme, onClickListener);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.cv0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(this, aweme, 1267));
        }
    }
}
