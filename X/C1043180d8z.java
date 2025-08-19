package X;

import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0d8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043180d8z extends RecyclerView.ViewHolder {
    public final View a;
    public Aweme b;
    public final TextView c;

    public final void h2(Long l) {
        long jLongValue;
        TextView textView = this.c;
        if (textView == null) {
            return;
        }
        Intrinsics.checkNotNull(textView);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String strLIZ = C1HGI.LIZ(jLongValue);
        if (!CommentListQualityOptExp.LIZJ() && LargeFontModeService.LIZ().inFeatureListExperimentGroups()) {
            Intrinsics.checkNotNull(strLIZ);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
            }
        }
        textView.setText(C0G61.LIZ(strLIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043180d8z(View view) {
        int i;
        ComponentActivity componentActivity;
        CommentColorMode commentColorModeYk1;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        view.getContext();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.c = textView;
        C1214150hak.LJIIIIZZ(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C1214150hak.LJFF(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) view.getContext());
        int i2 = C846370X2a.LIZ[((commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) ? CommentColorMode.MODE_LIGHT : commentColorModeYk1).ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                i = R.color.TextReverse2;
            } else {
                i = R.color.__res_0x7f060097;
            }
        } else {
            i = R.color.__res_0x7f060198;
        }
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), i));
        }
        C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
        Context context = view.getContext();
        if (context instanceof FragmentActivity) {
            componentActivity = (ComponentActivity) context;
        } else {
            componentActivity = null;
        }
        c1048150dH0.LIZJ(componentActivity, new AObjectS162S0100000_24(this, 21));
    }
}
