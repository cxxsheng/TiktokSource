package X;

import Y.ACListenerS24S0300000_23;
import Y.ADListenerS709S0100000_23;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiProxyImpl;
import com.ss.android.ugc.aweme.poi.utils.IPoiProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0c27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000480c27 {
    public final NearbyPageType LIZ;
    public final NearbyFeedStyle LIZIZ;
    public final C980750bWI LIZJ;
    public Dialog LIZLLL;
    public LinearLayout LJ;
    public LinearLayout LJFF;
    public FrameLayout LJI;
    public ImageView LJII;
    public ImageView LJIIIIZZ;
    public ImageView LJIIIZ;
    public ImageView LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public boolean LJIJJ;
    public Function0<Unit> LJIJJLI;

    public final boolean LJI() {
        Dialog dialog = this.LIZLLL;
        if (dialog == null || !dialog.isShowing()) {
            return false;
        }
        return true;
    }

    public final int[] LIZLLL() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int[] iArr = new int[2];
        int i = 0;
        do {
            iArr[i] = -1;
            i++;
        } while (i < 2);
        Dialog dialog = this.LIZLLL;
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iArr);
        }
        return iArr;
    }

    public final void LJFF() {
        Window window;
        Dialog dialog = this.LIZLLL;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-2, -2);
            window.setGravity(8388691);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.y = DuxUnitExtensionKt.dp2px(this.LJIILIIL);
            }
        }
    }

    public final void LIZ() {
        boolean z;
        Unit unit;
        Log.INSTANCE.d("NearbyBackFloatManager", "dismiss: ");
        Dialog dialog = this.LIZLLL;
        if (dialog != null && dialog.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                Dialog dialog2 = this.LIZLLL;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.ui.nea64", "dis", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.LIZLLL = null;
        this.LJIIJJI = -1L;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJIIJ = null;
        this.LJIIIZ = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIL = true;
        this.LJIILIIL = LIZJ(142);
        this.LJIIZILJ = 3;
        this.LJIILLIIL = 3;
    }

    public static int LIZJ(int i) {
        if (C1000490c28.LIZJ() && NearbyUtils.LIZIZ()) {
            IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
            int iLIZJ = C1007360cDD.LIZJ();
            if (iPadCommonServiceLIZJ.LIZIZ()) {
                return DuxUnitExtensionKt.LIZ(Integer.valueOf((int) (iLIZJ * 0.25d)));
            }
            return DuxUnitExtensionKt.LIZ(Integer.valueOf((int) (iLIZJ * 0.5d)));
        }
        return i;
    }

    public static String LIZIZ(String str) {
        String str2;
        String str3;
        IPoiProxy iPoiProxyLJIIL;
        String strGenerateSession;
        HashMap<String, String> map = new HashMap<>();
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("poi_enter_method");
        if (queryParameter == null) {
            queryParameter = "";
        }
        map.put("poi_enter_method", queryParameter);
        String queryParameter2 = uri.getQueryParameter("confirm_enter_page");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        map.put("confirm_enter_page", queryParameter2);
        String queryParameter3 = uri.getQueryParameter("life_extra_info");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        map.put("life_extra_info", queryParameter3);
        String str4 = map.get("poi_enter_method");
        if (((str4 == null || str4.length() == 0) && (((str2 = map.get("confirm_enter_page")) == null || str2.length() == 0) && ((str3 = map.get("life_extra_info")) == null || str3.length() == 0))) || (iPoiProxyLJIIL = PoiProxyImpl.LJIIL()) == null || (strGenerateSession = iPoiProxyLJIIL.generateSession(map)) == null) {
            return "";
        }
        return strGenerateSession;
    }

    public final void LJ(int i) {
        int i2;
        if (this.LJIJI > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIJJI;
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("diffTime: ");
            sb.append(jCurrentTimeMillis);
            sb.append(", pos: ");
            sb.append(i);
            sb.append(", count: ");
            sb.append(this.LJIJ);
            log.d("NearbyBackFloatManager", StringBuilderCache.release(sb));
            if (i >= this.LJIJ && jCurrentTimeMillis >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && this.LJIIL) {
                LJII(this.LJ, this.LJFF);
                this.LJIIL = false;
                return;
            }
            return;
        }
        if (this.LIZIZ.isDual()) {
            i2 = this.LJIIZILJ;
        } else {
            i2 = this.LJIILLIIL;
        }
        if (i >= i2 && System.currentTimeMillis() - this.LJIIJJI >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            LIZ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfigChanged(C1000820c2f event) {
        Window window;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1000490c28.LIZJ() && NearbyUtils.LIZIZ()) {
            try {
                Dialog dialog = this.LIZLLL;
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    this.LJIILIIL = LIZJ(142);
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if (attributes != null) {
                        attributes.y = DuxUnitExtensionKt.dp2px(this.LJIILIIL);
                    }
                    window.setAttributes(window.getAttributes());
                } else {
                    window = null;
                }
                Result.m1866constructorimpl(window);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.ui.nea64", "onConfigChanged", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LJII(final View view, View view2) {
        long j;
        if (view == null || view2 == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -90.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setStartDelay(150L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(150L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(300L);
        if (this.LJIJI <= 0) {
            if (C149600ax.LIZ) {
                j = 5000;
            } else {
                j = 2300;
            }
            animatorSet.setStartDelay(j);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0c25
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                view.setVisibility(8);
                C1000480c27 c1000480c27 = this;
                if (c1000480c27.LJIJI <= 0) {
                    C980750bWI c980750bWI = c1000480c27.LIZJ;
                    C635702Tg.LIZ(c980750bWI.d, c1000480c27.LIZLLL());
                }
            }
        });
        animatorSet.start();
    }

    public final void LJIIIIZZ(Context context, final NearbyFloatBackContextStruct nearbyFloatBackContextStruct) {
        Boolean boolValueOf;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show:");
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            boolValueOf = Boolean.valueOf(dialog.isShowing());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(",floatBackInfo:");
        sb.append(nearbyFloatBackContextStruct);
        sb.append(' ');
        log.d("NearbyBackFloatManager", StringBuilderCache.release(sb));
        Dialog dialog2 = this.LIZLLL;
        int iIntValue3 = 0;
        if ((dialog2 != null && dialog2.isShowing()) || nearbyFloatBackContextStruct == null) {
            return;
        }
        Application application = ApplicationHolder.getApplication();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(application), R.layout.__res_0x7f0d266a, null, false);
        this.LJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        this.LJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bjr);
        this.LJII = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h2c);
        this.LJIIIIZZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h2d);
        this.LJFF = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bjo);
        this.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d4_);
        this.LJIIJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d4__res_0x7f0a1f07);
        if (C149600ax.LIZ) {
            LinearLayout linearLayout = this.LJ;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f084988);
            }
            ImageView imageView = this.LJII;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.LJIIIIZZ;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.LJFF;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(R.drawable.__res_0x7f084988);
            }
            ImageView imageView3 = this.LJIIIZ;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = this.LJIIJ;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bjz);
        if (textView != null) {
            textView.setText(nearbyFloatBackContextStruct.getText());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS24S0300000_23(this, nearbyFloatBackContextStruct, application, 5));
        Dialog dialog3 = new Dialog(context);
        dialog3.setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LIZLLL = dialog3;
        if (nearbyFloatBackContextStruct.getOffsetFromBottom() > 0) {
            this.LJIILIIL = LIZJ(nearbyFloatBackContextStruct.getOffsetFromBottom());
        }
        LJFF();
        Dialog dialog4 = this.LIZLLL;
        if (dialog4 != null) {
            dialog4.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0c26
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C1000480c27 c1000480c27 = this.a;
                    c1000480c27.getClass();
                    c1000480c27.LJIIJJI = System.currentTimeMillis();
                    C1000480c27 c1000480c272 = this.a;
                    if (c1000480c272.LJIJI > 0) {
                        C980750bWI c980750bWI = c1000480c272.LIZJ;
                        C635702Tg.LIZ(c980750bWI.d, c1000480c272.LIZLLL());
                        return;
                    }
                    if (c1000480c272.LJIIL) {
                        c1000480c272.LJII(c1000480c272.LJ, c1000480c272.LJFF);
                        this.a.LJIIL = false;
                    } else {
                        C980750bWI c980750bWI2 = c1000480c272.LIZJ;
                        C635702Tg.LIZ(c980750bWI2.d, c1000480c272.LIZLLL());
                    }
                    EventBusWrapper.register(this.a);
                }
            });
        }
        Dialog dialog5 = this.LIZLLL;
        if (dialog5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog5, new ADListenerS709S0100000_23(this, 1));
        }
        Integer singleHiddenCount = nearbyFloatBackContextStruct.getSingleHiddenCount();
        int iIntValue4 = 3;
        if (singleHiddenCount != null) {
            iIntValue = singleHiddenCount.intValue();
        } else {
            iIntValue = 3;
        }
        this.LJIILLIIL = iIntValue;
        Integer doubleHiddenCount = nearbyFloatBackContextStruct.getDoubleHiddenCount();
        if (doubleHiddenCount != null) {
            iIntValue4 = doubleHiddenCount.intValue();
        }
        this.LJIIZILJ = iIntValue4;
        Integer shrinkCount = nearbyFloatBackContextStruct.getShrinkCount();
        if (shrinkCount != null) {
            iIntValue2 = shrinkCount.intValue();
        } else {
            iIntValue2 = 2;
        }
        this.LJIJ = iIntValue2;
        Integer resident = nearbyFloatBackContextStruct.getResident();
        if (resident != null) {
            iIntValue3 = resident.intValue();
        }
        this.LJIJI = iIntValue3;
        Dialog dialog6 = this.LIZLLL;
        if (dialog6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog6);
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "NearbyBackFloatManager_show");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0byz
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00ca  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r8 = this;
                    X.0c27 r4 = r8.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r7 = X.C1004090c7w.LIZIZ
                    com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct r5 = r2
                    r4.getClass()
                    java.util.HashMap r3 = new java.util.HashMap
                    r3.<init>()
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r4.LIZ
                    java.lang.String r1 = X.C979750bUg.LJIIJ(r0)
                    java.lang.String r0 = "enter_from"
                    r3.put(r0, r1)
                    boolean r0 = com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper.LIZLLL
                    r1 = 0
                    if (r7 == 0) goto Ld3
                    com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct r0 = r7.getGrouponTransStruct()
                    if (r0 == 0) goto Ld3
                    int r0 = r0.LIZIZ()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                L2c:
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = X.C979750bUg.LIZJ(r0)
                    com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper r0 = X.C975750bOE.LIZ(r0)
                    if (r0 == 0) goto L3e
                    X.0bi5 r0 = r0.LIZ()
                    java.lang.String r1 = r0.LIZ()
                L3e:
                    java.lang.String r2 = ""
                    if (r1 != 0) goto L43
                    r1 = r2
                L43:
                    java.lang.String r0 = "previous_enter_from"
                    r3.put(r0, r1)
                    java.lang.String r1 = r5.getButtonType()
                    if (r1 == 0) goto L53
                    java.lang.String r0 = "button_type"
                    r3.put(r0, r1)
                L53:
                    com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = r4.LIZIZ
                    boolean r0 = r0.isDual()
                    java.lang.String r1 = "life_homepage_fresh_type"
                    if (r0 == 0) goto L7b
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r4.LIZ
                    java.lang.String r0 = X.C997300bwz.LIZIZ(r0)
                    r3.put(r1, r0)
                L66:
                    boolean r0 = r4.LJIJJ
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r1 = X.C547560LSt.LIZ(r0)
                    java.lang.String r0 = "half_screen_showing"
                    r3.put(r0, r1)
                    java.lang.String r0 = "fresh_back_to_page_show"
                    X.C1002310c54.LIZJ(r0, r3)
                    return
                L7b:
                    java.lang.String r0 = "full"
                    r3.put(r1, r0)
                    if (r7 == 0) goto Lca
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r7)
                    if (r0 == 0) goto Lc4
                    long r5 = r0.getRoomId()
                    java.lang.String r1 = "room_id"
                    java.lang.String r0 = java.lang.String.valueOf(r5)
                    r3.put(r1, r0)
                L95:
                    com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r7.getPoiStruct()
                    if (r0 == 0) goto L9f
                    java.lang.String r1 = r0.poiId
                    if (r1 != 0) goto La0
                L9f:
                    r1 = r2
                La0:
                    java.lang.String r0 = "poi_id"
                    r3.put(r0, r1)
                    if (r7 == 0) goto Lbe
                    com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r7.getPoiStruct()
                    if (r0 == 0) goto Lbe
                    com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r0.poiJsonStruct
                    if (r0 == 0) goto Lbe
                    com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra r0 = r0.getPoiAnchorInfoExtra()
                    if (r0 == 0) goto Lbe
                    java.lang.String r0 = r0.getProductId()
                    if (r0 == 0) goto Lbe
                    r2 = r0
                Lbe:
                    java.lang.String r0 = "product_id"
                    r3.put(r0, r2)
                    goto L66
                Lc4:
                    java.lang.String r1 = r7.getAid()
                    if (r1 != 0) goto Lcb
                Lca:
                    r1 = r2
                Lcb:
                    java.lang.String r0 = "item_id"
                    r3.put(r0, r1)
                    if (r7 == 0) goto L9f
                    goto L95
                Ld3:
                    r0 = r1
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC998540byz.run():void");
            }
        }, 500L);
    }

    public C1000480c27(NearbyPageType pageType, NearbyFeedStyle feedStyle, C980750bWI halfDialogVM) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(halfDialogVM, "halfDialogVM");
        this.LIZ = pageType;
        this.LIZIZ = feedStyle;
        this.LIZJ = halfDialogVM;
        this.LJIIJJI = -1L;
        this.LJIIL = true;
        this.LJIILIIL = LIZJ(142);
        this.LJIILL = "";
        this.LJIILLIIL = 3;
        this.LJIIZILJ = 3;
        this.LJIJ = 2;
    }
}
