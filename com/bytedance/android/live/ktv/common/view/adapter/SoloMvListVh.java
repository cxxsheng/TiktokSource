package com.bytedance.android.live.ktv.common.view.adapter;

import X.C1621630sBy;
import X.C659990Pnu;
import X.InterfaceC660020Pnx;
import Y.ACListenerS5S0301000_15;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.MVBaseInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class SoloMvListVh extends RecyclerView.ViewHolder {
    public static final int g;
    public static final int h;
    public static final int i;
    public final InterfaceC660020Pnx a;
    public View b;
    public final View c;
    public final HSImageView d;
    public final FrameLayout e;
    public LiveDoubleColorBallAnimationView f;

    static {
        C1621630sBy.LIZJ(65.0f);
        g = C1621630sBy.LIZJ(88.0f);
        h = C1621630sBy.LIZJ(10.0f);
        i = C1621630sBy.LIZJ(18.0f);
    }

    public final void i2() {
        if (this.f == null) {
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(this.itemView.getContext());
            FrameLayout frameLayout = this.e;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C1621630sBy.LIZIZ(20.0f), (int) C1621630sBy.LIZIZ(20.0f));
            layoutParams.gravity = 17;
            frameLayout.addView(liveDoubleColorBallAnimationView, layoutParams);
            liveDoubleColorBallAnimationView.startAnimate();
            this.f = liveDoubleColorBallAnimationView;
        }
    }

    public final void j2() {
        this.a.LJ(new ALambdaS846S0100000_15(this, 140));
        View view = this.b;
        if (view == null) {
            view = new View(this.itemView.getContext());
            this.b = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
            view.setBackgroundResource(R.drawable.__res_0x7f084e4f);
            this.e.addView(view);
        }
        view.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloMvListVh(View itemView, InterfaceC660020Pnx adapterClickCb) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapterClickCb, "adapterClickCb");
        this.a = adapterClickCb;
        View view = new View(itemView.getContext());
        view.setBackgroundResource(R.drawable.__res_0x7f0871c2);
        int i2 = i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 8388613;
        layoutParams.leftMargin = C1621630sBy.LIZJ(2.0f);
        layoutParams.topMargin = C1621630sBy.LIZJ(2.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        this.c = view;
        HSImageView hSImageView = new HSImageView(itemView.getContext());
        this.d = hSImageView;
        FrameLayout frameLayout = new FrameLayout(itemView.getContext());
        frameLayout.addView(hSImageView, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.e = frameLayout;
    }

    public void h2(C659990Pnu data, int i2, boolean z) {
        String coverUrl;
        Intrinsics.checkNotNullParameter(data, "data");
        KtvMVInfo ktvMVInfo = data.LIZ;
        if (ktvMVInfo == null) {
            return;
        }
        MVBaseInfo baseInfo = ktvMVInfo.getBaseInfo();
        if (baseInfo != null && (coverUrl = baseInfo.getCoverUrl()) != null && (!TextUtils.isEmpty(coverUrl))) {
            this.d.setImageURI(coverUrl);
        }
        if (data.LIZIZ) {
            j2();
        } else {
            View view = this.b;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.e, view);
                this.b = null;
            }
        }
        if (this.a.LIZJ(ktvMVInfo)) {
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.f;
            if (liveDoubleColorBallAnimationView != null) {
                liveDoubleColorBallAnimationView.stopAnimate();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.e, liveDoubleColorBallAnimationView);
            }
        } else if (this.a.LIZ(ktvMVInfo)) {
            i2();
            View view3 = this.c;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else {
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.f;
            if (liveDoubleColorBallAnimationView2 != null) {
                liveDoubleColorBallAnimationView2.stopAnimate();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.e, liveDoubleColorBallAnimationView2);
            }
            this.c.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS5S0301000_15(i2, this, data, ktvMVInfo, 0));
    }
}
