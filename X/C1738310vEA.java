package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLivePip;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.event.IMSendChatRoomEventExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0vEA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1738310vEA extends RipsChatRoomFragment implements ActivityStack.OnAppBackGroundListener, InterfaceC1866050yYC {
    public Integer r = -1;
    public Integer s = -1;

    /* renamed from: t, reason: collision with root package name */
    public View f3713t;
    public InterfaceC1738340vED u;
    public boolean v;
    public long w;

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8
    public final String CV() {
        return "chat_room";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/root/RipsChatRoomFullScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RipsChatRoomFullScreenFragment";
    }

    @Override // X.InterfaceC1866050yYC
    public final String AE() {
        return getSessionInfo().getConversationId();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        if (!isHidden()) {
            C1754270vdu.LJI().LJIIIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        if (!isHidden()) {
            C1754270vdu.LJI().LJIIIZ(true);
        }
    }

    @Override // X.InterfaceC1866050yYC
    public final boolean HT() {
        ChatPadServiceLogic chatPadServiceLogic;
        if (this.v) {
            EventBusWrapper.post(new Object() { // from class: X.0uY8
            });
            FragmentActivity activity = getActivity();
            if (activity != null && (chatPadServiceLogic = (ChatPadServiceLogic) RipsDslKt.getRipsService(activity, ChatPadServiceLogic.class, RipsScene.ChatRoom)) != null) {
                Iterator it = ((List) chatPadServiceLogic.g.getValue()).iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
            }
        }
        return N4();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.InterfaceC1738450vEO
    public final boolean N4() {
        if (getSessionInfo().getLoadingByFragmentInFullScreen() && !isHidden()) {
            if (getRipsContext().LJII().LIZ()) {
                IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "handleOnBackPressedObservers return true", null);
                return true;
            }
            if (!this.v) {
                JV(true);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ActivityStack.removeAppBackGroundListener(this);
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        EventBusWrapper.unregister(this);
        C1D5H.LIZIZ.LIZJ();
        if (ABIMLivePip.LIZ()) {
            ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
            chatRoomEvent.LIZ = "event_destroy_page";
            EventBusWrapper.post(chatRoomEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (!((Boolean) IMSendChatRoomEventExperiment.LIZ.getValue()).booleanValue() && !getSessionInfo().isInPadMode()) {
            EventBusWrapper.post(new C1738330vEC("chat_room_stop"));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append("");
        ImPerfMonitor.LJFF(StringBuilderCache.release(sb), getSessionInfo().getConversationId());
        ImMemoryMonitor.LIZLLL = -1L;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        View view;
        super.onStop();
        if (getSessionInfo().getScene() == 24) {
            ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
            chatRoomEvent.LIZ = "event_stay_page";
            EventBusWrapper.post(chatRoomEvent);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("tag_main_root_fragment")) != null && (view = fragmentFindFragmentByTag.getView()) != null) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onResume();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            xrtcProxy.LJJJJZ(getActivity());
        }
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis2, "ChatRoomActivity_onResume", getSessionInfo().getConversationId());
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "ChatRoomActivity_onResume_All", getSessionInfo().getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        View view;
        C1737750vDG.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onStart();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (!getSessionInfo().isInPadMode() || !this.v) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1738320vEB c1738320vEB = new C1738320vEB();
            c1738320vEB.LIZ = "event_open";
            c1738320vEB.LIZIZ = linkedHashMap;
            EventBusWrapper.post(c1738320vEB);
        }
        C1737750vDG.LIZIZ();
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("tag_main_root_fragment")) != null && (view = fragmentFindFragmentByTag.getView()) != null) {
            view.setImportantForAccessibility(4);
        }
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis2, "ChatRoomActivity_onStart", getSessionInfo().getConversationId());
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "ChatRoomActivity_onStart_All", getSessionInfo().getConversationId());
    }

    @Override // X.InterfaceC1866050yYC
    public final void lu(InterfaceC1738340vED container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.u = container;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        IMLog.LIZJ("onAttach");
    }

    @Override // X.InterfaceC1866050yYC
    public final void WM(boolean z) {
        ChatPadServiceLogic chatPadServiceLogic;
        FragmentActivity activity = getActivity();
        if (activity != null && (chatPadServiceLogic = (ChatPadServiceLogic) RipsDslKt.getRipsService(activity, ChatPadServiceLogic.class, RipsScene.ChatRoom)) != null) {
            Iterator it = ((List) chatPadServiceLogic.h.getValue()).iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(Boolean.valueOf(z));
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C558270LoE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getSessionInfo().isSameConversation(event.LIZ) && !isHidden()) {
            if (!event.LIZIZ && !getSessionInfo().isInPadMode() && !ABIMExperienceOptPart1.LJIILJJIL()) {
                ImmersionBar immersionBarWith = ImmersionBar.with(this);
                immersionBarWith.reset();
                immersionBarWith.autoStatusBarDarkModeEnable(true);
                if (C1720520ulT.LIZJ) {
                    immersionBarWith.statusBarColor(C1720520ulT.LIZ);
                } else {
                    immersionBarWith.statusBarColor(R.color.BGPrimary);
                }
                immersionBarWith.init();
                return;
            }
            ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
            immersionBarWith2.reset();
            immersionBarWith2.transparentStatusBar();
            immersionBarWith2.statusBarDarkFont(true ^ PlatformAbility.LIZIZ.getApplication().isNightMode());
            immersionBarWith2.init();
        }
    }

    @Override // X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        C2279871E5m c2279871E5m;
        super.onHiddenChanged(z);
        C1727850uxI.LIZIZ = z;
        InterfaceC1728110uxi ripsContext = getRipsContext();
        if ((ripsContext instanceof C2279871E5m) && (c2279871E5m = (C2279871E5m) ripsContext) != null) {
            Iterator it = ((ArrayList) c2279871E5m.LIZ.LJIIJJI).iterator();
            while (it.hasNext()) {
                C2279971E5w c2279971E5w = (C2279971E5w) it.next();
                c2279971E5w.LIZLLL.LIZ.onHidden(z);
                c2279971E5w.LIZ().onHidden(z);
            }
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        if (lifecycle instanceof LifecycleRegistry) {
            if (z) {
                ((LifecycleRegistry) lifecycle).handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            } else {
                ((LifecycleRegistry) lifecycle).handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[Catch: Exception -> 0x00b7, TryCatch #1 {Exception -> 0x00b7, blocks: (B:3:0x0024, B:5:0x002a, B:6:0x002d, B:8:0x0033, B:10:0x0039, B:12:0x0044, B:14:0x004a, B:18:0x005c, B:19:0x0063, B:22:0x006b, B:23:0x0076, B:25:0x0086, B:29:0x009c, B:30:0x00a2, B:32:0x00af), top: B:65:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void JV(boolean r9) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1738310vEA.JV(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0207  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1738310vEA.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC1866050yYC
    public final void vN(int i, boolean z) {
        ChatPadServiceLogic chatPadServiceLogic;
        this.v = z;
        if (z) {
            C1738320vEB c1738320vEB = new C1738320vEB();
            c1738320vEB.LIZ = "event_closed";
            c1738320vEB.LIZIZ = new LinkedHashMap();
            EventBusWrapper.post(c1738320vEB);
        } else {
            C1738320vEB c1738320vEB2 = new C1738320vEB();
            c1738320vEB2.LIZ = "event_open";
            c1738320vEB2.LIZIZ = new LinkedHashMap();
            EventBusWrapper.post(c1738320vEB2);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (chatPadServiceLogic = (ChatPadServiceLogic) RipsDslKt.getRipsService(activity, ChatPadServiceLogic.class, RipsScene.ChatRoom)) != null) {
            chatPadServiceLogic.LJIILLIIL(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolean zHasNavBar = DeviceUtils.hasNavBar(activity);
            AhaUtil.Companion.getClass();
            boolean zLIZIZ = C19843612dj.LIZIZ(activity);
            boolean zIsMiuiRom = RomUtils.isMiuiRom();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the flag ");
            sb.append(zHasNavBar);
            sb.append(" flag2 ");
            sb.append(zLIZIZ);
            sb.append(" isMiUI ");
            sb.append(zIsMiuiRom);
            IMLog.i(StringBuilderCache.release(sb));
            if (zHasNavBar || zLIZIZ || zIsMiuiRom) {
                Context context = getContext();
                Window window = getWindow();
                Integer numValueOf2 = null;
                if (context != null && window != null) {
                    numValueOf = Integer.valueOf(window.getNavigationBarColor());
                } else {
                    numValueOf = null;
                }
                this.r = numValueOf;
                Window window2 = getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
                }
                this.s = numValueOf2;
            }
        }
        this.f3713t = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04ly
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1237104ly.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1237104ly viewOnClickListenerC1237104ly, View view2) {
                String simpleName;
                viewOnClickListenerC1237104ly.getClass();
                IMLog.i("root view consume the click listener ");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC1237104ly.toString());
                        sb2.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.RipsChatRoomFullScreenFragment$onViewCreated$1", "com_ss_android_ugc_aweme_im_business_chat_root_RipsChatRoomFullScreenFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        super.onViewCreated(view, bundle);
        if (!getSessionInfo().isInPadMode()) {
            EventBusWrapper.post(new C1738330vEC("chat_room_start"));
        }
    }
}
