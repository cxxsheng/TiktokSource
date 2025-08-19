package com.bytedance.android.live.soloktv.view;

import X.C05F3;
import X.C0XNL;
import X.C1621630sBy;
import X.C653460PdN;
import X.C653480PdP;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C660770PpA;
import X.InterfaceC660060Po1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.view.PreviewProgressView;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.view.SoloKtvTemplatePreviewView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import defpackage.v2;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SoloKtvTemplatePreviewView extends FrameLayout implements TextureView.SurfaceTextureListener {
    public final long a;
    public final TextureView b;
    public final PreviewProgressView c;
    public SurfaceTexture d;
    public final ImageView e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public final ImageView j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Long f6200m;
    public IPlayer.PlayerStatus n;
    public InterfaceC660060Po1 o;
    public final View p;
    public C660770PpA q;
    public C653900Pe5 r;
    public SoloKtvTimelineManager s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f6201t;
    public Long u;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    public final void LIZ() {
        SoloKtvTimelineManager soloKtvTimelineManager;
        if (!this.k && (soloKtvTimelineManager = this.s) != null && this.d != null && this.h > 0 && this.i > 0) {
            soloKtvTimelineManager.LIZIZ(new Surface(this.d), this.h, this.i);
            this.k = true;
        }
    }

    public final void LIZJ() {
        if (this.f6201t != null) {
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setImageDrawable(new BitmapDrawable(C1621630sBy.LJIJI(), this.f6201t));
            }
            if (!this.g) {
                UIUtils.setViewVisibility(this.j, 0);
                UIUtils.setViewVisibility(this.p, 0);
                return;
            }
            return;
        }
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        UIUtils.setViewVisibility(this.j, 8);
        UIUtils.setViewVisibility(this.p, 8);
    }

    public final long getCurrentSingDuration() {
        C653890Pe4 c653890Pe4LIZIZ;
        C653480PdP c653480PdPLIZ;
        CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ;
        C653460PdN c653460PdN;
        C653890Pe4 c653890Pe4LIZIZ2;
        SegmentSelectResult segmentSelectResultLJII;
        C653900Pe5 c653900Pe5 = this.r;
        if (c653900Pe5 != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null && (c653480PdPLIZ = c653890Pe4LIZIZ.LIZ()) != null && (copyOnWriteArrayListLIZIZ = c653480PdPLIZ.LIZIZ()) != null && (c653460PdN = (C653460PdN) CollectionsKt___CollectionsKt.lastOrNull((List) copyOnWriteArrayListLIZIZ)) != null) {
            long jLIZIZ = c653460PdN.LIZIZ() + c653460PdN.LJFF();
            C653900Pe5 c653900Pe52 = this.r;
            if (c653900Pe52 != null && (c653890Pe4LIZIZ2 = c653900Pe52.LIZIZ()) != null && (segmentSelectResultLJII = c653890Pe4LIZIZ2.LJII()) != null) {
                return jLIZIZ - segmentSelectResultLJII.LIZLLL();
            }
            return jLIZIZ;
        }
        return 0L;
    }

    public final void LIZIZ() {
        SoloKtvTimelineManager soloKtvTimelineManager;
        IPlayer iPlayer;
        Long l;
        SoloKtvTimelineManager soloKtvTimelineManager2 = this.s;
        if (soloKtvTimelineManager2 != null) {
            soloKtvTimelineManager2.LJIIIZ();
        }
        if (this.n != IPlayer.PlayerStatus.FINISHED && (l = this.f6200m) != null) {
            long jLongValue = l.longValue();
            long currentSingDuration = getCurrentSingDuration();
            if (jLongValue > 0 && currentSingDuration > 0) {
                float f = jLongValue / currentSingDuration;
                if (this.s != null) {
                    this.u = Long.valueOf((long) (r0.LJI() * f));
                    SoloKtvTimelineManager soloKtvTimelineManager3 = this.s;
                    if (soloKtvTimelineManager3 != null) {
                        soloKtvTimelineManager3.LJIIIIZZ(f);
                    }
                }
            }
        }
        IPlayer.PlayerStatus playerStatus = this.n;
        if (playerStatus != IPlayer.PlayerStatus.PLAYING && playerStatus != null && (soloKtvTimelineManager = this.s) != null && (iPlayer = soloKtvTimelineManager.LJIIIZ) != null) {
            iPlayer.pause();
        }
    }

    public void setPlayCallback(InterfaceC660060Po1 playCallback) {
        Intrinsics.checkNotNullParameter(playCallback, "playCallback");
        this.o = playCallback;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.d = surface;
        return false;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.SoloKtvTemplatePreviewView", "com_bytedance_android_live_soloktv_view_SoloKtvTemplatePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloKtvTemplatePreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1000L;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4172, this);
        this.c = (PreviewProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uj7);
        TextureView textureView = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xz0);
        this.b = textureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(this);
        }
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uk0);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fca);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mask_view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 366)));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.07sc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                SoloKtvTemplatePreviewView soloKtvTemplatePreviewView = this.a;
                ViewGroup.LayoutParams layoutParams = soloKtvTemplatePreviewView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = width;
                    layoutParams.height = height;
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(soloKtvTemplatePreviewView, layoutParams);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // android.view.TextureView.SurfaceTextureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r3, int r4, int r5) {
        /*
            r2 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.h = r4
            r2.i = r5
            android.graphics.SurfaceTexture r1 = r2.d
            if (r1 == 0) goto L18
            android.view.TextureView r0 = r2.b
            if (r0 == 0) goto L18
            r0.setSurfaceTexture(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L1a
        L18:
            r2.d = r3
        L1a:
            r2.LIZ()
            boolean r0 = r2.l
            if (r0 == 0) goto L28
            boolean r0 = r2.g
            if (r0 == 0) goto L28
            r2.LIZIZ()
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.view.SoloKtvTemplatePreviewView.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
    }
}
