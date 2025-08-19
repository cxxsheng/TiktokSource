package X;

import Y.AObjectS88S0200000_34;
import Y.ATListenerS640S0100000_34;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.crossplatform.IMHunterContainerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.IInputView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStreakPetWidgetClickOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.experiment.IMPetAnrOpt;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMPetAttachToWindowFixSettings;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747880vTb {
    public final InterfaceC1748030vTq LIZ;
    public AbstractC1747980vTl LIZIZ;
    public Observer<BreakPointUpdate> LIZJ;
    public final MutableLiveData<FloatingViewState> LIZLLL;
    public final TransmitHandler LJ;
    public final C1747900vTd LJFF;
    public InterfaceC1748040vTr LJI;
    public final C1747910vTe LJII;

    public final Conversation LIZIZ() {
        C970260bFN c970260bFN;
        FloatingViewState value = this.LIZLLL.getValue();
        if (value != null && (c970260bFN = value.LIZIZ) != null) {
            return c970260bFN.LIZ;
        }
        return null;
    }

    public final boolean LIZJ() {
        AbstractC1747980vTl abstractC1747980vTl = this.LIZIZ;
        boolean z = false;
        if (abstractC1747980vTl != null) {
            View view = abstractC1747980vTl.LJ;
            if (view != null && view.isAttachedToWindow()) {
                z = true;
            }
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachToWindow ");
            sb.append(z);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vTe] */
    public C1747880vTb(InterfaceC1748030vTq factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = factory;
        this.LIZLLL = new MutableLiveData<>(new FloatingViewState((FloatingViewState.State) null, (C970260bFN) null, (String) null, 15));
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "StreakFloatingViewManager_<init>_handler");
        this.LJ = transmitHandler;
        this.LJFF = new C1747900vTd();
        this.LJII = new JsEventSubscriber() { // from class: X.0vTe
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                String string2;
                AbstractC1747980vTl abstractC1747980vTl;
                ViewTreeObserver viewTreeObserver;
                ViewTreeObserver viewTreeObserver2;
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("state");
                } else {
                    string = null;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    i = (int) params2.getDouble("container_height");
                } else {
                    i = 0;
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null) {
                    i2 = (int) params3.getDouble("container_width");
                } else {
                    i2 = 0;
                }
                XReadableMap params4 = jsEvent.getParams();
                if (params4 != null) {
                    i3 = (int) params4.getDouble("show_width");
                } else {
                    i3 = 0;
                }
                XReadableMap params5 = jsEvent.getParams();
                if (params5 != null) {
                    i4 = (int) params5.getDouble("show_height");
                } else {
                    i4 = 0;
                }
                XReadableMap params6 = jsEvent.getParams();
                if (params6 != null) {
                    i5 = (int) params6.getDouble("indent_width");
                } else {
                    i5 = 0;
                }
                final AbstractC1747980vTl abstractC1747980vTl2 = this.a.LIZIZ;
                if (abstractC1747980vTl2 != null) {
                    abstractC1747980vTl2.LJJIFFI = i2;
                    abstractC1747980vTl2.LJJII = i;
                    abstractC1747980vTl2.LJJ = i5;
                    abstractC1747980vTl2.LJJIII = i3;
                    abstractC1747980vTl2.LJJIIJ = i4;
                    ImStreakPetWidgetClickOpt.LIZ.getClass();
                    if (((Boolean) ImStreakPetWidgetClickOpt.LIZIZ.getValue()).booleanValue()) {
                        C02Q6 c02q6 = new C02Q6();
                        View view = abstractC1747980vTl2.LJ;
                        if (view != null) {
                            viewTreeObserver = view.getViewTreeObserver();
                        } else {
                            viewTreeObserver = null;
                        }
                        C452440Hhv.LIZ(viewTreeObserver);
                        View view2 = abstractC1747980vTl2.LJ;
                        if (view2 != null) {
                            viewTreeObserver2 = view2.getViewTreeObserver();
                        } else {
                            viewTreeObserver2 = null;
                        }
                        try {
                            objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C02Q6.class.getClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver$OnComputeInternalInsetsListener")}, c02q6);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.w.onc", "getListener", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = null;
                        }
                        if (viewTreeObserver2 != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver").getDeclaredMethod("addOnComputeInternalInsetsListener", (Class[]) Arrays.copyOf(new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver$OnComputeInternalInsetsListener")}, 1)), viewTreeObserver2, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance});
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.str4.pet.w.ReflectionUtils", "addOnComputeInternalInsetsListener", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                        int i6 = (abstractC1747980vTl2.LJJIFFI - abstractC1747980vTl2.LJJIII) / 2;
                        int i7 = (abstractC1747980vTl2.LJJII - abstractC1747980vTl2.LJJIIJ) / 2;
                        c02q6.a = new Region(new Rect(DuxUnitExtensionKt.dp2px(i6), DuxUnitExtensionKt.dp2px(i7), DuxUnitExtensionKt.dp2px(abstractC1747980vTl2.LJJIFFI - i6), DuxUnitExtensionKt.dp2px(abstractC1747980vTl2.LJJII - i7)));
                    }
                    View view3 = abstractC1747980vTl2.LJ;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view3, new View.OnLongClickListener() { // from class: X.0Qap
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view4) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    return LIZ(this, view4);
                                }
                                OperateMonitor.onLongClick(view4, ViewOnLongClickListenerC677360Qap.class.getName());
                                return LIZ(this, view4);
                            }

                            public static boolean LIZ(ViewOnLongClickListenerC677360Qap viewOnLongClickListenerC677360Qap, View view4) {
                                String simpleName;
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",3,");
                                        sb.append(viewOnLongClickListenerC677360Qap.toString());
                                        sb.append(',');
                                        if (view4 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view4.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.str4.pet.w.BaseConversationFloatWindow$initTouch$1", "com_ss_android_ugc_aweme_im_streak_pet_widget_BaseConversationFloatWindow$initTouch$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                abstractC1747980vTl2.LJIJ = System.currentTimeMillis();
                                AbstractC1747980vTl abstractC1747980vTl3 = abstractC1747980vTl2;
                                float fAbs = Math.abs(abstractC1747980vTl3.LJIIIZ - abstractC1747980vTl3.LJIIJJI);
                                AbstractC1747980vTl abstractC1747980vTl4 = abstractC1747980vTl2;
                                if (fAbs < abstractC1747980vTl4.LJIJJ) {
                                    float fAbs2 = Math.abs(abstractC1747980vTl4.LJIIJ - abstractC1747980vTl4.LJIIL);
                                    AbstractC1747980vTl abstractC1747980vTl5 = abstractC1747980vTl2;
                                    if (fAbs2 < abstractC1747980vTl5.LJIJJ) {
                                        abstractC1747980vTl5.LJIIZILJ = 0L;
                                        Intrinsics.checkNotNull(view4);
                                        abstractC1747980vTl5.LJIIL(view4);
                                    }
                                }
                                if (Boolean.TRUE != null) {
                                    return true;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        });
                    }
                    View view4 = abstractC1747980vTl2.LJ;
                    if (view4 != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, new ATListenerS640S0100000_34(abstractC1747980vTl2, 25));
                    }
                }
                IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("火花挂件-兜底实验关闭 im_spark_pet_animation_front_state_event state");
                sb.append(string);
                sb.append(" containHeight");
                sb.append(i);
                sb.append(" containWidth");
                sb.append(i2);
                sb.append(" showWidth");
                sb.append(i3);
                sb.append(" showHeight");
                sb.append(i4);
                sb.append(" indent_width");
                sb.append(i5);
                String strRelease = StringBuilderCache.release(sb);
                Conversation conversationLIZIZ = this.a.LIZIZ();
                if (conversationLIZIZ != null) {
                    string2 = Long.valueOf(conversationLIZIZ.getConversationShortId()).toString();
                } else {
                    string2 = null;
                }
                IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ(strRelease, "pet_widegt", string2, null, "PetElfLogic.kt", "ReceiveEvent", "前端发送挂件事件给客户端", 18), null);
                if (string == null) {
                    return;
                }
                switch (string.hashCode()) {
                    case -1119464421:
                        if (string.equals("change_indent")) {
                            C1747880vTb c1747880vTb = this.a;
                            c1747880vTb.getClass();
                            IMLog2.LJIIJ(iMModuleTag, "zyh ttt 火花宠物挂件 火花宠物挂件 靠边", null);
                            AbstractC1747980vTl abstractC1747980vTl3 = c1747880vTb.LIZIZ;
                            if (abstractC1747980vTl3 != null) {
                                abstractC1747980vTl3.LJIILL(false, false, false);
                                break;
                            }
                        }
                        break;
                    case 254832117:
                        if (string.equals("anim_ready")) {
                            this.a.LJFF(FloatingViewState.State.CHECK_SHOW, null, "anim_ready");
                            break;
                        }
                        break;
                    case 853545393:
                        if (string.equals("hide_over")) {
                            this.a.LJFF(FloatingViewState.State.HIDE, null, "force_hide");
                            break;
                        }
                        break;
                    case 2129239807:
                        if (string.equals("switch_over") && (abstractC1747980vTl = this.a.LIZIZ) != null) {
                            abstractC1747980vTl.LJJIIJZLJL = true;
                            break;
                        }
                        break;
                }
            }
        };
    }

    public final void LJ(C970260bFN c970260bFN) {
        FloatingViewState.State state;
        Conversation conversation;
        AbstractC1747980vTl abstractC1747980vTl;
        FloatingViewState value = this.LIZLLL.getValue();
        if (value == null || (state = value.LIZ) == null) {
            state = FloatingViewState.State.NOT_INITIALIZED;
        }
        if (state.getValue() >= FloatingViewState.State.INITIALIZED.getValue() && c970260bFN != null && (conversation = c970260bFN.LIZ) != null && (abstractC1747980vTl = this.LIZIZ) != null) {
            abstractC1747980vTl.LJIIZILJ(conversation);
        }
    }

    public final void LIZ(String str) {
        ViewParent parent;
        ViewGroup viewGroup;
        ViewTreeObserver viewTreeObserver;
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt 火花宠物挂件 隐藏，");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        AbstractC1747980vTl abstractC1747980vTl = this.LIZIZ;
        if (abstractC1747980vTl != null) {
            QmiHandler.removeCallbacksAndMessages2(abstractC1747980vTl.LJIILL, null);
            abstractC1747980vTl.LJJIJ.removeAllListeners();
            abstractC1747980vTl.LJJIJ.removeAllUpdateListeners();
            abstractC1747980vTl.LJJIJ.cancel();
            ImStreakPetWidgetClickOpt.LIZ.getClass();
            if (((Boolean) ImStreakPetWidgetClickOpt.LIZIZ.getValue()).booleanValue()) {
                View view = abstractC1747980vTl.LJ;
                if (view != null) {
                    viewTreeObserver = view.getViewTreeObserver();
                } else {
                    viewTreeObserver = null;
                }
                C452440Hhv.LIZ(viewTreeObserver);
            }
            abstractC1747980vTl.LJIILJJIL(abstractC1747980vTl.LJ);
            Function0<Unit> function0 = abstractC1747980vTl.LJJIJL;
            if (function0 != null) {
                function0.invoke();
            }
            abstractC1747980vTl.LJJIJL = null;
            IMHunterContainerView iMHunterContainerView = abstractC1747980vTl.LJJIJLIJ;
            if (iMHunterContainerView != null) {
                iMHunterContainerView.LJIJ();
            }
        }
        AbstractC1747980vTl abstractC1747980vTl2 = this.LIZIZ;
        if (abstractC1747980vTl2 != null && C01G4.LIZ(5)) {
            IMHunterContainerView iMHunterContainerView2 = abstractC1747980vTl2.LJJIJLIJ;
            if (iMHunterContainerView2 != null) {
                parent = iMHunterContainerView2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, abstractC1747980vTl2.LJJIJLIJ);
            }
        }
        this.LIZIZ = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.LIZJ;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
    }

    public final void LIZLLL(LifecycleOwner lifecycleOwner, PanelApi panelApi, ChatPadServiceLogic chatPadServiceLogic) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(panelApi, "panelApi");
        AObjectS88S0200000_34 aObjectS88S0200000_34 = new AObjectS88S0200000_34(lifecycleOwner, this, 11);
        if (IMPetAnrOpt.LIZ()) {
            C0FXG.LIZ(this.LIZLLL, lifecycleOwner, aObjectS88S0200000_34);
        } else {
            this.LIZLLL.observe(lifecycleOwner, aObjectS88S0200000_34);
        }
        EventCenter.registerJsEventSubscriber("im_spark_pet_animation_front_state_event", this.LJII);
        if (chatPadServiceLogic != null) {
            chatPadServiceLogic.LJIJ(new ALambdaS918S0100000_34(this, 890));
            chatPadServiceLogic.LJIIZILJ(new ALambdaS865S0100000_34(this, 946));
        }
        panelApi.addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0vQX
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                String conversationId;
                AbstractC1747980vTl abstractC1747980vTl;
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zyh ttt 火花宠物挂件");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                Conversation conversationLIZIZ = this.a.LIZIZ();
                if (conversationLIZIZ != null) {
                    conversationId = conversationLIZIZ.getConversationId();
                } else {
                    conversationId = null;
                }
                C1748600vUl.LJFF(c1748600vUl, strRelease, conversationId, 4);
                IInputView.LIZ.getClass();
                if (ArraysKt___ArraysKt.contains(C1716880ufb.LIZIZ, Integer.valueOf(i))) {
                    AbstractC1747980vTl abstractC1747980vTl2 = this.a.LIZIZ;
                    if (abstractC1747980vTl2 != null) {
                        abstractC1747980vTl2.onFloatingUIEvent(1, new Pair(Boolean.TRUE, Integer.valueOf(KeyboardHelper.Companion.getKeyboardHeight())));
                        return;
                    }
                    return;
                }
                if (i != -1 || (abstractC1747980vTl = this.a.LIZIZ) == null) {
                    return;
                }
                abstractC1747980vTl.onFloatingUIEvent(1, new Pair(Boolean.FALSE, Integer.valueOf(KeyboardHelper.Companion.getKeyboardHeight())));
            }
        });
    }

    public final void LJFF(FloatingViewState.State state, C970260bFN c970260bFN, String str) {
        boolean z;
        FloatingViewState floatingViewState;
        Intrinsics.checkNotNullParameter(state, "toState");
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新>>>>>>挂件ui状态: ");
        sb.append(state);
        sb.append(", msg = ");
        sb.append(str);
        sb.append(", dataContext is null = ");
        FloatingViewState value = this.LIZLLL.getValue();
        if (value != null && value.LIZIZ != null) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        MutableLiveData<FloatingViewState> mutableLiveData = this.LIZLLL;
        FloatingViewState value2 = mutableLiveData.getValue();
        if (value2 != null) {
            FloatingViewState.State state2 = value2.LIZ;
            if (((state2 != FloatingViewState.State.CHECK_INIT && state2 != FloatingViewState.State.INITIALIZING) || state != FloatingViewState.State.INITIALIZED_FAILED) && ((!((Boolean) IMPetAttachToWindowFixSettings.LIZ.getValue()).booleanValue() || value2.LIZ != FloatingViewState.State.CHECK_SHOW || state != value2.LIZLLL) && value2.LIZ.compareTo(state) >= 0 && state != FloatingViewState.State.HIDE)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("状态更新禁止: ");
                sb2.append(value2.LIZ.name());
                sb2.append(" >> ");
                sb2.append(state.name());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                state = value2.LIZ;
            }
            if (c970260bFN == null) {
                c970260bFN = value2.LIZIZ;
            }
            if (str == null) {
                str = value2.LIZJ;
            }
            FloatingViewState.State state3 = value2.LIZ;
            Intrinsics.checkNotNullParameter(state, "state");
            floatingViewState = new FloatingViewState(state, c970260bFN, str, state3);
        } else {
            floatingViewState = new FloatingViewState(state, c970260bFN, str, 8);
        }
        mutableLiveData.setValue(floatingViewState);
    }
}
