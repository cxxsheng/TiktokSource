package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298150jmE extends AmeBaseFragment {
    public InterfaceC1863330yTo c;
    public View d;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/friends/ui/RawAddFriendsFragmentWrapper";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RawAddFriendsFragmentWrapper";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ALog.i("expo_tab", "RawAddFriendsFragmentWrapper onDestroy");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        ALog.i("expo_tab", "RawAddFriendsFragmentWrapper onDetach");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ALog.i("expo_tab", "RawAddFriendsFragmentWrapper onPause");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ALog.i("expo_tab", "RawAddFriendsFragmentWrapper onResume");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ALog.i("expo_tab", "RawAddFriendsFragmentWrapper onStart");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ALog.i("expo_tab", "RawAddFriendsFragmentWrapper onStop");
        RelationService.INSTANCE.recUserLegacyService().LIZ();
        C818920Vxf.LIZ.LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.onViewCreated(r8, r9)
            r5 = 2131369211(0x7f0a1cfb, float:1.8358394E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r8, r5)
            r7.d = r3
            r6 = 0
            if (r3 == 0) goto L2a
            android.content.Context r0 = r7.getContext()
            int r2 = com.bytedance.ies.uikit.statusbar.StatusBarUtils.getStatusBarHeight(r0)
            android.content.Context r1 = r7.getContext()
            r0 = 1114112000(0x42680000, float:58.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r3.setPadding(r6, r2, r6, r0)
        L2a:
            android.view.View r1 = r7.d
            if (r1 == 0) goto L33
            X.04gi r0 = new android.view.View.OnClickListener() { // from class: X.04gi
                static {
                    /*
                        X.04gi r0 = new X.04gi
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.04gi) X.04gi.a X.04gi
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1204504gi.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1204504gi.<init>():void");
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View r2) {
                    /*
                        r1 = this;
                        com.ss.android.ugc.route_monitor.impl.ViewEventTracker.onViewClick(r2)
                        android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                        boolean r0 = com.ss.android.ugc.aweme.preinstall.PreinstallUtils.LIZIZ(r0)
                        if (r0 == 0) goto L11
                        LIZ(r1, r2)
                        return
                    L11:
                        java.lang.Class<X.04gi> r0 = X.ViewOnClickListenerC1204504gi.class
                        java.lang.String r0 = r0.getName()
                        com.ss.android.ugc.aweme.juggle.log.OperateMonitor.onClick(r2, r0)
                        LIZ(r1, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1204504gi.onClick(android.view.View):void");
                }

                public static void LIZ(X.ViewOnClickListenerC1204504gi r4, android.view.View r5) {
                    /*
                        r4.getClass()
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L52
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L52
                        if (r0 == 0) goto L5e
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L52
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L52
                        if (r0 == 0) goto L5e
                        java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L52
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52
                        r2.<init>()     // Catch: java.lang.Exception -> L52
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L52
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        java.lang.String r0 = ",2,"
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L52
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        r1 = 44
                        r2.append(r1)     // Catch: java.lang.Exception -> L52
                        if (r5 == 0) goto L35
                        goto L37
                    L35:
                        r0 = 0
                        goto L3f
                    L37:
                        java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L52
                        java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L52
                    L3f:
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        r2.append(r1)     // Catch: java.lang.Exception -> L52
                        r2.append(r3)     // Catch: java.lang.Exception -> L52
                        java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L52
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L52
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> L52
                        return
                    L52:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.fri.ui.RawAddFriendsFragmentWrapper$onViewCreated$1"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_friends_ui_RawAddFriendsFragmentWrapper$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    L5e:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1204504gi.LIZ(X.04gi, android.view.View):void");
                }
            }
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L33:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalContactService r1 = r0.getContactService()
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            X.0k7a r0 = r1.LJJJLZIJ(r0)
            r7.c = r0
            if (r0 == 0) goto L4a
            r0.Zk1()
        L4a:
            androidx.fragment.app.FragmentActivity r2 = r7.getActivity()
            if (r2 == 0) goto L71
            android.view.View r1 = r7.d
            if (r1 == 0) goto L5e
            r0 = 2131099720(0x7f060048, float:1.7811801E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
            r1.setBackgroundColor(r0)
        L5e:
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r2)
            java.lang.Class<X.0jmD> r0 = X.C1298140jmD.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0jmD r0 = (X.C1298140jmD) r0
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Boolean> r1 = r0.a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L71:
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            if (r0 == 0) goto L82
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L82
            r0 = 48
            r1.setSoftInputMode(r0)
        L82:
            android.os.Bundle r1 = r7.getArguments()
            if (r1 == 0) goto La3
            java.lang.String r0 = "should_show_familiar_friends"
            boolean r0 = r1.getBoolean(r0, r6)
            r1 = 1
            if (r0 != r1) goto La3
        L91:
            androidx.fragment.app.FragmentManager r0 = r7.getChildFragmentManager()
            androidx.fragment.app.FragmentTransaction r4 = r0.beginTransaction()
            java.lang.String r0 = "beginTransaction(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            if (r1 == 0) goto La5
            java.lang.String r3 = "FamiliarFriendsFragment"
            goto Lbe
        La3:
            r1 = 0
            goto L91
        La5:
            java.lang.String r3 = "RawFriendsFragment"
            androidx.fragment.app.FragmentManager r0 = r7.getChildFragmentManager()     // Catch: java.lang.Exception -> Lea
            androidx.fragment.app.Fragment r2 = r0.findFragmentByTag(r3)     // Catch: java.lang.Exception -> Lea
            if (r2 != 0) goto Le0
            android.os.Bundle r0 = r7.getArguments()     // Catch: java.lang.Exception -> Lea
            com.ss.android.ugc.aweme.friends.ui.RawFriendsFragment r2 = new com.ss.android.ugc.aweme.friends.ui.RawFriendsFragment     // Catch: java.lang.Exception -> Lea
            r2.<init>()     // Catch: java.lang.Exception -> Lea
            r2.setArguments(r0)     // Catch: java.lang.Exception -> Lea
            goto Le0
        Lbe:
            androidx.fragment.app.FragmentManager r0 = r7.getChildFragmentManager()     // Catch: java.lang.Exception -> Lea
            androidx.fragment.app.Fragment r2 = r0.findFragmentByTag(r3)     // Catch: java.lang.Exception -> Lea
            if (r2 != 0) goto Le0
            X.0jmC r2 = com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment.f10259Y     // Catch: java.lang.Exception -> Lea
            android.os.Bundle r1 = r7.getArguments()     // Catch: java.lang.Exception -> Lea
            if (r1 == 0) goto Le7
            java.lang.String r0 = "familiar_friends_page_type"
            r1.putInt(r0, r6)     // Catch: java.lang.Exception -> Lea
        Ld5:
            r2.getClass()     // Catch: java.lang.Exception -> Lea
            com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment r2 = new com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment     // Catch: java.lang.Exception -> Lea
            r2.<init>()     // Catch: java.lang.Exception -> Lea
            r2.setArguments(r1)     // Catch: java.lang.Exception -> Lea
        Le0:
            r4.replace(r5, r2, r3)     // Catch: java.lang.Exception -> Lea
            r4.commitAllowingStateLoss()     // Catch: java.lang.Exception -> Lea
            goto Le9
        Le7:
            r1 = 0
            goto Ld5
        Le9:
            return
        Lea:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fri.ui.raw5"
            java.lang.String r0 = "infr"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1298150jmE.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12d2, viewGroup, false);
    }
}
