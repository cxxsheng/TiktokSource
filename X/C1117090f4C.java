package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117090f4C extends FrameLayout {
    public final C1116490f3E a;
    public FrameLayout b;
    public VideoSurfaceHolderImpl c;
    public ISimPlayer d;
    public int e;
    public int f;

    public final C1116490f3E getConfig() {
        return this.a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        String strLIZ;
        String strLJIILJJIL;
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d43eb, this);
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4az_res_0x7f0ac4cf);
        this.e = (int) UIUtils.dip2Px(getContext(), 238.5f);
        this.f = (int) UIUtils.dip2Px(getContext(), 162.9f);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kep);
        String str = "添加成功";
        if (textView != null) {
            C1116490f3E c1116490f3E = this.a;
            if (c1116490f3E == null || (strLJIILJJIL = c1116490f3E.LJIILJJIL()) == null) {
                strLJIILJJIL = "添加成功";
            }
            textView.setText(strLJIILJJIL);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hob);
        if (textView2 != null) {
            C1116490f3E c1116490f3E2 = this.a;
            if (c1116490f3E2 != null && (strLIZ = c1116490f3E2.LIZ()) != null) {
                str = strLIZ;
            }
            textView2.setText(str);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mmt);
        if (simpleDraweeView != null) {
            String strLJFF = this.a.LJFF();
            if (strLJFF != null && strLJFF.length() > 0) {
                simpleDraweeView.setImageURI(this.a.LJFF());
            }
            ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
            layoutParams.width = this.e;
            layoutParams.height = this.f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1117090f4C(Context context, C1116490f3E config) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        setBackgroundColor(0);
    }
}
