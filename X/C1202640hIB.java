package X;

import X.C0XNL;
import X.C1186140grZ;
import X.C1202460hHt;
import X.C1202640hIB;
import X.C1202650hIC;
import X.C938603ev;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS256S0100000_26;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202640hIB extends BaseAiInputPresenter implements InterfaceC1202430hHq {
    public SmartImageView i;
    public DeepThinkButton j;
    public DeepThinkButton k;
    public C1186140grZ l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3061m;

    @Override // X.InterfaceC1202430hHq
    public final void LLLLII() {
        SmartImageView smartImageView = this.i;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        DeepThinkButton deepThinkButton = this.j;
        if (deepThinkButton != null) {
            deepThinkButton.setVisibility(0);
        }
        e0();
    }

    @Override // X.InterfaceC1202430hHq
    public final void LLLLLZIL() {
        DeepThinkButton deepThinkButton = this.j;
        if (deepThinkButton != null) {
            deepThinkButton.setVisibility(8);
        }
        DeepThinkButton deepThinkButton2 = this.k;
        if (deepThinkButton2 != null) {
            deepThinkButton2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1202430hHq
    public final void c7() {
        SmartImageView smartImageView = this.i;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        DeepThinkButton deepThinkButton = this.j;
        if (deepThinkButton != null) {
            deepThinkButton.setVisibility(8);
        }
        DeepThinkButton deepThinkButton2 = this.k;
        if (deepThinkButton2 != null) {
            deepThinkButton2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1202430hHq
    public final void u() {
        C1186140grZ c1186140grZ;
        C1186140grZ c1186140grZ2 = this.l;
        if (c1186140grZ2 != null && c1186140grZ2.isShowing() && (c1186140grZ = this.l) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1186140grZ);
        }
    }

    public final void e0() {
        NextLiveData nextLiveData;
        DeepThinkButton deepThinkButton;
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData = c1202650hICZ.e) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && (deepThinkButton = this.j) != null && deepThinkButton.getVisibility() == 0) {
            DeepThinkButton deepThinkButton2 = this.k;
            if (deepThinkButton2 != null) {
                deepThinkButton2.setVisibility(0);
            }
            if (!this.f3061m) {
                f0(false);
                this.f3061m = true;
                return;
            }
            return;
        }
        DeepThinkButton deepThinkButton3 = this.k;
        if (deepThinkButton3 == null) {
            return;
        }
        deepThinkButton3.setVisibility(8);
    }

    public final void d0() {
        Object value;
        C1201910hH0 c1201910hH0;
        List<C1201910hH0> listLJFF;
        Object next;
        NextLiveData nextLiveData;
        C1202650hIC c1202650hICZ = Z();
        String strLIZJ = null;
        if (c1202650hICZ != null && (nextLiveData = c1202650hICZ.f) != null) {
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
        DeepThinkButton deepThinkButton = this.k;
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
    public final void b0() {
        /*
            r3 = this;
            X.0hIC r0 = r3.Z()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.e
            if (r0 == 0) goto L75
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r1 = r3.j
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
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r0 = r3.j
            if (r0 == 0) goto L3f
            r0.setIconUrl(r1)
        L3f:
            com.bytedance.lighten.loader.SmartImageView r2 = r3.i
            if (r2 == 0) goto L61
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            java.lang.String r0 = "SearchAiDeepThinkModule"
            r1.callerId(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
            r1.actualImageScaleType(r0)
            r1.into(r2)
            X.0WnF r0 = new X.0WnF
            r0.<init>()
            r1.display(r0)
        L61:
            r3.e0()
            return
        L65:
            com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ
            r0.getClass()
            X.0hGz r0 = com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings.LIZ()
            if (r0 == 0) goto La8
            java.lang.String r1 = r0.LIZJ()
            goto L38
        L75:
            com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton r1 = r3.j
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1202640hIB.b0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0() {
        boolean zBooleanValue;
        String str;
        String str2;
        String str3;
        Map mapLIZ;
        C1202650hIC c1202650hICZ;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<InputMode> nextLiveData2;
        String str4;
        NextLiveData nextLiveData3;
        NextLiveData nextLiveData4;
        Boolean bool;
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData4 = c1202650hICZ2.e) != null && (bool = (Boolean) nextLiveData4.getValue()) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C1202670hIE c1202670hIEX = X();
        if (c1202670hIEX == null || (str = c1202670hIEX.e) == null) {
            str = "";
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData3 = c1202650hICZ3.e) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.TRUE)) {
            str2 = "click_model_on";
        } else {
            str2 = "click_model_off";
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        C1202670hIE c1202670hIEX2 = X();
        InputMode value = null;
        if (c1202670hIEX2 != null) {
            str3 = c1202670hIEX2.b;
        } else {
            str3 = null;
        }
        C1202670hIE c1202670hIEX3 = X();
        if (c1202670hIEX3 != null && (str4 = c1202670hIEX3.f) != null) {
            mapLIZ = C861940Xkr.LIZ(getQContext().getUiManager().getFragment(), str4);
        } else {
            mapLIZ = null;
        }
        C1202110hHK.LIZ(str, str2, boolValueOf, mapLIZ, str3);
        if (!zBooleanValue) {
            C1201820hGr c1201820hGrA0 = a0();
            if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.h) != null) {
                value = nextLiveData2.getValue();
            }
            if (value == InputMode.MANUAL && (c1202650hICZ = Z()) != null && (nextLiveData = c1202650hICZ.q) != null) {
                nextLiveData.setValue(Unit.INSTANCE);
            }
        }
        C1201850hGu.a.getClass();
        C1201850hGu.dl1(!zBooleanValue, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(boolean z) {
        C1201910hH0 c1201910hH0;
        String strLIZJ;
        Boolean bool;
        String str;
        String str2;
        NextLiveData nextLiveData;
        String str3;
        String strLIZJ2;
        Boolean bool2;
        String str4;
        String str5;
        NextLiveData nextLiveData2;
        String str6;
        List<C1201910hH0> listLJFF;
        Object next;
        Object value;
        NextLiveData nextLiveData3;
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        C1201900hGz c1201900hGzLIZ = SearchAiDeepThinkConfigSettings.LIZ();
        Map mapLIZ = null;
        if (c1201900hGzLIZ != null && (listLJFF = c1201900hGzLIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1201910hH0 c1201910hH02 = (C1201910hH0) next;
                    C1202650hIC c1202650hICZ = Z();
                    if (c1202650hICZ != null && (nextLiveData3 = c1202650hICZ.f) != null) {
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
        String str7 = "";
        if (z) {
            C1202670hIE c1202670hIEX = X();
            if (c1202670hIEX != null && (str6 = c1202670hIEX.e) != null) {
                str7 = str6;
            }
            if (c1201910hH0 != null) {
                strLIZJ2 = c1201910hH0.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            C1202650hIC c1202650hICZ2 = Z();
            if (c1202650hICZ2 != null && (nextLiveData2 = c1202650hICZ2.e) != null) {
                bool2 = (Boolean) nextLiveData2.getValue();
            } else {
                bool2 = null;
            }
            C1202670hIE c1202670hIEX2 = X();
            if (c1202670hIEX2 != null) {
                str4 = c1202670hIEX2.b;
            } else {
                str4 = null;
            }
            C1202670hIE c1202670hIEX3 = X();
            if (c1202670hIEX3 != null && (str5 = c1202670hIEX3.f) != null) {
                mapLIZ = C861940Xkr.LIZ(getQContext().getUiManager().getFragment(), str5);
            }
            C1202110hHK.LIZIZ(str7, strLIZJ2, bool2, mapLIZ, str4);
            return;
        }
        C1202670hIE c1202670hIEX4 = X();
        if (c1202670hIEX4 != null && (str3 = c1202670hIEX4.e) != null) {
            str7 = str3;
        }
        if (c1201910hH0 != null) {
            strLIZJ = c1201910hH0.LIZJ();
        } else {
            strLIZJ = null;
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData = c1202650hICZ3.e) != null) {
            bool = (Boolean) nextLiveData.getValue();
        } else {
            bool = null;
        }
        C1202670hIE c1202670hIEX5 = X();
        if (c1202670hIEX5 != null) {
            str = c1202670hIEX5.b;
        } else {
            str = null;
        }
        C1202670hIE c1202670hIEX6 = X();
        if (c1202670hIEX6 != null && (str2 = c1202670hIEX6.f) != null) {
            mapLIZ = C861940Xkr.LIZ(getQContext().getUiManager().getFragment(), str2);
        }
        C1202110hHK.LJ(str7, strLIZJ, bool, mapLIZ, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String str;
        Boolean bool;
        String str2;
        String str3;
        NextLiveData nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        NextLiveData<Unit> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData nextLiveData5;
        NextLiveData nextLiveData6;
        this.i = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftd);
        DeepThinkButton deepThinkButton = (DeepThinkButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftf);
        this.j = deepThinkButton;
        if (deepThinkButton != null) {
            C1205360hMZ.LIZLLL(deepThinkButton);
        }
        this.k = (DeepThinkButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fth);
        Map mapLIZ = null;
        if (C08RM.LIZ() || C08RM.LIZIZ()) {
            DeepThinkButton deepThinkButton2 = this.j;
            if (deepThinkButton2 != null) {
                layoutParams = deepThinkButton2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams3.bottomMargin = (int) C938603ev.LIZ(13);
            layoutParams3.topMargin = (int) C938603ev.LIZ(19);
            DeepThinkButton deepThinkButton3 = this.j;
            if (deepThinkButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(deepThinkButton3, layoutParams3);
            }
            DeepThinkButton deepThinkButton4 = this.k;
            if (deepThinkButton4 != null) {
                layoutParams2 = deepThinkButton4.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams2;
            layoutParams4.bottomMargin = (int) C938603ev.LIZ(13);
            layoutParams4.topMargin = (int) C938603ev.LIZ(19);
            DeepThinkButton deepThinkButton5 = this.k;
            if (deepThinkButton5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(deepThinkButton5, layoutParams4);
            }
        }
        DeepThinkButton deepThinkButton6 = this.k;
        if (deepThinkButton6 != null) {
            C1205360hMZ.LIZLLL(deepThinkButton6);
        }
        LLLLII();
        b0();
        d0();
        SmartImageView smartImageView = this.i;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 3687));
        }
        DeepThinkButton deepThinkButton7 = this.j;
        if (deepThinkButton7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(deepThinkButton7, new ACListenerS40S0100000_2(this, 3688));
        }
        DeepThinkButton deepThinkButton8 = this.k;
        if (deepThinkButton8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(deepThinkButton8, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.deepthink.AiInputDeepThinkPresenter$init$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AiInputDeepThinkPresenter$init$3.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static void LIZ(AiInputDeepThinkPresenter$init$3 aiInputDeepThinkPresenter$init$3, View view) {
                    Integer num;
                    NextLiveData nextLiveData7;
                    aiInputDeepThinkPresenter$init$3.getClass();
                    String simpleName = null;
                    if (!C1202460hHt.LIZ()) {
                        C1202640hIB c1202640hIB = aiInputDeepThinkPresenter$init$3.a;
                        FragmentActivity activity = QPresenterKt.getActivity(aiInputDeepThinkPresenter$init$3.a);
                        C1202650hIC c1202650hICZ = aiInputDeepThinkPresenter$init$3.a.Z();
                        if (c1202650hICZ != null && (nextLiveData7 = c1202650hICZ.f) != null) {
                            num = (Integer) nextLiveData7.getValue();
                        } else {
                            num = null;
                        }
                        c1202640hIB.l = new C1186140grZ(activity, num, new ALambdaS910S0100000_26(aiInputDeepThinkPresenter$init$3.a, 469), new ALambdaS857S0100000_26(aiInputDeepThinkPresenter$init$3.a, 856));
                        C1186140grZ c1186140grZ = aiInputDeepThinkPresenter$init$3.a.l;
                        if (c1186140grZ != null) {
                            Intrinsics.checkNotNull(view);
                            c1186140grZ.LIZ(-((int) C938603ev.LIZ(6)), -((int) C938603ev.LIZ(8)), view);
                        }
                        aiInputDeepThinkPresenter$init$3.a.f0(true);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(aiInputDeepThinkPresenter$init$3.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.deepthink.AiInputDeepThinkPresenter$init$3", "com_ss_android_ugc_aweme_search_component_ui_input_deepthink_AiInputDeepThinkPresenter$init$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData6 = c1202650hICZ.e) != null) {
            nextLiveData6.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 83));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData5 = c1202650hICZ2.f) != null) {
            nextLiveData5.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 84));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData4 = c1202650hICZ3.h) != null) {
            nextLiveData4.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 85));
        }
        C1202650hIC c1202650hICZ4 = Z();
        if (c1202650hICZ4 != null && (nextLiveData3 = c1202650hICZ4.s) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 86));
        }
        C1202650hIC c1202650hICZ5 = Z();
        if (c1202650hICZ5 != null && (nextLiveData2 = c1202650hICZ5.f3063t) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 87));
        }
        C1202670hIE c1202670hIEX = X();
        if (c1202670hIEX == null || (str = c1202670hIEX.e) == null) {
            str = "";
        }
        C1202650hIC c1202650hICZ6 = Z();
        if (c1202650hICZ6 != null && (nextLiveData = c1202650hICZ6.e) != null) {
            bool = (Boolean) nextLiveData.getValue();
        } else {
            bool = null;
        }
        C1202670hIE c1202670hIEX2 = X();
        if (c1202670hIEX2 != null) {
            str2 = c1202670hIEX2.b;
        } else {
            str2 = null;
        }
        C1202670hIE c1202670hIEX3 = X();
        if (c1202670hIEX3 != null && (str3 = c1202670hIEX3.f) != null) {
            mapLIZ = C861940Xkr.LIZ(getQContext().getUiManager().getFragment(), str3);
        }
        C1202110hHK.LIZLLL(str, str2, bool, mapLIZ);
    }
}
