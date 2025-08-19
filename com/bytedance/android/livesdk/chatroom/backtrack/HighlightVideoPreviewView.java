package com.bytedance.android.livesdk.chatroom.backtrack;

import X.C0XNL;
import X.C2269801Dm3;
import X.C2294351EkY;
import X.RunnableC2294311EkU;
import X.TextureViewSurfaceTextureListenerC2294301EkT;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.RectF;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.backtrack.HighlightVideoPreviewView;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;

/* loaded from: classes46.dex */
public class HighlightVideoPreviewView extends RelativeLayout {
    public static final /* synthetic */ int v = 0;
    public TextureView a;
    public View b;
    public TextView c;
    public TextView d;
    public TextView e;
    public SeekBar f;
    public MediaPlayer g;
    public float h;
    public float i;
    public final boolean j;
    public final boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6254m;
    public int n;
    public C2294351EkY o;
    public final boolean p;
    public final boolean q;
    public final WeakHandler r;
    public final RunnableC2294311EkU s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6255t;
    public boolean u;

    public final void LIZIZ() {
        if (!this.g.isPlaying()) {
            return;
        }
        this.g.pause();
        this.b.setVisibility(0);
    }

    public final void LIZJ() {
        this.g.start();
        this.b.setVisibility(8);
        QmiHandler.removeCallbacks2(this.r, this.s);
        this.r.post(this.s);
    }

    public final void LIZLLL() {
        int iRound = Math.round(this.n * ((this.f.getProgress() * 1.0f) / 100.0f));
        this.g.seekTo(iRound);
        LIZ(iRound);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.g.release();
            this.g = null;
        }
        QmiHandler.removeCallbacks2(this.r, this.s);
    }

    public void setPreviewData(C2269801Dm3 c2269801Dm3) {
        this.o = new C2294351EkY(c2269801Dm3.LIZJ);
        this.d.setText(c2269801Dm3.LIZ);
        this.e.setText(c2269801Dm3.LIZIZ);
    }

    public final void LIZ(int i) {
        String strLIZ = TimeUtil.LIZ(i / 1000);
        String strLIZ2 = TimeUtil.LIZ(this.n / 1000);
        TextView textView = this.c;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("/");
            sb.append(strLIZ2);
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (!this.j) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.f, iArr);
            if (new RectF(iArr[0], iArr[1] - 20, r2 + r8.getWidth(), iArr[1] + r8.getHeight() + 20).contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            } else {
                this.u = false;
                float y = motionEvent.getY() - this.h;
                float x = motionEvent.getX() - this.i;
                this.i = motionEvent.getX();
                this.h = motionEvent.getY();
                float fAbs = Math.abs(x);
                float fAbs2 = Math.abs(y);
                if (fAbs > fAbs2 && fAbs - fAbs2 >= 20.0f) {
                    this.u = this.g.isPlaying();
                    LIZIZ();
                    this.l = this.f.getProgress();
                    zOnInterceptTouchEvent = true;
                } else {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.HighlightVideoPreviewView", "com_bytedance_android_livesdk_chatroom_backtrack_HighlightVideoPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (!this.j) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            int action = motionEvent.getAction();
            if (action != 1) {
                if (action == 2) {
                    int width = getWidth();
                    float x = motionEvent.getX() - this.i;
                    this.i = motionEvent.getX();
                    this.h = motionEvent.getY();
                    float f = (x / width) * 100.0f;
                    this.f.setProgress(Math.round(r1.getProgress() + f));
                }
            } else {
                this.i = 0.0f;
                this.h = 0.0f;
                if (this.f.getProgress() == this.l) {
                    performClick();
                } else {
                    LIZLLL();
                    if (this.u) {
                        LIZJ();
                    }
                }
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.HighlightVideoPreviewView", "com_bytedance_android_livesdk_chatroom_backtrack_HighlightVideoPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EkU] */
    public HighlightVideoPreviewView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.j = true;
        this.k = true;
        this.p = true;
        this.q = true;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.1EkZ
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "HighlightVideoPreviewView_<init>_mHandler");
        this.r = weakHandler;
        this.s = new Runnable() { // from class: X.1EkU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MediaPlayer mediaPlayer = this.a.g;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    HighlightVideoPreviewView highlightVideoPreviewView = this.a;
                    highlightVideoPreviewView.LIZ(highlightVideoPreviewView.g.getCurrentPosition());
                    this.a.f.setProgress(Math.round(((r0.g.getCurrentPosition() * 1.0f) / this.a.n) * 100.0f));
                    this.a.r.postDelayed(this, 1000L);
                }
            }
        };
        this.f6255t = 1;
        this.u = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4248, this, true);
        this.a = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4aw_res_0x7f0ac4cc);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4hf_res_0x7f0ac5d6);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4j__res_0x7f0ac645);
        this.f = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tay);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uja);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uk4);
        this.f.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WEX
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.a.LIZIZ();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                this.a.LIZLLL();
                this.a.LIZJ();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS57S0100000_20(this, 212));
        this.a.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC2294301EkT(this));
    }
}
