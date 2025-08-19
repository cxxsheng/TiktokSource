package com.bytedance.android.live.broadcast.cast.view;

import X.C04YG;
import X.C1162004Zr;
import X.C1254790ieI;
import X.C1456850nuC;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C296960Bdj;
import X.C639220OvV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS531S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.BroadcastCastManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.DraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class CastFloatDialog extends AlertDialog {
    public static boolean fold;
    public final Activity activity;
    public C639220OvV castOptions;
    public int gravity;
    public boolean isAnimating;
    public static final C296960Bdj Companion = new Object() { // from class: X.0Bdj
    };
    public static int dialogX = (int) C1621630sBy.LIZIZ(12.0f);
    public static int dialogY = (int) C1621630sBy.LIZIZ(12.0f);
    public static int detailContainerHeight = (int) C1621630sBy.LIZIZ(137.0f);
    public static boolean shouldReportAreaShowWhenInit = true;

    @Override // android.app.Dialog
    public void show() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void fold() {
        ((TextView) findViewById(R.id.c65)).setText("返回投屏");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c65), new View.OnClickListener() { // from class: X.05R0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C05R0.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C05R0 c05r0, View view) {
                String simpleName;
                InterfaceC639290Ovc interfaceC639290Ovc;
                c05r0.getClass();
                Set<Long> set = BroadcastCastManager.i;
                C639220OvV c639220OvV = C1394205Qz.LIZ().b;
                if (c639220OvV != null && (interfaceC639290Ovc = c639220OvV.LJIIIZ) != null) {
                    interfaceC639290Ovc.LIZJ();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c05r0.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.cas.v.CastFloatDialog$fold$1", "com_bytedance_android_live_broadcast_cast_view_CastFloatDialog$fold$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        findViewById(R.id.c62).setClickable(false);
        findViewById(R.id.fx7).setVisibility(8);
    }

    public final void showStopDialog() {
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 2);
        c1456850nuC.LIZ.LJFF = "是否结束投屏？";
        c1456850nuC.LIZLLL("取消", new DialogInterface.OnClickListener() { // from class: X.0Bdi
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c1456850nuC.LJFF("确认", new ACListenerS531S0100000_2(this, 0));
        c1456850nuC.LJIIIZ();
    }

    private final void initTextMessage() {
        InterfaceC1702406ep<DataCenter> interfaceC1702406epZl1;
        IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.LJIIJ(IPublicScreenService.class);
        DataCenter value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epZl1 = roomContextLIZLLL.zl1()) != null) {
            value = interfaceC1702406epZl1.getValue();
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((ViewGroup) findViewById(R.id.fx7)).addView(iPublicScreenService.createFloatTextMessageView(value, context, false), -1, -1);
        if (shouldReportAreaShowWhenInit) {
            logInteractAreaShow();
            shouldReportAreaShowWhenInit = false;
        }
    }

    public final void unfold() {
        ((TextView) findViewById(R.id.c65)).setText("正在投屏");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c65), null);
        findViewById(R.id.c62).setClickable(true);
        if (fold) {
            findViewById(R.id.c62).setRotation(180.0f);
            findViewById(R.id.fx7).setVisibility(8);
        } else {
            findViewById(R.id.c62).setRotation(0.0f);
            findViewById(R.id.fx7).setVisibility(0);
        }
    }

    private final void logInteractAreaShow() {
        FrameLayout frameLayout;
        Room value;
        String idString;
        String idStr;
        String str;
        String str2;
        int i;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        String str3;
        User owner;
        InterfaceC1162204Zt<Room> room;
        try {
            if (!fold && (frameLayout = (FrameLayout) findViewById(R.id.fx7)) != null && frameLayout.getVisibility() == 0) {
                ALogger.d("CastFloatDialog", "logInteractAreaShow report");
                C04YG c04yg = RoomContext.R9;
                LiveMode value2 = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[7];
                if (value != null && (owner = value.getOwner()) != null) {
                    idString = owner.getIdString();
                } else {
                    idString = null;
                }
                pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
                if (value != null) {
                    idStr = value.getIdStr();
                } else {
                    idStr = null;
                }
                pairArr[1] = TuplesKt.to("room_id", String.valueOf(idStr));
                C639220OvV c639220OvV = this.castOptions;
                String str4 = "";
                if (c639220OvV == null || (str = c639220OvV.LIZJ) == null) {
                    str = "";
                }
                pairArr[2] = TuplesKt.to("content_id", str);
                C639220OvV c639220OvV2 = this.castOptions;
                if (c639220OvV2 != null && (str3 = c639220OvV2.LIZLLL) != null) {
                    str4 = str3;
                }
                pairArr[3] = TuplesKt.to("content_name", str4);
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL2.Yl1()) != null) {
                    value2 = interfaceC1702306eoYl1.getValue();
                }
                pairArr[4] = TuplesKt.to("live_type", C1162004Zr.LIZ(value2));
                if (currentScene == 0) {
                    str2 = "single";
                } else {
                    str2 = "multi";
                }
                pairArr[5] = TuplesKt.to("cast_scene", str2);
                C639220OvV c639220OvV3 = this.castOptions;
                if (c639220OvV3 != null) {
                    i = c639220OvV3.LIZ;
                } else {
                    i = 0;
                }
                pairArr[6] = TuplesKt.to("cast_biz_value", C1162004Zr.LIZIZ(i));
                iLiveLoggerLIZLLL.sendLog("livesdk_anchor_screenprojection_interact_area_show", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, Room.class);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.cas.v.cas14", "lint4ares", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("CastFloatDialog", "logInteractAreaShow error:", th);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.onTouchEvent(ev);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    public final void animateClose(final View view) {
        ValueAnimator valueAnimatorCreateDropAnimator = createDropAnimator(view, detailContainerHeight, 0);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorCreateDropAnimator, new AnimatorListenerAdapter() { // from class: X.05GA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                view.setVisibility(8);
                this.isAnimating = false;
            }
        });
        valueAnimatorCreateDropAnimator.start();
    }

    public final void animateOpen(View view) {
        view.setVisibility(0);
        ValueAnimator valueAnimatorCreateDropAnimator = createDropAnimator(view, 0, detailContainerHeight);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorCreateDropAnimator, new AnimatorListenerAdapter() { // from class: X.05GB
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.isAnimating = false;
            }
        });
        valueAnimatorCreateDropAnimator.start();
        logInteractAreaShow();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
        if (alertDialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((alertDialog instanceof BottomSheetDialog) || (alertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (alertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(alertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(alertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cast_view_CastFloatDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((alertDialog instanceof Dialog) && alertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(alertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
                c2252541CzJ.LJIIIIZZ(alertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(alertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (alertDialog instanceof Dialog) && alertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(alertDialog));
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        WindowManager.LayoutParams attributes3;
        WindowManager.LayoutParams attributes4;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d38c1);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 8);
        }
        Window window4 = getWindow();
        if (window4 != null && (attributes4 = window4.getAttributes()) != null) {
            attributes4.width = (int) C1621630sBy.LIZIZ(228.0f);
        }
        Window window5 = getWindow();
        if (window5 != null && (attributes3 = window5.getAttributes()) != null) {
            attributes3.height = (int) C1621630sBy.LIZIZ(200.0f);
        }
        Window window6 = getWindow();
        if (window6 != null && (attributes2 = window6.getAttributes()) != null) {
            attributes2.x = dialogX;
        }
        Window window7 = getWindow();
        if (window7 != null && (attributes = window7.getAttributes()) != null) {
            attributes.y = dialogY;
        }
        if (this.gravity == 0) {
            this.gravity = 51;
        }
        Window window8 = getWindow();
        if (window8 != null) {
            window8.setGravity(this.gravity);
        }
        C639220OvV c639220OvV = this.castOptions;
        if (c639220OvV != null) {
            if (c639220OvV.LJIIJJI != null) {
                ImageLoader.LJIIJ((HSImageView) findViewById(R.id.c63), c639220OvV.LJIIJJI);
            } else if (c639220OvV != null && c639220OvV.LJIIJ != null) {
                ((DraweeView) findViewById(R.id.c63)).setImageBitmap(c639220OvV.LJIIJ);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(findViewById(R.id.c64), new View.OnTouchListener() { // from class: X.05G9
            public int a;
            public int b;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                WindowManager.LayoutParams attributes5;
                WindowManager.LayoutParams attributes6;
                if (motionEvent == null || view == null) {
                    return false;
                }
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 2) {
                        return false;
                    }
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    int i = rawX - this.a;
                    int i2 = rawY - this.b;
                    this.a = rawX;
                    this.b = rawY;
                    Window window9 = this.c.getWindow();
                    if (window9 != null && (attributes6 = window9.getAttributes()) != null) {
                        attributes6.x += i;
                        attributes6.y += i2;
                    }
                    Window window10 = this.c.getWindow();
                    if (window10 != null) {
                        Window window11 = this.c.getWindow();
                        if (window11 != null) {
                            attributes5 = window11.getAttributes();
                        } else {
                            attributes5 = null;
                        }
                        window10.setAttributes(attributes5);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.c);
                    return true;
                }
                this.a = (int) motionEvent.getRawX();
                this.b = (int) motionEvent.getRawY();
                motionEvent.getRawX();
                motionEvent.getRawY();
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.y5__res_0x7f0aa3df), new ACListenerS16S0200000_2(this, c639220OvV, 49));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c62), new ACListenerS40S0100000_2(this, 164));
        initTextMessage();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CastFloatDialog(Context context, C639220OvV c639220OvV) {
        this(context, c639220OvV, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastFloatDialog(Context context, C639220OvV c639220OvV, int i) {
        Activity activity;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.castOptions = c639220OvV;
        this.gravity = i;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.activity = activity;
    }

    private final ValueAnimator createDropAnimator(View view, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 23));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }
}
