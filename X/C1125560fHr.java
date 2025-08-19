package X;

import Y.ACallableS24S0110000_12;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;
import com.ss.android.ugc.campaign.coin.awardpendant.view.BigAwardPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125560fHr implements InterfaceC1126730fJk {
    public List<String> LIZ;
    public volatile BigAwardPendantView LIZIZ;
    public volatile boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ = BigAwardTaskRepo.LIZ().getBoolean("key_big_award_visible", true);
    public boolean LJFF = true;
    public boolean LJI;
    public final BehaviorSubject<Pair<C1125810fIG, String>> LJII;
    public final TransmitHandler LJIIIIZZ;

    public C1125560fHr() {
        BehaviorSubject<Pair<C1125810fIG, String>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJII = behaviorSubjectCreate;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TaskViewManager_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LJIIIIZZ = transmitHandler2;
        transmitHandler2.post(new Runnable() { // from class: X.0fHs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    final C1125560fHr c1125560fHr = this.a;
                    application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0fHt
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity p0, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            Intrinsics.checkNotNullParameter(p1, "p1");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            final C1125560fHr c1125560fHr2 = c1125560fHr;
                            c1125560fHr2.LJIIIIZZ.post(new Runnable() { // from class: X.0fHu
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c1125560fHr2.LIZIZ();
                                }
                            });
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity p0) {
                            Activity activity;
                            ViewGroup viewGroup;
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            BigAwardPendantView bigAwardPendantView = c1125560fHr.LIZIZ;
                            if (bigAwardPendantView != null) {
                                WeakReference<Activity> weakReference = bigAwardPendantView.r;
                                if (weakReference != null) {
                                    activity = weakReference.get();
                                } else {
                                    activity = null;
                                }
                                if (Intrinsics.areEqual(p0, activity)) {
                                    try {
                                        ViewParent parent = bigAwardPendantView.getParent();
                                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bigAwardPendantView);
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.v.big7", "desac", "java/lang/Throwable", ProfileManager.VERSION);
                                        CampaignLogger.INSTANCE.e("BigAwardPendantView", "destroyActivity " + th);
                                    }
                                    bigAwardPendantView.r = null;
                                }
                            }
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021 A[PHI: r2
      0x0021: PHI (r2v1 boolean) = (r2v0 boolean), (r2v3 boolean), (r2v3 boolean) binds: [B:14:0x001e, B:8:0x000c, B:10:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r4 = this;
            boolean r1 = r4.LJ
            r3 = 1
            if (r1 == 0) goto L1d
            boolean r0 = r4.LJFF
            if (r0 == 0) goto L1d
            r2 = 1
        La:
            boolean r0 = r4.LJFF
            if (r0 == 0) goto L21
            boolean r0 = r4.LJI
            if (r0 != 0) goto L21
        L12:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r4.LJIIIIZZ
            X.0fHz r0 = new X.0fHz
            r0.<init>()
            r1.post(r0)
            return
        L1d:
            r2 = 0
            if (r1 == 0) goto L21
            goto La
        L21:
            r3 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1125560fHr.LIZJ():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8, types: [float] */
    public final void LIZIZ() {
        Activity activity;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        float f;
        float fLIZ;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        String simpleName = topActivity.getClass().getSimpleName();
        boolean z = this.LJI;
        List<String> list = this.LIZ;
        if (list != null && list.contains(simpleName)) {
            this.LJI = true;
            Task.callInBackground(new ACallableS24S0110000_12(this, z, 3));
            return;
        }
        this.LJI = false;
        if (this.LIZIZ == null) {
            BigAwardPendantView bigAwardPendantView = new BigAwardPendantView(AppContextManager.INSTANCE.getApplicationContext());
            bigAwardPendantView.LJIJJLI(this.LJII);
            boolean z2 = this.LIZLLL;
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z2) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            colorMatrix.setSaturation(f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            bigAwardPendantView.setLayerType(2, paint);
            CampaignLogger.INSTANCE.i("CoinManager", "initFloatConfig");
            String strLJIILIIL = "c.s.a.u.cam.coi.awa.are1.saf11";
            C1107440eod c1107440eod = new C1107440eod(0);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            try {
                ActivityStack.getTopActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.awa.are1.saf11", "gdis1met2", "java/lang/Exception", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.e("CoinPendantManager", "getDisplayMetrics failed: e=" + e);
            }
            try {
                Activity topActivity2 = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                strLJIILIIL = C14HE.LJIILIIL(topActivity2);
                fLIZ = strLJIILIIL;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, strLJIILIIL, "gstahe", "java/lang/Throwable", ProfileManager.VERSION);
                fLIZ = C901003Xh.LIZ(30.0f);
            }
            if (displayMetrics.widthPixels > 720 && displayMetrics.heightPixels > 1280) {
                c1107440eod.LIZ = C901003Xh.LIZ(64.0f) + fLIZ;
                c1107440eod.LIZIZ = displayMetrics.heightPixels - C901003Xh.LIZ(300.0f);
                c1107440eod.LIZJ = fLIZ + C901003Xh.LIZ(64.0f);
                c1107440eod.LIZLLL = displayMetrics.heightPixels - C901003Xh.LIZ(570.0f);
            } else {
                c1107440eod.LIZ = C901003Xh.LIZ(54.0f) + fLIZ;
                c1107440eod.LIZIZ = displayMetrics.heightPixels - C901003Xh.LIZ(260.0f);
                c1107440eod.LIZJ = fLIZ + C901003Xh.LIZ(54.0f);
                c1107440eod.LIZLLL = displayMetrics.heightPixels - C901003Xh.LIZ(535.0f);
            }
            C1108150epm c1108150epm = new C1108150epm(bigAwardPendantView);
            C1130450fPk c1130450fPk = c1108150epm.LIZ;
            c1130450fPk.LJJII = 200L;
            c1130450fPk.LJJ = 2;
            c1130450fPk.LJIIJ = true;
            float f2 = c1107440eod.LIZ;
            float f3 = c1107440eod.LIZIZ;
            c1130450fPk.LJIILJJIL = f2;
            c1130450fPk.LJIILL = f3;
            c1130450fPk.LJI = 0.0f;
            c1130450fPk.LJII = 0.0f;
            c1130450fPk.LJIIJJI = false;
            float f4 = c1107440eod.LIZJ;
            float f5 = c1107440eod.LIZLLL;
            c1130450fPk.LJIILLIIL = f4;
            c1130450fPk.LJIIZILJ = f5;
            c1130450fPk.LJIIL = false;
            c1130450fPk.LJIILIIL = false;
            c1130450fPk.LJIL = false;
            c1130450fPk.LJJIII = true;
            c1130450fPk.LJJIIJ = true;
            c1108150epm.LIZIZ.setFloatViewConfig(c1130450fPk);
            this.LIZIZ = bigAwardPendantView;
        }
        BigAwardPendantView bigAwardPendantView2 = this.LIZIZ;
        if (bigAwardPendantView2 == null) {
            return;
        }
        WeakReference<Activity> weakReference = bigAwardPendantView2.r;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if (!Intrinsics.areEqual(topActivity, activity)) {
            try {
                if (!topActivity.isDestroyed()) {
                    try {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) topActivity.findViewById(R.id.content), com.ss.android.ugc.aweme.R.id.d2r);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                        } else {
                            parent = null;
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.cam.coi.awa.se.tas11", "abigawatac", "java/lang/Throwable", ProfileManager.VERSION);
                        CampaignLogger.INSTANCE.e("TaskViewManager", "find view by id " + th2);
                    }
                    if (parent instanceof BigAwardPendantView) {
                        CampaignLogger.INSTANCE.i("TaskViewManager", "had add BigAward view " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent());
                    } else {
                        ViewParent parent2 = bigAwardPendantView2.getParent();
                        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bigAwardPendantView2);
                        }
                        View viewFindViewById = topActivity.findViewById(R.id.content);
                        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) viewFindViewById).addView(bigAwardPendantView2);
                        bigAwardPendantView2.setZ(Float.MAX_VALUE);
                        bigAwardPendantView2.r = new WeakReference<>(topActivity);
                        this.LIZJ = true;
                        CampaignLogger.INSTANCE.i("TaskViewManager", "onAddBigAwardView " + topActivity + ' ' + bigAwardPendantView2);
                    }
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.cam.coi.awa.se.tas11", "abigawatac", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.e("TaskViewManager", "tryAddBigAwardToMain :" + th3);
            }
        }
        Task.callInBackground(new ACallableS24S0110000_12(this, z, 4));
    }

    @Override // X.InterfaceC1126730fJk
    public final void LIZ(C1125810fIG state) {
        Intrinsics.checkNotNullParameter(state, "state");
        BehaviorSubject<Pair<C1125810fIG, String>> behaviorSubject = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(state.LIZIZ);
        sb.append('_');
        sb.append(state.LIZ);
        behaviorSubject.onNext(new Pair<>(state, StringBuilderCache.release(sb)));
    }
}
