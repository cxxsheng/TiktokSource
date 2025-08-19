package X;

import Y.ATListenerS646S0100000_41;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.150n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204926150n extends FrameLayout {
    public static final Application u;
    public int a;
    public int b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public Context h;
    public C204928150p i;
    public RelativeLayout j;
    public TextView k;
    public GradientDrawable l;

    /* renamed from: m, reason: collision with root package name */
    public final long f4160m;
    public boolean n;
    public final TransmitHandler o;
    public final RunnableC204927150o p;
    public final float[] q;
    public final float[] r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f4161t;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LuckyDogLogger.i("SideBarView", "onDetachedFromWindow hide bar");
        C204924150l.c.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Application application;
        Application application2 = null;
        try {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.AppGlobals").getMethod("getInitialApplication", new Class[0]), null, new Object[0]);
                if (!(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Application)) {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                }
                application = (Application) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                if (application == null) {
                    try {
                        "Static initialization of Applications must be on main thread.".toString();
                        throw new IllegalStateException("Static initialization of Applications must be on main thread.");
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.fee2.si.SideBarView", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                        LuckyDogLogger.e("SideBarView", "err = " + e);
                        try {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, new Object[0]);
                            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 instanceof Application) {
                                application2 = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                            }
                            application = application2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.wi.fee2.si.SideBarView", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                            LuckyDogLogger.e("SideBarView", "err = " + e);
                        }
                        u = application;
                    }
                }
            } catch (Throwable th) {
                th = th;
                application2 = application;
                u = application2;
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            application = null;
        } catch (Throwable th2) {
            th = th2;
            u = application2;
            throw th;
        }
        u = application;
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.fee2.si.SideBarView", "com_bytedance_ug_sdk_luckydog_window_feedback_sidebar_SideBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setRadius(int i) {
        if (this.g == i) {
            return;
        }
        this.g = i;
        GradientDrawable gradientDrawable = this.l;
        if (gradientDrawable != null) {
            gradientDrawable.setGradientType(0);
            if (this.g == 2) {
                GradientDrawable gradientDrawable2 = this.l;
                if (gradientDrawable2 == null) {
                    Intrinsics.throwNpe();
                }
                gradientDrawable2.setCornerRadii(this.q);
            } else {
                GradientDrawable gradientDrawable3 = this.l;
                if (gradientDrawable3 == null) {
                    Intrinsics.throwNpe();
                }
                gradientDrawable3.setCornerRadii(this.r);
            }
        }
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout == null) {
            Intrinsics.throwNpe();
        }
        relativeLayout.setBackground(this.l);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRadius changeFlage =  ");
        sb.append(this.g);
        LuckyDogLogger.i("SideBarView", StringBuilderCache.release(sb));
    }

    public final void LIZ(MotionEvent motionEvent) {
        float f = 2.0f;
        float width = (this.a - getWidth()) - 2.0f;
        float height = (this.b - (getHeight() * 3)) - 10.0f;
        float fLIZ = C204929150q.LIZ() + 10.0f;
        float rawX = (this.s + motionEvent.getRawX()) - this.e;
        if (rawX >= 2.0f) {
            f = rawX;
        }
        if (f <= width) {
            width = f;
        }
        setX(width);
        float rawY = (this.f4161t + motionEvent.getRawY()) - this.f;
        if (rawY >= fLIZ) {
            fLIZ = rawY;
        }
        if (fLIZ <= height) {
            height = fLIZ;
        }
        setY(height);
        float rawX2 = (motionEvent.getRawX() - motionEvent.getX()) - this.d;
        float f2 = 0;
        if (rawX2 > f2 && motionEvent.getRawX() > this.c) {
            this.d = motionEvent.getRawX() - motionEvent.getX();
            setRadius(1);
            LuckyDogLogger.d("SideBarView", "move to right");
        }
        if (rawX2 < f2 && motionEvent.getRawX() < this.c) {
            this.d = motionEvent.getRawX() - motionEvent.getX();
            setRadius(2);
            LuckyDogLogger.d("SideBarView", "move to left");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.150o] */
    public C204926150n(Context context, C204928150p c204928150p) {
        List listSplit$default;
        super(context);
        this.f4160m = PageSessionHandleDelay.DEFAULT;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SideBarView_<init>_mHandler");
        this.o = transmitHandler;
        this.p = new Runnable() { // from class: X.150o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C204926150n c204926150n = this.a;
                c204926150n.n = true;
                TextView textView = c204926150n.k;
                if (textView == null) {
                    Intrinsics.throwNpe();
                }
                Context context2 = c204926150n.h;
                if (context2 == null) {
                    Intrinsics.throwNpe();
                }
                textView.setText(context2.getResources().getString(R.string.__res_0x7f11560f));
            }
        };
        this.q = new float[]{30.0f, 30.0f, 300.0f, 300.0f, 300.0f, 300.0f, 30.0f, 30.0f};
        this.r = new float[]{300.0f, 300.0f, 30.0f, 30.0f, 30.0f, 30.0f, 300.0f, 300.0f};
        this.h = context;
        this.i = c204928150p;
        this.l = new GradientDrawable();
        LayoutInflater.from(this.h).inflate(R.layout.__res_0x7f0d3501, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ya2);
        this.k = (TextView) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById : null);
        C204928150p c204928150p2 = this.i;
        if (c204928150p2 == null) {
            Intrinsics.throwNpe();
        }
        if (TextUtils.isEmpty(c204928150p2.LJFF())) {
            TextView textView = this.k;
            if (textView != null) {
                Context context2 = this.h;
                if (context2 == null) {
                    Intrinsics.throwNpe();
                }
                textView.setText(context2.getResources().getString(R.string.__res_0x7f11560e));
            }
        } else {
            TextView textView2 = this.k;
            if (textView2 != null) {
                C204928150p c204928150p3 = this.i;
                if (c204928150p3 == null) {
                    Intrinsics.throwNpe();
                }
                textView2.setText(c204928150p3.LJFF());
            }
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            C204928150p c204928150p4 = this.i;
            if (c204928150p4 == null) {
                Intrinsics.throwNpe();
            }
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c204928150p4.LJI()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ya1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            this.j = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            C204928150p c204928150p5 = this.i;
            if (c204928150p5 == null) {
                Intrinsics.throwNpe();
            }
            if (c204928150p5.LIZ() != null) {
                C204928150p c204928150p6 = this.i;
                if (c204928150p6 == null) {
                    Intrinsics.throwNpe();
                }
                List<String> listLIZ = c204928150p6.LIZ();
                try {
                    int[] iArr = new int[2];
                    iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(listLIZ != null ? listLIZ.get(0) : null);
                    if (listLIZ != null) {
                        if (listLIZ.size() > 1) {
                            iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(listLIZ.get(1));
                        } else {
                            iArr[1] = iArr[0];
                        }
                    }
                    GradientDrawable gradientDrawable = this.l;
                    if (gradientDrawable != null) {
                        gradientDrawable.setShape(0);
                        GradientDrawable gradientDrawable2 = this.l;
                        if (gradientDrawable2 == null) {
                            Intrinsics.throwNpe();
                        }
                        gradientDrawable2.setGradientType(0);
                        GradientDrawable gradientDrawable3 = this.l;
                        if (gradientDrawable3 == null) {
                            Intrinsics.throwNpe();
                        }
                        gradientDrawable3.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                        GradientDrawable gradientDrawable4 = this.l;
                        if (gradientDrawable4 == null) {
                            Intrinsics.throwNpe();
                        }
                        gradientDrawable4.setColors(iArr);
                    }
                    RelativeLayout relativeLayout = this.j;
                    if (relativeLayout == null) {
                        Intrinsics.throwNpe();
                    }
                    relativeLayout.setBackground(this.l);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.fee2.si.SideBarView", "sebgcol", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("SideBarView", "setGradientBgDrawable(), ${exception.message}");
                }
            }
            C204928150p c204928150p7 = this.i;
            if (c204928150p7 == null) {
                Intrinsics.throwNpe();
            }
            String strLIZLLL = c204928150p7.LIZLLL();
            if (strLIZLLL != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZLLL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                Object[] array = listSplit$default.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    if (strArr != null && strArr.length == 4 && Integer.parseInt(strArr[3]) == -1 && Integer.parseInt(strArr[1]) != -1) {
                        setRadius(1);
                    } else {
                        setRadius(2);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } else {
                setRadius(2);
            }
            RelativeLayout relativeLayout2 = this.j;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(relativeLayout2, new ATListenerS646S0100000_41(this, 1));
            }
            if (!this.n) {
                QmiHandler.removeCallbacks2(this.o, this.p);
                this.o.postDelayed(this.p, this.f4160m);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout");
    }
}
