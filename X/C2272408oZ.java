package X;

import X.C0XNL;
import X.C2202608dJ;
import X.C2203208dP;
import X.C2271708oS;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedInteraction;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2272408oZ extends C2377609Df {
    public final Lazy a = TeenQuickExtKt.LIZIZ(this, TeenFeedActionVM.class);
    public final Lazy b = TeenQuickExtKt.LIZIZ(this, C1305840jyd.class);
    public C2271108oM c;

    public final void T() {
        C2271108oM c2271108oM = this.c;
        if (c2271108oM != null) {
            Float fLIZ = C2272208oX.LIZ(QPresenterKt.getContext(this));
            List listLIZIZ = C2272208oX.LIZIZ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator it = ((ArrayList) listLIZIZ).iterator();
            while (it.hasNext()) {
                C2271708oS c2271708oS = (C2271708oS) it.next();
                arrayList.add(new C2271708oS(Boolean.valueOf(Intrinsics.areEqual(fLIZ, c2271708oS.LIZIZ)), c2271708oS.LIZIZ, c2271708oS.LIZ));
            }
            c2271108oM.setData(CollectionsKt___CollectionsKt.reversed(arrayList));
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.08oM, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwnerLIZLLL;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.z_l_res_0x7f0aaada);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04iM
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1214704iM.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1214704iM viewOnClickListenerC1214704iM, View view) {
                    String simpleName;
                    viewOnClickListenerC1214704iM.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1214704iM.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.spe13.lan.TeenLandscapeSpeedSelectorPanelPresenter$initView$1", "com_ss_android_ugc_aweme_teen_commonfeed_speed_landscape_TeenLandscapeSpeedSelectorPanelPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yr_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 548));
        }
        final Context context = QPresenterKt.getContext(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.teen.commonfeed.speed.landscape.TeenLandscapeSpeedSelectorPanelPresenter$initRv$rvLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        };
        ?? r1 = new BaseAdapter<C2271708oS>() { // from class: X.08oM
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C2271208oN.b;
                return new C2271208oN(new DmtTextView(parent.getContext()));
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                final C2271708oS c2271708oS;
                final C2271208oN c2271208oN;
                AppCompatTextView appCompatTextView;
                int i2;
                String str;
                List<T> list = this.mItems;
                if (list != 0) {
                    c2271708oS = (C2271708oS) CollectionsKt___CollectionsKt.getOrNull(list, i);
                } else {
                    c2271708oS = null;
                }
                if ((viewHolder instanceof C2271208oN) && (c2271208oN = (C2271208oN) viewHolder) != null) {
                    View view = c2271208oN.itemView;
                    if ((view instanceof DmtTextView) && (appCompatTextView = (AppCompatTextView) view) != null) {
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, UnitUtils.dp2px(56));
                        appCompatTextView.setGravity(17);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, layoutParams);
                        appCompatTextView.setTextSize(1, 17.0f);
                        if (c2271708oS != null && Intrinsics.areEqual(c2271708oS.LIZJ, Boolean.TRUE)) {
                            i2 = R.color.__res_0x7f060156;
                        } else {
                            i2 = R.color.ConstTextInverse;
                        }
                        if (c2271708oS != null) {
                            str = c2271708oS.LIZ;
                        } else {
                            str = null;
                        }
                        appCompatTextView.setText(str);
                        appCompatTextView.setTextColor(UiExtKt.LJII(i2));
                        appCompatTextView.setTypeface(null, 1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.speed.landscape.TeenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ViewEventTracker.onViewClick(view2);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view2);
                                } else {
                                    OperateMonitor.onClick(view2, TeenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2.class.getName());
                                    LIZ(this, view2);
                                }
                            }

                            public static void LIZ(TeenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2 teenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2, View view2) {
                                View view3;
                                Float f;
                                MutableLiveData<Float> mutableLiveData;
                                teenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2.getClass();
                                Object parent = view2.getParent();
                                Float f2 = null;
                                if (parent instanceof View) {
                                    view3 = (View) parent;
                                } else {
                                    view3 = null;
                                }
                                Boolean boolLIZIZ = UiExtKt.LIZIZ(view3);
                                if (boolLIZIZ != null) {
                                    boolLIZIZ.booleanValue();
                                    C2271708oS c2271708oS2 = c2271708oS;
                                    if (c2271708oS2 != null) {
                                        f = c2271708oS2.LIZIZ;
                                    } else {
                                        f = null;
                                    }
                                    TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) c2271208oN.a.getValue();
                                    if (teenFeedActionVM != null && (mutableLiveData = teenFeedActionVM.b) != null) {
                                        C2271708oS c2271708oS3 = c2271708oS;
                                        if (c2271708oS3 != null) {
                                            f2 = c2271708oS3.LIZIZ;
                                        }
                                        mutableLiveData.postValue(f2);
                                    }
                                    TeenFeedActionVM teenFeedActionVM2 = (TeenFeedActionVM) c2271208oN.a.getValue();
                                    if (teenFeedActionVM2 != null) {
                                        teenFeedActionVM2.sendAction(new TeenFeedInteraction.ClickSpeedPlayItem(f));
                                    }
                                    Intrinsics.checkNotNull(view2);
                                    C2203208dP.LIZ(view2, C2203208dP.LIZJ(new ALambdaS888S0100000_4(f, 726)));
                                    C2202608dJ.LIZ(view2);
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + teenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2.toString() + ',' + view2.getClass().getSimpleName() + ',' + v2.LIZ());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.spe13.lan.TeenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2", "com_ss_android_ugc_aweme_teen_commonfeed_speed_landscape_TeenLandscapeSpeedPlayViewHolder$onBindBasicViewHolder$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
            }
        };
        r1.setShowFooter(false);
        this.c = r1;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.z_m_res_0x7f0aaadb);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(this.c);
        }
        T();
        TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) this.a.getValue();
        if (teenFeedActionVM != null && (lifecycleOwnerLIZLLL = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenFeedActionVM.getAction().observe(lifecycleOwnerLIZLLL, new C2273408oj(new ALambdaS888S0100000_4(this, 728)));
        }
    }
}
