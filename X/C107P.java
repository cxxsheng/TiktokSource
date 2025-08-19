package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107P, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C107P extends C107W {
    public boolean f;

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.107Q
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                List<CardEntry> defaultOrderCards;
                CardEntriesInfoV3 serviceInfo;
                CardEntriesInfoV3 serviceInfo2;
                C107P c107p = this.a;
                if (c107p.f) {
                    c107p.f = false;
                    ExpandCardInfo expandCardInfo = AccountProxyService.userService().getCurUser().cardEntriesInfoV3;
                    List<Integer> displayCardIdList = null;
                    if (expandCardInfo != null && (serviceInfo2 = expandCardInfo.getServiceInfo()) != null) {
                        defaultOrderCards = serviceInfo2.getDefaultOrderCards();
                    } else {
                        defaultOrderCards = null;
                    }
                    ExpandCardInfo expandCardInfo2 = AccountProxyService.userService().getCurUser().cardEntriesInfoV3;
                    if (expandCardInfo2 != null && (serviceInfo = expandCardInfo2.getServiceInfo()) != null) {
                        displayCardIdList = serviceInfo.getDisplayCardIdList();
                    }
                    String strLJIIL = this.a.LJIIL(C10RI.LIZJ(defaultOrderCards, displayCardIdList));
                    if (StringExtKt.isNotNullOrEmpty(strLJIIL)) {
                        this.a.LIZJ().setRightText(strLJIIL);
                        return;
                    }
                    this.a.LIZJ().setRightText("");
                    C107P c107p2 = this.a;
                    c107p2.LIZJ().setHintText(c107p2.LJ(R.string.__res_0x7f116d87));
                }
            }
        });
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, C107P.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        CardEntriesInfoV3 serviceInfo;
        List<CardEntry> defaultOrderCards;
        Intrinsics.checkNotNullParameter(user, "user");
        ExpandCardInfo expandCardInfo = user.cardEntriesInfoV3;
        if (expandCardInfo == null || (serviceInfo = expandCardInfo.getServiceInfo()) == null || (defaultOrderCards = serviceInfo.getDefaultOrderCards()) == null || !(!defaultOrderCards.isEmpty())) {
            return false;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_expand_service_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModuleV2", "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModuleV2", "visibility", "(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", "0");
        return true;
    }

    @Override // X.C107W
    public final void LJI(User user) {
        List<CardEntry> defaultOrderCards;
        CardEntriesInfoV3 serviceInfo;
        CardEntriesInfoV3 serviceInfo2;
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f116e8a));
        LIZJ().setHintText(LJ(R.string.__res_0x7f116d87));
        ExpandCardInfo expandCardInfo = user.cardEntriesInfoV3;
        List<Integer> displayCardIdList = null;
        if (expandCardInfo != null && (serviceInfo2 = expandCardInfo.getServiceInfo()) != null) {
            defaultOrderCards = serviceInfo2.getDefaultOrderCards();
        } else {
            defaultOrderCards = null;
        }
        ExpandCardInfo expandCardInfo2 = user.cardEntriesInfoV3;
        if (expandCardInfo2 != null && (serviceInfo = expandCardInfo2.getServiceInfo()) != null) {
            displayCardIdList = serviceInfo.getDisplayCardIdList();
        }
        String strLJIIL = LJIIL(C10RI.LIZJ(defaultOrderCards, displayCardIdList));
        if (StringExtKt.isNotNullOrEmpty(strLJIIL)) {
            LIZJ().setRightText(strLJIIL);
        }
    }

    public final String LJIIL(List<? extends CardEntry> list) {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder();
        Iterator<? extends CardEntry> it = list.iterator();
        while (it.hasNext()) {
            EditPageInfoStruct editPageInfoStruct = it.next().editPageInfo;
            if (editPageInfoStruct != null && (str = editPageInfoStruct.title) != null) {
                sb.append(str);
                sb.append((char) 12289);
            }
        }
        if (sb.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (sb.length() > 13) {
            sb.delete(13, sb.length());
            sb.append("...");
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        sb.delete(sb.length() - 1, sb.length());
        String string3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    public static void LJIIJJI(C107P c107p, View view) {
        String simpleName;
        c107p.getClass();
        TrackerAttributionWrapper.LIZLLL("edit_expand_service_click", "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModuleV2", "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModuleV2", "com_ss_android_ugc_aweme_profile_edit_fragment_module_EditCardServiceItemModuleV2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c107p.LIZJ().getContext(), "//profile_extension_area");
        smartRouteBuildRoute.withParam("only_service", 1);
        smartRouteBuildRoute.withParam("is_editing", 1);
        smartRouteBuildRoute.withParam("enter_method", "profile_page");
        smartRouteBuildRoute.withParam("entrance_type", "homepage");
        smartRouteBuildRoute.withParam("entrance_sub_type", "edit_service");
        smartRouteBuildRoute.open();
        c107p.f = true;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c107p.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.EditCardServiceItemModuleV2", "com_ss_android_ugc_aweme_profile_edit_fragment_module_EditCardServiceItemModuleV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
