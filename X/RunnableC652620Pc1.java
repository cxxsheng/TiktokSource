package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Pc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC652620Pc1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ LiveMgCastContextService b;

    public RunnableC652620Pc1(boolean z, LiveMgCastContextService liveMgCastContextService) {
        this.a = z;
        this.b = liveMgCastContextService;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyAl1;
        ViewGroup value;
        HSImageView hSImageView;
        ImageModel avatarMedium;
        ViewGroup viewGroup;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null && (interfaceC1162704ZyAl1 = c0qfpLIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            boolean z = this.a;
            LiveMgCastContextService liveMgCastContextService = this.b;
            if (z) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(value.getContext()), R.layout.__res_0x7f0d41dd, null, false);
                liveMgCastContextService.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3z__res_0x7f0ac280);
                    if (hSImageView != null) {
                        hSImageView.setImageAlpha(255);
                    }
                } else {
                    hSImageView = null;
                }
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                    avatarMedium = currentUser.getAvatarMedium();
                } else {
                    avatarMedium = null;
                }
                ImageLoader.LJIIIZ(hSImageView, avatarMedium, new LiveBlurProcessor(12, 1.0f, null));
                View view = liveMgCastContextService.f;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = value.getLayoutParams();
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(C1621630sBy.LJIL(), C1621630sBy.LJJI());
                    if (layoutParams != null) {
                        layoutParams.height = iCoerceAtLeast - C1621630sBy.LIZJ(52.0f);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(value, layoutParams);
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                    value.addView(view);
                    return;
                }
                return;
            }
            View view2 = liveMgCastContextService.f;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(value, view2);
            }
            liveMgCastContextService.f = null;
        }
    }
}
