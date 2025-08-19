package X;

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.BirthDayItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.GenderItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.IdentityItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.JobItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.LocationItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.NickNameItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.SchoolItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.SignatureItemModule;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule;
import com.ss.android.ugc.aweme.profile.model.AvatarDecoration;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.LiveAnchorInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.AvatarDecorationCenterUrlSetting;
import com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseDefaultImpl;
import com.ss.android.ugc.aweme.service.flavor.DefaultProfileFlavorService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.sequences.Sequence;
import t.TimonTransmit;

/* renamed from: X.107f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192360107f {
    public final ProfileEditFragmentV2 LIZ;
    public final LinearLayout LIZIZ;
    public final AnonymousClass1082 LIZJ;
    public final List<C107W> LIZLLL;

    public final void LIZ(Context context, List list, boolean z) {
        final LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z) {
            final View view = new View(this.LIZIZ.getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f = 16;
            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06001d));
            view.setVisibility(8);
            linearLayout.addView(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(linearLayout.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e2d
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    Sequence<View> children = ViewGroupKt.getChildren(linearLayout);
                    View view2 = view;
                    Iterator<View> it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        View next = it.next();
                        View view3 = next;
                        if (!Intrinsics.areEqual(view3, view2) && view3.getVisibility() == 0) {
                            if (next != null) {
                                if (view.getVisibility() == 8) {
                                    LinearLayout linearLayout2 = linearLayout;
                                    final View view4 = view;
                                    TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0e2e
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            view4.setVisibility(0);
                                        }
                                    });
                                }
                            }
                        }
                    }
                    if (view.getVisibility() == 0) {
                        LinearLayout linearLayout3 = linearLayout;
                        final View view5 = view;
                        TimonTransmit.android_view_View_post(linearLayout3, new Runnable() { // from class: X.0e2f
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                view5.setVisibility(8);
                            }
                        });
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077680e2d.class.getName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predraw false ");
                        sb.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i + 1;
                            if (i % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("OnPreDrawLancet ");
                                sb3.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return false;
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        ((ArrayList) this.LIZLLL).addAll(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C107W) it.next()).LJFF(this.LIZ, linearLayout, this.LIZJ);
        }
        this.LIZIZ.addView(linearLayout);
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v50, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v52, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v62, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v70, types: [T, kotlin.Unit] */
    public C192360107f(ProfileEditFragmentV2 fragment, LinearLayout viewGroup, AnonymousClass1082 profileEditCommitter, boolean z) {
        ExpandCardInfo expandCardInfo;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(profileEditCommitter, "profileEditCommitter");
        this.LIZ = fragment;
        this.LIZIZ = viewGroup;
        this.LIZJ = profileEditCommitter;
        this.LIZLLL = new ArrayList();
        Context context = fragment.getContext();
        if (context != null) {
            LIZ(context, CollectionsKt__CollectionsKt.listOf((Object[]) new C107W[]{new NickNameItemModule(), new C107W() { // from class: X.107i
                @Override // X.C107W, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJIIJJI(this, view);
                    } else {
                        OperateMonitor.onClick(view, C192363107i.class.getName());
                        LJIIJJI(this, view);
                    }
                }

                @Override // X.C107W
                public final void LJI(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    LIZJ().setLeftText(LJ(R.string.__res_0x7f116feb));
                    LIZJ().setHintText(LJ(R.string.__res_0x7f116fec));
                }

                /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
                @Override // X.C107W
                public final boolean LJIIJ(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (DefaultProfileFlavorService.LIZ().isCurrentAppCallOnAdapted()) {
                        callScope.getCallResult();
                        return C10QB.LIZIZ.isEditPageOfficialCertificationEnable();
                    }
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    String strLIZIZ = C10T1.LIZIZ(user);
                    if (strLIZIZ == null) {
                        return false;
                    }
                    LJII("edit_profile_official_certification_show");
                    if (Keva.getRepo("official_certification_entrance").getBoolean(strLIZIZ, true)) {
                        LIZJ().LIZIZ();
                    }
                    return true;
                }

                public static void LJIIJJI(C192363107i c192363107i, View view) {
                    String simpleName;
                    c192363107i.getClass();
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null) {
                        c192363107i.LIZJ().LIZ();
                        Keva.getRepo("official_certification_entrance").storeBoolean(curUser.getUid(), false);
                        c192363107i.LJII("edit_profile_official_certification_click");
                        C19270310Kk.LIZIZ.LJIL().LIZ(c192363107i.LIZJ().getContext(), "edit_profile", curUser.getUid());
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c192363107i.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.OfficialCertificationItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_OfficialCertificationItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }, new SignatureItemModule(), new GenderItemModule(), new BirthDayItemModule(), new LocationItemModule()}), false);
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser == null || !curUser.isSchoolReverse()) {
                LIZ(context, CollectionsKt__CollectionsJVMKt.listOf(new SchoolItemModule()), false);
            }
            LIZ(context, CollectionsKt__CollectionsKt.listOf((Object[]) new C107W[]{new JobItemModule(), new IdentityItemModule()}), false);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (DefaultProfileFlavorService.LIZ().isCurrentAppCallOnAdapted()) {
                callScope.getCallResult().value = Unit.INSTANCE;
                callScope.setHasMatched(true);
            }
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (!z) {
                    LIZ(context, CollectionsKt__CollectionsKt.listOf((Object[]) new C107W[]{new C192364107j(), new C192367107m(), new C107W() { // from class: X.107l
                        @Override // X.C107W, android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LJIIJJI(this, view);
                            } else {
                                OperateMonitor.onClick(view, C192366107l.class.getName());
                                LJIIJJI(this, view);
                            }
                        }

                        @Override // X.C107W
                        public final void LJI(User user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            LIZJ().setLeftText(LJ(R.string.__res_0x7f116a19));
                            LIZJ().setHintText(LJ(R.string.__res_0x7f116e55));
                        }

                        @Override // X.C107W
                        public final boolean LJIIJ(User user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            if (!C192374107t.LIZLLL(user)) {
                                return false;
                            }
                            EnterpriseServiceImpl.LJJJJLL();
                            if (!ProfileEnterpriseDefaultImpl.LJFF().LJ(user, "EHomepageTabManagement")) {
                                return false;
                            }
                            LJII("edit_profile_merchant_mainpage_show");
                            return true;
                        }

                        public static void LJIIJJI(C192366107l c192366107l, View view) {
                            String pageTabSetting;
                            c192366107l.LJII("edit_profile_merchant_mainpage_click");
                            String simpleName = null;
                            try {
                                pageTabSetting = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getPageTabSetting();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ent13", "oppagtabset", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                pageTabSetting = null;
                            }
                            if (TextUtils.isEmpty(pageTabSetting)) {
                                pageTabSetting = "aweme://webview/?force_h5=1&url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Felite%2Ftab_setting_new%2F%3Ftheme%3Ddark%26should_full_screen%3D1%26enter_from%3Dtab%26title%3D%25E5%2595%2586%25E5%25AE%25B6%25E9%25A1%25B5%25E9%259D%25A2%25E8%25AE%25BE%25E7%25BD%25AE%26font_scale%3D1.0%26hide_nav_bar%3D1%26loading_bgcolor%3Dffffff%26container_bgcolor%3Dffffff%26hybrid_sdk_version%3Dbullet";
                            }
                            C16ZC c16zc = new C16ZC(pageTabSetting);
                            c16zc.LJ = true;
                            c16zc.LIZJ = "edit";
                            c16zc.LIZLLL = true;
                            c16zc.LIZ();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c192366107l.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.edi.fra.mod.MerchantMainPageItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_MerchantMainPageItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, new C107W() { // from class: X.107k
                        @Override // X.C107W, android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LJIIJJI(this, view);
                            } else {
                                OperateMonitor.onClick(view, C192365107k.class.getName());
                                LJIIJJI(this, view);
                            }
                        }

                        @Override // X.C107W
                        public final void LJI(User user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            LIZJ().setLeftText(LJ(R.string.__res_0x7f116cbf));
                            LIZJ().setHintText(LJ(R.string.__res_0x7f116eaa));
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
                        @Override // X.C107W
                        public final boolean LJIIJ(User user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            if (!C192374107t.LIZLLL(user)) {
                                return false;
                            }
                            CallScope callScope2 = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope2.getHasMatched()) {
                                callScope2.getCallResult().value = Boolean.FALSE;
                            }
                            if (((Boolean) callScope2.getCallResult().value).booleanValue()) {
                                return false;
                            }
                            EnterpriseServiceImpl.LJJJJLL();
                            if (!C192374107t.LIZ(user, "EliteLogin")) {
                                return false;
                            }
                            LJII("edit_profile_enterprise_service_center_show");
                            return true;
                        }

                        public static void LJIIJJI(C192365107k c192365107k, View view) {
                            String schema;
                            c192365107k.LJII("edit_profile_enterprise_service_center_click");
                            String simpleName = null;
                            try {
                                schema = C01Z8.LIZIZ.LIZ.getFeConfigCollection().getEnterpriseServiceCenter().getSchema();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ent13", "opent5serce", "java/lang/Exception", ProfileManager.VERSION);
                                schema = null;
                            }
                            if (TextUtils.isEmpty(schema)) {
                                schema = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Felite%2Fenterprise-service-center%2Findex.html%3Fhide_nav_bar%3D1%26allow_lmb%3D1%26container_bgcolor%3Dffffff%26status_font_dark%3D1";
                            }
                            C16ZC c16zc = new C16ZC(schema);
                            c16zc.LJ = true;
                            c16zc.LIZJ = "edit";
                            c16zc.LIZLLL = true;
                            c16zc.LIZ();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c192365107k.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.edi.fra.mod.ServiceCenterItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_ServiceCenterItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, new C107J(), new C107W() { // from class: X.107K
                        @Override // X.C107W
                        public final boolean LJIIJ(User user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            if (!C192374107t.LIZLLL(user)) {
                                return false;
                            }
                            EnterpriseServiceImpl.LJJJJLL();
                            if (!C192374107t.LIZ(user, "ETransTab")) {
                                return false;
                            }
                            LJII("edit_profile_enterprise_info_show");
                            return true;
                        }

                        @Override // X.C107W, android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LJIIJJI(this, view);
                            } else {
                                OperateMonitor.onClick(view, C107K.class.getName());
                                LJIIJJI(this, view);
                            }
                        }

                        @Override // X.C107W
                        public final void LJI(User user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            LIZJ().setLeftText(LJ(R.string.__res_0x7f110ebc));
                            LIZJ().setHintText(LJ(R.string.__res_0x7f117084));
                        }

                        public static void LJIIJJI(C107K c107k, View view) {
                            String simpleName;
                            c107k.LJII("edit_profile_enterprise_info_click");
                            C192369107o.LIZ(AccountProxyService.get().userService().getCurUser(), "edit");
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c107k.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.EnterpriseOrgInfoItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_EnterpriseOrgInfoItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }}), true);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            ArrayList arrayList = new ArrayList();
            User curUser2 = AccountProxyService.userService().getCurUser();
            if (curUser2 != null && (expandCardInfo = curUser2.cardEntriesInfoV3) != null) {
                Integer forbidEdit = expandCardInfo.getForbidEdit();
                if (forbidEdit == null || forbidEdit.intValue() != 1) {
                    arrayList.add(new C107P());
                }
                arrayList.add(new TabLandingModule());
            } else {
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope2.getCallResult().value = CollectionsKt__CollectionsKt.listOf((Object[]) new C107W[]{new C107P(), new TabLandingModule()});
                callScope2.setHasMatched(true);
                if (DefaultProfileFlavorService.LIZ().isCurrentAppCallOnAdapted()) {
                    callScope2.getCallResult().value = CollectionsKt__CollectionsKt.listOf((Object[]) new C107W[]{new C107P(), new TabLandingModule()});
                    callScope2.setHasMatched(true);
                }
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = CollectionsKt__CollectionsJVMKt.listOf(new TabLandingModule());
                }
                arrayList.addAll((Collection) callScope2.getCallResult().value);
            }
            LIZ(context, arrayList, true);
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (DefaultProfileFlavorService.LIZ().isCurrentAppCallOnAdapted()) {
                callScope3.getCallResult().value = Unit.INSTANCE;
                callScope3.setHasMatched(true);
            }
            if (!callScope3.getHasMatched()) {
                CallResult callResult2 = callScope3.getCallResult();
                LIZ(context, CollectionsKt__CollectionsJVMKt.listOf(new C107W() { // from class: X.107h
                    @Override // X.C107W, android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LJIIJJI(this, view);
                        } else {
                            OperateMonitor.onClick(view, C192362107h.class.getName());
                            LJIIJJI(this, view);
                        }
                    }

                    @Override // X.C107W
                    public final void LJI(User user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                        LIZJ().setLeftText(LJ(R.string.__res_0x7f116d12));
                        LIZJ().setHintText(LJ(R.string.__res_0x7f116d76));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
                    @Override // X.C107W
                    public final boolean LJIIJ(User user) {
                        AvatarDecoration avatarDecoration;
                        Intrinsics.checkNotNullParameter(user, "user");
                        CallScope callScope4 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope4.getHasMatched()) {
                            CallResult callResult3 = callScope4.getCallResult();
                            boolean z2 = false;
                            if (user.isShowAvatarDecorationEntrance() || (AnonymousClass1086.LIZLLL(user) && (avatarDecoration = user.getAvatarDecoration()) != null && avatarDecoration.isFirstPost())) {
                                LJII("edit_profile_avatar_deco_show");
                                z2 = true;
                            }
                            callResult3.value = Boolean.valueOf(z2);
                        }
                        return ((Boolean) callScope4.getCallResult().value).booleanValue();
                    }

                    public static void LJIIJJI(C192362107h c192362107h, View view) {
                        String simpleName;
                        c192362107h.getClass();
                        User userLIZJ = C10W6.LIZJ();
                        if (userLIZJ != null) {
                            c192362107h.LJII("edit_profile_avatar_deco_click");
                            FragmentActivity activity = c192362107h.LIZIZ().getActivity();
                            boolean z2 = true;
                            if (!userLIZJ.isShowAvatarDecorationEntrance()) {
                                z2 = false;
                            }
                            if (z2) {
                                C10CZ.LIZLLL(activity, userLIZJ, (String) AvatarDecorationCenterUrlSetting.LIZ.getValue(), "personal_homepage");
                            } else if (userLIZJ.getAvatarDecoration() != null) {
                                AvatarDecoration avatarDecoration = userLIZJ.getAvatarDecoration();
                                Intrinsics.checkNotNull(avatarDecoration);
                                if (avatarDecoration.isFirstPost()) {
                                    AvatarDecoration avatarDecoration2 = userLIZJ.getAvatarDecoration();
                                    Intrinsics.checkNotNull(avatarDecoration2);
                                    C108T.LIZ(activity, userLIZJ, avatarDecoration2.getWebUrl(), "personal_homepage");
                                }
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c192362107h.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.DecorateCenterItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_DecorateCenterItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }), true);
                callResult2.value = Unit.INSTANCE;
            }
            callScope3.getCallResult();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C430130Gn2(), new C107W() { // from class: X.107L
                @Override // X.C107W, android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LJIIJJI(this, view);
                    } else {
                        OperateMonitor.onClick(view, C107L.class.getName());
                        LJIIJJI(this, view);
                    }
                }

                @Override // X.C107W
                public final boolean LJIIJ(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    LiveAnchorInfo liveAnchorInfo = user.getLiveAnchorInfo();
                    IAnnouncementService iAnnouncementServiceAnnouncementService = LiveOuterService.LLLLLLIL().getLive().announcementService();
                    if (iAnnouncementServiceAnnouncementService != null && iAnnouncementServiceAnnouncementService.enable()) {
                        return false;
                    }
                    if ((liveAnchorInfo == null && TextUtils.isEmpty(user.getAnchorScheduleGuideTxt())) || !LiveOuterService.LLLLLLIL().LJLJI().LIZ() || !AnonymousClass0146.LIZ()) {
                        return false;
                    }
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
                @Override // X.C107W
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJI(com.ss.android.ugc.aweme.profile.model.User r4) {
                    /*
                        r3 = this;
                        java.lang.String r0 = "user"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        X.107a r0 = r3.LIZLLL()
                        boolean r0 = r0.f
                        if (r0 == 0) goto L19
                        com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView r1 = r3.LIZJ()
                        X.107M r0 = new X.107M
                        r0.<init>()
                        t.TimonTransmit.android_view_View_post(r1, r0)
                    L19:
                        com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView r1 = r3.LIZJ()
                        r0 = 2131841919(0x7f11537f, float:1.931716E38)
                        java.lang.String r0 = r3.LJ(r0)
                        r1.setLeftText(r0)
                        com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView r1 = r3.LIZJ()
                        r0 = 2131841920(0x7f115380, float:1.9317162E38)
                        java.lang.String r0 = r3.LJ(r0)
                        r1.setHintText(r0)
                        com.ss.android.ugc.aweme.profile.model.LiveAnchorInfo r2 = r4.getLiveAnchorInfo()
                        if (r2 != 0) goto L45
                        java.lang.String r0 = r4.getAnchorScheduleGuideTxt()
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 != 0) goto L80
                    L45:
                        com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
                        X.0V1k r0 = r0.LJLJI()
                        boolean r0 = r0.LIZ()
                        if (r0 == 0) goto L7c
                        boolean r0 = X.AnonymousClass0146.LIZ()
                        if (r0 == 0) goto L7c
                        if (r2 == 0) goto L76
                        java.lang.String r0 = r2.getScheduledTimeText()
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 != 0) goto L76
                        boolean r0 = r2.isGlobalSwitch()
                        if (r0 == 0) goto L76
                        com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView r1 = r3.LIZJ()
                        java.lang.String r0 = r2.getScheduledTimeText()
                        r1.setRightText(r0)
                    L76:
                        java.lang.String r0 = "edit_profile_live_show"
                        r3.LJII(r0)
                        return
                    L7c:
                        if (r2 == 0) goto L80
                        r2 = 0
                        goto L81
                    L80:
                        r2 = 1
                    L81:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "live show time layout gone anchorInfo is null?"
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = "settings open "
                        r1.append(r0)
                        boolean r0 = X.AnonymousClass0146.LIZ()
                        r1.append(r0)
                        com.bytedance.memoryx.StringBuilderCache.release(r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C107L.LJI(com.ss.android.ugc.aweme.profile.model.User):void");
                }

                public static void LJIIJJI(C107L c107l, View view) {
                    String simpleName;
                    c107l.LJII("edit_profile_live_click");
                    LiveOuterService.LLLLLLIL().getLive().openLiveForenoticeDialog(c107l.LIZJ().getContext(), new C107G(c107l));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c107l.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.LiveShowTimeItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_LiveShowTimeItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            CallScope callScope4 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope4.getCallResult().value = CollectionsKt__CollectionsJVMKt.listOf(new C107N());
            callScope4.setHasMatched(true);
            if (DefaultProfileFlavorService.LIZ().isCurrentAppCallOnAdapted()) {
                callScope4.getCallResult().value = CollectionsKt__CollectionsJVMKt.listOf(new C107N());
                callScope4.setHasMatched(true);
            }
            if (!callScope4.getHasMatched()) {
                callScope4.getCallResult().value = CollectionsKt__CollectionsKt.emptyList();
            }
            listMutableListOf.addAll((Collection) callScope4.getCallResult().value);
            LIZ(context, listMutableListOf, true);
        }
    }
}
