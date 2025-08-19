package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350481Gst extends AbstractC2350441Gsp implements InterfaceC2350641Gt9 {
    public final C2350501Gsv LJFF;
    public FrameLayout LJI;
    public ViewGroup LJII;
    public int LJIIIIZZ;
    public Integer LJIIIZ;
    public Integer LJIIJ;

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void initialize() {
        this.LJFF.setTransformer(this);
        C2350501Gsv delegate = this.LJFF;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZIZ = delegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2350481Gst(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = new C2350501Gsv(context);
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LIZ(InterfaceC2343931GiK interfaceC2343931GiK) {
        this.LJFF.LJFF(Boolean.FALSE);
        if (interfaceC2343931GiK != null) {
            interfaceC2343931GiK.LIZ(0, null, 0, null);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LIZLLL(InterfaceC2343931GiK interfaceC2343931GiK) {
        this.LJFF.LJFF(Boolean.TRUE);
        if (interfaceC2343931GiK != null) {
            interfaceC2343931GiK.LIZ(0, null, 0, null);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJIIIZ(InterfaceC2343931GiK interfaceC2343931GiK) {
        if (!this.LJFF.LIZJ()) {
            if (interfaceC2343931GiK != null) {
                interfaceC2343931GiK.LIZ(7, null, -1, "player is not prepared");
            }
        } else {
            this.LJFF.LJII();
            if (interfaceC2343931GiK != null) {
                interfaceC2343931GiK.LIZ(0, null, 0, null);
            }
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJIIL(FrameLayout parentLayout) {
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        parentLayout.addView(this.LJFF, -1, -1);
        this.LJFF.setParentLayout(parentLayout);
    }

    @Override // X.AbstractC2350441Gsp
    public final boolean LJIILLIIL(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!super.LJIILLIIL(params) && !params.containsKey("resolution")) {
            return false;
        }
        return true;
    }

    public static Activity LJIIZILJ(Context context) {
        if (context == null) {
            return null;
        }
        if (Activity.class.isInstance(context)) {
            return (Activity) context;
        }
        if (!ContextWrapper.class.isInstance(context)) {
            return null;
        }
        return LJIIZILJ(((ContextWrapper) context).getBaseContext());
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJIIJ(InterfaceC2343931GiK interfaceC2343931GiK) {
        WeakReference<InterfaceC2350641Gt9> weakReference;
        InterfaceC2350641Gt9 interfaceC2350641Gt9;
        C2350501Gsv c2350501Gsv = this.LJFF;
        if (c2350501Gsv.LIZIZ() && c2350501Gsv.b.p && (weakReference = c2350501Gsv.i) != null && (interfaceC2350641Gt9 = weakReference.get()) != null) {
            c2350501Gsv.b.p = false;
            interfaceC2350641Gt9.LJIILJJIL(c2350501Gsv);
            InterfaceC2350661GtB interfaceC2350661GtB = c2350501Gsv.e;
            if (interfaceC2350661GtB != null) {
                interfaceC2350661GtB.LIZIZ(false);
            }
        }
        if (interfaceC2343931GiK != null) {
            interfaceC2343931GiK.LIZ(0, null, 0, null);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJII(InterfaceC2343931GiK interfaceC2343931GiK) {
        final C2350501Gsv c2350501Gsv = this.LJFF;
        if (!c2350501Gsv.LIZIZ()) {
            LLog.i("VideoMediaView", "Failed to trigger prepare due to not properly initialized");
        } else if (c2350501Gsv.l) {
            LLog.i("VideoMediaView", "Failed to trigger prepare due to already called");
        } else {
            c2350501Gsv.b.LJI(false);
            LLog.i("VideoMediaView", "Do trigger prepare in video controller");
            if (!c2350501Gsv.l) {
                c2350501Gsv.l = true;
                c2350501Gsv.LJI(new Runnable() { // from class: X.1Gt4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Surface surface = c2350501Gsv.getSurface();
                        C2350571Gt2 c2350571Gt2 = c2350501Gsv.b;
                        if (c2350571Gt2 != null) {
                            c2350571Gt2.LJII(surface);
                        }
                    }
                });
            }
        }
        if (interfaceC2343931GiK != null) {
            interfaceC2343931GiK.LIZ(0, null, 0, null);
        }
        LLog.i("TTVideoEngineMediaPlayable", "Trigger prepare in MediaPlayable instance");
    }

    @Override // X.InterfaceC2350641Gt9
    public final void LJIILJJIL(C2350501Gsv videoView) {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activityLJIIZILJ;
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Activity activityLJIIZILJ2 = LJIIZILJ(this.LIZ);
        if (activityLJIIZILJ2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activityLJIIZILJ2.getWindow(), 1024);
        Activity activityLJIIZILJ3 = LJIIZILJ(this.LIZ);
        if (activityLJIIZILJ3 != null && 1 != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLJIIZILJ3) && (activityLJIIZILJ = LJIIZILJ(this.LIZ)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activityLJIIZILJ, 1);
        }
        FrameLayout frameLayout = this.LJI;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.LJI;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        videoView.getParentLayout().addView(videoView, new ViewGroup.LayoutParams(-1, -1));
        Window window = activityLJIIZILJ2.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = this.LJIIIIZZ;
            }
            Integer num = this.LJIIIZ;
            if (num != null) {
                int iIntValue = num.intValue();
                Window window2 = activityLJIIZILJ2.getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iIntValue);
                }
            }
            Integer num2 = this.LJIIJ;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                Window window3 = activityLJIIZILJ2.getWindow();
                if (window3 != null) {
                    window3.setStatusBarColor(iIntValue2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02e6  */
    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.util.Map<java.lang.String, ? extends java.lang.Object> r25) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2350481Gst.LJFF(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0180  */
    @Override // X.InterfaceC2350641Gt9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(X.C2350501Gsv r9, java.lang.Boolean r10) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2350481Gst.LJIILIIL(X.1Gsv, java.lang.Boolean):void");
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJI(long j, boolean z, InterfaceC2343931GiK interfaceC2343931GiK) {
        if (!this.LJFF.LIZJ()) {
            if (interfaceC2343931GiK != null) {
                interfaceC2343931GiK.LIZ(7, null, -1, "player is not prepared");
                return;
            }
            return;
        }
        C2350501Gsv c2350501Gsv = this.LJFF;
        int i = (int) j;
        if (c2350501Gsv.LIZIZ()) {
            C2350571Gt2 c2350571Gt2 = c2350501Gsv.b;
            if (c2350571Gt2.a != null) {
                WeakHandler weakHandler = c2350571Gt2.f4928t;
                if (weakHandler != null) {
                    QmiHandler.removeMessages2(weakHandler, 201);
                }
                c2350571Gt2.k = i;
                c2350571Gt2.a.seekTo(i, c2350571Gt2.r);
            }
        }
        if (z) {
            this.LJFF.LJII();
        } else {
            this.LJFF.LIZLLL();
        }
        if (interfaceC2343931GiK != null) {
            interfaceC2343931GiK.LIZ(0, null, 0, null);
        }
    }
}
