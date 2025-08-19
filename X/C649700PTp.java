package X;

import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649700PTp {
    public final ConstraintLayout LIZ;
    public final LinearLayout LIZIZ;
    public final TextView LIZJ;
    public final TextView LIZLLL;
    public final HashSet<String> LJ;
    public final TextView LJFF;

    public static void LIZ(LinearLayout linearLayout, TextView textView) {
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(15.0f);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        linearLayout.addView(textView, layoutParams);
    }

    public C649700PTp(ConstraintLayout lyricContainer, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(lyricContainer, "lyricContainer");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = lyricContainer;
        LinearLayout linearLayout = new LinearLayout(containerView.getContext());
        linearLayout.setOrientation(1);
        this.LIZIZ = linearLayout;
        this.LIZJ = new TextView(containerView.getContext());
        this.LIZLLL = new TextView(containerView.getContext());
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(C1621630sBy.LJJIII(R.string.__res_0x7f119ecd));
        hashSet.add(C1621630sBy.LJJIII(R.string.__res_0x7f119edf));
        this.LJ = hashSet;
        TextView textView = new TextView(containerView.getContext());
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textView.setTextSize(15.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(16);
        textView.setVisibility(8);
        this.LJFF = textView;
    }
}
