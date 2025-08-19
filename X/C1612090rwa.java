package X;

import Y.ACListenerS69S0100000_32;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0rwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612090rwa extends AbstractC1612110rwc {
    public final ViewGroup d;
    public C1612430rx8 e;
    public final float f;
    public final String g;

    @Override // X.AbstractC1612110rwc
    public final void LJIIJ(IRoom iRoom) {
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIIZZ() {
        C1612430rx8 c1612430rx8 = this.e;
        if (c1612430rx8 != null) {
            c1612430rx8.LJ();
        }
    }

    @Override // X.AbstractC1612110rwc
    public final void LJI() {
        this.e = new C1612430rx8(this.a, this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS69S0100000_32(this, 1));
        C06NQ iLiveSdkProjectModeService = ((INavigationProxyService) ServiceManager.LJIIJ(INavigationProxyService.class)).getILiveSdkProjectModeService();
        if (iLiveSdkProjectModeService != null && Intrinsics.areEqual(iLiveSdkProjectModeService.isPerfToolsDebug(), Boolean.TRUE)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.d, new View.OnLongClickListener() { // from class: X.06NR
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C06NR.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C06NR c06nr, View view) {
                    boolean z;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c06nr.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.el.UserInfoBasicElement$onInit$2", "com_bytedance_android_live_room_navi_userinfo_p_element_UserInfoBasicElement$onInit$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    FragmentActivity activity = c06nr.a.getFragment().getActivity();
                    if (activity == null) {
                        z = false;
                    } else {
                        C06NQ iLiveSdkProjectModeService2 = ((INavigationProxyService) ServiceManager.LJIIJ(INavigationProxyService.class)).getILiveSdkProjectModeService();
                        if (iLiveSdkProjectModeService2 != null) {
                            iLiveSdkProjectModeService2.LIZ(activity);
                        }
                        z = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        if (((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isNewFeedStyle(getDataCenter())) {
            this.d.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086577));
            LIZ().ng0().bl1().setValue(Integer.valueOf((int) UIUtils.dip2Px(getContext(), this.f)));
        } else {
            this.d.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086576));
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0rxE, X.1Egc] */
    @Override // X.AbstractC1612110rwc
    public final void LJII() {
        String strLIZ;
        C1612190rwk c1612190rwkZG0 = LIZ().zG0();
        C951570alE c951570alE = c1612190rwkZG0.c;
        KProperty<?>[] kPropertyArr = C1612190rwk.f;
        LJIIJJI(((InterfaceC1162704Zy) c951570alE.LIZ(c1612190rwkZG0, kPropertyArr[1])).onValueChanged(), new ALambdaS916S0100000_32(this, 78));
        LJIIJJI(c1612190rwkZG0.e.onValueChanged(), new ALambdaS916S0100000_32(this, 79));
        LJIIJJI(((InterfaceC1616790s4A) c1612190rwkZG0.b.LIZ(c1612190rwkZG0, kPropertyArr[0])).onEvent(), new ALambdaS916S0100000_32(this, 80));
        ViewGroup viewGroup = this.d;
        IRoom room = getRoom();
        if (room == null || (strLIZ = C266810AQy.LIZ(room)) == null) {
            strLIZ = "";
        }
        viewGroup.setContentDescription(strLIZ);
        LiveAccessibilityHelper.LIZLLL(this.d, new AccessibilityDelegateCompat() { // from class: X.07S1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                try {
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.el.UserInfoBasicElement$accessibilityCompat$1", "oiniaccnodi", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e(this.a.g, "exception is " + e);
                    SafetyGuard.ensureNotReachHere(this.a.g, "UserInfoBasicElementAccError", e);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                boolean zPerformAccessibilityAction = super.performAccessibilityAction(host, i, bundle);
                if (i == 64 && C1905007Rl.LIZ && !C1905007Rl.LIZJ) {
                    C1905007Rl.LIZ();
                }
                return zPerformAccessibilityAction;
            }
        });
        final ?? r2 = new InterfaceC2291911Egc() { // from class: X.0rxE
            @Override // X.InterfaceC2291911Egc
            public final void onTouchExplorationStateChanged(boolean z) {
                if (z) {
                    LiveAccessibilityHelper.LJIILIIL(this.a.d);
                }
            }
        };
        LiveAccessibilityHelper.LJ(getContext(), r2);
        this.d.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0rx7
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                LiveAccessibilityHelper.LJIIL(this.a.getContext(), r2);
            }
        });
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIZ() {
        String ownerUserIdString;
        String idStr;
        C1612430rx8 c1612430rx8 = this.e;
        if (c1612430rx8 != null) {
            if (!c1612430rx8.d && !c1612430rx8.e) {
                c1612430rx8.f.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086575));
            } else if (!c1612430rx8.LJI() && ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isNewFeedStyle(c1612430rx8.LIZ())) {
                c1612430rx8.f.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086577));
            } else {
                c1612430rx8.f.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086574));
            }
        }
        if (!isAnchor()) {
            try {
                String[] strArr = {"money", "fans", "nothing", "room_money"};
                HashMap map = new HashMap();
                IRoom room = getRoom();
                String str = "";
                if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                map.put("anchor_id", ownerUserIdString);
                IRoom room2 = getRoom();
                if (room2 != null && (idStr = room2.getIdStr()) != null) {
                    str = idStr;
                }
                map.put("room_id", str);
                map.put("rank_type", strArr[3]);
                ((IHostLog) ServiceManager.LJIIJ(IHostLog.class)).logV3("livesdk_live_room_info", map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.el.use58", "llivroi", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612090rwa(C1612020rwT userInfoAbility, ViewGroup anchorInfoContainer) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(anchorInfoContainer, "anchorInfoContainer");
        this.d = anchorInfoContainer;
        this.f = 80.0f;
        this.g = "UserInfoBasicElementAccError";
    }
}
