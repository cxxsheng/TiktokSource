package X;

import Y.ACListenerS66S0100000_29;
import Y.AObjectS182S0100000_46;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Am8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193411Am8 extends AbstractC1363360lTP<C2193431AmA> {
    public final InterfaceC1363350lTO LIZLLL;
    public ImageView LJ;
    public boolean LJFF;
    public C2193751Amg LJI;
    public boolean LJII;
    public AnimatorSet LJIIIIZZ;

    @Override // X.AbstractC1363360lTP
    public final void LIZJ() {
        MutableLiveData<C2193331Am0> mutableLiveData;
        C2193431AmA c2193431AmA = (C2193431AmA) this.LIZJ;
        if (c2193431AmA != null && (mutableLiveData = c2193431AmA.d) != null) {
            mutableLiveData.observe(this.LIZIZ, new AObjectS182S0100000_46(this, 176));
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZ() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        TrackPlayable trackPlayableLIZIZ;
        C2193431AmA c2193431AmA = (C2193431AmA) this.LIZJ;
        if (c2193431AmA != null) {
            InterfaceC1363350lTO interfaceC1363350lTO = this.LIZLLL;
            if (interfaceC1363350lTO != null) {
                abstractC2194381AnhLJLLLL = interfaceC1363350lTO.LJLLLL();
            } else {
                abstractC2194381AnhLJLLLL = null;
            }
            EventBusWrapper.register(c2193431AmA);
            c2193431AmA.c = abstractC2194381AnhLJLLLL;
            MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
            if (mediaCollectServiceLIZ != null) {
                mediaCollectServiceLIZ.LIZ(c2193431AmA.f);
            }
            AbstractC2194381Anh abstractC2194381Anh = c2193431AmA.c;
            if (abstractC2194381Anh != null && (current = abstractC2194381Anh.getCurrent()) != null && (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(current)) != null) {
                c2193431AmA.e = trackPlayableLIZIZ;
                c2193431AmA.Yk1(trackPlayableLIZIZ);
            }
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZIZ(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlr)).inflate();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlp);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.p2n);
        this.LJ = imageView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.LJ;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS66S0100000_29(this, 36));
        }
        int i = C2198441AuF.LIZ(this.LIZIZ).g;
        C2193751Amg c2193751Amg = new C2193751Amg(parentView);
        TextView textView = c2193751Amg.LIZ;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = c2193751Amg.LIZ;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = c2193751Amg.LIZ;
        if (textView3 != null) {
            textView3.setTextColor(i);
        }
        this.LJI = c2193751Amg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193411Am8(MDBaseFragment hostFragment, InterfaceC1363350lTO interfaceC1363350lTO) {
        super(C2193431AmA.class, hostFragment);
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.LIZLLL = interfaceC1363350lTO;
    }
}
