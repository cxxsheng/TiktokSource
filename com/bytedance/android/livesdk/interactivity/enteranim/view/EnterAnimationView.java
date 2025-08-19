package com.bytedance.android.livesdk.interactivity.enteranim.view;

import X.C0XNL;
import X.C1414500mnt;
import X.C1592200rQV;
import X.C1603740rj7;
import X.C1603790rjC;
import X.InterfaceC1593230rSA;
import X.InterfaceC1593240rSB;
import X.InterfaceC1602690rhQ;
import X.InterfaceC1604230rju;
import X.ViewOnClickListenerC1603730rj6;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.ISceneConfig;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.HighlevelNoMessageMonitorEnum;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.RevenueUtils;
import com.bytedance.android.livesdk.interactivity.enteranim.interceptor.PrivilegeEnterPendingInterceptor;
import com.bytedance.android.livesdk.widget.opt.MeasureOptFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class EnterAnimationView extends MeasureOptFrameLayout {
    public ViewOnClickListenerC1603730rj6 a;
    public boolean b;

    public InterfaceC1593240rSB getEntryController() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.a;
        PrivilegeEnterPendingInterceptor privilegeEnterPendingInterceptor = viewOnClickListenerC1603730rj6.r;
        if (privilegeEnterPendingInterceptor != null) {
            privilegeEnterPendingInterceptor.LIZLLL.clear();
            ((ArrayList) privilegeEnterPendingInterceptor.LIZIZ).clear();
            privilegeEnterPendingInterceptor.LIZJ = 0;
        }
        C1603740rj7 c1603740rj7 = viewOnClickListenerC1603730rj6.e;
        if (c1603740rj7 != null) {
            c1603740rj7.LIZJ.LIZ.clear();
            c1603740rj7.LIZ.clear();
            c1603740rj7.LIZIZ.clear();
            C1603790rjC c1603790rjC = c1603740rj7.LIZLLL;
            ((HashMap) c1603790rjC.LIZIZ).clear();
            ((HashMap) c1603790rjC.LIZJ).clear();
            ((HashMap) c1603790rjC.LJ).clear();
            ((HashMap) c1603790rjC.LIZLLL).clear();
            ((HashMap) c1603790rjC.LJFF).clear();
        }
        InterfaceC1602690rhQ interfaceC1602690rhQ = viewOnClickListenerC1603730rj6.j;
        if (interfaceC1602690rhQ != null) {
            interfaceC1602690rhQ.LIZLLL().LIZ(viewOnClickListenerC1603730rj6.v);
            viewOnClickListenerC1603730rj6.j.LJ().LIZ(viewOnClickListenerC1603730rj6.w);
            viewOnClickListenerC1603730rj6.j = null;
        }
        while (viewOnClickListenerC1603730rj6.d.getChildCount() > 0) {
            View childAt = viewOnClickListenerC1603730rj6.d.getChildAt(0);
            UserEnterLevelView userEnterLevelView = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id._4tj_res_0x7f0ac7bd);
            if (userEnterLevelView != null) {
                userEnterLevelView.f6617t = true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewOnClickListenerC1603730rj6.d, childAt);
        }
        Animator animator = viewOnClickListenerC1603730rj6.i;
        if (animator != null) {
            animator.cancel();
            viewOnClickListenerC1603730rj6.i = null;
        }
        QmiHandler.removeCallbacksAndMessages2(viewOnClickListenerC1603730rj6.A, null);
        viewOnClickListenerC1603730rj6.n = 0;
        viewOnClickListenerC1603730rj6.o = false;
        viewOnClickListenerC1603730rj6.a = null;
        viewOnClickListenerC1603730rj6.p = 0;
        RevenueUtils revenueUtils = viewOnClickListenerC1603730rj6.f3490t;
        revenueUtils.LIZ.dispose();
        revenueUtils.LIZJ().jd(revenueUtils.LJII);
        ((LinkedHashMap) revenueUtils.LJI).clear();
    }

    public void setChildMarginBottom(int i) {
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.a;
        if (viewOnClickListenerC1603730rj6 != null) {
            viewOnClickListenerC1603730rj6.h = i;
        }
    }

    public void setUserEventListener(InterfaceC1593230rSA interfaceC1593230rSA) {
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.a;
        if (viewOnClickListenerC1603730rj6 != null) {
            viewOnClickListenerC1603730rj6.f = interfaceC1593230rSA;
        }
    }

    public final void LIZIZ(BaseEnterUserMessage baseEnterUserMessage) {
        if (this.b && (baseEnterUserMessage.LJIIJ != null || baseEnterUserMessage.LJII != -1)) {
            this.a.LIZJ(baseEnterUserMessage);
        } else {
            C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberDropCount);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.opt.MeasureOptFrameLayout, com.bytedance.common.jato.views.JatoOptFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.EnterAnimationView", "com_bytedance_android_livesdk_interactivity_enteranim_view_EnterAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setInteractivityContext(InteractivityPlatformContext interactivityPlatformContext) {
        DataCenter dataCenter;
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.a;
        if (viewOnClickListenerC1603730rj6 != null) {
            viewOnClickListenerC1603730rj6.b = interactivityPlatformContext;
            if (interactivityPlatformContext != null) {
                InterfaceC1602690rhQ value = interactivityPlatformContext.jk1().getValue();
                viewOnClickListenerC1603730rj6.j = value;
                if (value != null) {
                    value.LIZLLL().LIZIZ(viewOnClickListenerC1603730rj6.v);
                    viewOnClickListenerC1603730rj6.j.LJ().LIZIZ(viewOnClickListenerC1603730rj6.w);
                }
            }
            InteractivityPlatformContext interactivityPlatformContext2 = viewOnClickListenerC1603730rj6.b;
            if (interactivityPlatformContext2 != null && (dataCenter = viewOnClickListenerC1603730rj6.a) != null) {
                viewOnClickListenerC1603730rj6.s.LIZIZ(interactivityPlatformContext2, dataCenter);
            }
        }
    }

    public void setDataCenter(final DataCenter dataCenter) {
        DataCenter dataCenter2;
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.a;
        if (viewOnClickListenerC1603730rj6 != null) {
            viewOnClickListenerC1603730rj6.a = dataCenter;
            DataCenter dataCenter3 = viewOnClickListenerC1603730rj6.a;
            Boolean bool = Boolean.FALSE;
            viewOnClickListenerC1603730rj6.e = new C1603740rj7(((Boolean) dataCenter3.get("data_is_anchor", (String) bool)).booleanValue());
            PrivilegeEnterPendingInterceptor privilegeEnterPendingInterceptor = viewOnClickListenerC1603730rj6.r;
            if (privilegeEnterPendingInterceptor != null) {
                privilegeEnterPendingInterceptor.LIZIZ();
            }
            if (viewOnClickListenerC1603730rj6.q != null && dataCenter != null && ((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue()) {
                viewOnClickListenerC1603730rj6.q.LIZ.add(new InterfaceC1604230rju(dataCenter) { // from class: X.0rYk
                    public final DataCenter LIZ;

                    {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        this.LIZ = dataCenter;
                    }

                    @Override // X.InterfaceC1604230rju
                    public final boolean LIZ(C1604100rjh c1604100rjh, BaseEnterUserMessage baseEnterUserMessage) {
                        String scene;
                        ISceneConfig sceneConfig;
                        if (baseEnterUserMessage instanceof C1599860rcr) {
                            INotifyEffectMessage iNotifyEffectMessage = ((C1599860rcr) baseEnterUserMessage).LJIJ;
                            Integer videoTalkRoomSubScene = null;
                            if (iNotifyEffectMessage != null && (sceneConfig = iNotifyEffectMessage.getSceneConfig()) != null) {
                                scene = sceneConfig.getScene();
                            } else {
                                scene = null;
                            }
                            if (Intrinsics.areEqual(scene, "featured_public_screen")) {
                                if (!((Boolean) this.LIZ.get("cmd_selected_message_change_visible_state", (String) Boolean.FALSE)).booleanValue()) {
                                    Integer num = (Integer) this.LIZ.get("data_link_state", (String) 0);
                                    IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                                    if (iInteractivityInjectService != null) {
                                        videoTalkRoomSubScene = iInteractivityInjectService.getVideoTalkRoomSubScene(null);
                                    }
                                    if (num == null || num.intValue() != 0) {
                                        Intrinsics.checkNotNull(num);
                                        if (!C270180Abd.LIZ(num.intValue(), 32)) {
                                            return true;
                                        }
                                    }
                                    if (videoTalkRoomSubScene != null) {
                                        if (videoTalkRoomSubScene.intValue() != 0 && videoTalkRoomSubScene.intValue() != 8) {
                                            return true;
                                        }
                                    } else {
                                        return true;
                                    }
                                } else {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                });
            }
            InteractivityPlatformContext interactivityPlatformContext = viewOnClickListenerC1603730rj6.b;
            if (interactivityPlatformContext != null && (dataCenter2 = viewOnClickListenerC1603730rj6.a) != null) {
                viewOnClickListenerC1603730rj6.s.LIZIZ(interactivityPlatformContext, dataCenter2);
            }
        }
    }

    public EnterAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.a;
        if (viewOnClickListenerC1603730rj6 != null) {
            boolean z2 = true ^ z;
            C1603740rj7 c1603740rj7 = viewOnClickListenerC1603730rj6.e;
            if (c1603740rj7 != null) {
                c1603740rj7.LJ = z2;
            }
        }
    }

    public EnterAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.b = true;
        boolean zBooleanValue = C1414500mnt.LIZ.getValue().booleanValue();
        this.a = new ViewOnClickListenerC1603730rj6(context, this);
        if (zBooleanValue) {
            setClipChildren(true);
        }
    }
}
