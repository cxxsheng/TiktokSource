package Y;

import X.AbstractC210214177x;
import X.AbstractC210237178u;
import X.AnonymousClass1768;
import X.AnonymousClass1774;
import X.AnonymousClass1790;
import X.AnonymousClass1792;
import X.C1621630sBy;
import X.C176N;
import X.C176P;
import X.C176S;
import X.C177Q;
import X.C178Y;
import X.C17AO;
import X.C17BL;
import X.C17H2;
import X.C17H4;
import X.C17H7;
import X.C17K4;
import X.C17KT;
import X.C17W3;
import X.C21000516zw;
import X.C210217178a;
import X.C210218178b;
import X.C210268179z;
import X.C21028117Am;
import X.C21044917Gy;
import X.C21214017tH;
import X.C21215917ta;
import X.C21216917tk;
import X.C21217017tl;
import X.C624702Pa;
import X.InterfaceC20941316qO;
import X.ViewOnClickListenerC21183517oM;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveLinkDialog;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordFragmentNew;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt;
import com.bytedance.android.live.revlink.impl.ui.LiveLoadingLayout;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.google.android.material.tabs.TabLayout;
import com.lynx.animax.UIAnimaX;
import com.lynx.animax.base.AnimaXError;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.event.LynxCustomEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class ARunnableS379S0100000_43 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$10(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        MultiAnchorLinkUserInviteDialog.initViews$lambda$25$lambda$22((MultiAnchorLinkUserInviteDialog) aRunnableS379S0100000_43.l0);
    }

    public static final void run$11(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        PkRandomMatchDialogV2.updateAndObserverInviting$lambda$16$lambda$15((PkRandomMatchDialogV2) aRunnableS379S0100000_43.l0);
    }

    public static final void run$15(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        MultiAnchorTeamPkUserInviteDialog.initViews$lambda$21$lambda$18((MultiAnchorTeamPkUserInviteDialog) aRunnableS379S0100000_43.l0);
    }

    public static final void run$2(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((ScreenLiveLinkDialog) aRunnableS379S0100000_43.l0).lambda$popTopFragment$3();
    }

    public static final void run$36(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((RevLinkDialog) aRunnableS379S0100000_43.l0).lambda$popTopFragment$3();
    }

    @Override // java.lang.Runnable
    public final void run() {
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
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$12(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((Function0) aRunnableS379S0100000_43.l0).invoke();
    }

    public static final void run$13(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((Function0) aRunnableS379S0100000_43.l0).invoke();
    }

    public static final void run$14(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((Function0) aRunnableS379S0100000_43.l0).invoke();
    }

    public static final void run$22(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((FeedMultiWidget) aRunnableS379S0100000_43.l0).LIZ();
    }

    public static final void run$23(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((Function0) aRunnableS379S0100000_43.l0).invoke();
    }

    public static final void run$25(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((PkItemExposeRecyclerView) aRunnableS379S0100000_43.l0).LJJ();
    }

    public static final void run$26(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((PkItemExposeRecyclerView) aRunnableS379S0100000_43.l0).LJJ();
    }

    public static final void run$27(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((PkItemExposeRecyclerViewOpt) aRunnableS379S0100000_43.l0).LJIJJLI();
    }

    public static final void run$28(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((PkItemExposeRecyclerViewOpt) aRunnableS379S0100000_43.l0).LJIJJLI();
    }

    public static final void run$4(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((C17W3) aRunnableS379S0100000_43.l0).LJIILL();
    }

    public static final void run$30(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C21215917ta c21215917ta = (C21215917ta) aRunnableS379S0100000_43.l0;
        c21215917ta.getClass();
        c21215917ta.LIZ = new C21216917tk();
    }

    public static final void run$31(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C21215917ta c21215917ta = (C21215917ta) aRunnableS379S0100000_43.l0;
        c21215917ta.getClass();
        c21215917ta.LIZ = new C21216917tk();
    }

    public static final void run$32(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C21215917ta c21215917ta = (C21215917ta) aRunnableS379S0100000_43.l0;
        c21215917ta.getClass();
        c21215917ta.LIZ = new C21217017tl();
    }

    public static final void run$33(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C21215917ta c21215917ta = (C21215917ta) aRunnableS379S0100000_43.l0;
        c21215917ta.getClass();
        c21215917ta.LIZ = new C21214017tH();
    }

    public static final void run$34(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((C21028117Am) aRunnableS379S0100000_43.l0).LIZIZ.LIZJ(0);
    }

    public static final void run$35(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ((LinkRevControlWidget) aRunnableS379S0100000_43.l0).n.LJIL(R.drawable.__res_0x7f086a3c);
    }

    public static final void run$7(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = ((C176N) aRunnableS379S0100000_43.l0).h;
        if (pkInviteUserListRefreshLayout != null) {
            pkInviteUserListRefreshLayout.stopRefresh();
        }
    }

    public static final void run$8(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = ((C176N) aRunnableS379S0100000_43.l0).h;
        if (pkInviteUserListRefreshLayout != null) {
            pkInviteUserListRefreshLayout.stopRefresh();
        }
    }

    public static final void run$16(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        InteractPkRecordFragmentNew interactPkRecordFragmentNew = (InteractPkRecordFragmentNew) aRunnableS379S0100000_43.l0;
        AnonymousClass1792 anonymousClass1792 = interactPkRecordFragmentNew.o;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZJ();
        AbstractC210237178u abstractC210237178u = (AbstractC210237178u) interactPkRecordFragmentNew.e;
        if (abstractC210237178u != null) {
            abstractC210237178u.LJIIJ(0, true);
        }
    }

    public static final void run$17(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        AnonymousClass1790 anonymousClass1790 = (AnonymousClass1790) ((C210218178b) aRunnableS379S0100000_43.l0).e;
        if (anonymousClass1790 != null) {
            anonymousClass1790.LJFF("", true);
        }
    }

    public static final void run$18(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        LiveLoadingLayout liveLoadingLayout = (LiveLoadingLayout) ((C176S) aRunnableS379S0100000_43.l0)._$_findCachedViewById(R.id.tfh);
        if (liveLoadingLayout != null) {
            liveLoadingLayout.setVisibility(0);
        }
    }

    public static final void run$19(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C210217178a c210217178a = (C210217178a) aRunnableS379S0100000_43.l0;
        AnonymousClass1792 anonymousClass1792 = c210217178a.q;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZJ();
        AbstractC210237178u abstractC210237178u = (AbstractC210237178u) c210217178a.e;
        if (abstractC210237178u != null) {
            abstractC210237178u.LJIIJ(0, true);
        }
    }

    public static final void run$20(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C178Y c178y = (C178Y) aRunnableS379S0100000_43.l0;
        AnonymousClass1792 anonymousClass1792 = c178y.o;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZJ();
        AbstractC210214177x abstractC210214177x = (AbstractC210214177x) c178y.e;
        if (abstractC210214177x != null) {
            abstractC210214177x.LJIIIIZZ(0, null, true);
        }
    }

    public static final void run$24(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        ViewOnClickListenerC21183517oM viewOnClickListenerC21183517oM = (ViewOnClickListenerC21183517oM) aRunnableS379S0100000_43.l0;
        View view = viewOnClickListenerC21183517oM.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ((ViewGroup) view).addView(viewOnClickListenerC21183517oM.j);
    }

    public static final void run$29(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        UIAnimaX uIAnimaX = (UIAnimaX) aRunnableS379S0100000_43.l0;
        EventEmitter eventEmitter = uIAnimaX.a.getEventEmitter();
        final int sign = uIAnimaX.getSign();
        final Map<String, Object> mapCreateBlockErrorParam = AnimaXError.createBlockErrorParam();
        eventEmitter.sendCustomEvent(new LynxCustomEvent(sign, mapCreateBlockErrorParam) { // from class: X.183Y
            @Override // com.lynx.tasm.event.LynxCustomEvent
            public final String paramsName() {
                return "detail";
            }
        });
    }

    public static final void run$3(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C17K4 c17k4 = (C17K4) aRunnableS379S0100000_43.l0;
        AnchorLinkUserCenter anchorLinkUserCenter = c17k4.x;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.LIZJ(4, "show_link_list_dialog");
        }
        ((C17KT) c17k4.e).LIZJ(c17k4.f4422t, false);
    }

    public static final void run$37(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C17BL c17bl = (C17BL) aRunnableS379S0100000_43.l0;
        if (c17bl.LIZ.LIZIZ()) {
            c17bl.LIZ.LIZ();
        }
    }

    public static final void run$5(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C176N c176n = (C176N) aRunnableS379S0100000_43.l0;
        InterfaceC20941316qO interfaceC20941316qO = c176n.G;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LIZJ(4, "show_link_list_dialog");
        }
        ((C177Q) c176n.e).LJ(c176n.z, false);
    }

    public static final void run$6(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        C176N c176n = (C176N) aRunnableS379S0100000_43.l0;
        InterfaceC20941316qO interfaceC20941316qO = c176n.G;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LIZJ(4, "show_link_list_dialog");
        }
        ((C177Q) c176n.e).LJ(c176n.z, false);
    }

    public static final void run$21(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout;
        C176P c176p = (C176P) aRunnableS379S0100000_43.l0;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) c176p._$_findCachedViewById(R.id.tf4);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.setVisibility(4);
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout2 = (PkInviteUserListRefreshLayout) c176p._$_findCachedViewById(R.id.zl0);
        if (pkInviteUserListRefreshLayout2 != null && pkInviteUserListRefreshLayout2.isRefreshing() && (pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) c176p._$_findCachedViewById(R.id.zl0)) != null) {
            pkInviteUserListRefreshLayout.stopRefresh();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$9(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AnonymousClass1774 anonymousClass1774 = (AnonymousClass1774) aRunnableS379S0100000_43.l0;
        TabLayout.Tab tabAt = null;
        if (!((Boolean) AnonymousClass1768.LIZJ.getValue(null, AnonymousClass1768.LIZ[1])).booleanValue()) {
            View view = anonymousClass1774.LIZ;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0tf_res_0x7f0aae86)) != null) {
                KProperty<Object>[] kPropertyArr = C17AO.LIZ;
                tabAt = ((TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getTabAt(2);
            }
            Object objLJ = C624702Pa.LJ(tabAt);
            if (objLJ instanceof LinearLayout) {
                LinearLayout linearLayout = (LinearLayout) objLJ;
                if (linearLayout.getChildCount() > 0) {
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(C1621630sBy.LJI());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 48;
                    layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(17);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                    imageView.setImageResource(R.drawable.__res_0x7f086ff4);
                    linearLayout.addView(imageView);
                }
            }
        }
    }

    public static final void run$1(ARunnableS379S0100000_43 aRunnableS379S0100000_43) {
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        long j;
        long j2;
        long j3;
        C17H2 data = ((C21044917Gy) aRunnableS379S0100000_43.l0).LJIIIIZZ;
        Intrinsics.checkNotNullParameter(data, "data");
        C21000516zw c21000516zw = C21000516zw.LIZ;
        if (c21000516zw.LIZJ().getEnable()) {
            C17H4 sceneConfig = c21000516zw.LIZJ().getSceneConfig();
            if (sceneConfig != null && !sceneConfig.getEnable()) {
                return;
            }
            data.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C17H7 c17h7 = data.LIZJ;
            Double dValueOf4 = null;
            if (c17h7 != null) {
                dValueOf = Double.valueOf(c17h7.LIZ);
            } else {
                dValueOf = null;
            }
            linkedHashMap.put("cpu", String.valueOf(dValueOf));
            C17H7 c17h72 = data.LIZJ;
            if (c17h72 != null) {
                dValueOf2 = Double.valueOf(c17h72.LIZIZ);
            } else {
                dValueOf2 = null;
            }
            linkedHashMap.put("cpu_speed", String.valueOf(dValueOf2));
            C17H7 c17h73 = data.LIZJ;
            if (c17h73 != null) {
                dValueOf3 = Double.valueOf(c17h73.LIZLLL);
            } else {
                dValueOf3 = null;
            }
            linkedHashMap.put("stream_preview_fps", String.valueOf(dValueOf3));
            C17H7 c17h74 = data.LIZJ;
            if (c17h74 != null) {
                dValueOf4 = Double.valueOf(c17h74.LIZJ);
            }
            linkedHashMap.put("gpu", String.valueOf(dValueOf4));
            C17H7 c17h75 = data.LIZJ;
            long j4 = 0;
            if (c17h75 != null) {
                j = c17h75.LJ;
            } else {
                j = 0;
            }
            linkedHashMap.put("mem_pss_total", String.valueOf((j / 1024.0d) / 1024.0d));
            C17H7 c17h76 = data.LIZJ;
            if (c17h76 != null) {
                j2 = c17h76.LJFF;
            } else {
                j2 = 0;
            }
            linkedHashMap.put("mem_native", String.valueOf((j2 / 1024.0d) / 1024.0d));
            C17H7 c17h77 = data.LIZJ;
            if (c17h77 != null) {
                j3 = c17h77.LJI;
            } else {
                j3 = 0;
            }
            linkedHashMap.put("mem_java", String.valueOf((j3 / 1024.0d) / 1024.0d));
            C17H7 c17h78 = data.LIZJ;
            if (c17h78 != null) {
                j4 = c17h78.LJII;
            }
            linkedHashMap.put("mem_graphics", String.valueOf((j4 / 1024.0d) / 1024.0d));
            if (data.LIZIZ) {
                linkedHashMap.putAll(data.LJ);
            } else {
                linkedHashMap.put("cur_rev_scene", String.valueOf(data.LIZ));
                linkedHashMap.put("last_rev_scene", String.valueOf(data.LIZ));
            }
            C210268179z.LIZIZ(linkedHashMap);
            C210268179z.LIZJ();
            C210268179z.LIZLLL("livesdk_rd_con_perf_scene_monitor", linkedHashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS379S0100000_43 r17) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS379S0100000_43.run$0(Y.ARunnableS379S0100000_43):void");
    }

    public ARunnableS379S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
