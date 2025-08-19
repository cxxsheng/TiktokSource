package X;

import android.content.Context;
import android.graphics.Outline;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.BaseLoginService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803860VYn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C803870VYo conf) {
        BaseLoginService baseLoginService;
        IAccountService.LoginParam loginParam;
        final InterfaceC803950VYw interfaceC803950VYw;
        ViewTreeObserver viewTreeObserver;
        BaseLoginService baseLoginService2;
        IAccountService.LoginParam loginParam2;
        final InterfaceC803970VYy interfaceC803970VYy;
        Intrinsics.checkNotNullParameter(conf, "conf");
        AccountLog.LIZJ("OneKeyLoginUtils", "initDialogCnf");
        Window window = conf.LIZ.getWindow();
        Bundle bundle = conf.LIZIZ;
        AccountLog.LIZJ("OneKeyLoginUtils", "doStatusBarInit");
        if (bundle != null) {
            Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("is_immerse_status_bar", false));
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                AccountLog.LIZJ("OneKeyLoginUtils", "doStatusBarInit - adapImmerseStatusBar");
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                    window.setStatusBarColor(0);
                }
            }
        }
        Window window2 = conf.LIZ.getWindow();
        Bundle bundle2 = conf.LIZIZ;
        AccountLog.LIZJ("OneKeyLoginUtils", "doStatusBarFontColorInit");
        if (bundle2 != null) {
            Boolean boolValueOf2 = Boolean.valueOf(bundle2.getBoolean("is_duck_font_color", false));
            if (boolValueOf2.booleanValue()) {
                boolValueOf2.booleanValue();
                AccountLog.LIZJ("OneKeyLoginUtils", "doStatusBarFontColorInit - adjustStatusBarFontColor");
                if (window2 != null) {
                    C0VK3.LIZ(window2, true);
                }
            }
        }
        Window window3 = conf.LIZ.getWindow();
        Bundle bundle3 = conf.LIZIZ;
        AccountLog.LIZJ("OneKeyLoginUtils", "doBgInit");
        if (bundle3 != null) {
            Boolean boolValueOf3 = Boolean.valueOf(bundle3.getBoolean("is_dialog_bg_transparent", false));
            if (boolValueOf3.booleanValue()) {
                boolValueOf3.booleanValue();
                if (window3 != null) {
                    window3.setDimAmount(0.0f);
                }
            }
        }
        final BottomSheetDialog bottomSheetDialog = conf.LIZ;
        Bundle bundle4 = conf.LIZIZ;
        View view = conf.LJFF;
        final Function0<Unit> function0 = conf.LJI;
        AccountLog.LIZJ("OneKeyLoginUtils", "doOutsideTouchInit");
        if (bundle4 != null && bundle4.getBoolean("is_dialog_forbid_outside_touch", false)) {
            bottomSheetDialog.setCanceledOnTouchOutside(false);
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
            }
            ILoginService iLoginServiceLJ = C800460VLl.LJ();
            if ((iLoginServiceLJ instanceof BaseLoginService) && (baseLoginService2 = (BaseLoginService) iLoginServiceLJ) != null && (loginParam2 = baseLoginService2.b) != null && (interfaceC803970VYy = loginParam2.LJFF) != null && view != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0Vhq
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        Context context = bottomSheetDialog.getContext();
                        final InterfaceC803970VYy interfaceC803970VYy2 = interfaceC803970VYy;
                        final Function0<Unit> function02 = function0;
                        new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0Vhr
                            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                            public final boolean onDown(MotionEvent e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                Boolean boolValueOf4 = Boolean.valueOf(interfaceC803970VYy2.onDialogOutSideClick((int) e.getX(), (int) e.getY()));
                                if (boolValueOf4.booleanValue()) {
                                    Function0<Unit> function03 = function02;
                                    boolValueOf4.booleanValue();
                                    if (function03 != null) {
                                        function03.invoke();
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                        }).onTouchEvent(motionEvent);
                        return false;
                    }
                });
            }
        }
        final View view2 = conf.LIZJ;
        AccountLog.LIZJ("OneKeyLoginUtils", "doHeightAdaptInit");
        ILoginService iLoginServiceLJ2 = C800460VLl.LJ();
        if ((iLoginServiceLJ2 instanceof BaseLoginService) && (baseLoginService = (BaseLoginService) iLoginServiceLJ2) != null && (loginParam = baseLoginService.b) != null && (interfaceC803950VYw = loginParam.LJI) != null && view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0VYq
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view2.getViewTreeObserver(), this);
                    interfaceC803950VYw.onHeightObtained(view2.getHeight());
                }
            });
        }
        Bundle bundle5 = conf.LIZIZ;
        View view3 = conf.LIZLLL;
        final float f = conf.LJ;
        AccountLog.LIZJ("OneKeyLoginUtils", "doOutLineShadow");
        if (bundle5 != null) {
            Boolean boolValueOf4 = Boolean.valueOf(bundle5.getBoolean("need_outline_shadow", false));
            if (boolValueOf4.booleanValue()) {
                boolValueOf4.booleanValue();
                if (view3 != null) {
                    view3.setClipToOutline(true);
                    view3.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    view3.setOutlineProvider(new ViewOutlineProvider() { // from class: X.045q
                        @Override // android.view.ViewOutlineProvider
                        public final void getOutline(View view4, Outline outline) {
                            if (view4 != null && outline != null) {
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                int width = view4.getWidth();
                                int height = view4.getHeight();
                                float f2 = f;
                                outline.setRoundRect(0, iRoundToInt, width, height + ((int) f2), f2);
                            }
                        }
                    });
                }
            }
        }
    }
}
