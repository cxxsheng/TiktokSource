package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1Gsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350501Gsv extends C2350491Gsu implements InterfaceC2350631Gt8 {
    public C940130aSm g;
    public WeakReference<ViewGroup> h;
    public WeakReference<InterfaceC2350641Gt9> i;
    public ArrayList<Runnable> j;
    public boolean k;
    public volatile boolean l;

    @Override // X.InterfaceC2350631Gt8
    public final void LIZ() {
        UIUtils.setViewVisibility(this.g, 0);
    }

    @Override // X.InterfaceC2350631Gt8
    public final void onSeek() {
        InterfaceC2350661GtB interfaceC2350661GtB = this.e;
        if (interfaceC2350661GtB != null) {
            interfaceC2350661GtB.onSeek();
        }
    }

    @Override // X.InterfaceC2350631Gt8
    public final void onVideoPlay() {
        setKeepScreenOn(true);
    }

    public ViewGroup getParentLayout() {
        return this.h.get();
    }

    public Surface getSurface() {
        C940130aSm c940130aSm = this.g;
        if (c940130aSm != null) {
            return c940130aSm.getSurface();
        }
        return null;
    }

    public final void LJII() {
        if (!LIZIZ()) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        if (!c2350571Gt2.f4927m) {
            return;
        }
        if (c2350571Gt2.LIZLLL() && !this.b.q) {
            return;
        }
        C2350571Gt2 c2350571Gt22 = this.b;
        if (!c2350571Gt22.l) {
            c2350571Gt22.LJI(true);
        }
        if (c2350571Gt22.a == null) {
            LLog.i("VideoController", "VideoEngine not initialized");
        } else {
            c2350571Gt22.a.play();
        }
        if (!this.l) {
            this.l = true;
            LJI(new Runnable() { // from class: X.1Gt5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Surface surface = this.a.getSurface();
                    C2350571Gt2 c2350571Gt23 = this.a.b;
                    if (c2350571Gt23 != null) {
                        c2350571Gt23.LJII(surface);
                    }
                }
            });
        }
    }

    private float getAdjustAlpha() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return 1.0f;
        }
        String str = Build.MODEL;
        if (!str.equals("TAH-AN00") && !str.equals("TAH-N29") && !str.equals("RLI-AN00") && !str.equals("RLI-N29") && !str.equals("TAH-AN00m") && !str.equals("RHA-AN00m") && !str.equals("MRX-AL09") && !str.equals("MRX-AL19") && !str.equals("MRX-AN19") && !str.equals("MRX-W09") && !str.equals("IN2010") && !str.equals("SM-G9650") && !str.equals("MRX-W19")) {
            z = false;
        } else {
            z = true;
        }
        if (i == 29 && z) {
            return 1.0f;
        }
        return 0.99f;
    }

    public void setParentLayout(ViewGroup viewGroup) {
        this.h = new WeakReference<>(viewGroup);
    }

    public void setTextureLayout(int i) {
        C940130aSm c940130aSm = this.g;
        if (c940130aSm != null) {
            c940130aSm.setVideoViewLayout(i);
        }
    }

    public void setTransformer(InterfaceC2350641Gt9 interfaceC2350641Gt9) {
        this.i = new WeakReference<>(interfaceC2350641Gt9);
    }

    public final void LJFF(Boolean bool) {
        WeakReference<InterfaceC2350641Gt9> weakReference;
        InterfaceC2350641Gt9 interfaceC2350641Gt9;
        if (LIZIZ() && !this.b.p && (weakReference = this.i) != null && (interfaceC2350641Gt9 = weakReference.get()) != null) {
            this.b.p = true;
            interfaceC2350641Gt9.LJIILIIL(this, bool);
            InterfaceC2350661GtB interfaceC2350661GtB = this.e;
            if (interfaceC2350661GtB != null) {
                interfaceC2350661GtB.LIZIZ(true);
            }
        }
    }

    public final void LJI(Runnable runnable) {
        Surface surface = getSurface();
        if (surface != null && surface.isValid()) {
            runnable.run();
            return;
        }
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        this.j.add(runnable);
    }

    @Override // X.C2350491Gsu, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.med.v.VideoMediaView", "com_bytedance_lynx_media_view_VideoMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2350501Gsv(Context context) {
        super(context, 0);
        this.j = new ArrayList<>();
        this.k = false;
        this.l = false;
        setClipChildren(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        C940130aSm c940130aSm = new C940130aSm(context);
        this.g = c940130aSm;
        c940130aSm.setAlpha(getAdjustAlpha());
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        layoutParams.gravity = 17;
        addView(this.g, layoutParams);
        UIUtils.setViewVisibility(this.g, 8);
        this.g.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.1Gsz
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                C2350571Gt2 c2350571Gt2 = this.a.b;
                if (c2350571Gt2 != null) {
                    c2350571Gt2.LJII(null);
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                C2350571Gt2 c2350571Gt2 = this.a.b;
                if (c2350571Gt2.a != null && c2350571Gt2.a != null) {
                    c2350571Gt2.a.setIntOption(341, i);
                    c2350571Gt2.a.setIntOption(342, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                ArrayList<Runnable> arrayList;
                C2350501Gsv c2350501Gsv = this.a;
                C2350571Gt2 c2350571Gt2 = c2350501Gsv.b;
                if (c2350571Gt2 != null) {
                    c2350571Gt2.LJII(c2350501Gsv.getSurface());
                    C2350571Gt2 c2350571Gt22 = this.a.b;
                    if (c2350571Gt22.a != null && c2350571Gt22.a != null) {
                        c2350571Gt22.a.setIntOption(341, i);
                        c2350571Gt22.a.setIntOption(342, i2);
                    }
                }
                C2350501Gsv c2350501Gsv2 = this.a;
                if (!c2350501Gsv2.k && (arrayList = c2350501Gsv2.j) != null && !arrayList.isEmpty()) {
                    c2350501Gsv2.k = true;
                    Iterator it = new ArrayList(c2350501Gsv2.j).iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    c2350501Gsv2.j.clear();
                    c2350501Gsv2.k = false;
                }
            }
        });
    }

    @Override // X.C2350491Gsu
    public final void LJ(C2350551Gt0 c2350551Gt0, InterfaceC2350621Gt7 interfaceC2350621Gt7) {
        super.LJ(c2350551Gt0, interfaceC2350621Gt7);
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2 != null) {
            c2350571Gt2.j = this;
        }
    }

    @Override // X.InterfaceC2350631Gt8
    public final void onVideoSizeChanged(int i, int i2) {
        C940130aSm c940130aSm = this.g;
        if (c940130aSm.e != i || c940130aSm.f != i2) {
            c940130aSm.e = i;
            c940130aSm.f = i2;
            c940130aSm.j = 0;
            c940130aSm.k = 0;
            c940130aSm.requestLayout();
        }
    }
}
