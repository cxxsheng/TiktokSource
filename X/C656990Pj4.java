package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.videocast.VideoPlayControlWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656990Pj4 {
    public final VideoPlayControlWidget LIZ;
    public LiveLoadingDialog LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public View LJI;

    public C656990Pj4(VideoPlayControlWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = widget;
        this.LIZJ = -1;
        this.LIZLLL = -1;
    }

    public final void LIZ(FrameLayout frameLayout, boolean z) {
        ViewGroup viewGroupLJIILLIIL;
        View view = this.LJI;
        if (view != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, this.LJI);
        }
        if (!z) {
            return;
        }
        Context context = frameLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.__res_0x7f0871f9);
        this.LJI = imageView;
        frameLayout.addView(imageView, -1, -1);
    }
}
