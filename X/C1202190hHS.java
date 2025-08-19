package X;

import X.C0XNL;
import X.C2014707o6;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* renamed from: X.0hHS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202190hHS extends BaseAiInputPresenter {
    public final BaseAiInputConfig i;
    public DuxImageView j;
    public SearchEditText k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f3060m;
    public View n;

    public final void b0() {
        InputMode value;
        MutableLiveData<C1202310hHe> mutableLiveData;
        C1202310hHe value2;
        List<String> list;
        NextLiveData<String> nextLiveData;
        NextLiveData<InputMode> nextLiveData2;
        C1201820hGr c1201820hGrA0 = a0();
        String value3 = null;
        if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.h) != null) {
            value = nextLiveData2.getValue();
        } else {
            value = null;
        }
        if (value != InputMode.VOICE) {
            C1202650hIC c1202650hICZ = Z();
            if (c1202650hICZ != null && (nextLiveData = c1202650hICZ.d) != null) {
                value3 = nextLiveData.getValue();
            }
            if (StringExtKt.isNotNullOrEmpty(value3)) {
                DuxImageView duxImageView = this.j;
                if (duxImageView != null) {
                    duxImageView.setVisibility(8);
                    return;
                }
                return;
            }
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && c1202650hICZ2.Yk1()) {
            DuxImageView duxImageView2 = this.j;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
                return;
            }
            return;
        }
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (mutableLiveData = c1203040hIpV.d) != null && (value2 = mutableLiveData.getValue()) != null && (list = value2.LJ) != null && list.contains("voice_input")) {
            DuxImageView duxImageView3 = this.j;
            if (duxImageView3 != null) {
                duxImageView3.setVisibility(8);
                return;
            }
            return;
        }
        DuxImageView duxImageView4 = this.j;
        if (duxImageView4 != null) {
            duxImageView4.setVisibility(0);
        }
    }

    public C1202190hHS(BaseAiInputConfig baseAiInputConfig) {
        this.i = baseAiInputConfig;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<C1202310hHe> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        NextLiveData<String> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        NextLiveData<InputMode> nextLiveData3;
        this.j = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0nw_res_0x7f0aad94);
        this.k = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4z9_res_0x7f0ac8c8);
        this.f3060m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ph4);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftd);
        DuxImageView duxImageView = this.j;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceSwitchPresenter$initObserver$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AiInputVoiceSwitchPresenter$initObserver$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AiInputVoiceSwitchPresenter$initObserver$1 aiInputVoiceSwitchPresenter$initObserver$1, View view) {
                    boolean shouldInterceptLogin;
                    String simpleName;
                    aiInputVoiceSwitchPresenter$initObserver$1.getClass();
                    BaseAiInputConfig baseAiInputConfig = aiInputVoiceSwitchPresenter$initObserver$1.a.i;
                    if (baseAiInputConfig != null) {
                        shouldInterceptLogin = baseAiInputConfig.getShouldInterceptLogin();
                    } else {
                        shouldInterceptLogin = false;
                    }
                    C2014707o6.LIZ(QPresenterKt.getActivity(aiInputVoiceSwitchPresenter$initObserver$1.a), shouldInterceptLogin, new ALambdaS857S0100000_26(aiInputVoiceSwitchPresenter$initObserver$1.a, 865));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(aiInputVoiceSwitchPresenter$initObserver$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.voi.AiInputVoiceSwitchPresenter$initObserver$1", "com_ss_android_ugc_aweme_search_component_ui_input_voice_AiInputVoiceSwitchPresenter$initObserver$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData3 = c1201820hGrA0.h) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C2289308rI(new ALambdaS910S0100000_26(this, 505)));
        }
        C1201820hGr c1201820hGrA02 = a0();
        if (c1201820hGrA02 != null && (nextLiveData2 = c1201820hGrA02.b) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C2289308rI(new ALambdaS910S0100000_26(this, 506)));
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData = c1202650hICZ.d) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C2289308rI(new ALambdaS910S0100000_26(this, 507)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (mutableLiveData2 = c1202650hICZ2.n) != null) {
            mutableLiveData2.observe(getQContext().lifecycleOwner(), new C2289308rI(new ALambdaS910S0100000_26(this, 508)));
        }
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (mutableLiveData = c1203040hIpV.d) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C2289308rI(new ALambdaS910S0100000_26(this, 509)));
        }
    }
}
