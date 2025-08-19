package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560290LrU {
    public static final /* synthetic */ int LIZ = 0;

    public static DuxVacantView LIZ(Context context, Function0 onRefresh) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText(context.getString(R.string.__res_0x7f116154));
        titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        titleView.setTypeface(Typeface.DEFAULT_BOLD);
        TextView descView = duxVacantView.getDescView();
        descView.setText(context.getString(R.string.__res_0x7f11133f));
        descView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        DuxButton btnView = duxVacantView.getBtnView();
        btnView.LIZ(R.style.__res_0x7f12095b);
        ViewExtensionFunctionsKt.onDebounceClick(500L, btnView, new ALambdaS888S0100000_4(onRefresh, (Function0<Unit>) 577));
        btnView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        btnView.setTextSpec(DuxTextView.TextSpec.H4);
        btnView.setTypeface(Typeface.DEFAULT_BOLD);
        btnView.setText(context.getString(R.string.__res_0x7f1156ad));
        LayoutParamExtensionsKt.LJII(DimensUtilKt.LIZIZ(40), btnView);
        ImageView statusImageView = duxVacantView.getStatusImageView();
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
        statusImageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f083489));
        TextView solutionEntranceView = duxVacantView.getSolutionEntranceView();
        solutionEntranceView.setText(context.getString(R.string.__res_0x7f1156a1));
        solutionEntranceView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060280));
        ViewExtensionsKt.makeGone(solutionEntranceView);
        duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
        return duxVacantView;
    }
}
