package com.bytedance.android.livesdk.chatroom.backtrack;

import X.C0XNL;
import X.C1621630sBy;
import X.RunnableC2294251EkO;
import X.SurfaceHolderCallbackC2294241EkN;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ViewOutlineProviderUtils;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;

/* loaded from: classes46.dex */
public class LiveVideoPreviewView extends ConstraintLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f6256t = 0;
    public SurfaceView a;
    public View b;
    public View c;
    public boolean cyclePlay;
    public View d;
    public boolean defaultShowTime;
    public ImageView e;
    public boolean enableDrag;
    public boolean enableReSet;
    public TextView f;
    public SeekBar g;
    public MediaPlayer h;
    public float i;
    public boolean isAutoPlay;
    public float j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f6257m;
    public int n;
    public Data o;
    public final WeakHandler p;
    public OnVideoPlayListener playListener;
    public View.OnClickListener proxyOnClickToPause;
    public final RunnableC2294251EkO q;
    public int r;
    public boolean s;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public void stopPlay() {
        if (this.h != null) {
            H1();
        }
    }

    public int getPosition() {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            return mediaPlayer.getCurrentPosition();
        }
        return 0;
    }

    public void release() {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.h.release();
            this.h = null;
        }
    }

    public void setFirstFrameMode() {
        this.r = 2;
        this.c.setVisibility(8);
    }

    public void setPreviewMode() {
        this.r = 1;
        this.c.setVisibility(0);
    }

    public final void H1() {
        if (!this.h.isPlaying()) {
            return;
        }
        this.h.pause();
        this.c.setVisibility(0);
    }

    public final void I1() {
        this.h.start();
        this.c.setVisibility(8);
        QmiHandler.removeCallbacks2(this.p, this.q);
        this.p.post(this.q);
    }

    public final void L1() {
        int iRound = Math.round(this.n * ((this.g.getProgress() * 1.0f) / 100.0f));
        this.h.seekTo(iRound);
        D1(iRound);
    }

    public final void E1() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4209, this, true);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4j__res_0x7f0ac646);
        this.a = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4aw_res_0x7f0ac4cc);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4hf_res_0x7f0ac5d6);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4j__res_0x7f0ac645);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iro);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.video_background);
        SeekBar seekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tay);
        this.g = seekBar;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WEW
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                this.a.H1();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                this.a.L1();
                this.a.I1();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS57S0100000_20(this, 30));
        SurfaceHolder holder = this.a.getHolder();
        SurfaceHolderCallbackC2294241EkN surfaceHolderCallbackC2294241EkN = new SurfaceHolderCallbackC2294241EkN(this);
        CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC2294241EkN);
        holder.addCallback(surfaceHolderCallbackC2294241EkN);
    }

    public void seekVideo(int i) {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(i);
        }
    }

    public void setMute(boolean z) {
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            mediaPlayer.setIsMute(z);
        }
    }

    public void setRadius(int i) {
        SurfaceView surfaceView = this.a;
        if (surfaceView != null) {
            ViewOutlineProviderUtils.roundCorner(surfaceView, i);
        }
    }

    public void setTimeVisible(int i) {
        UIUtils.setViewVisibility(this.b, i);
    }

    public void setViewBg(Drawable drawable) {
        View view = this.d;
        if (view != null) {
            view.setBackground(drawable);
        }
    }

    public void setDataSource(String str) {
        this.o = new Data(1, str);
    }

    public void enableSeekBar(boolean z) {
        if (z) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EkO] */
    public LiveVideoPreviewView(Context context) throws Throwable {
        super(context);
        this.cyclePlay = true;
        this.enableReSet = true;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.1EkS
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "LiveVideoPreviewView_<init>_mHandler");
        this.p = weakHandler;
        this.q = new Runnable() { // from class: X.1EkO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MediaPlayer mediaPlayer = this.a.h;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    LiveVideoPreviewView liveVideoPreviewView = this.a;
                    liveVideoPreviewView.D1(liveVideoPreviewView.h.getCurrentPosition());
                    this.a.g.setProgress(Math.round(((r0.h.getCurrentPosition() * 1.0f) / this.a.n) * 100.0f));
                    this.a.p.postDelayed(this, 1000L);
                }
            }
        };
        this.r = 1;
        this.s = false;
        E1();
    }

    public final void D1(int i) {
        String strLIZ = TimeUtil.LIZ(i / 1000);
        String strLIZ2 = TimeUtil.LIZ(this.n / 1000);
        TextView textView = this.f;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("/");
            sb.append(strLIZ2);
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    public void setDataSource(Data data) {
        this.o = data;
        if (data != null) {
            try {
                if (!TextUtils.isEmpty(data.LIZIZ)) {
                    Data data2 = this.o;
                    if (data2.LIZ == 1) {
                        this.h.setDataSource(getContext(), Uri.parse(this.o.LIZIZ));
                    } else {
                        this.h.setDataSource(data2.LIZIZ);
                    }
                    this.h.prepareAsync();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.liv524", "sedso", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void setFirstFrameBitmap(Bitmap bitmap) {
        this.f6257m = bitmap;
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            this.e.setImageDrawable(new BitmapDrawable(getContext().getResources(), this.f6257m));
            this.e.setVisibility(0);
        }
    }

    public void setOrientation(boolean z) {
        if (z) {
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            layoutParams.height = C1621630sBy.LIZJ(136.0f);
            layoutParams.width = C1621630sBy.LIZJ(245.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
            setPadding(0, C1621630sBy.LIZJ(30.0f), 0, C1621630sBy.LIZJ(30.0f));
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        layoutParams2.height = C1621630sBy.LIZJ(192.0f);
        layoutParams2.width = C1621630sBy.LIZJ(108.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams2);
        setPadding(0, 0, 0, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (!this.enableDrag) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.g, iArr);
            if (new RectF(iArr[0], iArr[1], r2 + r8.getWidth(), iArr[1] + r8.getHeight()).contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            } else {
                this.s = false;
                float y = motionEvent.getY() - this.i;
                float x = motionEvent.getX() - this.j;
                this.j = motionEvent.getX();
                this.i = motionEvent.getY();
                float fAbs = Math.abs(x);
                float fAbs2 = Math.abs(y);
                if (fAbs > fAbs2 && fAbs - fAbs2 >= 4.0f) {
                    this.s = this.h.isPlaying();
                    H1();
                    this.k = this.g.getProgress();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.liv524", "com_bytedance_android_livesdk_chatroom_backtrack_LiveVideoPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (!this.enableDrag) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            int action = motionEvent.getAction();
            if (action != 1) {
                if (action == 2) {
                    int width = getWidth();
                    float x = motionEvent.getX() - this.j;
                    this.j = motionEvent.getX();
                    this.i = motionEvent.getY();
                    float f = (x / width) * 100.0f;
                    this.g.setProgress(Math.round(r1.getProgress() + f));
                }
            } else if (this.g.getProgress() == this.k) {
                performClick();
            } else {
                L1();
                if (this.s) {
                    I1();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.liv524", "com_bytedance_android_livesdk_chatroom_backtrack_LiveVideoPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static class Data {
        public final int LIZ;
        public final String LIZIZ;

        public Data(int i, String str) {
            this.LIZ = i;
            this.LIZIZ = str;
        }
    }

    public void setViewSize(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
    }

    public void enableFullPlay(boolean z, View.OnClickListener onClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jni);
        if (z && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, onClickListener);
        } else {
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EkO] */
    public LiveVideoPreviewView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.cyclePlay = true;
        this.enableReSet = true;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.1EkS
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "LiveVideoPreviewView_<init>_mHandler");
        this.p = weakHandler;
        this.q = new Runnable() { // from class: X.1EkO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MediaPlayer mediaPlayer = this.a.h;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    LiveVideoPreviewView liveVideoPreviewView = this.a;
                    liveVideoPreviewView.D1(liveVideoPreviewView.h.getCurrentPosition());
                    this.a.g.setProgress(Math.round(((r0.h.getCurrentPosition() * 1.0f) / this.a.n) * 100.0f));
                    this.a.p.postDelayed(this, 1000L);
                }
            }
        };
        this.r = 1;
        this.s = false;
        E1();
    }
}
