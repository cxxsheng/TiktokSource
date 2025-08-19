package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container;

import X.C1888507Lc;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ToolbarQuickLoader {
    public static final Set<Integer> LIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 5, 7});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(72));

    public static View LIZ(ViewGroup container, C1888507Lc data) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LIZ;
        if (i == 1) {
            imageView = new ImageView(container.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
            imageView.setImageResource(R.drawable.__res_0x7f08439d);
        } else if (i == 5) {
            imageView = new ImageView(container.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
            imageView.setImageResource(R.drawable.__res_0x7f0869a9);
        } else if (i == 7) {
            imageView = new ImageView(container.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
            imageView.setImageResource(R.drawable.__res_0x7f0843a1);
        } else {
            return null;
        }
        imageView.setTag(Integer.valueOf(((Number) LIZIZ.getValue()).intValue()));
        container.addView(imageView);
        return imageView;
    }
}
