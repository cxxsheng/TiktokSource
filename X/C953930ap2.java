package X;

import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.livesdk.common.LiveViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ap2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C953930ap2 implements InterfaceC953990ap8 {
    public InterfaceC954850aqW a;
    public LinearLayout b;

    @Override // X.InterfaceC953990ap8
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC953990ap8
    public final void onViewDestroy() {
    }

    @Override // X.InterfaceC953990ap8
    public final void onViewShow() {
    }

    @Override // X.InterfaceC954140apN
    public final void setProfileContext(InterfaceC954850aqW interfaceC954850aqW) {
        this.a = interfaceC954850aqW;
    }

    @Override // X.InterfaceC953990ap8
    public final void LJI(LiveViewStub container) {
        Intrinsics.checkNotNullParameter(container, "container");
        LinearLayout linearLayout = new LinearLayout(container.getContext());
        container.inflateWithView(linearLayout);
        this.b = linearLayout;
    }

    @Override // X.InterfaceC953990ap8
    public final void LJFF(ProfileText profileText, HonorWallElement elementInfo, NewProfileUser profileUser, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileUser, "profileUser");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LJIIJJI(profileText, elementInfo, profileUser, profileContext);
    }

    @Override // X.InterfaceC953990ap8
    public void LJIIJJI(ProfileText profileText, HonorWallElement elementInfo, NewProfileUser profileUser, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileUser, "profileUser");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            return;
        }
        C957320auV.LIZ(linearLayout, profileText, null, C957320auV.LIZ);
    }
}
