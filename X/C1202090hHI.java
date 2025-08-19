package X;

import X.C0KOO;
import X.C0XNL;
import X.C1186140grZ;
import X.C1201600hGV;
import X.C1202090hHI;
import X.C938603ev;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS256S0100000_26;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202090hHI extends BaseAiPauseMiddlePresenter implements InterfaceC1202430hHq {
    public SmartImageView b;
    public DeepThinkButton c;
    public DeepThinkButton d;
    public C1186140grZ e;
    public boolean f;

    @Override // X.InterfaceC1202430hHq
    public final void LLLLII() {
        DeepThinkButton deepThinkButton = this.c;
        if (deepThinkButton != null) {
            deepThinkButton.setVisibility(0);
        }
        X();
    }

    @Override // X.InterfaceC1202430hHq
    public final void LLLLLZIL() {
        DeepThinkButton deepThinkButton = this.c;
        if (deepThinkButton != null) {
            deepThinkButton.setVisibility(8);
        }
        DeepThinkButton deepThinkButton2 = this.d;
        if (deepThinkButton2 != null) {
            deepThinkButton2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1202430hHq
    public final void c7() {
        DeepThinkButton deepThinkButton = this.c;
        if (deepThinkButton != null) {
            deepThinkButton.setVisibility(8);
        }
        DeepThinkButton deepThinkButton2 = this.d;
        if (deepThinkButton2 != null) {
            deepThinkButton2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1202430hHq
    public final void u() {
        C1186140grZ c1186140grZ;
        C1186140grZ c1186140grZ2 = this.e;
        if (c1186140grZ2 != null && c1186140grZ2.isShowing() && (c1186140grZ = this.e) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1186140grZ);
        }
    }

    public final void X() {
        NextLiveData nextLiveData;
        DeepThinkButton deepThinkButton;
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null && (nextLiveData = c1201600hGVT.g) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && (deepThinkButton = this.c) != null && deepThinkButton.getVisibility() == 0) {
            DeepThinkButton deepThinkButton2 = this.d;
            if (deepThinkButton2 != null) {
                deepThinkButton2.setVisibility(0);
            }
            if (!this.f) {
                Y(false);
                this.f = true;
                return;
            }
            return;
        }
        DeepThinkButton deepThinkButton3 = this.d;
        if (deepThinkButton3 == null) {
            return;
        }
        deepThinkButton3.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V() {
        boolean zBooleanValue;
        String str;
        String str2;
        C1201420hGD c1201420hGD;
        NextLiveData nextLiveData;
        NextLiveData nextLiveData2;
        Boolean bool;
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null && (nextLiveData2 = c1201600hGVT.g) != null && (bool = (Boolean) nextLiveData2.getValue()) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C1201600hGV c1201600hGVT2 = T();
        if (c1201600hGVT2 != null && (nextLiveData = c1201600hGVT2.g) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            str = "click_model_on";
        } else {
            str = "click_model_off";
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        C1201600hGV c1201600hGVT3 = T();
        if (c1201600hGVT3 != null && (c1201420hGD = c1201600hGVT3.a) != null) {
            str2 = c1201420hGD.LIZIZ;
        } else {
            str2 = null;
        }
        C1202110hHK.LIZ("feed_pause_middle_page", str, boolValueOf, C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101.c507440"), str2);
        C1201850hGu.a.getClass();
        C1201850hGu.dl1(!zBooleanValue, true);
    }

    public final void W() {
        Object value;
        C1201910hH0 c1201910hH0;
        List<C1201910hH0> listLJFF;
        Object next;
        NextLiveData nextLiveData;
        C1201600hGV c1201600hGVT = T();
        String strLIZJ = null;
        if (c1201600hGVT != null && (nextLiveData = c1201600hGVT.h) != null) {
            value = nextLiveData.getValue();
        } else {
            value = null;
        }
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        C1201900hGz c1201900hGzLIZ = SearchAiDeepThinkConfigSettings.LIZ();
        if (c1201900hGzLIZ != null && (listLJFF = c1201900hGzLIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1201910hH0) next).LIZLLL(), value)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1201910hH0 = (C1201910hH0) next;
        } else {
            c1201910hH0 = null;
        }
        DeepThinkButton deepThinkButton = this.d;
        if (deepThinkButton != null) {
            if (c1201910hH0 != null) {
                strLIZJ = c1201910hH0.LIZJ();
            }
            deepThinkButton.setTitle(strLIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            r3 = this;
            X.0hGV r0 = r3.T()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.g
            if (r0 == 0) goto L75
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r1 = r3.c
            if (r1 == 0) goto L1f
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton$ButtonStyle r0 = com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton.ButtonStyle.SELECTED_STYLE
            r1.setStyle(r0)
        L1f:
            androidx.fragment.app.FragmentActivity r0 = com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt.getActivity(r3)
            boolean r0 = X.C0Z8X.LIZ(r0)
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto La8
            java.lang.String r1 = r0.LIZJ()
        L38:
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r0 = r3.c
            if (r0 == 0) goto L3f
            r0.setIconUrl(r1)
        L3f:
            com.bytedance.lighten.loader.SmartImageView r2 = r3.b
            if (r2 == 0) goto L61
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            java.lang.String r0 = "SearchAiDeepThinkModule"
            r1.callerId(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
            r1.actualImageScaleType(r0)
            r1.into(r2)
            X.0hNq r0 = new X.0hNq
            r0.<init>()
            r1.display(r0)
        L61:
            r3.X()
            return
        L65:
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto La8
            java.lang.String r1 = r0.LIZJ()
            goto L38
        L75:
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r1 = r3.c
            if (r1 == 0) goto L7e
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton$ButtonStyle r0 = com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton.ButtonStyle.UNSELECTED_STYLE
            r1.setStyle(r0)
        L7e:
            androidx.fragment.app.FragmentActivity r0 = com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt.getActivity(r3)
            boolean r0 = X.C0Z8X.LIZ(r0)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto La8
            java.lang.String r1 = r0.LIZIZ()
            goto L38
        L98:
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto La8
            java.lang.String r1 = r0.LIZLLL()
            goto L38
        La8:
            r1 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1202090hHI.U():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(boolean z) {
        C1201910hH0 c1201910hH0;
        String strLIZJ;
        Boolean bool;
        C1201420hGD c1201420hGD;
        NextLiveData nextLiveData;
        String strLIZJ2;
        Boolean bool2;
        C1201420hGD c1201420hGD2;
        NextLiveData nextLiveData2;
        List<C1201910hH0> listLJFF;
        Object next;
        Object value;
        NextLiveData nextLiveData3;
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        C1201900hGz c1201900hGzLIZ = SearchAiDeepThinkConfigSettings.LIZ();
        String str = null;
        if (c1201900hGzLIZ != null && (listLJFF = c1201900hGzLIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1201910hH0 c1201910hH02 = (C1201910hH0) next;
                    C1201600hGV c1201600hGVT = T();
                    if (c1201600hGVT != null && (nextLiveData3 = c1201600hGVT.h) != null) {
                        value = nextLiveData3.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(value, c1201910hH02.LIZLLL())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1201910hH0 = (C1201910hH0) next;
        } else {
            c1201910hH0 = null;
        }
        if (z) {
            if (c1201910hH0 != null) {
                strLIZJ2 = c1201910hH0.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            C1201600hGV c1201600hGVT2 = T();
            if (c1201600hGVT2 != null && (nextLiveData2 = c1201600hGVT2.g) != null) {
                bool2 = (Boolean) nextLiveData2.getValue();
            } else {
                bool2 = null;
            }
            C1201600hGV c1201600hGVT3 = T();
            if (c1201600hGVT3 != null && (c1201420hGD2 = c1201600hGVT3.a) != null) {
                str = c1201420hGD2.LIZIZ;
            }
            C1202110hHK.LIZIZ("feed_pause_middle_page", strLIZJ2, bool2, C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101.c507440"), str);
            return;
        }
        if (c1201910hH0 != null) {
            strLIZJ = c1201910hH0.LIZJ();
        } else {
            strLIZJ = null;
        }
        C1201600hGV c1201600hGVT4 = T();
        if (c1201600hGVT4 != null && (nextLiveData = c1201600hGVT4.g) != null) {
            bool = (Boolean) nextLiveData.getValue();
        } else {
            bool = null;
        }
        C1201600hGV c1201600hGVT5 = T();
        if (c1201600hGVT5 != null && (c1201420hGD = c1201600hGVT5.a) != null) {
            str = c1201420hGD.LIZIZ;
        }
        C1202110hHK.LJ("feed_pause_middle_page", strLIZJ, bool, C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101.c507440"), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Boolean bool;
        C1201420hGD c1201420hGD;
        NextLiveData nextLiveData;
        NextLiveData nextLiveData2;
        NextLiveData nextLiveData3;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftd);
        this.c = (DeepThinkButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftf);
        this.d = (DeepThinkButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fth);
        LLLLII();
        U();
        W();
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 3674));
        }
        DeepThinkButton deepThinkButton = this.c;
        if (deepThinkButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(deepThinkButton, new ACListenerS40S0100000_2(this, 3675));
        }
        DeepThinkButton deepThinkButton2 = this.d;
        if (deepThinkButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(deepThinkButton2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.deepthink.HandleDeepThinkBtnPresenter$init$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, HandleDeepThinkBtnPresenter$init$3.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static void LIZ(HandleDeepThinkBtnPresenter$init$3 handleDeepThinkBtnPresenter$init$3, View view) {
                    Integer num;
                    NextLiveData nextLiveData4;
                    handleDeepThinkBtnPresenter$init$3.getClass();
                    String simpleName = null;
                    if (!C0KOO.LIZ()) {
                        C1202090hHI c1202090hHI = handleDeepThinkBtnPresenter$init$3.a;
                        FragmentActivity activity = QPresenterKt.getActivity(handleDeepThinkBtnPresenter$init$3.a);
                        C1201600hGV c1201600hGVT = handleDeepThinkBtnPresenter$init$3.a.T();
                        if (c1201600hGVT != null && (nextLiveData4 = c1201600hGVT.h) != null) {
                            num = (Integer) nextLiveData4.getValue();
                        } else {
                            num = null;
                        }
                        c1202090hHI.e = new C1186140grZ(activity, num, new ALambdaS910S0100000_26(handleDeepThinkBtnPresenter$init$3.a, 326), new ALambdaS857S0100000_26(handleDeepThinkBtnPresenter$init$3.a, 602));
                        C1186140grZ c1186140grZ = handleDeepThinkBtnPresenter$init$3.a.e;
                        if (c1186140grZ != null) {
                            Intrinsics.checkNotNull(view);
                            c1186140grZ.LIZ(0, (int) C938603ev.LIZ(28), view);
                        }
                        handleDeepThinkBtnPresenter$init$3.a.Y(true);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(handleDeepThinkBtnPresenter$init$3.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.deepthink.HandleDeepThinkBtnPresenter$init$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_feedpause_middlepage_input_deepthink_HandleDeepThinkBtnPresenter$init$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null && (nextLiveData3 = c1201600hGVT.g) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 50));
        }
        C1201600hGV c1201600hGVT2 = T();
        if (c1201600hGVT2 != null && (nextLiveData2 = c1201600hGVT2.h) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 51));
        }
        C1201600hGV c1201600hGVT3 = T();
        String str = null;
        if (c1201600hGVT3 != null && (nextLiveData = c1201600hGVT3.g) != null) {
            bool = (Boolean) nextLiveData.getValue();
        } else {
            bool = null;
        }
        C1201600hGV c1201600hGVT4 = T();
        if (c1201600hGVT4 != null && (c1201420hGD = c1201600hGVT4.a) != null) {
            str = c1201420hGD.LIZIZ;
        }
        C1202110hHK.LIZLLL("feed_pause_middle_page", str, bool, C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101.c507440"));
    }
}
