package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bytedance.bdp.app.miniapp.sandbox.balloon.MiniAppSandboxBalloonFloatLayout;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DST, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DST {
    public MiniAppSandboxBalloonFloatLayout LIZ;

    public final void LIZ(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ == null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2535, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.sandbox.balloon.MiniAppSandboxBalloonFloatLayout");
            this.LIZ = (MiniAppSandboxBalloonFloatLayout) viewInflate;
        }
        MiniAppSandboxBalloonFloatLayout miniAppSandboxBalloonFloatLayout = this.LIZ;
        Intrinsics.checkNotNull(miniAppSandboxBalloonFloatLayout);
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 60.0f);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 1002;
        layoutParams.flags = layoutParams.flags | 8 | 32;
        layoutParams.format = -2;
        layoutParams.gravity = 8388693;
        layoutParams.x = iDip2Px;
        layoutParams.y = iDip2Px2;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0707b8);
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = dimensionPixelSize;
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (miniAppSandboxBalloonFloatLayout.isAttachedToWindow()) {
            WindowViewHook.onWindowViewRemoved(new Object[]{miniAppSandboxBalloonFloatLayout});
            windowManager.removeView(miniAppSandboxBalloonFloatLayout);
        }
        WindowViewHook.onWindowViewAdded(new Object[]{miniAppSandboxBalloonFloatLayout, layoutParams});
        windowManager.addView(miniAppSandboxBalloonFloatLayout, layoutParams);
        miniAppSandboxBalloonFloatLayout.a = windowManager;
        miniAppSandboxBalloonFloatLayout.b = layoutParams;
    }
}
