package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService$subscribeBloc$1$1;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.10QR, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QR implements InterfaceC19407610pb {
    public static final C10QR a = new C10QR();
    public static int b;
    public static int c;
    public static CardEntry d;
    public static String e;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public static C815870Vsk LIZ(CardEntry cardEntry) {
        String str = cardEntry.cardData;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            try {
                C815870Vsk c815870VskLIZ = ((C815880Vsl) JsonParseUtils.LIZJ(str, C815880Vsl.class)).LIZ();
                Intrinsics.checkNotNull(c815870VskLIZ);
                return c815870VskLIZ;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.car1.lvt8", "trpagui", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj profileCardEventParams, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String uid;
        Intrinsics.checkNotNullParameter(profileCardEventParams, "profileCardEventParams");
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(profileCardEventParams);
        }
        d = profileCardEventParams.LIZLLL;
        User user = profileCardEventParams.LIZJ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        e = uid;
        b = profileCardEventParams.LIZ;
        c = profileCardEventParams.LIZIZ;
        InterfaceC853900XUz interfaceC853900XUzLJIILIIL = LVTServiceImpl.LJJI().LJIILIIL();
        if (interfaceC853900XUzLJIILIIL != null) {
            Flow flowOnEach = FlowKt.onEach(interfaceC853900XUzLJIILIIL.LIZJ(), new LVTheaterProfileCardEntryService$subscribeBloc$1$1(iProfileCardEntryView, interfaceC853900XUzLJIILIIL, null));
            Intrinsics.checkNotNull(fragmentActivity);
            FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(fragmentActivity));
            CardEntry cardEntry = profileCardEventParams.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
            C815870Vsk c815870VskLIZ = LIZ(cardEntry);
            if (c815870VskLIZ != null) {
                interfaceC853900XUzLJIILIIL.LIZIZ(new C547460LSj(c815870VskLIZ));
            }
        }
        return new InterfaceC19408910po() { // from class: X.10QQ
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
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
            public final /* synthetic */ void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj) {
                CardEntry cardEntry2;
                C815870Vsk c815870VskLIZ2;
                iProfileCardEntryView2.LIZJ(c19408410pj);
                InterfaceC853900XUz interfaceC853900XUzLJIILIIL2 = LVTServiceImpl.LJJI().LJIILIIL();
                if (interfaceC853900XUzLJIILIIL2 != null && (cardEntry2 = c19408410pj.LIZLLL) != null && (c815870VskLIZ2 = C10QR.LIZ(cardEntry2)) != null) {
                    interfaceC853900XUzLJIILIIL2.LIZIZ(new C547460LSj(c815870VskLIZ2));
                }
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                String str;
                String str2;
                if (c19408410pj == null || iProfileCardEntryView2 == null) {
                    return false;
                }
                CardEntry cardEntry2 = C10QR.d;
                String str3 = "";
                if (cardEntry2 == null || (str = cardEntry2.cardCategory) == null) {
                    str = "";
                }
                String strConcat = "click_entrance_".concat(str);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_user_id", C10QR.e);
                eventMapBuilderNewBuilder.appendParam("service_name", ProfileCardEntryServiceManger.LJFF().LIZIZ(C10QR.d));
                eventMapBuilderNewBuilder.appendParam("entrance_position", C10QR.b + 1);
                eventMapBuilderNewBuilder.appendParam("entrance_num", C10QR.c);
                CardEntry cardEntry3 = C10QR.d;
                if (cardEntry3 != null && (str2 = cardEntry3.cardId) != null) {
                    str3 = str2;
                }
                String str4 = null;
                if (!TextUtils.isEmpty(str3)) {
                    CardEntry cardEntry4 = C10QR.d;
                    if (cardEntry4 != null) {
                        str4 = cardEntry4.cardId;
                    }
                    eventMapBuilderNewBuilder.appendParam("card_id", str4);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService", "reportCommonEntryClick", "()V", "0");
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(iProfileCardEntryView2.getContext(), c19408410pj.LIZLLL.gotoUrl);
                InterfaceC853900XUz interfaceC853900XUzLJIILIIL2 = LVTServiceImpl.LJJI().LJIILIIL();
                if (interfaceC853900XUzLJIILIIL2 != null && interfaceC853900XUzLJIILIIL2.LIZ() != null) {
                    smartRouteBuildRoute.withParam("needShowGuide", true);
                }
                smartRouteBuildRoute.open();
                return true;
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                C815870Vsk c815870VskLIZ2;
                AbstractC547470LSk c561350LtC;
                int i2;
                String str;
                String str2;
                if (z) {
                    String str3 = null;
                    if (z2) {
                        if (i == 0) {
                            CardEntry cardEntry2 = C10QR.d;
                            if (cardEntry2 == null || (str = cardEntry2.cardCategory) == null) {
                                str = "";
                            }
                            String strConcat = "show_entrance_".concat(str);
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("to_user_id", C10QR.e);
                            eventMapBuilderNewBuilder.appendParam("entrance_position", C10QR.b + 1);
                            eventMapBuilderNewBuilder.appendParam("entrance_num", C10QR.c);
                            CardEntry cardEntry3 = C10QR.d;
                            if (cardEntry3 != null) {
                                str2 = cardEntry3.cardId;
                            } else {
                                str2 = null;
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                CardEntry cardEntry4 = C10QR.d;
                                if (cardEntry4 != null) {
                                    str3 = cardEntry4.cardId;
                                }
                                eventMapBuilderNewBuilder.appendParam("card_id", str3);
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService", "reportCommonEntryShow", "()V", "0");
                        }
                        InterfaceC853900XUz interfaceC853900XUzLJIILIIL2 = LVTServiceImpl.LJJI().LJIILIIL();
                        if (interfaceC853900XUzLJIILIIL2 != null && interfaceC853900XUzLJIILIIL2.LIZ() != null) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                        eventMapBuilderNewBuilder2.appendParam("is_red_dot", i2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_page_entrance_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService", "reportGuideEntryShow", "(Z)V", "0");
                    }
                    InterfaceC853900XUz interfaceC853900XUzLJIILIIL3 = LVTServiceImpl.LJJI().LJIILIIL();
                    if (interfaceC853900XUzLJIILIIL3 != null && (c815870VskLIZ2 = interfaceC853900XUzLJIILIIL3.LIZ()) != null) {
                        if (z2) {
                            c561350LtC = new C561340LtB(c815870VskLIZ2.LIZJ(), "ProfileEntryCardScene");
                        } else {
                            c561350LtC = new C561350LtC(c815870VskLIZ2.LIZJ(), "ProfileEntryCardScene");
                        }
                        InterfaceC853900XUz interfaceC853900XUzLJIILIIL4 = LVTServiceImpl.LJJI().LJIILIIL();
                        if (interfaceC853900XUzLJIILIIL4 != null) {
                            interfaceC853900XUzLJIILIIL4.LIZIZ(c561350LtC);
                        }
                    }
                }
            }
        };
    }
}
