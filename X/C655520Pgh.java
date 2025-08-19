package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655520Pgh {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f1e);
        if (strLJJIII == null) {
            strLJJIII = "演唱得分";
        }
        LIZ = strLJJIII;
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119f1f);
        if (strLJJIII2 == null) {
            strLJJIII2 = "演唱时间";
        }
        LIZIZ = strLJJIII2;
    }

    public static final View LIZ(Context context, C10795043y tabTextView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabTextView, "tabTextView");
        View view = new View(context);
        view.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.ktv.common.util.KtvCommonHelperKt.createYellowDotView()");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.topToTop = tabTextView.getId();
        layoutParams.startToEnd = tabTextView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) UtilityKotlinExtentionsKt.LJIIIZ(6.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) UtilityKotlinExtentionsKt.LJIIIZ(6.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setBackgroundResource(R.drawable.__res_0x7f086e0e);
        UtilityKotlinExtentionsKt.LJIJI(view);
        return view;
    }
}
