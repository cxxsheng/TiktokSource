package Y;

import X.C2232321CIp;
import X.InterfaceC2232331CIq;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.common.view.ViewGroupStub;
import com.ss.cast.sink.api.ByteCastSink;
import com.ss.cast.source.api.ByteCastSource;
import com.ss.cast.source.api.ByteCastSource.AnonymousClass1;
import java.lang.ref.WeakReference;

/* loaded from: classes43.dex */
public class ARunnableS42S0400000_47 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS42S0400000_47 aRunnableS42S0400000_47) {
        ByteCastSink byteCastSink = (ByteCastSink) aRunnableS42S0400000_47.l0;
        Config config = (Config) aRunnableS42S0400000_47.l1;
        Context context = (Context) aRunnableS42S0400000_47.l2;
        IInitListener iInitListener = (IInitListener) aRunnableS42S0400000_47.l3;
        if (config != null) {
            config.attachCastContext(byteCastSink.LIZIZ);
        }
        byteCastSink.LIZ.LJII(context, config, new ByteCastSink.AnonymousClass1(iInitListener));
    }

    public static final void run$1(ARunnableS42S0400000_47 aRunnableS42S0400000_47) {
        ByteCastSource byteCastSource = (ByteCastSource) aRunnableS42S0400000_47.l0;
        Config config = (Config) aRunnableS42S0400000_47.l1;
        Context context = (Context) aRunnableS42S0400000_47.l2;
        IInitListener iInitListener = (IInitListener) aRunnableS42S0400000_47.l3;
        if (config != null) {
            config.attachCastContext(byteCastSource.LIZIZ);
        }
        byteCastSource.LIZ.init(context, config, byteCastSource.new AnonymousClass1(iInitListener));
    }

    public static final void run$2(ARunnableS42S0400000_47 aRunnableS42S0400000_47) {
        ViewGroupStub viewGroupStub = (ViewGroupStub) aRunnableS42S0400000_47.l0;
        ViewGroup viewGroup = (ViewGroup) aRunnableS42S0400000_47.l1;
        ViewGroup viewGroup2 = (ViewGroup) aRunnableS42S0400000_47.l2;
        InterfaceC2232331CIq interfaceC2232331CIq = (InterfaceC2232331CIq) aRunnableS42S0400000_47.l3;
        viewGroupStub.getClass();
        try {
            int iIndexOfChild = viewGroup2.indexOfChild(viewGroupStub);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup2, viewGroupStub);
            ViewGroup.LayoutParams layoutParams = viewGroupStub.getLayoutParams();
            if (layoutParams != null) {
                viewGroup2.addView(viewGroup, iIndexOfChild, layoutParams);
            } else {
                viewGroup2.addView(viewGroup, iIndexOfChild);
            }
            viewGroupStub.d = new WeakReference<>(viewGroup);
            InterfaceC2232331CIq interfaceC2232331CIq2 = viewGroupStub.f;
            if (interfaceC2232331CIq2 != null) {
                C2232321CIp c2232321CIp = (C2232321CIp) interfaceC2232331CIq2;
                viewGroup.addView(c2232321CIp.LIZ, c2232321CIp.LIZIZ, c2232321CIp.LIZJ);
            }
            if (interfaceC2232331CIq != null) {
                C2232321CIp c2232321CIp2 = (C2232321CIp) interfaceC2232331CIq;
                viewGroup.addView(c2232321CIp2.LIZ, c2232321CIp2.LIZIZ, c2232321CIp2.LIZJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.v.vie8", "lam72asy2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ARunnableS42S0400000_47(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
