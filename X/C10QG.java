package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.enterprise.challenge.ChallengeListActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;

/* renamed from: X.10QG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QG implements InterfaceC19407610pb {
    public boolean a;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String str;
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        final List list = null;
        try {
            Gson gson = GsonUtil.getGson();
            CardEntry cardEntry = c19408410pj.LIZLLL;
            if (cardEntry != null) {
                str = cardEntry.cardData;
            } else {
                str = null;
            }
            list = (List) gson.fromJson(str, new TypeToken<List<? extends Challenge>>() { // from class: X.0Fg5
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.pr.car.com287", "incarent1", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        final User user = c19408410pj.LIZJ;
        return new InterfaceC19408910po() { // from class: X.10QF
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                iProfileCardEntryView2.LIZJ(c19408410pj2);
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                String uid;
                String str2;
                if (z) {
                    C10QG c10qg = this;
                    if (!c10qg.a) {
                        c10qg.a = true;
                        c10qg.getClass();
                        User user2 = user;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (user2 != null) {
                            uid = user2.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        if (C10W6.LJIL(user2)) {
                            str2 = "personal_homepage";
                        } else {
                            str2 = "others_homepage";
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_extension_hashtag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceChallengeCardEntryService", "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceChallengeCardEntryService$initCardEntry$1", "visibleChangeOnScroll", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Z)V", "0");
                    }
                }
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                String uid;
                String secUid;
                String str2;
                List<Challenge> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return false;
                }
                if (list.size() > 1) {
                    User user2 = user;
                    String uid2 = null;
                    if (user2 != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    User user3 = user;
                    if (user3 != null) {
                        secUid = user3.getSecUid();
                    } else {
                        secUid = null;
                    }
                    if (fragmentActivity2 != null && ((uid != null && uid.length() != 0) || (secUid != null && secUid.length() != 0))) {
                        Intent intent = new Intent(fragmentActivity2, (Class<?>) ChallengeListActivity.class);
                        intent.putExtra("uid", uid);
                        intent.putExtra("sec_uid", secUid);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity2, intent);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    User user4 = user;
                    if (user4 != null) {
                        uid2 = user4.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", uid2);
                    if (C10W6.LJIL(user)) {
                        str2 = "personal_homepage";
                    } else {
                        str2 = "others_homepage";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_extension_hashtag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceChallengeCardEntryService", "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceChallengeCardEntryService$initCardEntry$1", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;)Z", "0");
                    return true;
                }
                C1329760kbD.LIZIZ(list.get(0), user);
                return true;
            }
        };
    }
}
