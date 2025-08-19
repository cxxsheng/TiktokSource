package X;

import Y.ACListenerS19S0200000_6;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0BAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288120BAx extends RecyclerView.ViewHolder {
    public final View a;
    public final DmtTextView b;
    public MusicSearchHistory c;
    public final InterfaceC286400B4h d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C288120BAx(View itemView, boolean z, InterfaceC286400B4h interfaceC286400B4h) {
        ViewGroup.LayoutParams layoutParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_d_res_0x7f0a97dd);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2fh_res_0x7f0ab8e6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jg7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kd4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = interfaceC286400B4h;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (z) {
            imageView2.setImageResource(R.drawable.__res_0x7f0827ee);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
            imageView.setImageResource(R.drawable.__res_0x7f0826da);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS19S0200000_6(this, interfaceC286400B4h, 108));
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ViewCompat.setAccessibilityDelegate(imageView, new C13488059n());
        imageView.setContentDescription(C817760Vvn.LJ().getString(R.string.__res_0x7f112361));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS19S0200000_6(this, interfaceC286400B4h, 109));
    }
}
