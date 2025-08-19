package X;

import Y.ACallableS112S0200000_16;
import Y.AContinuationS302S0200000_16;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.panel.extrainfo.StickerInfoHandlerPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0RYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC702000RYt implements View.OnClickListener, InterfaceC699420ROv {
    public final boolean a;
    public final boolean b;
    public final Function2<String, String, InterfaceC702020RYv> c;
    public final boolean d;
    public final Function0<Drawable> e;
    public final Function1<Boolean, Unit> f;
    public LinearLayout g;
    public SimpleDraweeView h;
    public TextView i;
    public TextView j;
    public final HashMap<String, InterfaceC702020RYv> k;
    public Effect l;

    /* renamed from: m, reason: collision with root package name */
    public SimpleDraweeView f2080m;
    public StyleTextView n;
    public LinearLayout o;

    @Override // X.InterfaceC699420ROv
    public final StickerInfoHandlerPriority priority() {
        return StickerInfoHandlerPriority.DesignerInfoHandlerPriority;
    }

    @Override // X.InterfaceC699420ROv
    public final void LIZJ() {
        this.l = null;
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        Function1<Boolean, Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC702000RYt.class.getName());
            LIZLLL(this, view);
        }
    }

    @Override // X.InterfaceC699420ROv
    public final boolean LIZIZ(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        List listAsList = Arrays.asList(1, 6, 101, 102);
        if (effect != null && !TextUtils.isEmpty(effect.getDesignerId()) && listAsList.contains(Integer.valueOf(effect.getSource()))) {
            this.l = effect;
            Task.callInBackground(new ACallableS112S0200000_16(effect, this, 11)).continueWith(new AContinuationS302S0200000_16(this, effect, 3), Task.UI_THREAD_EXECUTOR);
            return true;
        }
        LIZJ();
        return false;
    }

    @Override // X.InterfaceC699420ROv
    public final void LIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        final Context context = stickerView.getContext();
        if (context == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.oh_);
        this.o = linearLayout;
        if (this.b) {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            this.f2080m = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.y4k);
            this.n = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.y4x);
        } else if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.ohy);
        if (linearLayout2 != null) {
            C05U6.LIZ(linearLayout2);
            this.g = linearLayout2;
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.oh1);
            Intrinsics.checkNotNull(simpleDraweeView);
            Drawable drawableInvoke = this.e.invoke();
            if (drawableInvoke != null) {
                simpleDraweeView.getHierarchy().setPlaceholderImage(drawableInvoke, ScalingUtils.ScaleType.CENTER_CROP);
            }
            this.h = simpleDraweeView;
            this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.oh2);
            this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.oh0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this);
            TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0RYu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    int measuredWidth;
                    ViewGroup.LayoutParams layoutParams;
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                    TextView textView = this.a.j;
                    if (textView != null) {
                        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    SimpleDraweeView simpleDraweeView2 = this.a.h;
                    if (simpleDraweeView2 != null && (layoutParams = simpleDraweeView2.getLayoutParams()) != null) {
                        i = layoutParams.width;
                    } else {
                        i = -1;
                    }
                    TextView textView2 = this.a.j;
                    if (textView2 != null) {
                        measuredWidth = textView2.getMeasuredWidth();
                    } else {
                        measuredWidth = -1;
                    }
                    if (i != -1 && measuredWidth != -1) {
                        int iLJIIIZ = (int) (((C706770RhA.LJIIIZ(context) - i) - measuredWidth) - UIUtils.dip2Px(context, 106.0f));
                        TextView textView3 = this.a.i;
                        if (textView3 != null) {
                            textView3.setMaxWidth(iLJIIIZ);
                        }
                    }
                }
            });
        }
    }

    public static void LIZLLL(ViewOnClickListenerC702000RYt viewOnClickListenerC702000RYt, View v) {
        viewOnClickListenerC702000RYt.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC702000RYt.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.extrainfo.DesignerInfoHandler", "com_ss_android_ugc_aweme_sticker_panel_extrainfo_DesignerInfoHandler_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC702000RYt(Function2 queryUser, Function0 defaultAvatarDrawableSupplier, Function1 function1) {
        Intrinsics.checkNotNullParameter(queryUser, "queryUser");
        Intrinsics.checkNotNullParameter(defaultAvatarDrawableSupplier, "defaultAvatarDrawableSupplier");
        this.a = false;
        this.b = false;
        this.c = queryUser;
        this.d = true;
        this.e = defaultAvatarDrawableSupplier;
        this.f = function1;
        this.k = new HashMap<>();
    }
}
