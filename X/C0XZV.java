package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.vacant.DuxVacantView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZV {
    public static final /* synthetic */ int LIZ = 0;

    static {
        UnitUtils.dp2px(360.0d);
    }

    public static DuxVacantView LIZLLL(Context context, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        String string = context.getString(R.string.__res_0x7f116154);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f116fc8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(R.string.__res_0x7f116fc9);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return LJ(context, string, string2, string3, onClickListener);
    }

    public static DuxVacantView LIZJ(Context context, int i, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        String string = context.getString(R.string.__res_0x7f116154);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f116fc8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(R.string.__res_0x7f116fc9);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, Boolean.TRUE, 10);
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
        duxVacantView.setTitle(string);
        LayoutParamExtensionsKt.LJII(0, duxVacantView.getTitleView());
        duxVacantView.setDesc(string2);
        duxVacantView.getBtnView().setText(string3);
        TextView solutionEntranceView = duxVacantView.getSolutionEntranceView();
        if (solutionEntranceView != null) {
            solutionEntranceView.setVisibility(8);
        }
        ImageView statusImageView = duxVacantView.getStatusImageView();
        if (statusImageView != null) {
            statusImageView.setVisibility(8);
        }
        DuxButton btnView = duxVacantView.getBtnView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnView, new ACListenerS16S0200000_2(btnView, onClickListener, 918));
        duxVacantView.setPadding(0, i, 0, 0);
        return duxVacantView;
    }

    public static DuxVacantView LJ(Context context, String title, String desc, String btnText, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, Boolean.TRUE, 10);
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
        duxVacantView.setTitle(title);
        LayoutParamExtensionsKt.LJII(0, duxVacantView.getTitleView());
        duxVacantView.setDesc(desc);
        duxVacantView.getDescView().setGravity(1);
        duxVacantView.getBtnView().setText(btnText);
        TextView solutionEntranceView = duxVacantView.getSolutionEntranceView();
        if (solutionEntranceView != null) {
            solutionEntranceView.setVisibility(8);
        }
        ImageView statusImageView = duxVacantView.getStatusImageView();
        if (statusImageView != null) {
            statusImageView.setVisibility(8);
        }
        DuxButton btnView = duxVacantView.getBtnView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnView, new ACListenerS16S0200000_2(btnView, onClickListener, 917));
        return duxVacantView;
    }

    public static DuxVacantView LIZ(Context context, String title, CharSequence desc, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, Boolean.TRUE, 10);
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
        duxVacantView.setTitle(title);
        LayoutParamExtensionsKt.LJII(0, duxVacantView.getTitleView());
        duxVacantView.getDescView().setText(desc);
        duxVacantView.getDescView().setGravity(1);
        DuxButton btnView = duxVacantView.getBtnView();
        if (btnView != null) {
            btnView.setVisibility(8);
        }
        TextView solutionEntranceView = duxVacantView.getSolutionEntranceView();
        if (solutionEntranceView != null) {
            solutionEntranceView.setVisibility(8);
        }
        ImageView statusImageView = duxVacantView.getStatusImageView();
        if (statusImageView != null) {
            statusImageView.setVisibility(8);
        }
        duxVacantView.setPadding(0, i, 0, 0);
        if (z) {
            duxVacantView.getDescView().setMovementMethod(LinkMovementMethod.getInstance());
            duxVacantView.getDescView().setHighlightColor(0);
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            TextView titleView = duxVacantView.getTitleView();
            ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
            titleView.setTextSize(0, profileLargeFontModeUtil.LIZIZ(17, 1, 2));
            duxVacantView.getDescView().setTextSize(0, profileLargeFontModeUtil.LIZIZ(14, 2, 3));
        }
        return duxVacantView;
    }
}
