package com.bytedance.android.live.broadcast.dialog;

import X.C1484640od1;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.model.GameDisplayRatio;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GameDisplayRatioDialog extends CommonStandardBottomDialog {
    public final boolean canModify;
    public final Lazy confirmBtn$delegate;
    public GameDisplayRatio gameDisplayRatio;
    public int gameOrientation;
    public final Lazy landscape169Btn$delegate;
    public final Lazy landscape43Btn$delegate;
    public final Lazy landscapeBtn$delegate;
    public final Lazy landscapeOriginalBtn$delegate;
    public Toast mToast;
    public final Lazy portraitBtn$delegate;
    public final Lazy portraitOriginalBtn$delegate;
    public final Lazy portraitOriginalLayout$delegate;
    public final List<C1484640od1> ratioConfigList;
    public final StartLiveViewModel startLiveViewModel;
    public final Lazy tipsImv$delegate;
    public final Lazy tipsTv$delegate;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d387e;
    }

    private final TextView getConfirmBtn() {
        return (TextView) this.confirmBtn$delegate.getValue();
    }

    private final TextView getLandscape169Btn() {
        return (TextView) this.landscape169Btn$delegate.getValue();
    }

    private final TextView getLandscape43Btn() {
        return (TextView) this.landscape43Btn$delegate.getValue();
    }

    private final TextView getLandscapeBtn() {
        return (TextView) this.landscapeBtn$delegate.getValue();
    }

    private final TextView getLandscapeOriginalBtn() {
        return (TextView) this.landscapeOriginalBtn$delegate.getValue();
    }

    private final TextView getPortraitBtn() {
        return (TextView) this.portraitBtn$delegate.getValue();
    }

    private final TextView getPortraitOriginalBtn() {
        return (TextView) this.portraitOriginalBtn$delegate.getValue();
    }

    private final FrameLayout getPortraitOriginalLayout() {
        return (FrameLayout) this.portraitOriginalLayout$delegate.getValue();
    }

    private final ImageView getTipsImv() {
        return (ImageView) this.tipsImv$delegate.getValue();
    }

    private final TextView getTipsTv() {
        return (TextView) this.tipsTv$delegate.getValue();
    }

    private final void addValidRatio() {
        List<C1484640od1> list = this.ratioConfigList;
        TextView landscapeOriginalBtn = getLandscapeOriginalBtn();
        GameDisplayRatio gameDisplayRatio = GameDisplayRatio.RATIO_ORIGINAL;
        Pair<Integer, Integer> pair = C1484640od1.LJIIIIZZ;
        list.add(new C1484640od1(landscapeOriginalBtn, gameDisplayRatio, R.drawable.__res_0x7f086601, pair, "游戏画面横向展示，观众可切换全屏观看", C1484640od1.LJIIJJI));
        this.ratioConfigList.add(new C1484640od1(getPortraitOriginalBtn(), 0, gameDisplayRatio, R.drawable.__res_0x7f086603, pair, "游戏画面纵向全屏展示", C1484640od1.LJIILJJIL, getPortraitOriginalLayout()));
        DisplayMetrics displayMetricsLJIILL = C1621630sBy.LJIILL(getContext());
        int i = displayMetricsLJIILL.widthPixels;
        int i2 = displayMetricsLJIILL.heightPixels;
        if (i2 > i && (i2 * 1.0f) / i >= 1.9444444444444444d && !PadConfigUtils.LIZ()) {
            this.ratioConfigList.add(new C1484640od1(getLandscape169Btn(), GameDisplayRatio.RATIO_16_9, R.drawable.__res_0x7f086602, C1484640od1.LJIIIZ, "游戏画面横向展示，观众切换全屏可看完整画面", C1484640od1.LJIIL));
        }
        if (i2 > i && (i2 * 1.0f) / i >= 1.5d && !PadConfigUtils.LIZ()) {
            this.ratioConfigList.add(new C1484640od1(getLandscape43Btn(), GameDisplayRatio.RATIO_4_3, R.drawable.__res_0x7f086600, C1484640od1.LJIIJ, "游戏画面横向展示，观众切换全屏可看完整画面", C1484640od1.LJIILIIL));
        }
    }

    private final void showCannotModifyTips(int i) {
        if (i != 0) {
            if (i == 1) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b003);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                showToast(strLJJIII);
                return;
            }
            return;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b002);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        showToast(strLJJIII2);
    }

    private final void showToast(String str) {
        Toast toast = this.mToast;
        if (toast == null) {
            this.mToast = Toast.makeText(getContext(), str, 0);
        } else {
            toast.cancel();
            Toast toastMakeText = Toast.makeText(getContext(), str, 0);
            this.mToast = toastMakeText;
            if (toastMakeText != null) {
                toastMakeText.setText(str);
            }
        }
        Toast toast2 = this.mToast;
        if (toast2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast2);
        }
    }

    private final void changeImageUI(C1484640od1 c1484640od1) {
        ViewGroup.LayoutParams layoutParams;
        TextView tipsTv = getTipsTv();
        if (tipsTv != null) {
            tipsTv.setText(c1484640od1.LJFF);
        }
        ImageView tipsImv = getTipsImv();
        if (tipsImv != null) {
            tipsImv.setImageResource(c1484640od1.LIZLLL);
        }
        ImageView tipsImv2 = getTipsImv();
        if (tipsImv2 != null) {
            layoutParams = tipsImv2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = C1621630sBy.LIZJ(c1484640od1.LJ.getFirst().intValue());
                layoutParams.height = C1621630sBy.LIZJ(c1484640od1.LJ.getSecond().intValue());
            }
        } else {
            layoutParams = null;
        }
        ImageView tipsImv3 = getTipsImv();
        if (tipsImv3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tipsImv3, layoutParams);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.gameOrientation = this.startLiveViewModel.nl1().getValue().intValue();
        this.gameDisplayRatio = this.startLiveViewModel.ml1().getValue();
        TextView landscapeBtn = getLandscapeBtn();
        if (landscapeBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landscapeBtn, new ACListenerS40S0100000_2(this, 195));
        }
        TextView portraitBtn = getPortraitBtn();
        if (portraitBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(portraitBtn, new ACListenerS40S0100000_2(this, 196));
        }
        TextView landscapeOriginalBtn = getLandscapeOriginalBtn();
        if (landscapeOriginalBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landscapeOriginalBtn, new ACListenerS40S0100000_2(this, 197));
        }
        TextView landscape169Btn = getLandscape169Btn();
        if (landscape169Btn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landscape169Btn, new ACListenerS40S0100000_2(this, 198));
        }
        TextView landscape43Btn = getLandscape43Btn();
        if (landscape43Btn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landscape43Btn, new ACListenerS40S0100000_2(this, 199));
        }
        FrameLayout portraitOriginalLayout = getPortraitOriginalLayout();
        if (portraitOriginalLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(portraitOriginalLayout, new ACListenerS40S0100000_2(this, CameraPositionSearchWaitTime.DEFAULT));
        }
        TextView confirmBtn = getConfirmBtn();
        if (confirmBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmBtn, new View.OnClickListener() { // from class: X.04eX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1191004eX.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1191004eX viewOnClickListenerC1191004eX, View view) {
                    String simpleName;
                    viewOnClickListenerC1191004eX.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1191004eX.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.GameDisplayRatioDialog$onCreate$7", "com_bytedance_android_live_broadcast_dialog_GameDisplayRatioDialog$onCreate$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        addValidRatio();
        onOrientationClick(this.gameOrientation);
    }

    public final void onOrientationClick(int i) {
        boolean z;
        boolean z2;
        Object obj;
        Object next;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        TextView landscapeBtn = getLandscapeBtn();
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        changeOrientationUI(landscapeBtn, z);
        TextView portraitBtn = getPortraitBtn();
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        changeOrientationUI(portraitBtn, z2);
        for (C1484640od1 c1484640od1 : this.ratioConfigList) {
            FrameLayout frameLayout = c1484640od1.LJII;
            if (frameLayout != null) {
                if (c1484640od1.LIZIZ == i) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                UtilityKotlinExtentionsKt.LJIJJLI(frameLayout, z6);
            }
            TextView textView = c1484640od1.LIZ;
            if (textView != null) {
                if (c1484640od1.LIZIZ == i) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                UtilityKotlinExtentionsKt.LJIJJLI(textView, z5);
            }
            int i2 = c1484640od1.LIZIZ;
            if (i2 == i && i == this.gameOrientation && c1484640od1.LIZJ == this.gameDisplayRatio) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i2 != this.gameOrientation && !this.canModify) {
                z4 = false;
            } else {
                z4 = true;
            }
            changeRatioUI(c1484640od1.LIZ, c1484640od1.LJII, z3, z4);
        }
        Iterator<T> it = this.ratioConfigList.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                C1484640od1 c1484640od12 = (C1484640od1) next;
                if (c1484640od12.LIZIZ == i && c1484640od12.LIZJ == this.gameDisplayRatio) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1484640od1 c1484640od13 = (C1484640od1) next;
        if (c1484640od13 == null) {
            Iterator<T> it2 = this.ratioConfigList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                C1484640od1 c1484640od14 = (C1484640od1) next2;
                if (c1484640od14.LIZIZ == i && c1484640od14.LIZJ == GameDisplayRatio.RATIO_ORIGINAL) {
                    obj = next2;
                    break;
                }
            }
            c1484640od13 = (C1484640od1) obj;
            if (c1484640od13 == null) {
                return;
            }
        }
        changeImageUI(c1484640od13);
    }

    private final void changeOrientationUI(TextView textView, boolean z) {
        String str;
        Drawable drawableLJIIJJI;
        if (textView != null) {
            if (z) {
                str = "#161823";
            } else {
                str = "#99161823";
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            if (z) {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860f9);
            } else {
                drawableLJIIJJI = null;
            }
            textView.setBackground(drawableLJIIJJI);
        }
    }

    public final void onDisplayRatioClick(GameDisplayRatio gameDisplayRatio, int i) {
        boolean z;
        boolean z2;
        int i2 = this.gameOrientation;
        if (i != i2 && !this.canModify) {
            showCannotModifyTips(i);
            return;
        }
        if (this.gameDisplayRatio == gameDisplayRatio && i2 == i) {
            z = true;
        } else {
            z = false;
        }
        this.gameOrientation = i;
        this.gameDisplayRatio = gameDisplayRatio;
        for (C1484640od1 c1484640od1 : this.ratioConfigList) {
            if (c1484640od1.LIZIZ == i && c1484640od1.LIZJ == this.gameDisplayRatio) {
                z2 = true;
            } else {
                z2 = false;
            }
            changeRatioUI(c1484640od1.LIZ, c1484640od1.LJII, z2, true);
            if (z2) {
                String str = c1484640od1.LJI;
                if (str != null && !z) {
                    showToast(str);
                }
                changeImageUI(c1484640od1);
            }
        }
        this.startLiveViewModel.nl1().setValue(Integer.valueOf(this.gameOrientation));
        this.startLiveViewModel.ml1().setValue(this.gameDisplayRatio);
        SPHelper.getEditor().putInt("ttlive_game_live_broadcast_display_ratio", this.gameDisplayRatio.ordinal()).apply();
        SPHelper.getEditor().putInt("xigua_game_live_broadcast_orientation", this.gameOrientation).apply();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDisplayRatioDialog(Context context, StartLiveViewModel startLiveViewModel, boolean z) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
        this.startLiveViewModel = startLiveViewModel;
        this.canModify = z;
        this.gameOrientation = 1;
        this.gameDisplayRatio = GameDisplayRatio.RATIO_ORIGINAL;
        this.landscapeBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 128));
        this.portraitBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 130));
        this.confirmBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 125));
        this.tipsImv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 133));
        this.tipsTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 134));
        this.landscapeOriginalBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 129));
        this.landscape169Btn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 126));
        this.landscape43Btn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, NitaOptAB.OPEN_ALL));
        this.portraitOriginalBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 131));
        this.portraitOriginalLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 132));
        this.ratioConfigList = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void changeRatioUI(TextView textView, FrameLayout frameLayout, boolean z, boolean z2) {
        String str;
        int i;
        if (!z2) {
            str = "#80161823";
        } else if (z) {
            str = "#FE2C55";
        } else {
            str = "#161823";
        }
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        if (z && z2) {
            i = R.drawable.__res_0x7f0860f7;
        } else {
            i = R.drawable.__res_0x7f0860f8;
        }
        if (frameLayout != 0) {
            textView = frameLayout;
        } else if (textView == null) {
            return;
        }
        textView.setBackground(C1621630sBy.LJIIJJI(i));
    }
}
