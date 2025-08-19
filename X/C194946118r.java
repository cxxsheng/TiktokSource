package X;

import Y.ACListenerS16S0200000_2;
import android.R;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Use DuxPopupNotice instead.", replaceWith = @ReplaceWith(expression = "DuxPopupNotice", imports = {"com.bytedance.dux.popupNotice.DuxPopupNotice"}))
/* renamed from: X.118r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194946118r {
    public final C194945118q LIZ;
    public final PopupWindow LIZIZ;
    public final View LIZJ;

    public final void LIZ() {
        if (!this.LIZIZ.isShowing()) {
            return;
        }
        InterfaceC194947118s interfaceC194947118s = this.LIZ.LJIJ;
        if (interfaceC194947118s != null) {
            interfaceC194947118s.LIZJ(this);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.int107", "hi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        InterfaceC194947118s interfaceC194947118s2 = this.LIZ.LJIJ;
        if (interfaceC194947118s2 != null) {
            interfaceC194947118s2.LIZ(this);
        }
    }

    public final void LIZIZ() {
        View viewFindViewById;
        TextView textView;
        final long jPow;
        if (!this.LIZIZ.isShowing()) {
            C194945118q c194945118q = this.LIZ;
            if (c194945118q.LJIIZILJ > 0) {
                InterfaceC194947118s interfaceC194947118s = c194945118q.LJIJ;
                if (interfaceC194947118s != null) {
                    interfaceC194947118s.LIZLLL(this);
                }
                if (this.LIZ.LJIIZILJ != Long.MAX_VALUE) {
                    final long j = this.LIZ.LJIIZILJ;
                    if (j / 10 == 0) {
                        jPow = 1;
                    } else {
                        jPow = (long) Math.pow(10.0d, ((int) Math.log10(j)) - 1);
                    }
                    CountDownTimer countDownTimer = new CountDownTimer(j, jPow) { // from class: X.1191
                        public AsyncContext _async_context;

                        @Override // android.os.CountDownTimer
                        public final void onTick(long j2) {
                        }

                        @Override // android.os.CountDownTimer
                        public final void onFinish() {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                this.LIZ.LIZ();
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }
                    };
                    CallbackContextCarrier.captureAndSet(countDownTimer);
                    countDownTimer.start();
                }
                C194945118q c194945118q2 = this.LIZ;
                View view = c194945118q2.LJIIL;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this.LIZIZ, view, c194945118q2.LJIILL, (-Math.abs(c194945118q2.LJIILLIIL)) - this.LIZ.LJIJJ, 81);
                } else {
                    View view2 = c194945118q2.LJIILIIL;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.LIZIZ, view2, c194945118q2.LJIILJJIL, c194945118q2.LJIILL, c194945118q2.LJIILLIIL);
                    } else {
                        Activity activity = c194945118q2.LIZ;
                        if ((activity instanceof Activity) && activity != null && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                            PopupWindow popupWindow = this.LIZIZ;
                            C194945118q c194945118q3 = this.LIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, viewFindViewById, c194945118q3.LJIILJJIL, c194945118q3.LJIILL, c194945118q3.LJIILLIIL);
                        } else {
                            CrashlyticsWrapper.log(6, "InteractivePopView", "both anchorView and parentView are null");
                        }
                    }
                }
                if (this.LIZ.LJJI && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, com.ss.android.ugc.aweme.R.id.tv_left)) != null) {
                    textView.requestFocus();
                    textView.sendAccessibilityEvent(8);
                    CharSequence text = textView.getText();
                    if (text != null && text.length() != 0) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            textView.setAccessibilityPaneTitle(textView.getText());
                        } else {
                            textView.announceForAccessibility(textView.getText());
                        }
                    }
                }
                InterfaceC194947118s interfaceC194947118s2 = this.LIZ.LJIJ;
                if (interfaceC194947118s2 != null) {
                    interfaceC194947118s2.LIZIZ(this);
                }
            }
        }
    }

    public C194946118r(C194945118q builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        View viewInflate = LayoutInflater.from(builder.LIZ).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d4404, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZJ = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.ubi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Drawable drawable = builder.LIZIZ;
            if (drawable != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawable);
            }
            Function1<? super View, Unit> function1 = builder.LIZJ;
            if (function1 != null) {
                function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.tv_left);
        if (textView != null) {
            Function1<? super TextView, Unit> function12 = builder.LJFF;
            if (function12 != null) {
                function12.invoke(textView);
            }
            String str = builder.LJ;
            if (str != null) {
                textView.setText(str);
            }
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.tv_right);
        if (textView2 != null) {
            Function1<? super TextView, Unit> function13 = builder.LJIIIZ;
            if (function13 != null) {
                function13.invoke(textView2);
            }
            String str2 = builder.LJIIIIZZ;
            if (str2 != null) {
                textView2.setText(str2);
            }
            Function1<? super C194946118r, Unit> function14 = builder.LJIIJJI;
            if (function14 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(function14, this, 206));
            }
            CharSequence text = textView2.getText();
            if (text != null && text.length() != 0) {
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.m8c);
        if (imageView != null) {
            Function1<? super ImageView, Unit> function15 = builder.LJI;
            if (function15 != null) {
                function15.invoke(imageView);
            }
            Drawable drawable2 = builder.LIZLLL;
            if (drawable2 != null) {
                imageView.setImageDrawable(drawable2);
            }
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.nf__res_0x7f0a5a76);
        if (imageView2 != null) {
            Function1<? super ImageView, Unit> function16 = builder.LJIIJ;
            if (function16 != null) {
                function16.invoke(imageView2);
            }
            Drawable drawable3 = builder.LJII;
            if (drawable3 != null) {
                imageView2.setImageDrawable(drawable3);
            }
            Function1<? super C194946118r, Unit> function17 = builder.LJIIJJI;
            if (function17 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(function17, this, 207));
            }
            imageView2.setVisibility(imageView2.getDrawable() != null ? 0 : 8);
        }
        PopupWindow popupWindow = new PopupWindow(viewInflate, builder.LJIJI, builder.LJIJJ, true);
        this.LIZIZ = popupWindow;
        popupWindow.setOutsideTouchable(builder.LJIL);
        popupWindow.setFocusable(builder.LJIJJLI);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        Integer num = builder.LJJ;
        if (num != null) {
            popupWindow.setAnimationStyle(num.intValue());
        }
    }
}
