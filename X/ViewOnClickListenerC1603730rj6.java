package X;

import android.animation.Animator;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.HighlevelNoMessageMonitorEnum;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.RevenueUtils;
import com.bytedance.android.livesdk.interactivity.enteranim.interceptor.PrivilegeEnterPendingInterceptor;
import com.bytedance.android.livesdk.interactivity.enteranim.utils.EnterAnimAppLogger;
import com.bytedance.android.livesdk.interactivity.enteranim.view.EnterAnimationView;
import com.bytedance.android.livesdk.log.MiddlewareLiveTraceLogger;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;

/* renamed from: X.0rj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnClickListenerC1603730rj6 implements InterfaceC1593240rSB, View.OnClickListener {
    public final HandlerC1604090rjg A;
    public DataCenter a;
    public InteractivityPlatformContext b;
    public final Context c;
    public final EnterAnimationView d;
    public C1603740rj7 e;
    public InterfaceC1593230rSA f;
    public BaseEnterUserMessage g;
    public int h;
    public Animator i;
    public InterfaceC1602690rhQ j;
    public C1604100rjh q;
    public PrivilegeEnterPendingInterceptor r;
    public InterfaceC1593220rS9 u;
    public C1604020rjZ k = new C1604020rjZ();
    public C1604400rkB l = new C1604400rkB();

    /* renamed from: m, reason: collision with root package name */
    public long f3489m = 0;
    public int n = 0;
    public boolean o = false;
    public int p = 0;
    public final C1603820rjF s = new C1603820rjF();

    /* renamed from: t, reason: collision with root package name */
    public final RevenueUtils f3490t = new RevenueUtils();
    public final C1604180rjp v = new InterfaceC1602710rhS() { // from class: X.0rjp
        @Override // X.InterfaceC1602710rhS
        public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
            this.LIZ.k = (C1604020rjZ) interfaceC1591640rPb;
        }
    };
    public final C1604200rjr w = new InterfaceC1602710rhS() { // from class: X.0rjr
        @Override // X.InterfaceC1602710rhS
        public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
            this.LIZ.l = (C1604400rkB) interfaceC1591640rPb;
        }
    };
    public final C1603750rj8 x = new C1603750rj8(this);
    public final C1604390rkA y = new C1604390rkA(this);
    public long z = 0;

    public final void LJ() {
        if (!C1604670rkc.LIZ().LIZ() && !C1604240rjv.LIZ.getValue().LIZIZ()) {
            LJFF();
            return;
        }
        if (this.n >= 1) {
            return;
        }
        long j = this.l.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.z;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis < j) {
            if (QmiHandler.hasMessages2(this.A, 12345)) {
                return;
            }
            sendEmptyMessageDelayed(12345, j - jCurrentTimeMillis);
        } else {
            if (QmiHandler.hasMessages2(this.A, 12345)) {
                return;
            }
            sendEmptyMessage(12345);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0265, code lost:
    
        if ((!android.text.TextUtils.equals(r1, r7.LIZ)) != false) goto L156;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x029e A[PHI: r2
      0x029e: PHI (r2v5 boolean) = (r2v4 boolean), (r2v46 boolean), (r2v46 boolean), (r2v46 boolean) binds: [B:165:0x029a, B:127:0x0201, B:143:0x023a, B:141:0x0234] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ab A[PHI: r2
      0x02ab: PHI (r2v2 boolean) = (r2v1 boolean), (r2v48 boolean) binds: [B:171:0x02a7, B:112:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 1672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1603730rj6.LJFF():void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1603730rj6.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZLLL(BaseEnterUserMessage baseEnterUserMessage) {
        if (this.q.LIZ(baseEnterUserMessage)) {
            ALogger.d("DefaultEntryController", "start intercept enter message.");
            if (baseEnterUserMessage instanceof C1599860rcr) {
                C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.NotifyFilterCount);
                return;
            } else {
                C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberFilterCount);
                return;
            }
        }
        LIZ(baseEnterUserMessage);
    }

    public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage) {
        int type;
        if (baseEnterUserMessage != null) {
            IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
            if (iEffectConfigBean == null || (((type = iEffectConfigBean.getType()) != 5 && type != 7 && type != 8 && type != 9) || !this.f3490t.LIZLLL(baseEnterUserMessage, new C1604310rk2(this)))) {
                if ((baseEnterUserMessage instanceof C1604630rkY) && new SettingKey<Boolean>() { // from class: X.07zJ
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && this.f3490t.LIZLLL(baseEnterUserMessage, new C1604310rk2(this))) {
                    return;
                }
                LIZLLL(baseEnterUserMessage);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[LOOP:0: B:24:0x008a->B:26:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage r12) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1603730rj6.LIZ(com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage):void");
    }

    public static void LIZIZ(ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6, View view) {
        String simpleName;
        Object obj;
        BaseEnterUserMessage baseEnterUserMessage = viewOnClickListenerC1603730rj6.g;
        if (baseEnterUserMessage != null && (obj = viewOnClickListenerC1603730rj6.f) != null) {
            Widget widget = (Widget) obj;
            String str = baseEnterUserMessage.LIZ;
            if (!TextUtils.isEmpty(str) && !TextUtils.equals("0", str) && !(baseEnterUserMessage instanceof C1604630rkY)) {
                UserProfileEvent userProfileEvent = new UserProfileEvent(str);
                userProfileEvent.setClickUserPosition("enter_effect");
                DataCenter dataCenter = widget.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_show_user_profile", userProfileEvent);
                }
            }
            BaseEnterUserMessage baseEnterUserMessage2 = viewOnClickListenerC1603730rj6.g;
            baseEnterUserMessage2.getClass();
            if (!(baseEnterUserMessage2 instanceof C1604630rkY)) {
                EnterAnimAppLogger.LJI(2, viewOnClickListenerC1603730rj6.g, viewOnClickListenerC1603730rj6.p);
            }
            EnterAnimAppLogger.LJIIIZ(viewOnClickListenerC1603730rj6.g);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1603730rj6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.con2.v2.EntryControllerV2", "com_bytedance_android_livesdk_interactivity_enteranim_controller_v2_EntryControllerV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rjp] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0rjr] */
    public ViewOnClickListenerC1603730rj6(Context context, EnterAnimationView enterAnimationView) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0rjg
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what == 12345) {
                        this.r.LJFF();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "EntryControllerV2_<init>_animHandler");
        this.A = (HandlerC1604090rjg) transmitHandler;
        this.c = context;
        this.d = enterAnimationView;
        if (LiveInfraSettingKeys.LIVE_ON_MEASURE_OPT_CONFIG.getValue().getEnterAnimOnMeasureOpt()) {
            enterAnimationView.setHasFixSize(true);
            MiddlewareLiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJIIJ("ttlive_msg", "enteranim measure opt enabled");
        }
        if (!C1603930rjQ.LIZ) {
            String value = new SettingKey<String>() { // from class: X.0rjw
            }.getValue();
            if (value != null) {
                try {
                    C0UVB c0uvb = (C0UVB) GsonHelper.get().fromJson(value, C0UVB.class);
                    if (c0uvb != null && c0uvb.LIZ() != null) {
                        for (C1604170rjo c1604170rjo : c0uvb.LIZ()) {
                            if (c1604170rjo.LIZIZ() != null) {
                                Integer numLIZ = c1604170rjo.LIZ();
                                boolean z = C1603930rjQ.LIZ;
                                if (numLIZ != null) {
                                    if (numLIZ.intValue() == 3) {
                                        C1603930rjQ.LIZ(c1604170rjo.LIZIZ(), C1603930rjQ.LIZIZ);
                                        C1603930rjQ.LIZ(c1604170rjo.LIZIZ(), C1603930rjQ.LIZJ);
                                    } else if (numLIZ.intValue() == 1) {
                                        C1603930rjQ.LIZ(c1604170rjo.LIZIZ(), C1603930rjQ.LIZIZ);
                                    } else if (numLIZ.intValue() == 2) {
                                        C1603930rjQ.LIZ(c1604170rjo.LIZIZ(), C1603930rjQ.LIZJ);
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.exp4.ent91", "incon21", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere(e, "EnterOptExpHolder init configs");
                }
            }
            C1603930rjQ.LIZ = true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1604110rji());
        PrivilegeEnterPendingInterceptor privilegeEnterPendingInterceptor = new PrivilegeEnterPendingInterceptor(this);
        this.r = privilegeEnterPendingInterceptor;
        arrayList.add(privilegeEnterPendingInterceptor);
        this.q = new C1604100rjh(0, arrayList, this);
    }
}
