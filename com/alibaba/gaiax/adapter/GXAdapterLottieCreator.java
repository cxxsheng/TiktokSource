package com.alibaba.gaiax.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GXAdapterLottieCreator {
    public static final GXAdapterLottieCreator INSTANCE = new GXAdapterLottieCreator();

    public final View localCreateLottieView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d134b, (ViewGroup) null);
        if (viewInflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
            return viewInflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
    }
}
