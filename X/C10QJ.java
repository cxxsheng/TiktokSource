package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.10QJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QJ implements InterfaceC19407610pb {
    public boolean a;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        return new InterfaceC19408910po() { // from class: X.10QI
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
            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                CardEntry cardEntry;
                String str;
                String str2;
                Context context;
                if (c19408410pj2 != null && (cardEntry = c19408410pj2.LIZLLL) != null && (str = cardEntry.gotoUrl) != null) {
                    if (C10W6.LJIL(c19408410pj2.LIZJ)) {
                        str2 = "personal_homepage";
                    } else {
                        str2 = "others_homepage";
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_challenge_area", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(new Pair("enter_from", str2)), "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceTaskCardEntryService", "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceTaskCardEntryService$initCardEntry$1", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;)Z", "0");
                    if (iProfileCardEntryView2 != null) {
                        context = iProfileCardEntryView2.getContext();
                    } else {
                        context = null;
                    }
                    SmartRouter.buildRoute(context, str).open();
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                String uid;
                String str;
                User user;
                if (z) {
                    C10QJ c10qj = this.a;
                    if (!c10qj.a) {
                        c10qj.a = true;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        User user2 = null;
                        if (c19408410pj2 != null && (user = c19408410pj2.LIZJ) != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        if (c19408410pj2 != null) {
                            user2 = c19408410pj2.LIZJ;
                        }
                        if (C10W6.LJIL(user2)) {
                            str = "personal_homepage";
                        } else {
                            str = "others_homepage";
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_challenge_area", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceTaskCardEntryService", "com.ss.android.ugc.aweme.enterprise.profile.card.CommerceTaskCardEntryService$initCardEntry$1", "visibleChangeOnScroll", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Z)V", "0");
                    }
                }
            }
        };
    }
}
