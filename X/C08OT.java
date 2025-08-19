package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS144S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.commercialize.uikit.RoundedFrameLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OT, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OT extends QPresenter {
    public C08MQ a;
    public C08OU b;
    public C1673740tY1 c;
    public AdFeedUIControlVM d;
    public FrameLayout e;
    public RemoteRoundImageView f;
    public DmtTextView g;
    public RoundedFrameLayout h;
    public DmtTextView i;
    public boolean j;
    public final AObjectS144S0100000_4 k = new AObjectS144S0100000_4(this, 281);
    public final AObjectS144S0100000_4 l = new AObjectS144S0100000_4(this, 280);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS144S0100000_4 f1284m = new AObjectS144S0100000_4(this, 279);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ViewGroup viewGroup;
        QArchLiveData<Integer> qArchLiveData;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C21401518iQ> c1673830tYA3;
        AdFeedUIControlVM adFeedUIControlVM = this.d;
        if (adFeedUIControlVM != null && (c1673830tYA3 = adFeedUIControlVM.f) != null) {
            c1673830tYA3.removeObserver(this.f1284m);
        }
        C1673740tY1 c1673740tY1 = this.c;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.p) != null) {
            c1673830tYA2.removeObserver(this.l);
        }
        C1673740tY1 c1673740tY12 = this.c;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.q) != null) {
            c1673830tYA.removeObserver(this.l);
        }
        this.c = null;
        C08MQ c08mq = this.a;
        if (c08mq != null && (qArchLiveData = c08mq.a) != null) {
            qArchLiveData.removeObserver(this.k);
        }
        this.a = null;
        this.b = null;
        ViewParent parent = getView().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, getView());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        List<Pair<View, String>> list;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C21401518iQ> c1673830tYA3;
        C1673830tYA<C21401518iQ> c1673830tYA4;
        C21401518iQ value;
        QArchLiveData<Integer> qArchLiveData;
        Object objCreateFailure;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.feed.card.AdNativeCardModel");
        this.b = (C08OU) qModel;
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ryi);
        this.f = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c6c);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c6e);
        this.h = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c33);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c4e);
        C08OU c08ou = this.b;
        C08MQ c08mq = null;
        if (c08ou != null) {
            RemoteRoundImageView remoteRoundImageView = this.f;
            if (remoteRoundImageView != null) {
                FrescoHelper.LJIIJJI(c08ou.b, remoteRoundImageView);
            }
            DmtTextView dmtTextView = this.g;
            if (dmtTextView != null) {
                dmtTextView.setText(c08ou.a);
            }
            String str = c08ou.c;
            if (str != null) {
                try {
                    RoundedFrameLayout roundedFrameLayout = this.h;
                    if (roundedFrameLayout != null) {
                        roundedFrameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.car.adn3", "obi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            DmtTextView dmtTextView2 = this.i;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(c08ou.d);
            }
        }
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c08mq = (C08MQ) viewModelProviderLIZ.get(C08MQ.class);
            }
            this.a = c08mq;
            if (c08mq != null && (qArchLiveData = c08mq.a) != null) {
                qArchLiveData.observe(fragment, this.k, true);
            }
            this.c = C08OV.LIZ(fragment, 6);
            AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragment);
            this.d = adFeedUIControlVMLIZ;
            if (adFeedUIControlVMLIZ != null && (c1673830tYA4 = adFeedUIControlVMLIZ.f) != null && (value = c1673830tYA4.getValue()) != null && value.LIZ) {
                this.l.onChanged(Boolean.TRUE);
            }
            AdFeedUIControlVM adFeedUIControlVM = this.d;
            if (adFeedUIControlVM != null && (c1673830tYA3 = adFeedUIControlVM.f) != null) {
                c1673830tYA3.observe(fragment, this.f1284m, false);
            }
            C1673740tY1 c1673740tY1 = this.c;
            if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.p) != null) {
                c1673830tYA2.observe(fragment, this.l, false);
            }
            C1673740tY1 c1673740tY12 = this.c;
            if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.q) != null) {
                c1673830tYA.observe(fragment, this.l, false);
            }
        }
        RoundedFrameLayout roundedFrameLayout2 = this.h;
        Intrinsics.checkNotNull(roundedFrameLayout2);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Pair(this.f, getQContext().context().getResources().getString(R.string.__res_0x7f11027f)), new Pair(this.g, getQContext().context().getResources().getString(R.string.__res_0x7f110280)), new Pair(roundedFrameLayout2, getQContext().context().getResources().getString(R.string.__res_0x7f11027e)));
        C08MQ c08mq2 = this.a;
        if (c08mq2 != null && (list = c08mq2.b) != null) {
            ArrayList arrayList = (ArrayList) list;
            arrayList.clear();
            arrayList.addAll(listMutableListOf);
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04fc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1197704fc.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1197704fc viewOnClickListenerC1197704fc, View view) {
                    String simpleName;
                    viewOnClickListenerC1197704fc.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1197704fc.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.car.AdNativeCardPresenter$initClickEvent$1", "com_ss_android_ugc_aweme_ad_card_AdNativeCardPresenter$initClickEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS42S0100000_4(this, 602));
        }
        RemoteRoundImageView remoteRoundImageView2 = this.f;
        if (remoteRoundImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteRoundImageView2, new ACListenerS42S0100000_4(this, 603));
        }
        RoundedFrameLayout roundedFrameLayout3 = this.h;
        if (roundedFrameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedFrameLayout3, new ACListenerS42S0100000_4(this, 604));
        }
    }
}
