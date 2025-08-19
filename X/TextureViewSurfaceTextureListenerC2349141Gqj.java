package X;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.AnimaXPlayer;
import com.lynx.animax.FirstFrameAwareSurfaceTexture;
import com.lynx.animax.ability.BaseAbility;
import com.lynx.animax.base.VisibilityState;
import com.lynx.animax.base.bridge.JavaOnlyMap;
import com.lynx.animax.composition.AnimaXComposition;
import com.lynx.animax.loader.AnimaXResourceLoaderHolder;
import com.lynx.animax.ui.AnimaXSurfaceDrawable;
import com.lynx.animax.ui.ObjectFit;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Gqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class TextureViewSurfaceTextureListenerC2349141Gqj extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC1139550feQ, InterfaceC1768570w0y {
    public FirstFrameAwareSurfaceTexture a;
    public int b;
    public int c;
    public boolean d;
    public AnimaXSurfaceDrawable e;
    public boolean f;
    public C2215001Bfr g;
    public boolean h;
    public float i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final AnimaXPlayer f4926m;
    public AnimaXComposition n;
    public boolean o;
    public boolean p;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public AnimaXComposition getComposition() {
        return this.n;
    }

    public AnimaXPlayer getPlayer() {
        return this.f4926m;
    }

    public double getCurrentFrame() {
        return this.f4926m.LIZJ();
    }

    public double getDurationMs() {
        return this.f4926m.LIZLLL();
    }

    @Override // X.InterfaceC1768570w0y
    public final void onFirstFrameAvailable() {
        setNeedAlphaWorkaround(false);
    }

    @Override // X.InterfaceC1139550feQ
    public final void LIZ() {
        if (this.e == null && this.f) {
            this.f4926m.LJIIIIZZ = true;
            AnimaXLog.LIZIZ("AnimaXView", "The Surface has not been created yet; Creating a temporary one.");
            onSurfaceTextureAvailable(null, 1, 1);
        }
    }

    public final void LJFF() {
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture = this.a;
        if (firstFrameAwareSurfaceTexture != null && !firstFrameAwareSurfaceTexture.equals(surfaceTexture)) {
            if (surfaceTexture != null) {
                AnimaXLog.LIZIZ("AnimaXView", "Init TextureView but it has already another st.");
            }
            setSurfaceTexture(this.a);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSurfaceTexture fail, mSurfaceTexture:");
            sb.append(this.a);
            AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ() {
        BaseAbility baseAbility;
        if (!this.f4926m.LJFF()) {
            AnimaXLog.LIZ("AnimaXView", "Failed to init AnimaXPlayer. The view may not be functional.");
            return;
        }
        C2349161Gql c2349161Gql = this.f4926m.LIZJ;
        if (c2349161Gql != null && (baseAbility = c2349161Gql.LIZ) != null) {
            baseAbility.LIZJ = new WeakReference<>(this);
            try {
                LIZIZ(c2349161Gql.LIZIZ);
            } catch (NullPointerException unused) {
                AnimaXLog.LIZ("AnimaXView", "initAttributes fail, context's theme is null.");
            }
            setOpaque(false);
            setNeedAlphaWorkaround(true);
            setSurfaceTextureListener(this);
            FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture = new FirstFrameAwareSurfaceTexture();
            this.a = firstFrameAwareSurfaceTexture;
            firstFrameAwareSurfaceTexture.detachFromGLContext();
            FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture2 = this.a;
            firstFrameAwareSurfaceTexture2.getClass();
            firstFrameAwareSurfaceTexture2.a = new WeakReference<>(this);
            if (firstFrameAwareSurfaceTexture2.c) {
                setNeedAlphaWorkaround(false);
            }
            FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture3 = this.a;
            firstFrameAwareSurfaceTexture3.getClass();
            firstFrameAwareSurfaceTexture3.d = new WeakReference<>(this);
            this.a.e = this.p;
            LJFF();
            return;
        }
        AnimaXLog.LIZ("AnimaXView", "initView fail, missing AnimaXContext or Ability.");
    }

    public final void LJ() {
        if (this.d) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release: ");
        sb.append(this);
        AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
        this.d = true;
        AnimaXPlayer animaXPlayer = this.f4926m;
        if (animaXPlayer.LIZIZ()) {
            BaseAbility baseAbility = animaXPlayer.LIZIZ;
            baseAbility.LJFF.LJIIJ("onRelease");
            ((ConcurrentHashMap) baseAbility.LIZLLL.LIZ).clear();
            ((CopyOnWriteArrayList) baseAbility.LIZIZ).clear();
            C2353731Gy8 c2353731Gy8 = animaXPlayer.LJIIIZ;
            if (!c2353731Gy8.LIZ) {
                c2353731Gy8.LIZIZ(C2353731Gy8.LJFF);
            } else {
                c2353731Gy8.LIZ(2);
            }
            AnimaXResourceLoaderHolder animaXResourceLoaderHolder = animaXPlayer.LIZLLL;
            if (animaXResourceLoaderHolder != null) {
                ((ArrayList) animaXResourceLoaderHolder.LIZIZ).clear();
                C2353731Gy8 c2353731Gy82 = animaXResourceLoaderHolder.LIZJ;
                if (!c2353731Gy82.LIZ) {
                    c2353731Gy82.LIZIZ(C2353731Gy8.LJFF);
                } else {
                    c2353731Gy82.LIZ(2);
                }
                animaXResourceLoaderHolder.LIZ = 0L;
                animaXPlayer.LIZLLL = null;
            }
            animaXPlayer.LJ = true;
            animaXPlayer.LIZ = 0L;
            AnimaXLog.LIZIZ("AnimaXPlayer", "AnimaXPlayer destroyed");
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        String str = C1783350wOo.LIZ;
        int i = Build.VERSION.SDK_INT;
        if (i >= 24 && i <= 29) {
            if (this.h) {
                AnimaXLog.LIZJ("AnimaXView", "initScreenLockWorkaround multiple times.");
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initScreenLockWorkaround ");
                sb.append(this);
                AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
                if (this.g == null) {
                    this.g = new C2215001Bfr(this);
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(getContext(), this.g, intentFilter);
                } catch (Exception e) {
                    AnimaXLog.LIZ("AnimaXView", e.getMessage());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("register BoardCastReceiver: ");
                    sb2.append(this.g);
                    AnimaXLog.LIZ("AnimaXView", StringBuilderCache.release(sb2));
                }
                this.h = true;
            }
        }
        if (this.f) {
            return;
        }
        super.onAttachedToWindow();
        LJI(true, VisibilityState.ATTACH);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        String str = C1783350wOo.LIZ;
        int i = Build.VERSION.SDK_INT;
        if (i >= 24 && i <= 29) {
            if (!this.h) {
                AnimaXLog.LIZJ("AnimaXView", "deInitScreenLockWorkaround multiple times.");
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deInitScreenLockWorkaround ");
                sb.append(this);
                AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
                this.h = false;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(getContext(), this.g);
                } catch (Exception e) {
                    AnimaXLog.LIZ("AnimaXView", e.getMessage());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unregister BoardCastReceiver: ");
                    sb2.append(this.g);
                    AnimaXLog.LIZ("AnimaXView", StringBuilderCache.release(sb2));
                }
            }
        }
        if (this.f) {
            return;
        }
        super.onDetachedFromWindow();
        LJI(false, VisibilityState.ATTACH);
    }

    public void setIgnoreAttachStatus(boolean z) {
        this.f = z;
    }

    public void setAntiAliasing(boolean z) {
        this.f4926m.LJFF = z;
    }

    public void setAutoPlay(boolean z) {
        this.f4926m.LJIJ(z);
    }

    public void setAutoReverse(boolean z) {
        this.f4926m.LJIJI(z);
    }

    public void setComposition(AnimaXComposition animaXComposition) {
        this.n = animaXComposition;
        this.f4926m.LJIJJ(animaXComposition);
    }

    public void setDynamicResource(boolean z) {
        this.f4926m.LJIJJLI(z);
    }

    public void setEndFrame(int i) {
        this.f4926m.LJIL(i);
    }

    public void setFpsEventInterval(int i) {
        this.f4926m.LJJ(i);
    }

    public void setJson(String str) {
        this.f4926m.LJJIFFI(str);
    }

    public void setKeepLastFrame(boolean z) {
        this.f4926m.LJJII(z);
    }

    public void setLoop(boolean z) {
        this.f4926m.LJJIII(z);
    }

    public void setLoopCount(int i) {
        this.f4926m.LJJIIJ(i);
    }

    public void setMaxFrameRate(double d) {
        this.f4926m.LJJIIJZLJL(d);
    }

    public void setObjectFit(ObjectFit objectFit) {
        this.f4926m.LJJIIZ(objectFit);
    }

    public void setProgress(float f) {
        this.f4926m.LJJIIZI(f);
    }

    public void setSpeed(float f) {
        this.f4926m.LJJIJ(f);
    }

    public void setSrc(String str) {
        this.f4926m.LJJIJIIJI(str);
    }

    public void setSrcPolyfill(JavaOnlyMap javaOnlyMap) {
        this.f4926m.LJJIJIIJIL(javaOnlyMap);
    }

    public void setStartFrame(int i) {
        this.f4926m.LJJIJIL(i);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (this.f) {
            return;
        }
        LJI(z, VisibilityState.AGGREGATED);
    }

    public void setEnableDialogWorkaround(boolean z) {
        this.p = z;
        FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture = this.a;
        if (firstFrameAwareSurfaceTexture != null) {
            firstFrameAwareSurfaceTexture.e = z;
        }
    }

    public void setFpsEventInterval(long j) {
        this.f4926m.LJJ(j);
    }

    public void setImageFolder(String str) {
        if (str != null && !str.isEmpty()) {
            this.f4926m.LJJI(str);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        try {
            super.setBackground(drawable);
        } catch (UnsupportedOperationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBackground fail, message: ");
            sb.append(e.getMessage());
            AnimaXLog.LIZ("AnimaXView", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        try {
            super.setBackgroundDrawable(drawable);
        } catch (UnsupportedOperationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBackgroundDrawable fail, message: ");
            sb.append(e.getMessage());
            AnimaXLog.LIZ("AnimaXView", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        try {
            super.setForeground(drawable);
        } catch (UnsupportedOperationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setForeground fail, message: ");
            sb.append(e.getMessage());
            AnimaXLog.LIZ("AnimaXView", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        if (this.k) {
            this.l = i;
            if (i == 0) {
                AnimaXLog.LIZIZ("AnimaXView", "Force visiblity to INVISIBLE due to workaround.");
                i = 4;
            }
        }
        super.setVisibility(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        LJI(z, VisibilityState.VISIBLE);
    }

    public TextureViewSurfaceTextureListenerC2349141Gqj(Context context) {
        super(context);
        this.i = 1.0f;
        this.p = true;
        this.f4926m = new AnimaXPlayer(new C2349161Gql(new C2349181Gqn(context, new BaseAbility() { // from class: X.1GZm
        })));
        LIZJ();
    }

    private void setNeedAlphaWorkaround(boolean z) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNeedAlphaWorkaround with ");
        sb.append(z);
        AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
        String str = C1783350wOo.LIZ;
        int i = Build.VERSION.SDK_INT;
        if (i <= 28) {
            if (i == 28) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!(z2 & (!C1783350wOo.LIZLLL))) {
                this.j = z;
                if (z) {
                    super.setAlpha(0.0f);
                    return;
                } else {
                    super.setAlpha(this.i);
                    return;
                }
            }
        }
        AnimaXLog.LIZIZ("AnimaXView", "current device no need to setNeedAlphaWorkaround");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o && motionEvent.getAction() == 0) {
            this.f4926m.LJIIJJI(motionEvent.getX(), motionEvent.getY());
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        boolean z;
        float alpha = getAlpha();
        this.i = f;
        if (!this.j) {
            super.setAlpha(f);
        }
        boolean z2 = true;
        if (alpha > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (f <= 0.0f) {
            z2 = false;
        }
        if (z != z2) {
            LJI(z2, VisibilityState.OPACITY);
        }
    }

    public TextureViewSurfaceTextureListenerC2349141Gqj(C2349161Gql c2349161Gql) {
        super(c2349161Gql.LIZIZ);
        this.d = false;
        this.f = false;
        this.i = 1.0f;
        this.k = false;
        this.l = 0;
        this.o = false;
        this.p = true;
        this.f4926m = new AnimaXPlayer(c2349161Gql);
        LIZJ();
    }

    public final void LIZIZ(Context context) {
        if (context.getTheme() == null) {
            AnimaXLog.LIZ("AnimaXView", "initAttributes fail, context's theme is null.");
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040131, R.attr.__res_0x7f040132, R.attr.__res_0x7f040133, R.attr.__res_0x7f040134});
        String string = typedArrayObtainStyledAttributes.getString(0);
        if (string != null) {
            this.f4926m.LJJIJIIJI(string);
        }
        this.f4926m.LJIJ(typedArrayObtainStyledAttributes.getBoolean(1, true));
        this.f4926m.LJJIII(typedArrayObtainStyledAttributes.getBoolean(2, false));
        String string2 = typedArrayObtainStyledAttributes.getString(3);
        if (string2 != null) {
            this.f4926m.LJJIIZ(C2268391Djm.LIZ(string2));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceTextureDestroyed: ");
        sb.append(surfaceTexture);
        sb.append(", mHasDestroyed: ");
        sb.append(this.d);
        AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
        if (C1783350wOo.LIZJ && !this.d) {
            AnimaXLog.LIZIZ("AnimaXView", "needTextureDestroyWorkaround, try to postAtFrontOnUI.");
            this.l = getVisibility();
            this.k = true;
            setVisibility(4);
            AnimaXPlayer animaXPlayer = this.f4926m;
            Runnable runnable = new Runnable() { // from class: X.1Bft
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Try to updateSurfaceTexture, mHasDestroyed: ");
                    sb2.append(this.a.d);
                    AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb2));
                    TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.a;
                    if (!textureViewSurfaceTextureListenerC2349141Gqj.d) {
                        textureViewSurfaceTextureListenerC2349141Gqj.k = false;
                        textureViewSurfaceTextureListenerC2349141Gqj.setVisibility(textureViewSurfaceTextureListenerC2349141Gqj.l);
                        this.a.LJFF();
                    }
                }
            };
            BaseAbility baseAbility = animaXPlayer.LIZIZ;
            Message messageObtain = Message.obtain(baseAbility.LIZ, runnable);
            messageObtain.setAsynchronous(true);
            AsyncStackHandler.sendMessageAtFrontOfQueue(baseAbility.LIZ, messageObtain);
        }
        AnimaXPlayer animaXPlayer2 = this.f4926m;
        if (C1783350wOo.LIZJ(C1783350wOo.LIZ("ANIMAX_NOT_FLUSH_AFTER_SURFACE_DESTROY", animaXPlayer2.LIZIZ))) {
            animaXPlayer2.LJJIJL(true, C1783350wOo.LIZJ(C1783350wOo.LIZ("ANIMAX_SYNC_SURFACE_DESTROY", animaXPlayer2.LIZIZ)));
            return false;
        }
        return false;
    }

    public final void LJI(boolean z, VisibilityState visibilityState) {
        if (z) {
            this.f4926m.LJIIIIZZ(visibilityState);
        } else {
            this.f4926m.LJII(visibilityState);
        }
    }

    public final void LIZLLL(int i, int i2) {
        boolean z;
        if (i > 0 && i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        LJI(z, VisibilityState.SIZE);
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Skip invalid size: ");
            sb.append(i);
            sb.append(" / ");
            sb.append(i2);
            AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
            return;
        }
        if (this.e != null && Math.abs(this.b - i) <= 1 && Math.abs(this.c - i2) <= 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Skip same size: ");
            sb2.append(i);
            sb2.append(" / ");
            sb2.append(i2);
            AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb2));
            return;
        }
        this.b = i;
        this.c = i2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Update size success: ");
        sb3.append(i);
        sb3.append(" / ");
        sb3.append(i2);
        AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb3));
        AnimaXSurfaceDrawable animaXSurfaceDrawable = this.e;
        if (animaXSurfaceDrawable == null) {
            FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture = this.a;
            AnimaXSurfaceDrawable animaXSurfaceDrawable2 = new AnimaXSurfaceDrawable(firstFrameAwareSurfaceTexture.f, firstFrameAwareSurfaceTexture, i, i2);
            this.e = animaXSurfaceDrawable2;
            this.f4926m.LJIIJ(animaXSurfaceDrawable2);
            return;
        }
        animaXSurfaceDrawable.LIZLLL = i;
        animaXSurfaceDrawable.LJ = i2;
        this.f4926m.LJIIIZ(animaXSurfaceDrawable);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.d) {
            AnimaXLog.LIZIZ("AnimaXView", "onSurfaceTextureSizeChanged failed as view is destroyed.");
        } else {
            LIZLLL(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.d) {
            AnimaXLog.LIZIZ("AnimaXView", "onSurfaceTextureAvailable failed as view is destroyed.");
            return;
        }
        AnimaXPlayer animaXPlayer = this.f4926m;
        if (C1783350wOo.LIZJ(C1783350wOo.LIZ("ANIMAX_NOT_FLUSH_AFTER_SURFACE_DESTROY", animaXPlayer.LIZIZ))) {
            animaXPlayer.LJJIJL(false, false);
        }
        LJFF();
        LIZLLL(i, i2);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        try {
            super.onSizeChanged(i, i2, i3, i4);
        } catch (NullPointerException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            AnimaXLog.LIZ("AnimaXView", "onSizeChanged before added to view tree, may produce npe on some devices");
        }
    }
}
