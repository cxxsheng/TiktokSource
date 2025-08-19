package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.experiment.CommonCardPreloadMiniAppExp;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.10QP, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QP implements InterfaceC19407610pb {
    public static final C10QP a = new C10QP();
    public static boolean b;
    public static int c;
    public static int d;
    public static CardEntry e;
    public static String f;
    public static User g;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj profileCardEventParams, IProfileCardEntryView view, FragmentActivity fragmentActivity) {
        String uid;
        Intrinsics.checkNotNullParameter(profileCardEventParams, "profileCardEventParams");
        Intrinsics.checkNotNullParameter(view, "view");
        view.LIZJ(profileCardEventParams);
        view.LJIILLIIL(false);
        e = profileCardEventParams.LIZLLL;
        User user = profileCardEventParams.LIZJ;
        g = user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        f = uid;
        c = profileCardEventParams.LIZ;
        d = profileCardEventParams.LIZIZ;
        return new InterfaceC19408910po() { // from class: X.10QO
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
                String str;
                if (iProfileCardEntryView != null) {
                    iProfileCardEntryView.LIZJ(c19408410pj);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateCardEventParams: ");
                sb.append(hashCode());
                CardEntry cardEntry = c19408410pj.LIZLLL;
                if (cardEntry != null) {
                    str = cardEntry.title;
                } else {
                    str = null;
                }
                sb.append(str);
                StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity2) {
                String str;
                String str2;
                String str3;
                String str4 = C10QP.f;
                CardEntry cardEntry = C10QP.e;
                String str5 = "";
                if (cardEntry == null || (str = cardEntry.cardCategory) == null) {
                    str = "";
                }
                String strConcat = "click_entrance_".concat(str);
                int i = C10QP.c + 1;
                int i2 = C10QP.d;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_user_id", str4);
                eventMapBuilderNewBuilder.appendParam("service_name", ProfileCardEntryServiceManger.LJFF().LIZIZ(C10QP.e));
                eventMapBuilderNewBuilder.appendParam("entrance_position", i);
                eventMapBuilderNewBuilder.appendParam("entrance_num", i2);
                CardEntry cardEntry2 = C10QP.e;
                if (cardEntry2 != null && (str3 = cardEntry2.cardId) != null) {
                    str5 = str3;
                }
                if (!TextUtils.isEmpty(str5)) {
                    CardEntry cardEntry3 = C10QP.e;
                    if (cardEntry3 != null) {
                        str2 = cardEntry3.cardId;
                    } else {
                        str2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("card_id", str2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService$initCardEntry$1", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;)Z", "0");
                CardEntry cardEntry4 = C10QP.e;
                if (cardEntry4 != null && cardEntry4.type == ProfileCardEntryServiceManger.CardType.ENTERPRISE_SERIVE.getType()) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) EnterpriseServiceImpl.LJJJJLL().LJJIJ(C10QP.g));
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                    eventMapBuilderNewBuilder2.appendParam("button_name", "enterprise_service_center");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("my_service_button_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService$initCardEntry$1", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;)Z", "0");
                }
                return false;
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) {
                String str;
                CardEntry cardEntry;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visibleChangeOnScroll: visible");
                sb.append(hashCode());
                sb.append(z);
                sb.append("    ");
                if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
                    str = cardEntry.title;
                } else {
                    str = null;
                }
                sb.append(str);
                StringBuilderCache.release(sb);
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                if (z) {
                    Lazy lazy = CommonCardPreloadMiniAppExp.LIZIZ;
                    if (((C960480azb) lazy.getValue()).LIZIZ() && c19408410pj != null && StringsKt__StringsJVMKt.equals$default(c19408410pj.LIZLLL.title, "我的游戏", false, 2, null) && !C10QP.b) {
                        Intrinsics.checkNotNull(service);
                        int iLIZJ = ((C960480azb) lazy.getValue()).LIZJ();
                        if (((C960480azb) lazy.getValue()).LIZ()) {
                            if (!service.hasUsedMiniGameWithinNDays(iLIZJ)) {
                                long lastPersonalGameLaunchTime = MiniAppLaunchSpUtil.getLastPersonalGameLaunchTime();
                                if (iLIZJ > 0 && System.currentTimeMillis() - lastPersonalGameLaunchTime >= TimeUnit.DAYS.toMillis(iLIZJ)) {
                                    return;
                                }
                            }
                        } else if (!service.hasUsedMiniGameWithinNDays(iLIZJ)) {
                            return;
                        }
                        service.preloadMiniApp(c19408410pj.LIZLLL.gotoUrl);
                        C10QP.b = true;
                    }
                }
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
                String str;
                String str2;
                if (z && z2) {
                    if (i == 0) {
                        String str3 = C10QP.f;
                        CardEntry cardEntry = C10QP.e;
                        if (cardEntry == null || (str = cardEntry.cardCategory) == null) {
                            str = "";
                        }
                        String strConcat = "show_entrance_".concat(str);
                        int i2 = C10QP.c + 1;
                        int i3 = C10QP.d;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("to_user_id", str3);
                        eventMapBuilderNewBuilder.appendParam("entrance_position", i2);
                        eventMapBuilderNewBuilder.appendParam("entrance_num", i3);
                        CardEntry cardEntry2 = C10QP.e;
                        String str4 = null;
                        if (cardEntry2 != null) {
                            str2 = cardEntry2.cardId;
                        } else {
                            str2 = null;
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            CardEntry cardEntry3 = C10QP.e;
                            if (cardEntry3 != null) {
                                str4 = cardEntry3.cardId;
                            }
                            eventMapBuilderNewBuilder.appendParam("card_id", str4);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService$initCardEntry$1", "reportCommonCardShow", "()V", "0");
                    }
                    CardEntry cardEntry4 = C10QP.e;
                    if (cardEntry4 != null && cardEntry4.type == ProfileCardEntryServiceManger.CardType.ENTERPRISE_SERIVE.getType()) {
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) EnterpriseServiceImpl.LJJJJLL().LJJIJ(C10QP.g));
                        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                        eventMapBuilderNewBuilder2.appendParam("button_name", "enterprise_service_center");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("my_service_button_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.CommonCardEntryService$initCardEntry$1", "onPageVisibleChanged", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;ZZI)V", "0");
                    }
                }
            }
        };
    }
}
