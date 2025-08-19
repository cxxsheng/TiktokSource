package X;

import Y.ACListenerS47S0100000_10;
import Y.ATListenerS215S0300000_10;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.model.GoogleDialogPredictResult;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* renamed from: X.0Hia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC452850Hia implements Handler.Callback {
    public C452230Hha f;
    public WindowManager g;
    public String h;
    public C452870Hic i;
    public Context k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1595m;
    public float n;
    public long o;
    public long p;
    public long q;
    public Bitmap r;
    public Bitmap s;

    /* renamed from: t, reason: collision with root package name */
    public C452880Hid f1596t;
    public Rect v;
    public Rect w;
    public Rect x;
    public final Map<Integer, ImageView> a = new HashMap();
    public final List<ImageView> b = new ArrayList();
    public final List<ImageView> c = new ArrayList();
    public final List<Bitmap> d = new ArrayList();
    public int e = 0;
    public String j = "com.android.permissioncontroller";
    public final Map<Rect, View> u = new HashMap();

    public abstract String LJIIIZ();

    public abstract String LJIIJJI(Context context);

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LJ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public C452870Hic LJIIIIZZ() {
        return this.i;
    }

    public static boolean LJIILL() {
        return !C452230Hha.LJJIJIL.contains(Integer.valueOf(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ));
    }

    public final void LJFF() {
        String strLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[dismissToast]mShowingImageView size:");
        sb.append(((ArrayList) this.b).size());
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        if (((ArrayList) this.b).size() > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                ImageView imageView = (ImageView) it.next();
                imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                imageView.setVisibility(4);
            }
        }
        this.e = 0;
        this.g = null;
        ((HashMap) this.u).clear();
        ((ArrayList) this.b).clear();
        ((ArrayList) this.c).clear();
        ((ArrayList) this.d).clear();
        this.v = null;
        this.q = 0L;
        this.o = -1L;
        this.p = -1L;
    }

    public final String LJI() {
        GoogleDialogPredictResult googleDialogPredictResult = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJIILLIIL;
        if (googleDialogPredictResult != null && googleDialogPredictResult.canShow()) {
            return this.f.LJIILL.get(googleDialogPredictResult.showType);
        }
        String strLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getAgreeButtonText]invalid googleDialogPredictResult:");
        sb.append(googleDialogPredictResult);
        C0HZA.LJ(strLJIIIZ, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid googleDialogPredictResult:");
        sb2.append(googleDialogPredictResult);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public final String LJII() {
        GoogleDialogPredictResult googleDialogPredictResult = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJIILLIIL;
        if (googleDialogPredictResult != null && googleDialogPredictResult.canShow()) {
            return this.f.LJIILLIIL.get(googleDialogPredictResult.showType);
        }
        String strLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getRejectButtonText]invalid googleDialogPredictResult:");
        sb.append(googleDialogPredictResult);
        C0HZA.LJ(strLJIIIZ, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid googleDialogPredictResult:");
        sb2.append(googleDialogPredictResult);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public final void LIZLLL(InterfaceC452910Hig interfaceC452910Hig) {
        String strLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[checkUserClickAgree]mLastHostCustomViewInvalidClickDownTime:");
        sb.append(this.p);
        sb.append(" mLastExpandTopAreaInvalidClickDownTime:");
        sb.append(this.o);
        sb.append(" mLastRejectViewInvalidClickDownTime:");
        sb.append(this.q);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        long j = this.p;
        if (j == this.q && j == this.o) {
            C0HZA.LIZIZ(LJIIIZ(), "[checkUserClickAgree]find user click sys agree button");
            interfaceC452910Hig.LIZIZ("user_click_sys_dialog_agree");
        }
    }

    public final void LJIIJ(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ViewGroup) {
                    LJIIJ(childAt);
                }
                if (childAt.hasOnClickListeners()) {
                    Rect rect = new Rect();
                    childAt.getGlobalVisibleRect(rect);
                    ((HashMap) this.u).put(rect, childAt);
                }
            }
            return;
        }
        if (view.hasOnClickListeners()) {
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            ((HashMap) this.u).put(rect2, view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0092, code lost:
    
        X.C0HZA.LIZIZ(LJIIIZ(), "[setTrustedOverlay]invoke setTrustedOverlay");
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(X.C02ZK.LJ(com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.SurfaceControl$Transaction"), "setTrustedOverlay", android.view.SurfaceControl.class, java.lang.Boolean.TYPE), r6, new java.lang.Object[]{r7, java.lang.Boolean.TRUE});
        X.C0HZA.LIZIZ(LJIIIZ(), "[setTrustedOverlay]return true");
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00eb, code lost:
    
        r11.e++;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(android.os.Message r12) {
        /*
            r11 = this;
            int r0 = r12.what
            r10 = 0
            r4 = 202542611(0xc128e13, float:1.1290185E-31)
            if (r0 != r4) goto Lfb
            java.lang.String r2 = r11.LJIIIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[handleMessage]what=MSG_WHAT_SET_TRUSTED_OVERLAY,mHasSetTrustedOverlayTimes:"
            r1.append(r0)
            int r0 = r11.e
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HZA.LIZIZ(r2, r0)
            int r0 = r11.e
            long r5 = (long) r0
            X.0Hha r0 = r11.f
            long r1 = r0.LJIILIIL
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r9 = 1
            if (r0 >= 0) goto Lfa
            android.view.WindowManager r2 = r11.g
            java.lang.String r5 = "setTrustedOverlay"
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 < r0) goto Lf1
            java.lang.String r0 = "android.view.WindowManagerImpl"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "mGlobal"
            java.lang.reflect.Field r0 = X.C02ZK.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "android.view.WindowManagerGlobal"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "mRoots"
            java.lang.reflect.Field r0 = X.C02ZK.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> Lc5
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "android.view.ViewRootImpl"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "mSurfaceControl"
            java.lang.reflect.Field r8 = X.C02ZK.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "mTransaction"
            java.lang.reflect.Field r3 = X.C02ZK.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lc5
        L70:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto Lf1
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r6 = r3.get(r0)     // Catch: java.lang.Throwable -> Lc5
            android.view.SurfaceControl$Transaction r6 = (android.view.SurfaceControl.Transaction) r6     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r7 = r8.get(r0)     // Catch: java.lang.Throwable -> Lc5
            android.view.SurfaceControl r7 = (android.view.SurfaceControl) r7     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "2005"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto L70
            java.lang.String r1 = r11.LJIIIZ()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "[setTrustedOverlay]invoke setTrustedOverlay"
            X.C0HZA.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "android.view.SurfaceControl$Transaction"
            java.lang.Class r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lc5
            r3 = 2
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> Lc5
            java.lang.Class<android.view.SurfaceControl> r0 = android.view.SurfaceControl.class
            r1[r10] = r0     // Catch: java.lang.Throwable -> Lc5
            java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> Lc5
            r1[r9] = r0     // Catch: java.lang.Throwable -> Lc5
            java.lang.reflect.Method r2 = X.C02ZK.LJ(r2, r5, r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lc5
            r1[r10] = r7     // Catch: java.lang.Throwable -> Lc5
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lc5
            r1[r9] = r0     // Catch: java.lang.Throwable -> Lc5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r6, r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = r11.LJIIIZ()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "[setTrustedOverlay]return true"
            X.C0HZA.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            goto Leb
        Lc5:
            r3 = move-exception
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.pus.per.boo2.cus2.di.AbsCustomGooglePermissionDialogAbility"
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r5, r0, r2)
            java.lang.String r2 = r11.LJIIIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[setTrustedOverlay]exception:"
            r1.append(r0)
            java.lang.String r0 = r3.getLocalizedMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HZA.LJ(r2, r0)
            goto Lf1
        Leb:
            int r0 = r11.e
            int r0 = r0 + 1
            r11.e = r0
        Lf1:
            X.0HAa r0 = X.C440770HAa.LIZJ()
            com.bytedance.common.utility.collection.WeakHandler r0 = r0.a
            r0.sendEmptyMessage(r4)
        Lfa:
            return r9
        Lfb:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC452850Hia.LJ(android.os.Message):boolean");
    }

    public boolean LJIIL(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 1);
        LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        Rect rect = new Rect();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(rect);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 2);
        Rect rect2 = new Rect();
        this.x = rect2;
        view.getGlobalVisibleRect(rect2);
        Rect rect3 = new Rect();
        linearLayout.getGlobalVisibleRect(rect3);
        rect3.height();
        rect3.width();
        Rect rect4 = new Rect();
        this.w = rect4;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getGlobalVisibleRect(rect4);
        Rect rect5 = new Rect();
        this.v = rect5;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getGlobalVisibleRect(rect5);
        int i = this.x.bottom;
        this.n = r6.LIZJ - (i + this.i.LIZ);
        String strLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onFinalDialogViewFinishShow]actualVerticalGap:");
        sb.append(this.n);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        C452870Hic c452870Hic = this.i;
        int i2 = this.x.top;
        c452870Hic.LJJIIJZLJL = i2;
        c452870Hic.LJJIIZ = i - i2;
        c452870Hic.LJJIIZI = i - rect.bottom;
        c452870Hic.LJJ = i - this.v.top;
        Rect rect6 = this.w;
        c452870Hic.LJJII = rect6.left;
        c452870Hic.LJJI = i - rect6.top;
        c452870Hic.LJJIFFI = i - rect6.bottom;
        c452870Hic.LJJIII = rect6.height();
        this.i.LJJIJ = linearLayout.getOrientation();
        this.i.LJJIIJ = this.w.width();
        String strLJIIIZ2 = LJIIIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onFinalDialogViewFinishShow]mRejectButtonTopY:");
        sb2.append(this.i.LJJ);
        sb2.append(" mAgreeButtonTopY:");
        sb2.append(this.i.LJJI);
        sb2.append(" mSysDialogButtonBottomY:");
        sb2.append(this.i.LIZ);
        C0HZA.LIZIZ(strLJIIIZ2, StringBuilderCache.release(sb2));
        return false;
    }

    public final String LJIILJJIL(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (!TextUtils.isEmpty(this.h)) {
            return this.h;
        }
        this.f = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJ(context);
        C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]" + this + " mCustomSysDialogConfig:" + this.f);
        try {
            this.k = context.createPackageContext(this.j, 2);
            this.i = new C452870Hic();
            Rect rectLIZ = C446330HVk.LIZ(context);
            C452870Hic c452870Hic = this.i;
            c452870Hic.LIZIZ = rectLIZ.right - rectLIZ.left;
            c452870Hic.LIZJ = rectLIZ.bottom - rectLIZ.top;
            C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]deviceWidth:" + this.i.LIZIZ + " deviceHeight:" + this.i.LIZJ);
            int dimensionPixelSize2 = 0;
            if (this.f.LJJII) {
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "navigation_bar_height", "dimen", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                } else {
                    dimensionPixelSize = 0;
                }
                if (dimensionPixelSize <= 0) {
                    C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because navigationBarHeight<0");
                    this.h = "navigationBarHeight<0";
                    return "navigationBarHeight<0";
                }
                this.i.LJ = dimensionPixelSize;
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]navigationBarHeight:" + this.i.LJ);
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 > 0) {
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
            }
            if (dimensionPixelSize2 <= 0) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because statusBarHeight<0");
                this.h = "statusBarHeight<0";
                return "statusBarHeight<0";
            }
            this.i.LIZLLL = dimensionPixelSize2;
            C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]statusBarHeight:" + this.i.LIZLLL);
            Map<String, String> map = this.f.LJIILL;
            if (map == null) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because agreeButtonText map is null");
                this.h = "agreeButtonText is null";
                return "agreeButtonText is null";
            }
            GoogleDialogPredictResult googleDialogPredictResult = GoogleDialogPredictResult.FIRST_SHOW;
            if (TextUtils.isEmpty(map.get(googleDialogPredictResult.showType))) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because first agree button text is null");
                this.h = "first agree button text is null";
                return "first agree button text is null";
            }
            GoogleDialogPredictResult googleDialogPredictResult2 = GoogleDialogPredictResult.SECOND_SHOW;
            if (TextUtils.isEmpty(map.get(googleDialogPredictResult2.showType))) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because second agree button text is null");
                this.h = "second agree button text is null";
                return "second agree button text is null";
            }
            Map<String, String> map2 = this.f.LJIILLIIL;
            if (map2 == null) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because rejectButtonText map is null");
                this.h = "rejectButtonText is null";
                return "rejectButtonText is null";
            }
            if (TextUtils.isEmpty(map2.get(googleDialogPredictResult.showType))) {
                C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because first reject button text is null");
                this.h = "first reject text is null";
                return "first reject text is null";
            }
            if (!TextUtils.isEmpty(map2.get(googleDialogPredictResult2.showType))) {
                return ProfileManager.VERSION;
            }
            C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]return false because second reject button text is null");
            this.h = "second reject text is null";
            return "second reject text is null";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.AbsCustomGooglePermissionDialogAbility", "superIsAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LIZIZ(LJIIIZ(), "[isAvailable]exception:" + th.getLocalizedMessage());
            return "exception:" + th.getLocalizedMessage();
        }
    }

    public final View LIZJ(Context context, Bitmap bitmap) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.__res_0x7f0d3783, (ViewGroup) null);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k2w)).setImageBitmap(bitmap);
        if (this.f.LJJII) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewInflate, CameraPositionConfigMaxFrameSize.DEFAULT);
        }
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View LIZ(com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity r7, android.view.View r8) {
        /*
            r6 = this;
            X.0Hic r0 = r6.i
            android.graphics.drawable.Drawable r0 = r0.LJII
            if (r0 == 0) goto Lab
            java.lang.String r2 = r6.LJIIIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[addButtonToFinalView]expandBottomEmptyArea:"
            r1.append(r0)
            X.0Hha r0 = r6.f
            boolean r0 = r0.LJJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HZA.LIZIZ(r2, r0)
            X.0Hic r0 = r6.i
            android.graphics.drawable.Drawable r0 = r0.LJII
            r8.setBackground(r0)
            X.0Hha r1 = r6.f
            boolean r0 = r1.LJJ
            if (r0 == 0) goto Lbf
            X.0Hic r0 = r6.i
            float r0 = r0.LIZ
            int r3 = (int) r0
            int r0 = r8.getPaddingBottom()
            int r3 = r3 + r0
            X.0Hha r0 = r6.f
            boolean r0 = r0.LJJII
            if (r0 == 0) goto L43
            X.0Hic r0 = r6.i
            int r0 = r0.LJ
            int r3 = r3 + r0
        L43:
            int r2 = r8.getPaddingLeft()
            int r1 = r8.getPaddingTop()
            int r0 = r8.getPaddingRight()
            r8.setPadding(r2, r1, r0, r3)
            X.0Hic r0 = r6.i
            android.graphics.drawable.Drawable r2 = r0.LJII
            boolean r0 = r2 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto Lac
            android.graphics.drawable.GradientDrawable r2 = (android.graphics.drawable.GradientDrawable) r2
        L5c:
            r4 = 0
            r3 = 0
            if (r2 == 0) goto L86
            r0 = 8
            float[] r5 = new float[r0]
            X.0Hic r0 = r6.i
            int r0 = r0.LJI
            float r1 = (float) r0
            r5[r4] = r1
            r0 = 1
            r5[r0] = r1
            r0 = 2
            r5[r0] = r1
            r0 = 3
            r5[r0] = r1
            r0 = 4
            r5[r0] = r3
            r0 = 5
            r5[r0] = r3
            r0 = 6
            r5[r0] = r3
            r0 = 7
            r5[r0] = r3
            r2.setCornerRadii(r5)
            r8.setBackground(r2)
        L86:
            X.0Hic r0 = r6.i
            r0.LIZ = r3
            int r3 = r8.getPaddingLeft()
            X.0Hic r0 = r6.i
            int r0 = r0.LJFF
            int r3 = r3 + r0
            int r2 = r8.getPaddingTop()
            int r1 = r8.getPaddingRight()
            X.0Hic r0 = r6.i
            int r0 = r0.LJFF
            int r1 = r1 + r0
            int r0 = r8.getPaddingBottom()
            r8.setPadding(r3, r2, r1, r0)
            X.0Hic r0 = r6.i
            r0.LJFF = r4
        Lab:
            return r8
        Lac:
            boolean r0 = r2 instanceof android.graphics.drawable.InsetDrawable
            if (r0 == 0) goto Lbd
            android.graphics.drawable.DrawableWrapper r2 = (android.graphics.drawable.DrawableWrapper) r2
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            boolean r0 = r2 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto Lbd
            android.graphics.drawable.GradientDrawable r2 = (android.graphics.drawable.GradientDrawable) r2
            goto L5c
        Lbd:
            r2 = 0
            goto L5c
        Lbf:
            boolean r0 = r1.LJJII
            if (r0 == 0) goto Lab
            X.0Hic r2 = r6.i
            float r0 = r2.LIZ
            int r1 = (int) r0
            int r0 = r2.LJ
            int r1 = r1 + r0
            float r0 = (float) r1
            r2.LIZ = r0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC452850Hia.LIZ(com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.view.View):android.view.View");
    }

    public final void LJIILIIL(Activity activity, Bitmap bitmap, final InterfaceC452910Hig interfaceC452910Hig) {
        C452880Hid c452880Hid;
        C0HZA.LIZIZ(LJIIIZ(), "[showCustomDialogView]");
        C440770HAa.LIZJ().LIZ(this);
        this.g = activity.getWindowManager();
        this.e = 0;
        List<Integer> list = C452230Hha.LJJIJIL;
        if (list.contains(Integer.valueOf(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ))) {
            String strLJIIIZ = LJIIIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[starSetTrustedOverlay]mHasSetTrustedOverlayTimes：");
            sb.append(this.e);
            sb.append(" disableSetTrustedOverlay:");
            sb.append(this.f.LIZIZ);
            C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
            if (this.e == 0 && !this.f.LIZIZ) {
                C440770HAa.LIZJ().a.sendEmptyMessage(202542611);
            }
        }
        this.f1596t = new C452880Hid();
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        if (list.contains(Integer.valueOf(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ))) {
            C452880Hid c452880Hid2 = this.f1596t;
            c452880Hid2.getClass();
            c452880Hid2.LJIILIIL = LIZJ(activity, bitmap);
            if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 16) {
                C452880Hid c452880Hid3 = this.f1596t;
                c452880Hid3.LJI = 0;
                ((LinearLayout) c452880Hid3.LJIILIIL).setGravity(8388691);
                C452870Hic c452870Hic = this.i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f1596t.LJIILIIL, new LinearLayout.LayoutParams(c452870Hic.LIZIZ, c452870Hic.LIZJ));
            } else {
                this.f1596t.LJI = (int) this.i.LIZ;
            }
            c452880Hid = this.f1596t;
        } else {
            C452880Hid c452880Hid4 = this.f1596t;
            C452870Hic c452870Hic2 = this.i;
            int i = (int) c452870Hic2.LIZ;
            int i2 = c452870Hic2.LJJI;
            c452880Hid4.LJII = i + i2;
            if (c452870Hic2.LJJIJ == 1) {
                if (this.f.LIZJ) {
                    c452880Hid4.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height - c452870Hic2.LJJ);
                    C452880Hid c452880Hid5 = this.f1596t;
                    C452870Hic c452870Hic3 = this.i;
                    int i3 = c452870Hic3.LJJ;
                    c452880Hid5.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - i3, width, i3 - c452870Hic3.LJJI);
                    C452880Hid c452880Hid6 = this.f1596t;
                    C452870Hic c452870Hic4 = this.i;
                    int i4 = c452870Hic4.LJJI;
                    c452880Hid6.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - i4, width, i4 - c452870Hic4.LJJIFFI);
                    C452880Hid c452880Hid7 = this.f1596t;
                    C452870Hic c452870Hic5 = this.i;
                    int i5 = c452870Hic5.LJJIFFI;
                    c452880Hid7.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - i5, width, (int) (i5 - c452870Hic5.LIZ));
                    C452880Hid c452880Hid8 = this.f1596t;
                    C452870Hic c452870Hic6 = this.i;
                    c452880Hid8.LJIIJJI = c452870Hic6.LJJI;
                    c452880Hid8.LJII = c452870Hic6.LJJ;
                } else {
                    c452880Hid4.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height - i2);
                    C452880Hid c452880Hid9 = this.f1596t;
                    C452870Hic c452870Hic7 = this.i;
                    int i6 = c452870Hic7.LJJI;
                    c452880Hid9.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - i6, width, i6 - c452870Hic7.LJJIFFI);
                    C452880Hid c452880Hid10 = this.f1596t;
                    int i7 = this.i.LJJIFFI;
                    c452880Hid10.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - i7, width, i7);
                    C452880Hid c452880Hid11 = this.f1596t;
                    C452870Hic c452870Hic8 = this.i;
                    int i8 = (int) c452870Hic8.LIZ;
                    c452880Hid11.LJIIJ = c452870Hic8.LJJIFFI + i8;
                    c452880Hid11.LJIIJJI = i8;
                }
                C452230Hha c452230Hha = this.f;
                if (c452230Hha.LJJ) {
                    if (c452230Hha.LJJI) {
                        C452870Hic c452870Hic9 = this.i;
                        int i9 = c452870Hic9.LJJIII;
                        int i10 = i9 / 2;
                        int i11 = c452870Hic9.LJJII + i10;
                        c452870Hic9.LJJII = i11;
                        int i12 = c452870Hic9.LJJIIJ - (i10 * 2);
                        c452870Hic9.LJJIIJ = i12;
                        this.f1596t.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, i11, height - c452870Hic9.LJJI, i12, i9);
                        C452880Hid c452880Hid12 = this.f1596t;
                        C452870Hic c452870Hic10 = this.i;
                        c452880Hid12.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - c452870Hic10.LJJ, c452870Hic10.LJJII, c452870Hic10.LJJIII);
                        C452880Hid c452880Hid13 = this.f1596t;
                        C452870Hic c452870Hic11 = this.i;
                        int i13 = c452870Hic11.LJJII;
                        int i14 = c452870Hic11.LJJIIJ;
                        c452880Hid13.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, i13 + i14, height - c452870Hic11.LJJI, (width - i13) - i14, c452870Hic11.LJJIII);
                        C452870Hic c452870Hic12 = this.i;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - c452870Hic12.LJJ, c452870Hic12.LJJII - i10, c452870Hic12.LJJIII);
                        C452870Hic c452870Hic13 = this.i;
                        Bitmap bitmapLIZIZ = C460020Hu9.LIZIZ(i10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, c452870Hic13.LJJII - i10, height - c452870Hic13.LJJ, i10, c452870Hic13.LJJIII));
                        Bitmap bitmapLJIIIIZZ = C460020Hu9.LJIIIIZZ(bitmapLIZIZ, 90);
                        Bitmap bitmapLJIIIIZZ2 = C460020Hu9.LJIIIIZZ(bitmapLIZIZ, 180);
                        this.r = C460020Hu9.LJFF(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, C460020Hu9.LJI(bitmapLIZIZ, C460020Hu9.LJIIIIZZ(bitmapLIZIZ, 270)));
                        this.s = C460020Hu9.LJFF(C460020Hu9.LJI(bitmapLJIIIIZZ, bitmapLJIIIIZZ2), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    } else {
                        C452880Hid c452880Hid14 = this.f1596t;
                        C452870Hic c452870Hic14 = this.i;
                        c452880Hid14.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, c452870Hic14.LJJII, height - c452870Hic14.LJJI, c452870Hic14.LJJIIJ, c452870Hic14.LJJIII);
                        C452880Hid c452880Hid15 = this.f1596t;
                        C452870Hic c452870Hic15 = this.i;
                        c452880Hid15.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - c452870Hic15.LJJ, c452870Hic15.LJJII, c452870Hic15.LJJIII);
                        C452880Hid c452880Hid16 = this.f1596t;
                        C452870Hic c452870Hic16 = this.i;
                        int i15 = c452870Hic16.LJJII;
                        int i16 = c452870Hic16.LJJIIJ;
                        c452880Hid16.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, i15 + i16, height - c452870Hic16.LJJI, (width - i15) - i16, c452870Hic16.LJJIII);
                    }
                    if (this.f.LIZJ) {
                        C452880Hid c452880Hid17 = this.f1596t;
                        C452870Hic c452870Hic17 = this.i;
                        int i17 = c452870Hic17.LJJI;
                        int i18 = c452870Hic17.LJJIII;
                        c452880Hid17.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, (height - i17) + i18, width, i17 - i18);
                        C452880Hid c452880Hid18 = this.f1596t;
                        c452880Hid18.LJIIJ = ((int) this.i.LIZ) + c452880Hid18.LJFF.getHeight();
                        this.f1596t.LJIIL = (int) this.i.LIZ;
                    }
                    C452880Hid c452880Hid19 = this.f1596t;
                    C452870Hic c452870Hic18 = this.i;
                    c452880Hid19.LJIIIZ = c452870Hic18.LJJII + c452870Hic18.LJJIIJ;
                }
            } else {
                if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
                    C452870Hic c452870Hic19 = this.i;
                    int i19 = c452870Hic19.LJJIIZI;
                    int i20 = c452870Hic19.LJJI;
                    if (i19 > i20) {
                        this.f1596t.LJII += i19 - i20;
                        String strLJIIIZ2 = LJIIIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[buildFinalViewResource]adjust hostCustomViewAreaBottomY=");
                        sb2.append(this.f1596t.LJII);
                        C0HZA.LIZIZ(strLJIIIZ2, StringBuilderCache.release(sb2));
                    }
                    this.f1596t.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height - this.i.LJJIIZI);
                } else {
                    this.f1596t.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height - this.i.LJJI);
                }
                C452880Hid c452880Hid20 = this.f1596t;
                C452870Hic c452870Hic20 = this.i;
                c452880Hid20.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, c452870Hic20.LJJII, height - c452870Hic20.LJJI, c452870Hic20.LJJIIJ, c452870Hic20.LJJIII);
                C452880Hid c452880Hid21 = this.f1596t;
                C452870Hic c452870Hic21 = this.i;
                c452880Hid21.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height - c452870Hic21.LJJ, c452870Hic21.LJJII, c452870Hic21.LJJIII);
                C452880Hid c452880Hid22 = this.f1596t;
                C452870Hic c452870Hic22 = this.i;
                int i21 = c452870Hic22.LJJII;
                int i22 = c452870Hic22.LJJIIJ;
                c452880Hid22.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, i21 + i22, height - c452870Hic22.LJJI, (width - i21) - i22, c452870Hic22.LJJIII);
                C452880Hid c452880Hid23 = this.f1596t;
                C452870Hic c452870Hic23 = this.i;
                int i23 = c452870Hic23.LJJI;
                int i24 = c452870Hic23.LJJIII;
                c452880Hid23.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, (height - i23) + i24, width, i23 - i24);
                C452880Hid c452880Hid24 = this.f1596t;
                c452880Hid24.LJIIJ = ((int) this.i.LIZ) + c452880Hid24.LJFF.getHeight();
                C452880Hid c452880Hid25 = this.f1596t;
                C452870Hic c452870Hic24 = this.i;
                int i25 = c452870Hic24.LJJII;
                c452880Hid25.LJIIIIZZ = i25;
                c452880Hid25.LJIIIZ = i25 + c452870Hic24.LJJIIJ;
                c452880Hid25.LJIIJJI = c452880Hid25.LJIIJ;
                c452880Hid25.LJIIL = (int) c452870Hic24.LIZ;
            }
            if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 8) {
                C452880Hid c452880Hid26 = this.f1596t;
                c452880Hid26.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c452880Hid26.LIZJ.getWidth(), this.f1596t.LIZJ.getHeight(), Bitmap.Config.ARGB_8888);
            }
            if (this.f.LJJIFFI) {
                C452870Hic c452870Hic25 = this.i;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c452870Hic25.LIZIZ, c452870Hic25.LJJIIJZLJL - c452870Hic25.LIZLLL, Bitmap.Config.ARGB_8888);
                String strLJIIIZ3 = LJIIIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[buildFinalViewResource]expandTopAreaBitmapHeight:");
                sb3.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight());
                C0HZA.LIZIZ(strLJIIIZ3, StringBuilderCache.release(sb3));
                this.f1596t.LJIJJ = LIZJ(activity, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
            }
            C452880Hid c452880Hid27 = this.f1596t;
            c452880Hid27.LJIILJJIL = LIZJ(activity, c452880Hid27.LIZ);
            C452880Hid c452880Hid28 = this.f1596t;
            c452880Hid28.LJIILL = LIZJ(activity, c452880Hid28.LIZJ);
            C452880Hid c452880Hid29 = this.f1596t;
            c452880Hid29.LJIILLIIL = LIZJ(activity, c452880Hid29.LIZIZ);
            C452880Hid c452880Hid30 = this.f1596t;
            Bitmap bitmap2 = c452880Hid30.LIZLLL;
            if (bitmap2 != null) {
                c452880Hid30.LJIIZILJ = LIZJ(activity, bitmap2);
            }
            C452880Hid c452880Hid31 = this.f1596t;
            Bitmap bitmap3 = c452880Hid31.LJ;
            if (bitmap3 != null) {
                c452880Hid31.LJIJ = LIZJ(activity, bitmap3);
            }
            C452880Hid c452880Hid32 = this.f1596t;
            Bitmap bitmap4 = c452880Hid32.LJFF;
            if (bitmap4 != null) {
                c452880Hid32.LJIJI = LIZJ(activity, bitmap4);
            }
            c452880Hid = this.f1596t;
        }
        if (list.contains(Integer.valueOf(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ))) {
            AbstractActivityC452480Hhz abstractActivityC452480Hhz = (AbstractActivityC452480Hhz) activity;
            if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 16) {
                this.f1596t.LJI = 0;
                int i26 = c452880Hid.LJI;
                View view = c452880Hid.LJIILIIL;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2005, 262168, -3);
                layoutParams.gravity = 8388659;
                layoutParams.x = 0;
                layoutParams.y = i26;
                layoutParams.token = abstractActivityC452480Hhz.o;
                String strLJIIIZ4 = LJIIIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[addViewToFullScreenToastWindow]viewName:");
                sb4.append("fullToastView");
                sb4.append(" target_x:");
                sb4.append(0);
                sb4.append(" target_y:");
                sb4.append(i26);
                C0HZA.LIZIZ(strLJIIIZ4, StringBuilderCache.release(sb4));
                layoutParams.windowAnimations = R.style.__res_0x7f12083b;
                ((ArrayList) this.b).add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k2w));
                final long jCurrentTimeMillis = System.currentTimeMillis();
                WindowManager windowManager = abstractActivityC452480Hhz.getWindowManager();
                WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
                windowManager.addView(view, layoutParams);
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Hie
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String a = "fullToastView";

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String strLJIIIZ5 = this.c.LJIIIZ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[addViewToFullScreenToastWindow]viewName:");
                        sb5.append(this.a);
                        sb5.append(" finish show,timeCost:");
                        sb5.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                        C0HZA.LJI(strLJIIIZ5, StringBuilderCache.release(sb5));
                    }
                });
            } else {
                LIZIZ(0, c452880Hid.LJI, abstractActivityC452480Hhz, c452880Hid.LJIILIIL, false, -1, "fullToastView");
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c452880Hid.LJIILIIL, new ATListenerS215S0300000_10(this, c452880Hid, interfaceC452910Hig, 0));
            return;
        }
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ != 2 && ((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ != 8) {
            if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ == 4) {
                Window window = activity.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.height = -2;
                attributes.width = -1;
                attributes.gravity = 81;
                attributes.y = (int) (this.i.LIZ + r5.LJJI + this.n);
                String strLJIIIZ5 = LJIIIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[showCustomDialogView]y:");
                sb5.append(attributes.y);
                C0HZA.LIZIZ(strLJIIIZ5, StringBuilderCache.release(sb5));
                attributes.flags = 48;
                window.setAttributes(attributes);
                ImageView imageView = new ImageView(activity);
                activity.setContentView(imageView);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int i27 = this.i.LJFF;
                marginLayoutParams.setMargins(i27, 0, i27, 0);
                imageView.setImageBitmap(c452880Hid.LIZ);
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(0, 0, 2, 8, -2);
                layoutParams2.gravity = 8388691;
                layoutParams2.width = c452880Hid.LIZJ.getWidth();
                layoutParams2.height = c452880Hid.LIZJ.getHeight();
                C452870Hic c452870Hic26 = this.i;
                layoutParams2.x = c452870Hic26.LJIIL;
                layoutParams2.y = ((int) c452870Hic26.LIZ) + c452870Hic26.LJIILL;
                ImageView imageView2 = new ImageView(activity);
                WindowManager windowManager2 = activity.getWindowManager();
                WindowViewHook.onWindowViewAdded(new Object[]{imageView2, layoutParams2});
                windowManager2.addView(imageView2, layoutParams2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS47S0100000_10(interfaceC452910Hig, 17));
                ((ArrayList) this.b).clear();
                ((HashMap) this.a).clear();
                ((ArrayList) this.b).add(imageView2);
                ((ArrayList) this.b).add(imageView);
                ((HashMap) this.a).put(1, imageView);
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((ImageView) it.next()).setVisibility(4);
                }
                return;
            }
            String strLJIIIZ6 = LJIIIZ();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[showCustomDialogView]not show toast because invalid dialog mode:");
            sb6.append(((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ);
            C0HZA.LJIIIZ(strLJIIIZ6, StringBuilderCache.release(sb6));
            return;
        }
        AbstractActivityC452480Hhz abstractActivityC452480Hhz2 = (AbstractActivityC452480Hhz) activity;
        if (this.i.LJJIJ == 1) {
            if (this.f.LIZJ) {
                int i28 = 0;
                LIZIZ(0, c452880Hid.LJII, abstractActivityC452480Hhz2, c452880Hid.LJIILJJIL, false, 1, "hostCustomView");
                if (this.f.LJJ) {
                    i28 = this.i.LJJII;
                }
                LIZIZ(i28, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIILLIIL, true, 2, "agreeButtonView");
                LIZIZ(0, c452880Hid.LJIIJJI, abstractActivityC452480Hhz2, c452880Hid.LJIILL, false, 3, "rejectButtonView");
                if (this.f.LJJ) {
                    LIZIZ(0, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIIZILJ, false, 5, "agreeButtonLeftView");
                    LIZIZ(c452880Hid.LJIIIZ, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIJ, false, 6, "agreeButtonRightView");
                    LIZIZ(0, c452880Hid.LJIIL, abstractActivityC452480Hhz2, c452880Hid.LJIJI, false, -1, "agreeButtonBottomView");
                }
            } else {
                int i29 = 0;
                LIZIZ(0, c452880Hid.LJII, abstractActivityC452480Hhz2, c452880Hid.LJIILJJIL, false, 1, "hostCustomView");
                if (this.f.LJJ) {
                    i29 = this.i.LJJII;
                }
                LIZIZ(i29, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIILLIIL, true, 2, "agreeButtonView");
                LIZIZ(0, c452880Hid.LJIIJJI, abstractActivityC452480Hhz2, c452880Hid.LJIILL, false, 3, "rejectButtonView");
                if (this.f.LJJ) {
                    LIZIZ(0, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIIZILJ, false, 5, "agreeButtonLeftView");
                    LIZIZ(c452880Hid.LJIIIZ, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIJ, false, 6, "agreeButtonRightView");
                    View view2 = c452880Hid.LJIJI;
                    if (view2 != null) {
                        LIZIZ(0, c452880Hid.LJIIL, abstractActivityC452480Hhz2, view2, false, -1, "agreeButtonBottomView");
                    }
                }
            }
        } else {
            if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZ != 8) {
                LIZIZ(c452880Hid.LJIIIIZZ, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIILLIIL, true, 2, "agreeButtonView");
                LIZIZ(c452880Hid.LJIIIZ, c452880Hid.LJIIJ, abstractActivityC452480Hhz2, c452880Hid.LJIJ, false, -1, "agreeButtonRightView");
                LIZIZ(0, c452880Hid.LJIIL, abstractActivityC452480Hhz2, c452880Hid.LJIJI, false, -1, "agreeButtonBottomView");
            }
            LIZIZ(0, c452880Hid.LJIIJJI, abstractActivityC452480Hhz2, c452880Hid.LJIILL, false, 3, "rejectButtonView");
            LIZIZ(0, c452880Hid.LJII, abstractActivityC452480Hhz2, c452880Hid.LJIILJJIL, false, 1, "hostCustomView");
        }
        View view3 = c452880Hid.LJIILLIIL;
        final View view4 = c452880Hid.LJIILL;
        final Rect rect = this.v;
        C0HZA.LIZIZ(LJIIIZ(), "[showCustomDialogView]set rejectButton onTouch listener");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS215S0300000_10(this, view3, interfaceC452910Hig, 1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, new View.OnTouchListener() { // from class: X.0Hib
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view5, MotionEvent motionEvent) {
                Rect rect2;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                long downTime = motionEvent.getDownTime();
                String strLJIIIZ7 = this.d.LJIIIZ();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[rejectButtonView-onTouch]x:");
                sb7.append(x);
                sb7.append(" y:");
                sb7.append((int) y);
                sb7.append(" viewHeight:");
                sb7.append(view4.getHeight());
                sb7.append(" downTime:");
                sb7.append(downTime);
                C0HZA.LIZIZ(strLJIIIZ7, StringBuilderCache.release(sb7));
                if (x > 0.0f && y > 0.0f && (rect2 = rect) != null && x >= rect2.left && x <= rect2.right && y <= rect2.height()) {
                    C0HZA.LIZIZ(this.d.LJIIIZ(), "[rejectButtonView-onTouch]find user click reject button");
                    interfaceC452910Hig.LIZLLL();
                }
                if (y <= 0.0f && x <= 0.0f) {
                    AbstractC452850Hia abstractC452850Hia = this.d;
                    abstractC452850Hia.q = downTime;
                    abstractC452850Hia.LIZLLL(interfaceC452910Hig);
                    return false;
                }
                return false;
            }
        });
        View view5 = c452880Hid.LJIJJ;
        if (view5 != null) {
            LIZIZ(0, this.i.LJJIIZ, abstractActivityC452480Hhz2, view5, false, -1, "expandTopEmptyAreaView");
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c452880Hid.LJIJJ, new ATListenerS215S0300000_10(this, c452880Hid, interfaceC452910Hig, 2));
        }
        C0HZA.LIZIZ(LJIIIZ(), "[showCustomDialogView]set custom view onTouch listener");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c452880Hid.LJIILJJIL, new ATListenerS215S0300000_10(this, c452880Hid, interfaceC452910Hig, 3));
    }

    public final void LIZIZ(int i, int i2, AbstractActivityC452480Hhz abstractActivityC452480Hhz, View view, boolean z, int i3, final String str) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2005, 262168, -3);
        layoutParams.gravity = 8388691;
        layoutParams.x = i;
        layoutParams.y = i2;
        layoutParams.token = abstractActivityC452480Hhz.o;
        String strLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[addViewToToastWindow]viewName:");
        sb.append(str);
        sb.append(" target_x:");
        sb.append(i);
        sb.append(" target_y:");
        sb.append(i2);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        layoutParams.windowAnimations = R.style.__res_0x7f12083b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k2w);
        ((ArrayList) this.b).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (i3 > 0) {
            ((HashMap) this.a).put(Integer.valueOf(i3), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (z) {
            ((ArrayList) this.c).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        WindowManager windowManager = abstractActivityC452480Hhz.getWindowManager();
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Hif
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strLJIIIZ2 = this.c.LJIIIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[addViewToToastWindow]viewName:");
                sb2.append(str);
                sb2.append(" finish show,timeCost:");
                sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                C0HZA.LJI(strLJIIIZ2, StringBuilderCache.release(sb2));
            }
        });
    }
}
