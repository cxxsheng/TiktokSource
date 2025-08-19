package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.floatview.InnerFloatViewTAG;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913040Zl5 implements ILivePlayerView.PlayerCallback {
    public final /* synthetic */ C913030Zl4 LIZ;

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onBufferingEnd() {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onBufferingStart() {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onInteractSeiUpdate(Object obj) {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onMute(boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onRoomFinish() {
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onPlayComplete() {
        this.LIZ.LJIIIZ();
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onPlayDisplayed() {
        FrameLayout frameLayout = this.LIZ.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (Intrinsics.areEqual(this.LIZ.r, InnerFloatViewTAG.TAG_LOTTERY_PREVIEW.getTag())) {
            C913030Zl4 c913030Zl4 = this.LIZ;
            RelativeLayout relativeLayout = c913030Zl4.p;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            TextView textView = c913030Zl4.o;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
        C913030Zl4 c913030Zl42 = this.LIZ;
        HSImageView hSImageView = c913030Zl42.k;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        View view = c913030Zl42.l;
        if (view != null) {
            view.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = c913030Zl42.f2684m;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        C913030Zl4 c913030Zl43 = this.LIZ;
        C913940ZmX c913940ZmX = c913030Zl43.y;
        if (c913940ZmX != null) {
            c913940ZmX.LJIIIZ(c913030Zl43.f2685t, c913030Zl43.s, null);
        }
    }

    public C913040Zl5(C913030Zl4 c913030Zl4) {
        this.LIZ = c913030Zl4;
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onError(String str) {
        this.LIZ.LJIIIZ();
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback
    public final void onVideoSizeChanged(int i, int i2) {
        int i3;
        int i4;
        float fDip2Px;
        C913030Zl4 c913030Zl4 = this.LIZ;
        Room room = c913030Zl4.s;
        if (room != null) {
            if (room.getStreamType() != LiveMode.AUDIO) {
                float f = i2 / i;
                if (i > i2) {
                    fDip2Px = UIUtils.dip2Px(c913030Zl4.getContext(), 178.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(c913030Zl4.getContext(), 100.0f);
                }
                i3 = (int) fDip2Px;
                i4 = (int) (i3 * f);
                FrameLayout frameLayout = c913030Zl4.c;
                if (frameLayout != null) {
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    layoutParams.width = i3;
                    layoutParams.height = i4;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            InterfaceC913090ZlA interfaceC913090ZlA = c913030Zl4.x;
            if (interfaceC913090ZlA != null) {
                interfaceC913090ZlA.LIZ(i3, i4);
            }
        }
    }
}
