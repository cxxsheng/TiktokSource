package X;

import Y.AObjectS165S0100000_28;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.widget.Utils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ComponentInfo;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312620k9Z extends AbstractC1312530k9Q {
    public MarqueeView i;
    public FrameLayout j;
    public final AObjectS165S0100000_28 k;

    @Override // X.AbstractC1312530k9Q
    public final void LIZIZ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LIZJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJIIJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJII() throws Resources.NotFoundException {
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.od9);
        if (frameLayout == null) {
            return;
        }
        this.j = frameLayout;
        MarqueeView marqueeView = (MarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rux);
        if (marqueeView == null) {
            return;
        }
        this.i = marqueeView;
        Utils.LIZJ(0, marqueeView);
        FrameLayout frameLayout2 = this.j;
        MarqueeView marqueeView2 = null;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicTitleLayout");
            frameLayout2 = null;
        }
        Utils.LIZJ(0, frameLayout2);
        if (LJ().getMusic() != null && LJ().getAuthor() != null) {
            Music music = LJ().getMusic();
            Intrinsics.checkNotNull(music);
            User author = LJ().getAuthor();
            Intrinsics.checkNotNull(author);
            final Aweme awemeLJ = LJ();
            C1348200l4x c1348200l4x = C1348200l4x.LIZ;
            FragmentActivity fragmentActivity = this.c;
            Intrinsics.checkNotNull(awemeLJ);
            InterfaceC1348030l4g interfaceC1348030l4g = new InterfaceC1348030l4g() { // from class: X.0k9a
                @Override // X.InterfaceC1348030l4g
                public final void LIZ() {
                }

                @Override // X.InterfaceC1348030l4g
                public final void LIZIZ() {
                    TransmitHandler transmitHandler = Utils.LIZ;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.a, R.id.rux);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    Utils.LIZJ(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    Aweme aweme = awemeLJ;
                    if (aweme != null && !aweme.isCanPlay() && C1347530l3s.LIZJ(awemeLJ)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.a, R.id.rux);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        Utils.LIZJ(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    }
                }
            };
            c1348200l4x.getClass();
            final String strLIZ = C1348200l4x.LIZ(fragmentActivity, music, author, awemeLJ, interfaceC1348030l4g);
            this.f.post(new Runnable() { // from class: X.0k9d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MarqueeView marqueeView3 = this.a.i;
                    if (marqueeView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicTitle");
                        marqueeView3 = null;
                    }
                    marqueeView3.setText(strLIZ);
                }
            });
        }
        MarqueeView marqueeView3 = this.i;
        if (marqueeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicTitle");
        } else {
            marqueeView2 = marqueeView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(marqueeView2, Utils.LIZIZ(this.c));
        final Aweme awemeLJ2 = LJ();
        this.f.post(new Runnable(this) { // from class: X.0k9Y
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1312620k9Z b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ComponentInfo componentInfo;
                Aweme aweme = awemeLJ2;
                if (aweme != null && (componentInfo = aweme.componentInfo) != null && componentInfo.hideMarquee) {
                    TransmitHandler transmitHandler = Utils.LIZ;
                    Utils.LIZJ(8, this.b.a);
                }
            }
        });
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJI(Fragment fragment) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C0M43 c0m43LJFF = LJFF();
        if (c0m43LJFF != null && (mutableLiveData = c0m43LJFF.b) != null) {
            mutableLiveData.observe(fragment, this.k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312620k9Z(Fragment fragment, View view) {
        super(fragment, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.k = new AObjectS165S0100000_28(this, 254);
    }
}
