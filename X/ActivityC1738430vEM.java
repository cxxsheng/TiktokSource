package X;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.api.def.PlatformEnum$IMBizScene;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.im.abtest.PushEnterChatStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vEM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class ActivityC1738430vEM extends BaseImSlideActivity {
    public static final /* synthetic */ int g = 0;
    public boolean d;
    public InterfaceC1738450vEO e;
    public SessionInfo f;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public String pageTag() {
        return "BaseChatRoomActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.d = true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void executeExitAnimation() {
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && sessionInfo.getLoadingByHalfScreen()) {
            overridePendingTransition(0, 0);
        } else {
            super.executeExitAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.bas13", "com_ss_android_ugc_aweme_im_business_chat_root_BaseChatRoomActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public boolean Z3() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            try {
                this.f = (SessionInfo) extras.get("key_session_info");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.bas13", "inpar", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_ACTION;
                IMLog2.LIZJ(iMModuleTag, "init exception is " + e);
                if (!TextUtils.isEmpty("key_session_info")) {
                    try {
                        IMLog2.LIZJ(iMModuleTag, "key is key_session_info stringValue = " + extras.getString("key_session_info"));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.roo.bas13", "trli", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZJ(IMModuleTag.ENTER_CHAT_ACTION, "getString error key is key_session_info exception = " + e2);
                    }
                }
                C559630LqQ.LJ(e);
            }
            SessionInfo sessionInfo = this.f;
            if (sessionInfo == null) {
                IMLog.e("ChatRoomActivity", "initParam(),enterChatParams == null");
                IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_ACTION, "initParam(),enterChatParams == null", null);
                return true;
            }
            if (!sessionInfo.isEnteredFromEnterChatParamsRefactor()) {
                return true;
            }
            this.f.initTransientFields();
            SessionInfo sessionInfo2 = this.f;
            if (!(sessionInfo2 instanceof SingleSessionInfo)) {
                return true;
            }
            ((SingleSessionInfo) sessionInfo2).replaceFakeUser();
            if (!this.f.isFormatChat() || !C1754270vdu.LJ().finalIneterceptEnterFormat(this, this.f)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        Integer numValueOf;
        boolean z;
        Integer numB1;
        InterfaceC1738450vEO interfaceC1738450vEO = this.e;
        if (interfaceC1738450vEO != null) {
            interfaceC1738450vEO.ZM();
        }
        super.finish();
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null) {
            numValueOf = Integer.valueOf(sessionInfo.getEnterFrom());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && (numValueOf.intValue() == 14 || numValueOf.intValue() == 13 || numValueOf.intValue() == 11)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptChatBack enterFrom=");
        sb.append(numValueOf);
        sb.append(" allow=");
        sb.append(z);
        PushEnterChatStrategy.LJ(StringBuilderCache.release(sb));
        if (z) {
            if (!Intrinsics.areEqual(this, ActivityStack.getTopActivity())) {
                PushEnterChatStrategy.LJ("interceptChatBack false for not top");
                return;
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getListenAweme().LIZ()) {
                PushEnterChatStrategy.LJ("interceptChatBack false listening aweme");
                return;
            }
            if (RipsChatRoomFragment.q.size() > 1) {
                return;
            }
            if (ABImGlobalPlaneExp.LIZ() && ((numB1 = platformAbility.getAwemeMain().b1()) == null || numB1.intValue() == -1)) {
                InterfaceC1863550yUA imGlobalPlaneService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getImGlobalPlaneService();
                EnterMessageListActivityParams enterMessageListActivityParams = new EnterMessageListActivityParams();
                enterMessageListActivityParams.setEnterFrom("from_chat_room_back");
                imGlobalPlaneService.LIZ(enterMessageListActivityParams, null);
                return;
            }
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://main", "push_enter_chat");
            c16etLIZ.LIZJ.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NOTIFICATION");
            c16etLIZ.LIZJ.addFlags(67108864);
            c16etLIZ.LIZIZ();
        }
    }

    @Override // android.view.ContextThemeWrapper
    public final void setTheme(Resources.Theme theme) {
        super.setTheme(theme);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null) {
            bundle.putSerializable("key_session_info", sessionInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        Z3();
        X3(!intent.getBooleanExtra("back_to_chat_room", false));
    }

    public void X3(boolean z) {
        SessionInfo sessionInfo = this.f;
        if (sessionInfo == null) {
            UIUtils.displayToast(this, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113ebf));
            finish();
        } else {
            this.e = Y3(this, RipsChatRoomFragment.class, sessionInfo, R.id.hkp, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            InterfaceC1738450vEO interfaceC1738450vEO = this.e;
            if (interfaceC1738450vEO != null) {
                interfaceC1738450vEO.onWindowFocusChanged(z);
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        InterfaceC1738450vEO interfaceC1738450vEO2 = this.e;
        if (interfaceC1738450vEO2 == null) {
            return;
        }
        interfaceC1738450vEO2.onWindowFocusChanged(z);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Long targetMsgId;
        Conversation conversationLJII;
        Message lastMessage;
        Long targetMsgId2;
        Conversation conversationLJII2;
        Message lastMessage2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJFF();
        super.onCreate(bundle);
        Choreographer.getInstance().postFrameCallback(ChoreographerFrameCallbackC1737780vDJ.a);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((C20433714qi) C1730050v0q.LIZ()).LIZJ(PlatformEnum$IMBizScene.ENTER_CHAT_ROOM);
        getIntent();
        if (bundle != null) {
            getIntent().putExtras(bundle);
        }
        if (!Z3()) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_ACTION, "onCreate init params failed", null);
            finish();
            return;
        }
        NitaPreloader.LIZIZ.getClass();
        View viewLIZIZ = C2234501CQz.LIZIZ(this, R.layout.__res_0x7f0d1634, new FrameLayout(this), false, -1);
        if (viewLIZIZ == null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1634);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewLIZIZ);
        }
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        C1754270vdu.LIZ().LJI();
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && sessionInfo.getEnterFrom() == 29 && (targetMsgId2 = this.f.getTargetMsgId()) != null && targetMsgId2.longValue() != 0 && (conversationLJII2 = C1723450uqC.LIZ().LJII(this.f.getConversationId())) != null && (lastMessage2 = conversationLJII2.getLastMessage()) != null && targetMsgId2.longValue() == lastMessage2.getMsgId()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(lastMessage2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_method", "chat_cell_show");
            bundle2.putString("enter_from", "chat_cell_show");
            C1732450v4i c1732450v4i = new C1732450v4i();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(lastMessage2.getIndex());
            C1732430v4g.LJFF(viewLIZIZ, lastMessage2, StringBuilderCache.release(sb), true, null, this.f, arrayList, bundle2, true, false, c1732450v4i);
        } else {
            SessionInfo sessionInfo2 = this.f;
            if (sessionInfo2 != null && sessionInfo2.getEnterFrom() == 30 && (targetMsgId = this.f.getTargetMsgId()) != null && targetMsgId.longValue() != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(this.f.getConversationId())) != null && (lastMessage = conversationLJII.getLastMessage()) != null && targetMsgId.longValue() == lastMessage.getMsgId()) {
                platformAbility.getCamera().LJFF(lastMessage, this, this.f, "doing_what_push_reply");
                this.f.setTargetMsgId(null);
            }
        }
        platformAbility.getAwemeMain().W0(this);
        X3(false);
        if (this.f == null) {
            return;
        }
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "BaseChatRoomActivity_OnCreate", this.f.getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (this.e != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityResult requestCode:");
            sb.append(i);
            sb.append("resultCode:");
            sb.append(i2);
            IMLog.i(StringBuilderCache.release(sb));
            this.e.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC1738450vEO Y3(androidx.fragment.app.FragmentActivity r11, java.lang.Class r12, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r13, int r14, boolean r15) {
        /*
            java.lang.String r0 = r13.getConversationId()
            com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor.LJ(r0)
            androidx.fragment.app.FragmentManager r8 = r11.getSupportFragmentManager()
            java.lang.String r7 = "chat_room_fragment"
            androidx.fragment.app.Fragment r6 = r8.findFragmentByTag(r7)
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "acha3rofrsta3"
            java.lang.String r2 = "c.s.a.u.aw.i.bu.cha.roo.bas13"
            r1 = 0
            if (r6 == 0) goto L1e
            if (r15 == 0) goto L5d
        L1e:
            java.lang.Class<X.0vEA> r0 = X.C1738310vEA.class
            if (r12 == r0) goto L34
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMChatRoomFragmentPreloadSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L38
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment> r0 = com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment.class
            if (r12 != r0) goto L38
        L34:
            com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment r6 = com.ss.android.ugc.aweme.im.business.chat.root.RipsFragmentCreator.LIZ
            com.ss.android.ugc.aweme.im.business.chat.root.RipsFragmentCreator.LIZ = r1
        L38:
            if (r6 != 0) goto L50
            java.lang.Object r0 = r12.newInstance()     // Catch: java.lang.Exception -> L42
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0     // Catch: java.lang.Exception -> L42
            r6 = r0
            goto L50
        L42:
            r10 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r10)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r9 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ENTER_CHAT_ACTION
            java.lang.String r0 = "addChatRoomFragmentStatic newInstance"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZLLL(r9, r0, r10)
        L50:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r0 = "key_session_info"
            r9.putSerializable(r0, r13)
            r6.setArguments(r9)
        L5d:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r9 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ENTER_CHAT_ACTION
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "addChatRoomFragmentStatic activity="
            r10.<init>(r0)
            r10.append(r11)
            java.lang.String r0 = " cl="
            r10.append(r0)
            r10.append(r12)
            java.lang.String r0 = " sessionInfo="
            r10.append(r0)
            r10.append(r13)
            java.lang.String r0 = " containerId="
            r10.append(r0)
            r10.append(r14)
            java.lang.String r0 = " forceReplace="
            r10.append(r0)
            r10.append(r15)
            java.lang.String r0 = " useAnim=false"
            r10.append(r0)
            java.lang.String r0 = r10.toString()
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r9, r0, r1)
            java.lang.String r0 = r13.getConversationId()
            com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor.LIZJ(r0)
            androidx.fragment.app.FragmentTransaction r0 = r8.beginTransaction()     // Catch: java.lang.Exception -> Lb0
            r0.replace(r14, r6, r7)     // Catch: java.lang.Exception -> Lb0
            r0.commitAllowingStateLoss()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r13.getConversationId()     // Catch: java.lang.Exception -> Lb0
            com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor.LJIIJJI(r0)     // Catch: java.lang.Exception -> Lb0
            X.0vEO r6 = (X.InterfaceC1738450vEO) r6     // Catch: java.lang.Exception -> Lb0
            return r6
        Lb0:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ActivityC1738430vEM.Y3(androidx.fragment.app.FragmentActivity, java.lang.Class, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, int, boolean):X.0vEO");
    }
}
