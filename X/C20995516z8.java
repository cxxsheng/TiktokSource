package X;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16z8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20995516z8 implements InterfaceC20996916zM {
    public final FrameLayout LIZ;
    public final View LIZIZ;

    @Override // X.InterfaceC20996916zM
    public final void detach() {
        C21223317um.LIZJ(4, "NormalRenderFrame", "detach", null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZIZ);
    }

    @Override // X.InterfaceC20996916zM
    public final void LIZ(C20996216zF renderState) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        RectF rectF = renderState.LIZJ;
        C21223317um.LIZJ(4, "NormalRenderFrame", String.valueOf(this.LIZIZ.getParent()), null);
        if (this.LIZIZ.getParent() == null) {
            this.LIZ.addView(this.LIZIZ, 0, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height()));
            C21223317um.LIZJ(4, "NormalRenderFrame", "add view", null);
        }
        ViewGroup.LayoutParams layoutParams2 = this.LIZIZ.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.leftMargin = (int) rectF.left;
            layoutParams.topMargin = (int) rectF.top;
            layoutParams.width = (int) rectF.width();
            layoutParams.height = (int) rectF.height();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add view with  ");
            sb.append(layoutParams);
            C21223317um.LIZJ(4, "NormalRenderFrame", StringBuilderCache.release(sb), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, layoutParams);
            UtilityKotlinExtentionsKt.LJJIFFI(this.LIZIZ, renderState.LIZIZ);
        }
    }

    public C20995516z8(FrameLayout renderContainer, View host) {
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = renderContainer;
        this.LIZIZ = host;
    }
}
