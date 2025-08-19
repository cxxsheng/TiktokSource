package X;

import X.InterfaceC1852260yBx;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1851770yBA<S extends InterfaceC1852260yBx> extends SkylightVHComponent<S> {
    public FrameLayout LJIIJJI;
    public AvatarImageView LJIIL;
    public RemoteImageView LJIILIIL;

    @Override // X.AbstractC1852350yC6
    public void LJJLIIIJJIZ() {
        this.LJIILIIL = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id._4u9_res_0x7f0ac800);
        this.LJIIL = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.bed);
        this.LJIIJJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.l90);
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent, X.AbstractC1852350yC6
    public void LJJLIIIJILLIZJL(UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJLIIIJILLIZJL(from);
        AvatarImageView avatarImageView = this.LJIIL;
        if (avatarImageView != null) {
            avatarImageView.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.LJIILIIL;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    public final void LJJZZI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    FrameLayout frameLayout = this.LJIIJJI;
                    if (frameLayout != null) {
                        frameLayout.setScaleX(1.2857143f);
                    }
                    FrameLayout frameLayout2 = this.LJIIJJI;
                    if (frameLayout2 != null) {
                        frameLayout2.setScaleY(1.2857143f);
                    }
                    IMViewExtKt.setTopMargin(this.LJIIJJI, DuxUnitExtensionKt.dp2px(16));
                    return;
                }
                return;
            }
            FrameLayout frameLayout3 = this.LJIIJJI;
            if (frameLayout3 != null) {
                frameLayout3.setScaleX(1.1428572f);
            }
            FrameLayout frameLayout4 = this.LJIIJJI;
            if (frameLayout4 != null) {
                frameLayout4.setScaleY(1.1428572f);
            }
            IMViewExtKt.setTopMargin(this.LJIIJJI, DuxUnitExtensionKt.dp2px(10));
            return;
        }
        FrameLayout frameLayout5 = this.LJIIJJI;
        if (frameLayout5 != null) {
            frameLayout5.setScaleX(1.0f);
        }
        FrameLayout frameLayout6 = this.LJIIJJI;
        if (frameLayout6 != null) {
            frameLayout6.setScaleY(1.0f);
        }
        IMViewExtKt.setTopMargin(this.LJIIJJI, 0);
    }
}
