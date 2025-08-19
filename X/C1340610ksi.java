package X;

import Y.AUListenerS212S0100000_28;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.external.hometab.FixPublishHomeTabANR;
import com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ksi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340610ksi extends C1BUP implements InterfaceC2254961D7r {
    public static final /* synthetic */ int c = 0;

    @Override // X.C1BUP
    public final int LJJJJZI() {
        return 0;
    }

    @Override // X.C1BUP, X.C1BN7
    public final String title() {
        return "拍摄";
    }

    @Override // X.InterfaceC2254961D7r
    public final void dB0() {
        MainTab mainTabLJJIJIL;
        MainTab mainTabLJJIJIL2 = LJJIJIL();
        if (mainTabLJJIJIL2 != null && mainTabLJJIJIL2.isEnabled() && (mainTabLJJIJIL = LJJIJIL()) != null) {
            mainTabLJJIJIL.performClick();
        }
    }

    @Override // X.C1BUP
    public final void LJIILJJIL() {
        PublishButton publishButton;
        MainTab mainTabLJJIJIL = LJJIJIL();
        if ((mainTabLJJIJIL instanceof PublishButton) && (publishButton = (PublishButton) mainTabLJJIJIL) != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(publishButton, 39));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.start();
        }
        super.LJIILJJIL();
    }

    @Override // X.C1BUP
    public final void LJJIJL() {
        PublishButton publishButton;
        MainTab mainTabLJJIJIL = LJJIJIL();
        if ((mainTabLJJIJIL instanceof PublishButton) && (publishButton = (PublishButton) mainTabLJJIJIL) != null) {
            publishButton.LJJIJIIJI(null, "拍摄");
            C788130Up6.LIZ.getClass();
            InterfaceC1339830krS interfaceC1339830krS = (InterfaceC1339830krS) C788130Up6.LJI(InterfaceC1339830krS.class, "HomeShotDynamicIconAbility");
            if (interfaceC1339830krS != null) {
                publishButton.setNowImageRes(interfaceC1339830krS.Rc1(publishButton));
            }
        }
    }

    @Override // X.InterfaceC2254961D7r
    public final void sP0() {
        PublishButton publishButton;
        MainTab mainTabLJJIJIL = LJJIJIL();
        if (mainTabLJJIJIL instanceof PublishButton) {
            publishButton = (PublishButton) mainTabLJJIJIL;
        } else {
            publishButton = null;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1339830krS interfaceC1339830krS = (InterfaceC1339830krS) C788130Up6.LJI(InterfaceC1339830krS.class, "HomeShotDynamicIconAbility");
        if (interfaceC1339830krS != null && publishButton != null) {
            publishButton.setNowImageRes(interfaceC1339830krS.Rc1(publishButton));
        }
    }

    @Override // X.C1BUP
    public final void LJJJJJ(C1BMZ c1bmz) {
        C1339700krF.LIZ(c1bmz);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1340610ksi(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC2254961D7r.class, this);
    }

    @Override // X.InterfaceC2254961D7r
    public final void hu(float f) {
        PublishButton publishButton;
        MainTab mainTabLJJIJIL = LJJIJIL();
        if ((mainTabLJJIJIL instanceof PublishButton) && (publishButton = (PublishButton) mainTabLJJIJIL) != null) {
            publishButton.setPublishViewAlpha$creative_external_impl_release(f);
        }
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LIZ(Bundle bundle) {
        super.LIZ(bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Object obj = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2254961D7r.class, this, (LifecycleOwner) obj);
    }

    @Override // X.InterfaceC2254961D7r
    public final void lw0(int i) {
        View viewMd1;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewMd1 = bottomTabAbility.md1(tabId())) != null) {
            viewMd1.setTranslationX(UnitUtils.dp2px(i));
        }
    }

    @Override // X.C1BUP
    public final void LJJJJLL(C2210251BVs tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (!((Boolean) FixPublishHomeTabANR.LIZ.getValue()).booleanValue() && !C442301h4.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(tab, new View.OnLongClickListener() { // from class: X.08ST
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08ST.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08ST c08st, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c08st.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.hom4.PublishHomeTab$setLongClickListener$2", "com_ss_android_ugc_aweme_tools_external_hometab_PublishHomeTab$setLongClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C1340610ksi c1340610ksi = c08st.a;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1340610ksi.getClass();
                    c1340610ksi.b.LJIIZILJ(context);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(tab, new View.OnLongClickListener() { // from class: X.0ksj
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1340620ksj.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC1340620ksj viewOnLongClickListenerC1340620ksj, View view) {
                    Object objCreateFailure;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC1340620ksj.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.hom4.PublishHomeTab$setLongClickListener$1", "com_ss_android_ugc_aweme_tools_external_hometab_PublishHomeTab$setLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC1340620ksj.getClass();
                    if (!((Boolean) FixPublishHomeTabANR.LIZ.getValue()).booleanValue() || C442301h4.LIZ()) {
                        try {
                            if (Settings.System.getInt(view.getContext().getContentResolver(), "haptic_feedback_enabled", 0) == 0) {
                                view.performHapticFeedback(0, 2);
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.hom4.PublishHomeTab$setLongClickListener$1", "com_ss_android_ugc_aweme_tools_external_hometab_PublishHomeTab$setLongClickListener$1__onLongClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        Result.m1872isFailureimpl(objCreateFailure);
                    }
                    C1340610ksi c1340610ksi = viewOnLongClickListenerC1340620ksj.a;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1340610ksi.getClass();
                    c1340610ksi.b.LJIIZILJ(context);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    @Override // X.C1BUP
    public final void LJJJJLI(MotionEvent motionEvent, View view) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            numValueOf.intValue();
        }
        super.LJJJJLI(motionEvent, view);
    }

    @Override // X.C1BUP
    public final void LJJJJZ(String toTab, boolean z, boolean z2) {
        PublishButton publishButton;
        Intrinsics.checkNotNullParameter(toTab, "toTab");
        MainTab mainTabLJJIJIL = LJJIJIL();
        if (mainTabLJJIJIL instanceof PublishButton) {
            publishButton = (PublishButton) mainTabLJJIJIL;
        } else {
            publishButton = null;
        }
        super.LJJJJZ(toTab, z, z2);
        C788130Up6.LIZ.getClass();
        InterfaceC1339830krS interfaceC1339830krS = (InterfaceC1339830krS) C788130Up6.LJI(InterfaceC1339830krS.class, "HomeShotDynamicIconAbility");
        if (z) {
            if (publishButton != null && interfaceC1339830krS != null) {
                interfaceC1339830krS.Rc1(publishButton);
                return;
            }
            return;
        }
        if (publishButton == null || interfaceC1339830krS == null) {
            return;
        }
        interfaceC1339830krS.TS0(publishButton);
    }
}
