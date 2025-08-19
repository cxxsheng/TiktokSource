package X;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139170fdo {
    public ToastStyle LIZ = ToastStyle.ToastNormal;
    public CharSequence LIZIZ = "";
    public CharSequence LIZJ = "";
    public int LIZLLL;

    public final void LIZIZ(ToastStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = style;
    }

    public final void LIZJ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZ(context);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PolarisToast_showToast");
        transmitHandler.post(new Runnable() { // from class: X.0fdq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.LIZ(context);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Context context) {
        Context currentActivity;
        InterfaceC1139160fdn interfaceC1139160fdn;
        if (context instanceof Activity) {
            currentActivity = (Activity) context;
        } else {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity == 0) {
            return;
        }
        try {
            int i = C1139180fdp.LIZ[this.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            final int i2 = R.drawable.__res_0x7f0823a1;
                            interfaceC1139160fdn = new InterfaceC1139160fdn(i2) { // from class: X.0fdg
                                public final int LIZ;

                                {
                                    this.LIZ = i2;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
                                /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
                                /* JADX WARN: Removed duplicated region for block: B:42:0x00da  */
                                /* JADX WARN: Removed duplicated region for block: B:62:0x0134  */
                                /* JADX WARN: Removed duplicated region for block: B:85:0x0197  */
                                /* JADX WARN: Removed duplicated region for block: B:86:0x0199  */
                                /* JADX WARN: Removed duplicated region for block: B:89:0x01a1  */
                                /* JADX WARN: Removed duplicated region for block: B:91:0x01a6  */
                                /* JADX WARN: Removed duplicated region for block: B:98:0x01bc  */
                                @Override // X.InterfaceC1139160fdn
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final android.view.View LIZ(android.content.Context r20, X.C1139170fdo r21) {
                                    /*
                                        Method dump skipped, instructions count: 455
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1139090fdg.LIZ(android.content.Context, X.0fdo):android.view.View");
                                }
                            };
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        interfaceC1139160fdn = new InterfaceC1139160fdn() { // from class: X.0fdh
                            @Override // X.InterfaceC1139160fdn
                            public final View LIZ(Context context2, C1139170fdo polarisToast) {
                                int i3;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                Intrinsics.checkNotNullParameter(context2, "context");
                                Intrinsics.checkNotNullParameter(polarisToast, "polarisToast");
                                IUgLargeFontService.LIZ.getClass();
                                IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
                                if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.largeFontEnable()) {
                                    i3 = R.layout.__res_0x7f0d14b2;
                                } else {
                                    i3 = R.layout.__res_0x7f0d14b1;
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                                View viewInflate = LayoutInflater.from(context2).inflate(i3, (ViewGroup) null);
                                if (viewInflate != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sf_res_0x7f0aae5e);
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                }
                                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                if (textView != null) {
                                    textView.setText(polarisToast.LIZIZ);
                                }
                                if (viewInflate != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0si_res_0x7f0aae61);
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                                }
                                TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                if (textView2 != null) {
                                    textView2.setText(polarisToast.LIZJ);
                                }
                                if (viewInflate != null) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0si_res_0x7f0aae61);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                                    }
                                    if (viewInflate != null) {
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sf_res_0x7f0aae5e);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
                                        }
                                        if (viewInflate != null) {
                                            viewInflate.setBackground(C1139120fdj.LIZ(context2));
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae51);
                                        }
                                    }
                                }
                                ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                if (imageView != null) {
                                    imageView.setImageResource(R.drawable.__res_0x7f0823a0);
                                }
                                return viewInflate;
                            }
                        };
                    }
                } else {
                    final int i3 = R.drawable.__res_0x7f0823a0;
                    interfaceC1139160fdn = new InterfaceC1139160fdn(i3) { // from class: X.0fdg
                        public final int LIZ;

                        {
                            this.LIZ = i3;
                        }

                        @Override // X.InterfaceC1139160fdn
                        public final View LIZ(Context v, C1139170fdo v2) {
                            /*
                                Method dump skipped, instructions count: 455
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1139090fdg.LIZ(android.content.Context, X.0fdo):android.view.View");
                        }
                    };
                }
            } else {
                interfaceC1139160fdn = new InterfaceC1139160fdn() { // from class: X.0fdi
                    @Override // X.InterfaceC1139160fdn
                    public final View LIZ(Context context2, C1139170fdo polarisToast) {
                        int i4;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(polarisToast, "polarisToast");
                        IUgLargeFontService.LIZ.getClass();
                        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
                        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.largeFontEnable()) {
                            i4 = R.layout.__res_0x7f0d14b4;
                        } else {
                            i4 = R.layout.__res_0x7f0d14b3;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        View viewInflate = LayoutInflater.from(context2).inflate(i4, (ViewGroup) null);
                        if (viewInflate != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
                        }
                        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        if (textView != null) {
                            textView.setText(polarisToast.LIZIZ);
                        }
                        if (viewInflate != null) {
                            viewInflate.setBackground(C1139120fdj.LIZ(context2));
                        }
                        return viewInflate;
                    }
                };
            }
            final PopupToast popupToast = new PopupToast(currentActivity, interfaceC1139160fdn.LIZ(context, this));
            int length_short = this.LIZLLL;
            if (length_short < 0 || length_short == 0) {
                length_short = popupToast.getLENGTH_SHORT();
            } else if (length_short == 1) {
                length_short = popupToast.LIZJ;
            }
            popupToast.showToast(0, 0, 17, length_short);
            if (currentActivity instanceof LifecycleOwner) {
                ((LifecycleOwner) currentActivity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LXy
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("popupToast dismiss due to activity destroy, ");
                        sb.append(popupToast);
                        ALog.i("PolarisToast", StringBuilderCache.release(sb));
                        popupToast.hidePopupToast();
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.toa.pol8", "act3stoa", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showToast failed, e ");
            sb.append(th);
            C779860Ubl.LIZIZ("PolarisToast", StringBuilderCache.release(sb));
        }
    }
}
