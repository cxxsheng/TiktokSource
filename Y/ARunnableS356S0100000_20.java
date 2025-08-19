package Y;

import X.C0H7W;
import X.C0WBX;
import X.C0WFV;
import X.C0WFW;
import X.C0X7D;
import X.C1232530i4O;
import X.C1273370j8G;
import X.C1273390j8I;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C21348218Zp;
import X.C825620WKf;
import X.C825650WKi;
import X.C826310WMw;
import X.C840840Wrv;
import X.C847520X6l;
import X.C847540X6n;
import X.C850010XGa;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.view.animation.TranslateAnimation;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.ComponentDialog;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.view.BdAccountSealActivity;
import com.bytedance.accountseal.view.SealWebView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ec.window.base.shop.WindowTabKitToggleBottomSheetDialog;
import com.bytedance.android.shopping.store.tabkit.container.TabKitToggleBottomSheetDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.live.photoviewer.ZoomableControllerImp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.aweme.lancet.ColorLancet;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.view.style.StyleProgressDialog;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ARunnableS356S0100000_20 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        ComponentDialog.m34onBackPressedDispatcher$lambda1((ComponentDialog) aRunnableS356S0100000_20.l0);
    }

    public static final void run$4(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        WindowTabKitToggleBottomSheetDialog.lambda$setDialogStyle$2((Window) aRunnableS356S0100000_20.l0);
    }

    public static final void run$5(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        TabKitToggleBottomSheetDialog.lambda$setDialogStyle$2((Window) aRunnableS356S0100000_20.l0);
    }

    public static final void run$9(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        ((StyleProgressDialog) aRunnableS356S0100000_20.l0).lambda$dismiss$0();
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException, SecurityException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$18(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        ((ZoomableControllerImp) aRunnableS356S0100000_20.l0).A = false;
    }

    public static final void run$10(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        ((C850010XGa) aRunnableS356S0100000_20.l0).LIZ.notifyItemChanged(r1.getItemCount() - 1);
    }

    public static final void run$2(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        Object obj = aRunnableS356S0100000_20.l0;
        if (obj != null && (obj instanceof RecyclerView)) {
            ((RecyclerView) obj).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0Wru
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i);
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                C1273370j8G.LIZ.getClass();
                                C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
                                if (c1273390j8ILIZIZ != null) {
                                    c1273390j8ILIZIZ.LIZJ(2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        C1273370j8G.LIZ.getClass();
                        C1273390j8I c1273390j8ILIZIZ2 = C1273370j8G.LIZIZ();
                        if (c1273390j8ILIZIZ2 == null) {
                            return;
                        }
                        c1273390j8ILIZIZ2.LIZJ(1);
                        return;
                    }
                    C1273370j8G.LIZ.getClass();
                    C1273390j8I c1273390j8ILIZIZ3 = C1273370j8G.LIZIZ();
                    if (c1273390j8ILIZIZ3 == null) {
                        return;
                    }
                    c1273390j8ILIZIZ3.LIZJ(0);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, i, i2);
                }
            });
        }
    }

    public static final void run$3(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        Object obj = aRunnableS356S0100000_20.l0;
        if (obj != null && (obj instanceof ViewPager)) {
            ((ViewPager) obj).addOnPageChangeListener(new C840840Wrv());
        }
    }

    public static final void run$6(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((WebView) aRunnableS356S0100000_20.l0).getContext(), "【Security】\nThe current JSB authentication has security risks!\nPlease implement the ISafeWebView interface of JsBridge2\n", 1));
    }

    public static final void run$12(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        Iterator<String> it = ((NearbySettingResponse) aRunnableS356S0100000_20.l0).preloadTimors.iterator();
        while (it.hasNext()) {
            MiniAppServiceProxy.inst().getService().preloadMiniApp(it.next());
        }
    }

    public static final void run$8(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((ColorLancet.ParseColorOptParam) aRunnableS356S0100000_20.l0).colorString);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseColor result color=0x");
        sb.append(Integer.toHexString(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
        ALog.i("SysOptimizerTask", StringBuilderCache.release(sb));
    }

    public static final void run$1(ARunnableS356S0100000_20 aRunnableS356S0100000_20) throws NoSuchFieldException, SecurityException {
        Dialog dialog = (Dialog) aRunnableS356S0100000_20.l0;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.Dialog");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mCancelMessage");
            declaredField.setAccessible(true);
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mDismissMessage");
            declaredField2.setAccessible(true);
            if (declaredField.get(dialog) == null) {
                dialog.setOnCancelListener(new C0WFV(null));
            }
            if (declaredField2.get(dialog) == null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new C0WFW(null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sca8.scenemanager.la.com.DialogLancet", "injectListener", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1273370j8G.LIZ.getClass();
        C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
        if (c1273390j8ILIZIZ != null) {
            String canonicalName = dialog.getClass().getCanonicalName();
            if (TextUtils.isEmpty(canonicalName)) {
                canonicalName = "";
            }
            c1273390j8ILIZIZ.LIZ(dialog.hashCode(), 0, canonicalName, dialog.getClass().getSimpleName());
        }
    }

    public static final void run$11(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        String cookie;
        IECMallBootService iECMallBootServiceLJI;
        Set set = (Set) aRunnableS356S0100000_20.l0;
        if (C0H7W.LJII(ApplicationHolder.getApplication()) && (iECMallBootServiceLJI = ECMallBootService.LJI()) != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                iECMallBootServiceLJI.LJFF((String) it.next());
            }
        }
        if (C0H7W.LJII(ApplicationHolder.getApplication()) && C1232530i4O.LIZ() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && !cookie.equals(C826310WMw.LIZ())) {
            C826310WMw.LIZIZ(cookie);
        }
    }

    public static final void run$13(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        C847540X6n this$0 = (C847540X6n) aRunnableS356S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C21342218Xh c21342218Xh = this$0.e;
        if (c21342218Xh != null) {
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C21348218Zp c21348218Zp = new C21348218Zp(context);
            ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C0X7D.LIZLLL(164, imageViewLIZ), C0X7D.LIZLLL(164, imageViewLIZ));
            layoutParams.gravity = 81;
            layoutParams.setMargins(C0X7D.LIZLLL(25, imageViewLIZ), 0, 0, C0X7D.LIZLLL(140, imageViewLIZ));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
            String strLJIILLIIL = C21342318Xi.LJIILLIIL(c21342218Xh);
            AdImageParams adImageParams = new AdImageParams();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(strLJIILLIIL);
            adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
            adImageParams.LJI = 0;
            c21348218Zp.LIZIZ(null, adImageParams);
            this$0.addView(imageViewLIZ);
        }
    }

    public static final void run$14(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        final BdAccountSealActivity this$0 = (BdAccountSealActivity) aRunnableS356S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SealWebView sealWebView = this$0.b;
        if (sealWebView != null && this$0.f) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(280L);
            translateAnimation.setInterpolator(new PathInterpolator(0.39f, 0.575f, 0.565f, 1.0f));
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0WCu
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this$0.finish();
                }
            });
            sealWebView.startAnimation(translateAnimation);
            return;
        }
        this$0.finish();
    }

    public static final void run$15(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        BdAccountSealActivity this$0 = (BdAccountSealActivity) aRunnableS356S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C0WBX c0wbx = this$0.a;
        if (c0wbx != null) {
            WebView webView = c0wbx.LIZIZ;
            if (webView != null) {
                webView.removeJavascriptInterface("androidJsBridge");
            }
            c0wbx.LIZIZ = null;
            c0wbx.LIZ = null;
            c0wbx.LIZJ.LIZ.clear();
        }
        SealWebView sealWebView = this$0.b;
        if (sealWebView != null) {
            sealWebView.d = null;
            sealWebView.stopLoading();
            sealWebView.getSettings().setJavaScriptEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sealWebView, "about:blank");
            sealWebView.clearCache(true);
            sealWebView.clearHistory();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(sealWebView);
            ViewParent parent = sealWebView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, sealWebView);
            }
        }
        this$0.b = null;
    }

    public static final void run$16(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        BdAccountSealActivity this$0 = (BdAccountSealActivity) aRunnableS356S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0._$_findCachedViewById(R.id.loading).clearAnimation();
        SealWebView sealWebView = this$0.b;
        if (sealWebView != null) {
            sealWebView.setVisibility(0);
        }
        SealWebView sealWebView2 = this$0.b;
        if (sealWebView2 != null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(280L);
            translateAnimation.setInterpolator(new PathInterpolator(0.39f, 0.575f, 0.565f, 1.0f));
            sealWebView2.startAnimation(translateAnimation);
        }
        ((ImageView) this$0._$_findCachedViewById(R.id.loading)).setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WKh] */
    public static final void run$17(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        final Context context = (Context) aRunnableS356S0100000_20.l0;
        Intrinsics.checkNotNullParameter(context, "$context");
        C825620WKf c825620WKf = C825620WKf.LIZ;
        synchronized (c825620WKf) {
            C825620WKf.LIZIZ = new SQLiteOpenHelper(context) { // from class: X.0WKh
                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onDowngrade(SQLiteDatabase db, int i, int i2) {
                    Intrinsics.checkNotNullParameter(db, "db");
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase db) throws SQLException {
                    Intrinsics.checkNotNullParameter(db, "db");
                    db.execSQL("CREATE TABLE IF NOT EXISTS h5_storage (\n    id INTEGER PRIMARY KEY AUTOINCREMENT,\n    primary_key TEXT,\n    time_stamp LONG, \n    content TEXT\n    )");
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase db, int i, int i2) throws SQLException {
                    Intrinsics.checkNotNullParameter(db, "db");
                    db.execSQL("DROP TABLE h5_storage");
                    onCreate(db);
                }
            };
        }
        String strLIZJ = c825620WKf.LIZJ();
        if (strLIZJ != null) {
            C825650WKi c825650WKi = C825650WKi.LIZ;
            C825650WKi.LJIIL(strLIZJ);
        }
        C825650WKi c825650WKi2 = C825650WKi.LIZ;
        if (C825650WKi.LJ("common").optInt("skip_launch", 0) == 1) {
            C825650WKi.LJIIJJI(C825650WKi.LJI(true));
        } else {
            C825650WKi.LJIIJJI(0L);
        }
    }

    public static final void run$7(ARunnableS356S0100000_20 aRunnableS356S0100000_20) {
        final C847520X6l this$0 = (C847520X6l) aRunnableS356S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.u) {
            this$0.u = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this$0.g, this$0.h);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this$0.h, this$0.g);
            AUListenerS205S0100000_20 aUListenerS205S0100000_20 = new AUListenerS205S0100000_20(this$0, 43);
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(this$0.v);
                valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.76f, 0.0f, 0.24f, 1.0f));
            }
            if (valueAnimatorOfFloat2 != null) {
                valueAnimatorOfFloat2.setDuration(this$0.v);
                valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.76f, 0.0f, 0.24f, 1.0f));
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            this$0.f2428t = animatorSet;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.addUpdateListener(aUListenerS205S0100000_20);
            }
            if (valueAnimatorOfFloat2 != null) {
                valueAnimatorOfFloat2.addUpdateListener(aUListenerS205S0100000_20);
            }
            AnimatorSet animatorSet2 = this$0.f2428t;
            if (animatorSet2 != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0X6m
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AnimatorSet animatorSet3 = this$0.f2428t;
                        if (animatorSet3 != null) {
                            animatorSet3.start();
                        }
                    }
                });
            }
            AnimatorSet animatorSet3 = this$0.f2428t;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }
    }

    public ARunnableS356S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
