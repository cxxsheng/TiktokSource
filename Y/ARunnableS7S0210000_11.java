package Y;

import X.C0J50;
import X.C0J5S;
import X.C468760IJr;
import X.InterfaceC469050IKu;
import android.animation.ObjectAnimator;
import android.view.Surface;
import android.view.View;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.ss.android.ugc.aweme.R;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngineImpl;

/* loaded from: classes4.dex */
public class ARunnableS7S0210000_11 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS7S0210000_11 aRunnableS7S0210000_11) {
        ((C468760IJr) aRunnableS7S0210000_11.l0).LJJLIIIJLJLI((Surface) aRunnableS7S0210000_11.l1, 0L, aRunnableS7S0210000_11.z2);
    }

    public static final void run$3(ARunnableS7S0210000_11 aRunnableS7S0210000_11) {
        ((C468760IJr) aRunnableS7S0210000_11.l0).LJJLIIIJLJLI((Surface) aRunnableS7S0210000_11.l1, 0L, aRunnableS7S0210000_11.z2);
    }

    public static final void run$5(ARunnableS7S0210000_11 aRunnableS7S0210000_11) {
        ((TTVideoEngineImpl) aRunnableS7S0210000_11.l0).LJJLIIIJL((Surface) aRunnableS7S0210000_11.l1, 0L, aRunnableS7S0210000_11.z2);
    }

    public static final void run$6(ARunnableS7S0210000_11 aRunnableS7S0210000_11) {
        ((TTVideoEngineImpl) aRunnableS7S0210000_11.l0).LJJLIIIJL((Surface) aRunnableS7S0210000_11.l1, 0L, aRunnableS7S0210000_11.z2);
    }

    public static final void run$1(ARunnableS7S0210000_11 aRunnableS7S0210000_11) {
        TTVideoEngineImpl tTVideoEngineImpl = (TTVideoEngineImpl) aRunnableS7S0210000_11.l0;
        boolean z = aRunnableS7S0210000_11.z2;
        VideoSurface videoSurface = (VideoSurface) aRunnableS7S0210000_11.l1;
        InterfaceC469050IKu interfaceC469050IKu = tTVideoEngineImpl.t9.LIZ.get(1);
        if (interfaceC469050IKu != null) {
            interfaceC469050IKu.LJII(z);
        }
        if (videoSurface != null) {
            tTVideoEngineImpl.LLJJI(videoSurface);
        } else {
            VideoSurface videoSurfaceLLJJIII = tTVideoEngineImpl.LLJJIII(true);
            if (videoSurfaceLLJJIII != null) {
                videoSurfaceLLJJIII.release();
            }
        }
        tTVideoEngineImpl.R9 = false;
        tTVideoEngineImpl.T9 = false;
    }

    public static final void run$4(ARunnableS7S0210000_11 aRunnableS7S0210000_11) {
        C468760IJr c468760IJr = (C468760IJr) aRunnableS7S0210000_11.l0;
        boolean z = aRunnableS7S0210000_11.z2;
        VideoSurface videoSurface = (VideoSurface) aRunnableS7S0210000_11.l1;
        InterfaceC469050IKu interfaceC469050IKu = c468760IJr.c9.LIZ.get(1);
        if (interfaceC469050IKu != null) {
            interfaceC469050IKu.LJII(z);
        }
        if (videoSurface != null) {
            c468760IJr.LLJILLL(videoSurface);
        } else {
            VideoSurface videoSurfaceLLJJ = c468760IJr.LLJJ(true);
            if (videoSurfaceLLJJ != null) {
                videoSurfaceLLJJ.release();
            }
        }
        c468760IJr.y9 = false;
        c468760IJr.A9 = false;
    }

    public static final void run$0(ARunnableS7S0210000_11 aRunnableS7S0210000_11) {
        String str;
        final C0J50 c0j50 = (C0J50) aRunnableS7S0210000_11.l0;
        ObjectAnimator objectAnimator = (ObjectAnimator) aRunnableS7S0210000_11.l1;
        final boolean z = aRunnableS7S0210000_11.z2;
        c0j50.getClass();
        objectAnimator.start();
        AbsBdpTitleBar absGameTitleBar = c0j50.s.getAbsGameTitleBar();
        if (absGameTitleBar != null) {
            absGameTitleBar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0J58
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    AbsBdpTitleBar absGameTitleBar2 = c0j50.s.getAbsGameTitleBar();
                    if (absGameTitleBar2 == null) {
                        return;
                    }
                    absGameTitleBar2.removeOnLayoutChangeListener(this);
                    if (z) {
                        absGameTitleBar2.getXScreenSlideIcon().setImageResource(R.drawable.__res_0x7f08460f);
                    } else {
                        absGameTitleBar2.getXScreenSlideIcon().setImageResource(R.drawable.__res_0x7f084610);
                    }
                }
            });
        }
        c0j50.s.setState(new C0J5S(z, true, false, !z));
        if (z) {
            str = "enlargeBegin";
        } else {
            str = "reduceBegin";
        }
        ((JscCoreService) c0j50.v.getService(JscCoreService.class)).sendOnXScreenSizeChange(str);
    }

    public ARunnableS7S0210000_11(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
