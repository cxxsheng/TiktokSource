package X;

import Y.ACListenerS54S0100000_17;
import Y.ATListenerS623S0100000_17;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.style.StyleTextView;

/* renamed from: X.0Sw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C741450Sw0 extends RecyclerView.ViewHolder {
    public final StyleImageView a;
    public final StyleTextView b;
    public final CircleDraweeView c;
    public ObjectAnimator d;
    public int e;
    public final /* synthetic */ C741460Sw1 f;

    public final void h2() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.d.cancel();
        }
        this.a.setRotation(0.0f);
        this.a.setImageResource(R.drawable.__res_0x7f080652);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C741450Sw0(C741460Sw1 c741460Sw1, View view) {
        super(view);
        this.f = c741460Sw1;
        this.e = 1;
        CircleDraweeView circleDraweeView = (CircleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4m);
        this.c = circleDraweeView;
        circleDraweeView.l = true;
        StyleTextView styleTextView = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5q);
        this.b = styleTextView;
        styleTextView.setHorizontalFadingEdgeEnabled(true);
        styleTextView.setFadingEdgeLength((int) UIUtils.dip2Px(styleTextView.getContext(), 4.0f));
        this.a = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxl);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(circleDraweeView, new ATListenerS623S0100000_17(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleDraweeView, new ACListenerS54S0100000_17(this, 11));
    }
}
