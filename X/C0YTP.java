package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YTP, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YTP extends C097T {
    public VideoSurfaceHolderImpl c;
    public Aweme d;
    public Fragment e;
    public ViewOnLayoutChangeListenerC952903hE f;

    @Override // X.C097V
    public final void i2() {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        String aid;
        String aid2;
        Aweme aweme;
        this.b.setVisibility(0);
        C1400400mR9 c1400400mR9L2 = l2();
        if (c1400400mR9L2 != null && (listenAwemeNewPlayer = c1400400mR9L2.a) != null) {
            C20140813kZ c20140813kZ = listenAwemeNewPlayer.LJIILJJIL;
            if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = this.d;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid, aid2) && Intrinsics.areEqual(listenAwemeNewPlayer.LJIJ, this.c)) {
                listenAwemeNewPlayer.LJIJJ(null, false);
            }
        }
    }

    @Override // X.C097T, X.C097U
    public final void j2() {
        this.b.setImageDrawable(null);
        this.d = null;
        this.e = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n5r);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.removeOnLayoutChangeListener(this.f);
        }
        this.f = null;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.release();
        }
        this.c = null;
    }

    public final C1400400mR9 l2() {
        Fragment parentFragment;
        Fragment fragment = this.e;
        if (fragment == null || !fragment.isAdded() || (parentFragment = fragment.getParentFragment()) == null || !parentFragment.isAdded()) {
            return null;
        }
        return (C1400400mR9) new ViewModelProvider(parentFragment).get(C1400400mR9.class);
    }

    public void m2() {
        View view;
        int width;
        Video video;
        Video video2;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
        if (videoSurfaceHolderImpl != null) {
            view = videoSurfaceHolderImpl.getView();
        } else {
            view = null;
        }
        Aweme aweme = this.d;
        int height = 0;
        if (aweme != null && (video2 = aweme.getVideo()) != null) {
            width = video2.getWidth();
        } else {
            width = 0;
        }
        Aweme aweme2 = this.d;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            height = video.getHeight();
        }
        C0YTS.LIZ(width, height, view);
    }

    @Override // X.C097V
    public final void h2() {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        String aid;
        View view;
        Aweme aweme;
        C1400400mR9 c1400400mR9L2 = l2();
        if (c1400400mR9L2 != null && (listenAwemeNewPlayer = c1400400mR9L2.a) != null && this.d != null) {
            C20140813kZ c20140813kZ = listenAwemeNewPlayer.LJIILJJIL;
            String aid2 = null;
            if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = this.d;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                listenAwemeNewPlayer.LJIJJ(this.c, true);
            }
            VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.c;
            if (videoSurfaceHolderImpl != null && (view = videoSurfaceHolderImpl.getView()) != null) {
                view.requestLayout();
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0YTT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.m2();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YTP(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public void k2(Fragment f, Aweme aweme) {
        Intrinsics.checkNotNullParameter(f, "f");
        this.e = f;
        this.d = aweme;
        bind(aweme);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n5r);
        if (viewGroup != null) {
            VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(viewGroup, false);
            viewGroup.setTag(R.id.oy__res_0x7f0a63c3, videoSurfaceHolderImplLJIIJ);
            this.c = videoSurfaceHolderImplLJIIJ;
            m2();
            this.f = C0YTW.LIZ(viewGroup, new Function4<Integer, Integer, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationVideoAndCoverVH$bind$1$2
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
                    num.intValue();
                    num2.intValue();
                    num3.intValue();
                    num4.intValue();
                    this.this$0.m2();
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
