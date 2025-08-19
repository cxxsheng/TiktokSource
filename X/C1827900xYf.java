package X;

import Y.ACListenerS73S0100000_36;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;

/* renamed from: X.0xYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1827900xYf extends RecyclerView.ViewHolder {
    public final CircleDraweeView a;
    public final StyleTextView b;
    public final View c;
    public final /* synthetic */ C1827920xYh d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1827900xYf(C1827920xYh c1827920xYh, View view) {
        super(view);
        this.d = c1827920xYh;
        CircleDraweeView circleDraweeView = (CircleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4m);
        this.a = circleDraweeView;
        StyleTextView styleTextView = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5q);
        this.b = styleTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y26);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        styleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f061c03));
        styleTextView.setHorizontalFadingEdgeEnabled(true);
        styleTextView.setFadingEdgeLength((int) UIUtils.dip2Px(styleTextView.getContext(), 4.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleDraweeView, new ACListenerS73S0100000_36(this, 13));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(circleDraweeView, new ViewOnTouchListenerC1018903rs(1.2f, 100L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null));
    }
}
