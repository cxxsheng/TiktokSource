package X;

import Y.ACListenerS18S0200000_4;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08RR, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08RR extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int d = 0;
    public final View a;
    public C2166608Ub b;
    public Drawable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08RR(View view, C08RP c08rp) {
        GradientDrawable gradientDrawable;
        Drawable background;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2v__res_0x7f0abb8c), new ACListenerS18S0200000_4(this, c08rp, 353));
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2v__res_0x7f0abb8c);
            Drawable drawableMutate = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGInput));
            }
        }
    }
}
