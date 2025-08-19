package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1EG0, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EG0 extends FrameLayout {
    public final Context a;
    public final C2282581EFx b;
    public final TransmitHandler c;
    public boolean d;
    public RelativeLayout e;
    public ProgressBar f;
    public TextSwitcher g;
    public TextView h;
    public RelativeLayout i;
    public ImageView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public Button f4774m;
    public final List<AnonymousClass0544> n;
    public int o;
    public int p;
    public final AnimationSet q;
    public final AnimationSet r;
    public final C1EG3 s;

    /* renamed from: t, reason: collision with root package name */
    public int f4775t;
    public boolean u;
    public final C1EG1 v;
    public long w;

    public final void LIZ(boolean z) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        if (z) {
            RelativeLayout relativeLayout3 = this.i;
            if (relativeLayout3 != null && relativeLayout3.getVisibility() == 8 && (relativeLayout2 = this.i) != null) {
                relativeLayout2.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout4 = this.i;
        if (relativeLayout4 == null || relativeLayout4.getVisibility() != 0 || (relativeLayout = this.i) == null) {
            return;
        }
        relativeLayout.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.UgPluginLoadingView", "com_ss_android_ugc_aweme_views_UgPluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLoadingProgress(int i) {
        String str;
        TextView textView;
        C2282581EFx c2282581EFx = this.b;
        if (c2282581EFx != null && (str = c2282581EFx.LJ) != null) {
            if (this.o <= i && !this.u) {
                TextView textView2 = this.h;
                if (textView2 != null) {
                    String str2 = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView2.setText(str2);
                }
                this.o = i;
            }
            if (i == 100 && (textView = this.h) != null) {
                String str3 = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView.setText(str3);
            }
        }
    }

    public final synchronized void setProgressBarPercent(int i) {
        C2282581EFx c2282581EFx;
        if (this.o <= i && !this.u && (c2282581EFx = this.b) != null) {
            if (c2282581EFx.LIZIZ) {
                if (i >= c2282581EFx.LIZJ) {
                    this.u = true;
                    this.c.postDelayed(this.v, c2282581EFx.LIZLLL);
                } else {
                    ProgressBar progressBar = this.f;
                    if (progressBar != null) {
                        progressBar.setProgress(i);
                    }
                    this.o = i;
                }
            } else {
                ProgressBar progressBar2 = this.f;
                if (progressBar2 != null) {
                    progressBar2.setProgress(i);
                }
                this.o = i;
            }
        }
        if (i == 100) {
            ProgressBar progressBar3 = this.f;
            if (progressBar3 != null) {
                progressBar3.setProgress(i);
            }
            QmiHandler.removeCallbacks2(this.c, this.v);
        }
    }

    public final void LIZIZ(boolean z) {
        int i;
        TextSwitcher textSwitcher;
        if (z) {
            RelativeLayout relativeLayout = this.e;
            if (relativeLayout != null && relativeLayout.getVisibility() == 8) {
                RelativeLayout relativeLayout2 = this.e;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
                final C2282581EFx c2282581EFx = this.b;
                if (c2282581EFx != null) {
                    if (this.d) {
                        this.d = false;
                        TextSwitcher textSwitcher2 = this.g;
                        if (textSwitcher2 != null) {
                            textSwitcher2.setFactory(new ViewSwitcher.ViewFactory() { // from class: X.1EG2
                                @Override // android.widget.ViewSwitcher.ViewFactory
                                public final View makeView() {
                                    TextView textView = new TextView(this.LIZ.a);
                                    textView.setGravity(17);
                                    float f = (float) 5.5d;
                                    textView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    Integer num = c2282581EFx.LJII;
                                    if (num != null) {
                                        Intrinsics.checkNotNull(num);
                                        textView.setTextColor(C817760Vvn.LIZIZ(num.intValue()));
                                    } else {
                                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#51200C"));
                                    }
                                    textView.setTextSize(15.0f);
                                    return textView;
                                }
                            });
                        }
                        List<String> list = c2282581EFx.LJI;
                        if (list != null && (textSwitcher = this.g) != null) {
                            textSwitcher.setText(list.get(0));
                        }
                        TextSwitcher textSwitcher3 = this.g;
                        if (textSwitcher3 != null) {
                            int height = textSwitcher3.getHeight();
                            if (height <= 0) {
                                textSwitcher3.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824));
                                height = textSwitcher3.getMeasuredHeight();
                            }
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, height, 0, 0.0f);
                            C2282581EFx c2282581EFx2 = this.b;
                            if (c2282581EFx2 != null) {
                                this.q.setDuration(c2282581EFx2.LJIIIIZZ);
                                this.r.setDuration(c2282581EFx2.LJIIIIZZ);
                            }
                            this.q.addAnimation(alphaAnimation);
                            this.q.addAnimation(translateAnimation);
                            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                            TranslateAnimation translateAnimation2 = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 0.0f, 0, -height);
                            this.r.addAnimation(alphaAnimation2);
                            this.r.addAnimation(translateAnimation2);
                        }
                        TextSwitcher textSwitcher4 = this.g;
                        if (textSwitcher4 != null) {
                            textSwitcher4.setInAnimation(this.q);
                        }
                        TextSwitcher textSwitcher5 = this.g;
                        if (textSwitcher5 != null) {
                            textSwitcher5.setOutAnimation(this.r);
                        }
                    }
                    this.c.postDelayed(this.s, c2282581EFx.LJIIIZ);
                }
            } else {
                i = 0;
                setProgressBarPercent(i);
            }
        } else {
            RelativeLayout relativeLayout3 = this.e;
            if (relativeLayout3 != null && relativeLayout3.getVisibility() == 0) {
                RelativeLayout relativeLayout4 = this.e;
                if (relativeLayout4 != null) {
                    relativeLayout4.setVisibility(8);
                }
                QmiHandler.removeCallbacks2(this.c, this.s);
            }
        }
        i = 0;
        setProgressBarPercent(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1EG3] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1EG1] */
    public C1EG0(Context mContext, C2282581EFx builder) throws Throwable {
        Button button;
        TextView textView;
        TextView textView2;
        super(mContext, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(builder, "builder");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UgPluginLoadingView_<init>_mHandler");
        this.c = transmitHandler;
        this.d = true;
        this.n = new ArrayList();
        this.q = new AnimationSet(true);
        this.r = new AnimationSet(true);
        this.s = new Runnable() { // from class: X.1EG3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1EG0 c1eg0 = this.a;
                C2282581EFx c2282581EFx = c1eg0.b;
                if (c2282581EFx != null) {
                    List<String> list = c2282581EFx.LJI;
                    if (list != null) {
                        int i = c1eg0.p + 1;
                        c1eg0.p = i;
                        int size = i % list.size();
                        c1eg0.p = size;
                        TextSwitcher textSwitcher = c1eg0.g;
                        if (textSwitcher != null) {
                            textSwitcher.setText(list.get(size));
                        }
                    }
                    c1eg0.c.postDelayed(this, c2282581EFx.LJIIIZ);
                }
            }
        };
        this.v = new Runnable() { // from class: X.1EG1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                C1EG0 c1eg0 = this.a;
                C2282581EFx c2282581EFx = c1eg0.b;
                if (c2282581EFx != null) {
                    int i = c2282581EFx.LIZJ;
                    int i2 = c1eg0.f4775t;
                    c1eg0.f4775t = i2 + 1;
                    int i3 = i + i2;
                    ProgressBar progressBar = c1eg0.f;
                    if (progressBar != null) {
                        progressBar.setProgress(i3);
                    }
                    TextView textView3 = c1eg0.h;
                    if (textView3 != null) {
                        String str2 = c2282581EFx.LJ;
                        if (str2 != null) {
                            str = String.format(str2, Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = null;
                        }
                        textView3.setText(str);
                    }
                    if (i3 == 99) {
                        QmiHandler.removeCallbacks2(c1eg0.c, c1eg0.v);
                    } else {
                        c1eg0.c.postDelayed(this, c2282581EFx.LIZLLL);
                    }
                }
            }
        };
        this.w = System.currentTimeMillis();
        this.a = mContext;
        this.b = builder;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(mContext), R.layout.__res_0x7f0d14ec, this, true);
        this.e = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wcv);
        this.f = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s9i);
        this.g = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._08m_res_0x7f0ab0ea);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2mt_res_0x7f0aba10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pxf);
        this.i = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wbu);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mx__res_0x7f0a5701);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2rr_res_0x7f0abad7);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1xb_res_0x7f0ab56e);
        this.f4774m = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bq0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hvf);
        String str = builder.LJ;
        if (str != null) {
            TextView textView3 = this.h;
            if (textView3 != null) {
                String str2 = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(builder.LIZ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView3.setText(str2);
            }
            ProgressBar progressBar = this.f;
            if (progressBar != null) {
                progressBar.setProgress(builder.LIZ);
            }
        }
        Integer num = builder.LJFF;
        if (num != null) {
            int iIntValue = num.intValue();
            TextView textView4 = this.h;
            if (textView4 != null) {
                textView4.setTextColor(C817760Vvn.LIZIZ(iIntValue));
            }
        }
        Integer num2 = builder.LJIIJ;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setBackgroundDrawable(getResources().getDrawable(iIntValue2));
            }
        }
        String str3 = builder.LJIIJJI;
        if (str3 != null && (textView2 = this.k) != null) {
            textView2.setText(str3);
        }
        Integer num3 = builder.LJIIL;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            TextView textView5 = this.k;
            if (textView5 != null) {
                textView5.setTextColor(C817760Vvn.LIZIZ(iIntValue3));
            }
        }
        String str4 = builder.LJIILIIL;
        if (str4 != null && (textView = this.l) != null) {
            textView.setText(str4);
        }
        Integer num4 = builder.LJIILJJIL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            TextView textView6 = this.l;
            if (textView6 != null) {
                textView6.setTextColor(C817760Vvn.LIZIZ(iIntValue4));
            }
        }
        String str5 = builder.LJIILL;
        if (str5 != null && (button = this.f4774m) != null) {
            button.setText(str5);
        }
        Integer num5 = builder.LJIILLIIL;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Button button2 = this.f4774m;
            if (button2 != null) {
                button2.setTextColor(C817760Vvn.LIZIZ(iIntValue5));
            }
        }
        Integer num6 = builder.LJIIZILJ;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Button button3 = this.f4774m;
            if (button3 != null) {
                button3.setBackgroundDrawable(C817760Vvn.LIZLLL(iIntValue6));
            }
        }
        Button button4 = this.f4774m;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS40S0100000_2(this, 4375));
        }
    }
}
