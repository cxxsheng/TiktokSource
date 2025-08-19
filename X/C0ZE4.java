package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment;
import com.ss.android.ugc.aweme.topic.network.request.TabContainerRequest;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZE4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZE4 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final AmeBaseFragment LIZ(Challenge challenge, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -80148248:
                if (type.equals("general")) {
                    return new BaseTopicVPContainerFragment() { // from class: X.0ZE3
                        @Override // X.AbstractC900370ZDs
                        public final String getContainerId() {
                            return "general";
                        }

                        @Override // X.AbstractC900410ZDw
                        public final int getLayoutId() {
                            return R.layout.__res_0x7f0d31f6;
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/topic/container/TopicDetailMixFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "TopicDetailMixFragment";
                        }

                        @Override // X.AbstractC900410ZDw
                        public final String o2() {
                            return "general";
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
                        public final MutableLiveData<C898510Z6o> CV() {
                            return (MutableLiveData) AV().f.getValue();
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
                        public final void EV() {
                            TabContainerRequest tabContainerRequestBV = BV();
                            tabContainerRequestBV.cursor = zV();
                            tabContainerRequestBV.sortType = 0;
                            IV(4, tabContainerRequestBV);
                        }

                        @Override // X.InterfaceC1324000kRv
                        public final View LJJI() {
                            View view;
                            C0ZF3 c0zf3 = this.e;
                            if (c0zf3 != null && (view = c0zf3.b) != null) {
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900410ZDw
                        public final void initView(View view) throws Throwable {
                            Intrinsics.checkNotNullParameter(view, "view");
                            super.initView(view);
                            this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._021_res_0x7f0ab009);
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                        public final void onViewCreated(View view, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            super.onViewCreated(view, bundle);
                            TabContainerRequest tabContainerRequestBV = BV();
                            tabContainerRequestBV.cursor = 0;
                            tabContainerRequestBV.sortType = 0;
                            IV(1, tabContainerRequestBV);
                        }
                    };
                }
                break;
            case 103501:
                if (type.equals("hot")) {
                    return new BaseTopicVPContainerFragment() { // from class: X.0ZE1
                        @Override // X.AbstractC900370ZDs
                        public final String getContainerId() {
                            return "hot";
                        }

                        @Override // X.AbstractC900410ZDw
                        public final int getLayoutId() {
                            return R.layout.__res_0x7f0d31f6;
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/topic/container/TopicDetailHottestFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "TopicDetailHottestFragment";
                        }

                        @Override // X.AbstractC900410ZDw
                        public final String o2() {
                            return "hot";
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
                        public final MutableLiveData<C898510Z6o> CV() {
                            return (MutableLiveData) AV().h.getValue();
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
                        public final void EV() {
                            TabContainerRequest tabContainerRequestBV = BV();
                            tabContainerRequestBV.cursor = zV();
                            tabContainerRequestBV.sortType = 1;
                            IV(4, tabContainerRequestBV);
                        }

                        @Override // X.InterfaceC1324000kRv
                        public final View LJJI() {
                            View view;
                            C0ZF3 c0zf3 = this.e;
                            if (c0zf3 != null && (view = c0zf3.b) != null) {
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900410ZDw
                        public final void initView(View view) throws Throwable {
                            Intrinsics.checkNotNullParameter(view, "view");
                            super.initView(view);
                            this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._021_res_0x7f0ab009);
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                        public final void onViewCreated(View view, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            super.onViewCreated(view, bundle);
                            TabContainerRequest tabContainerRequestBV = BV();
                            tabContainerRequestBV.cursor = 0;
                            tabContainerRequestBV.sortType = 1;
                            IV(1, tabContainerRequestBV);
                        }
                    };
                }
                break;
            case 108960:
                if (type.equals("new")) {
                    return new BaseTopicVPContainerFragment() { // from class: X.0ZE2
                        @Override // X.AbstractC900370ZDs
                        public final String getContainerId() {
                            return "new";
                        }

                        @Override // X.AbstractC900410ZDw
                        public final int getLayoutId() {
                            return R.layout.__res_0x7f0d31f6;
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/topic/container/TopicDetailLatestFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "TopicDetailLatestFragment";
                        }

                        @Override // X.AbstractC900410ZDw
                        public final String o2() {
                            return "new";
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
                        public final MutableLiveData<C898510Z6o> CV() {
                            return (MutableLiveData) AV().g.getValue();
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
                        public final void EV() {
                            TabContainerRequest tabContainerRequestBV = BV();
                            tabContainerRequestBV.cursor = zV();
                            tabContainerRequestBV.sortType = 2;
                            IV(4, tabContainerRequestBV);
                        }

                        @Override // X.InterfaceC1324000kRv
                        public final View LJJI() {
                            View view;
                            C0ZF3 c0zf3 = this.e;
                            if (c0zf3 != null && (view = c0zf3.b) != null) {
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900410ZDw
                        public final void initView(View view) throws Throwable {
                            Intrinsics.checkNotNullParameter(view, "view");
                            super.initView(view);
                            this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._021_res_0x7f0ab009);
                        }

                        @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                        public final void onViewCreated(View view, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            super.onViewCreated(view, bundle);
                            TabContainerRequest tabContainerRequestBV = BV();
                            tabContainerRequestBV.cursor = 0;
                            tabContainerRequestBV.sortType = 2;
                            IV(1, tabContainerRequestBV);
                        }
                    };
                }
                break;
            case 2093667819:
                if (type.equals("similar")) {
                    if (challenge == null) {
                        return new AmeBaseFragment() { // from class: X.053C
                            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneFullName() {
                                return "com/ss/android/ugc/aweme/topic/container/TopicDetailSimilarStubFragment";
                            }

                            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneSimpleName() {
                                return "TopicDetailSimilarStubFragment";
                            }

                            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                            public final void onViewCreated(View view, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                super.onViewCreated(view, bundle);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04tx
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, ViewOnClickListenerC1286604tx.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1286604tx viewOnClickListenerC1286604tx, View view2) {
                                        String simpleName;
                                        viewOnClickListenerC1286604tx.getClass();
                                        if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                                            EventBusWrapper.post(new C1286704ty());
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1286604tx.toString());
                                                sb.append(',');
                                                if (view2 == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view2.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.con.TopicDetailSimilarStubFragment$onViewCreated$1", "com_ss_android_ugc_aweme_topic_container_TopicDetailSimilarStubFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }

                            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
                            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(inflater, "inflater");
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3200, viewGroup, false);
                            }
                        };
                    }
                    return C1346790l2g.LIZJ.LJI(challenge);
                }
                break;
        }
        return new BaseTopicVPContainerFragment() { // from class: X.0ZE3
            @Override // X.AbstractC900370ZDs
            public final String getContainerId() {
                return "general";
            }

            @Override // X.AbstractC900410ZDw
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d31f6;
            }

            @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/topic/container/TopicDetailMixFragment";
            }

            @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "TopicDetailMixFragment";
            }

            @Override // X.AbstractC900410ZDw
            public final String o2() {
                return "general";
            }

            @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
            public final MutableLiveData<C898510Z6o> CV() {
                return (MutableLiveData) AV().f.getValue();
            }

            @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment
            public final void EV() {
                TabContainerRequest tabContainerRequestBV = BV();
                tabContainerRequestBV.cursor = zV();
                tabContainerRequestBV.sortType = 0;
                IV(4, tabContainerRequestBV);
            }

            @Override // X.InterfaceC1324000kRv
            public final View LJJI() {
                View view;
                C0ZF3 c0zf3 = this.e;
                if (c0zf3 != null && (view = c0zf3.b) != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900410ZDw
            public final void initView(View view) throws Throwable {
                Intrinsics.checkNotNullParameter(view, "view");
                super.initView(view);
                this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._021_res_0x7f0ab009);
            }

            @Override // com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment, X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                TabContainerRequest tabContainerRequestBV = BV();
                tabContainerRequestBV.cursor = 0;
                tabContainerRequestBV.sortType = 0;
                IV(1, tabContainerRequestBV);
            }
        };
    }
}
