package X;

import O.O;
import Y.ATListenerS646S0100000_41;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.INotificationCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.ResLoadManager;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationEventListener;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationModel;
import com.bytedance.ug.sdk.luckydog.window.notification.PushWindowScrollView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.153U, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C153U implements C153S {
    public final Activity LIZ;
    public final TransmitHandler LIZIZ;
    public final WindowManager LIZJ;
    public final InAppNotificationModel LIZLLL;
    public final InAppNotificationEventListener LJ;
    public boolean LJFF;
    public boolean LJI;
    public volatile boolean LJII;
    public int LJIIIIZZ;
    public final ViewGroup LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public final C153X LJIILIIL = new Runnable() { // from class: X.153X
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZJ();
        }
    };
    public final RunnableC1218080hh5 LJIILJJIL = new RunnableC1218080hh5(this);

    @Override // X.C153S
    public final void dismiss() {
        LIZLLL(this.LJIIIZ);
    }

    @Override // X.C153S
    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LIZIZ, this.LJIILJJIL);
        this.LJIILJJIL.run();
    }

    @Override // X.C153S
    public final boolean isShowing() {
        if ((!this.LJIIJ || this.LJI) && !this.LJFF) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        if (this.LJIIL) {
            LuckyDogLogger.i("InAppNotification", "clickWithAnimation, clicked is true");
            return;
        }
        this.LJIIL = true;
        this.LJIIJ = false;
        this.LIZIZ.post(new Runnable() { // from class: X.153P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z;
                C153U c153u = this.a;
                Activity activity = c153u.LIZ;
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    LuckyDogLogger.i("InAppNotification", "handClick() activity is finish; return;");
                } else {
                    InAppNotificationModel inAppNotificationModel = c153u.LIZLLL;
                    if (inAppNotificationModel != null && c153u.LJ != null) {
                        long j = inAppNotificationModel.notificationId;
                        String str = inAppNotificationModel.title;
                        String str2 = inAppNotificationModel.pushKey;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("push_id", j).put("push_name", AnonymousClass1535.LIZ(str)).put("push_key", str2);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendFakePushClickEvent", "org/json/JSONException", ProfileManager.VERSION);
                            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
                        }
                        LuckyDogAppLog.onAppLogEvent("basic_fake_push_click", jSONObject);
                        c153u.LJ.onNotificationClick(activity, c153u.LIZLLL);
                    }
                }
                try {
                    C153U c153u2 = this.a;
                    ViewGroup viewGroup = c153u2.LJIIIZ;
                    if (viewGroup != null) {
                        c153u2.LJI = true;
                        C043B.LIZLLL(c153u2.LJIIIIZZ, -viewGroup.getMeasuredHeight(), new C1218070hh4(c153u2, viewGroup), viewGroup);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.wi.no.InAppNotification$8", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("InAppNotification", O.C("clickWithAnimation: ", e2.getLocalizedMessage()), e2);
                    C153U c153u3 = this.a;
                    c153u3.LIZLLL(c153u3.LJIIIZ);
                }
            }
        });
    }

    public final synchronized void LIZJ() {
        if (!this.LJII) {
            this.LJII = true;
            if (!TextUtils.isEmpty(C204990152z.LIZLLL) && C204990152z.LIZLLL.equals("InAppNotification")) {
                C204990152z.LIZLLL = null;
            }
            C204990152z.LIZJ();
        }
    }

    public final void LJ() throws JSONException {
        boolean z;
        long j;
        Activity activity = this.LIZ;
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LuckyDogLogger.i("InAppNotification", "handClick() activity is finish; return;");
            return;
        }
        final ViewGroup viewGroup = this.LJIIIZ;
        if (viewGroup == null) {
            return;
        }
        InAppNotificationModel inAppNotificationModel = this.LIZLLL;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_subtitle);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iv_icon);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p_z_res_0x7f0a6bde);
        C1511990pL8.LIZ(textView);
        if (!TextUtils.isEmpty(inAppNotificationModel.title)) {
            textView.setText(Html.fromHtml(inAppNotificationModel.title));
        }
        if (!TextUtils.isEmpty(inAppNotificationModel.subTitle)) {
            textView2.setVisibility(0);
            textView2.setText(Html.fromHtml(inAppNotificationModel.subTitle));
        } else {
            textView2.setVisibility(8);
        }
        if (!TextUtils.isEmpty(inAppNotificationModel.iconUrl)) {
            imageView.setVisibility(0);
            Bitmap bitmapByGeckoUrl = ResLoadManager.getBitmapByGeckoUrl(inAppNotificationModel.iconUrl);
            if (bitmapByGeckoUrl != null) {
                imageView.setImageBitmap(bitmapByGeckoUrl);
            } else {
                ResLoadManager.showImageWhenUrlLoaded(imageView, inAppNotificationModel.iconUrl);
            }
        } else {
            imageView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(inAppNotificationModel.buttonText)) {
            textView3.setVisibility(0);
            textView3.setText(Html.fromHtml(inAppNotificationModel.buttonText));
            if (!TextUtils.isEmpty(inAppNotificationModel.buttonBg)) {
                try {
                    ((GradientDrawable) textView3.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(inAppNotificationModel.buttonBg));
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.no.InAppNotification", "fil1con2", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    LuckyDogLogger.e("InAppNotification", "setButtonBg illegalArgumentException:" + e, e);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new C153Z() { // from class: X.153Y
                @Override // X.C153Z
                public final void LIZ() {
                    this.b.LIZIZ();
                }
            });
        } else {
            textView3.setVisibility(8);
        }
        int i = this.LIZLLL.duration;
        if (i > 0) {
            j = i * 1000;
        } else {
            j = PageSessionHandleDelay.DEFAULT;
        }
        try {
            try {
                WindowManager windowManager = this.LIZJ;
                WindowViewHook.onWindowViewRemoved(new Object[]{viewGroup});
                windowManager.removeView(viewGroup);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.wi.no.InAppNotification", "s", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show(), removeView: ");
                sb.append(e2.getLocalizedMessage());
                LuckyDogLogger.e("InAppNotification", StringBuilderCache.release(sb), e2);
            }
            WindowManager windowManager2 = this.LIZJ;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -1;
            layoutParams.format = -3;
            layoutParams.type = 99;
            layoutParams.flags = 66312;
            layoutParams.gravity = 49;
            WindowViewHook.onWindowViewAdded(new Object[]{viewGroup, layoutParams});
            windowManager2.addView(viewGroup, layoutParams);
            viewGroup.setVisibility(4);
            LuckyDogLogger.i("InAppNotification", "show(), ready to withAnimationShow()");
            int i2 = this.LJIIJJI;
            if (i2 <= 1) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.153W
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJIIJJI = viewGroup.getHeight();
                        this.b.LJFF(r3.LJIIJJI, viewGroup);
                    }
                });
            } else {
                LJFF(i2, viewGroup);
            }
            this.LJIIJ = true;
            QmiHandler.removeCallbacks2(this.LIZIZ, this.LJIILJJIL);
            this.LIZIZ.postDelayed(this.LJIILJJIL, j);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luc.wi.no.InAppNotification", "s", "java/lang/Exception", ProfileManager.VERSION);
            this.LJIIJ = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show(): ");
            sb2.append(e3.getLocalizedMessage());
            LuckyDogLogger.e("InAppNotification", StringBuilderCache.release(sb2), e3);
            LIZLLL(viewGroup);
        }
        if (TextUtils.isEmpty(C204990152z.LIZLLL)) {
            C204990152z.LIZLLL = "InAppNotification";
        }
        this.LIZIZ.postDelayed(this.LJIILIIL, j);
    }

    public final void LIZLLL(View view) {
        try {
            this.LJI = false;
            this.LJIIJ = false;
            QmiHandler.removeCallbacks2(this.LIZIZ, this.LJIILJJIL);
            if (view != null) {
                this.LIZJ.removeViewImmediate(view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.no.InAppNotification", "remvimm5", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("InAppNotification", O.C("removeViewImmediate: ", e.getLocalizedMessage()), e);
        }
        INotificationCallback iNotificationCallback = C204990152z.LIZJ;
        if (iNotificationCallback != null) {
            iNotificationCallback.onDismiss();
        }
        C204990152z.LIZJ = null;
        LIZJ();
    }

    public final void LJFF(long j, final ViewGroup viewGroup) {
        this.LJFF = true;
        viewGroup.setVisibility(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("withAnimationShow(), height = ");
        sb.append(j);
        LuckyDogLogger.i("InAppNotification", StringBuilderCache.release(sb));
        C043B.LIZLLL(-j, 0.0f, new AnimatorListenerAdapter() { // from class: X.153a
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.b.LJFF = false;
                LuckyDogLogger.i("InAppNotification", "withAnimationShow(), onAnimationCancel called");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.b.LJFF = false;
                LuckyDogLogger.i("InAppNotification", "withAnimationShow(), onAnimationEnd called");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                viewGroup.setVisibility(0);
                LuckyDogLogger.i("InAppNotification", "withAnimationShow(), onAnimationStart called");
            }
        }, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.153X] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View] */
    public C153U(Activity activity, InAppNotificationModel inAppNotificationModel, InAppNotificationEventListener inAppNotificationEventListener) {
        View viewInflate;
        this.LIZ = activity;
        this.LIZLLL = inAppNotificationModel;
        this.LJ = inAppNotificationEventListener;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InAppNotification_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = (WindowManager) activity.getSystemService("window");
        int iInflate = 2131561357;
        try {
            iInflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.__res_0x7f0d0b8d, (ViewGroup) null);
            viewInflate = iInflate;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.no.InAppNotification", "cnot2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createNotification: ");
            sb.append(th.getLocalizedMessage());
            LuckyDogLogger.e("InAppNotification", StringBuilderCache.release(sb), th);
            viewInflate = ((LayoutInflater) this.LIZ.getApplication().getSystemService("layout_inflater")).inflate(iInflate, (ViewGroup) null);
        }
        ((PushWindowScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wiq)).setOnScrollListener(new C1218040hh1(this, viewInflate));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sef);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        marginLayoutParams.topMargin = (int) (UIUtils.getStatusBarHeight(this.LIZ) + UIUtils.dip2Px(this.LIZ, 10.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS646S0100000_41(new GestureDetector(this.LIZ, new GestureDetector.SimpleOnGestureListener() { // from class: X.153V
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                if (TextUtils.isEmpty(this.a.LIZLLL.buttonText)) {
                    this.a.LIZIZ();
                    return true;
                }
                return true;
            }
        }), 2));
        this.LJIIIIZZ = 0;
        this.LJIIIZ = (ViewGroup) viewInflate;
    }
}
