package Y;

import X.AnonymousClass1037;
import X.C10W6;
import X.C10YG;
import X.C10ZV;
import X.C16EX;
import X.C19317010az;
import X.C19317110b0;
import X.C19317810b7;
import X.C19320510bY;
import X.C19326910ca;
import X.C19348710g6;
import X.C19348910g8;
import X.C19349010g9;
import X.C19357210hT;
import X.C19362110iG;
import X.C19362210iH;
import X.C19362310iI;
import X.C19423510sA;
import X.C19440110uq;
import X.C2262291DZw;
import X.C2264311DdC;
import X.C556160Lkp;
import X.C817760Vvn;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.adapter.ContactsFollowedHeader;
import com.ss.android.ugc.aweme.contact.api.ContactApi;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AObjectS516S0100000_38 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        return (C16EX) aObjectS516S0100000_38.l0;
    }

    public static final Object invoke$16(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        return NotificationDetailActivity.Z3((NotificationDetailActivity) aObjectS516S0100000_38.l0);
    }

    public static final Object invoke$9(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        return (FollowStatus) aObjectS516S0100000_38.l0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        return ((C16EX) aObjectS516S0100000_38.l0).LJI;
    }

    public static final Object invoke$10(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        return ((C10ZV) aObjectS516S0100000_38.l0).LJIILLIIL();
    }

    public static final Object invoke$11(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        C10ZV c10zv = (C10ZV) aObjectS516S0100000_38.l0;
        c10zv.LJJJJLL(c10zv.g1.LIZIZ());
        return null;
    }

    public static final Object invoke$14(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        ((C10ZV) aObjectS516S0100000_38.l0).LJIIIZ(false);
        return null;
    }

    public static final Object invoke$17(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        C2262291DZw c2262291DZw = (C2262291DZw) aObjectS516S0100000_38.l0;
        int i = C2262291DZw.U;
        return Boolean.valueOf(c2262291DZw.g);
    }

    public static final Object invoke$8(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        return Boolean.valueOf(C10W6.LJIL((User) aObjectS516S0100000_38.l0));
    }

    public static final Object invoke$13(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        C10ZV c10zv = (C10ZV) aObjectS516S0100000_38.l0;
        User user = c10zv.C;
        if (user != null) {
            c10zv.LJJIZ(user.getFollowStatus(), c10zv.C.getFollowerStatus());
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        int iLIZ = ((AnonymousClass1037) aObjectS516S0100000_38.l0).LIZ();
        boolean z = true;
        if ((iLIZ & 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$4(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        boolean z;
        if ((((AnonymousClass1037) aObjectS516S0100000_38.l0).LIZ() & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$5(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        boolean z;
        if ((((AnonymousClass1037) aObjectS516S0100000_38.l0).LIZ() & 4) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$6(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        boolean z;
        if ((((AnonymousClass1037) aObjectS516S0100000_38.l0).LIZ() & 8) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$7(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        boolean z;
        if (((AnonymousClass1037) aObjectS516S0100000_38.l0).LIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$15(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        C10ZV c10zv = (C10ZV) aObjectS516S0100000_38.l0;
        c10zv.getClass();
        HashMap map = new HashMap();
        User user = c10zv.C;
        if (user == null || TextUtils.isEmpty(user.getRecommendReason())) {
            map.put("rec_reason", c10zv.D.LJJLIIIIJ);
        }
        return map;
    }

    public static final Object invoke$12(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        User user;
        C19357210hT c19357210hT;
        final C10ZV c10zv = (C10ZV) aObjectS516S0100000_38.l0;
        final Aweme aweme = c10zv.D.LIZIZ;
        final String strLJIILLIIL = c10zv.LJIILLIIL();
        if (!TextUtils.isEmpty(strLJIILLIIL)) {
            Function1 function1 = new Function1() { // from class: X.10Zy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String str;
                    C10ZV c10zv2 = c10zv;
                    String str2 = strLJIILLIIL;
                    String str3 = strLJIILLIIL;
                    Aweme aweme2 = aweme;
                    C19326910ca c19326910ca = (C19326910ca) obj;
                    String str4 = c10zv2.D.LJFF;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    c19326910ca.getClass();
                    c19326910ca.LIZIZ = str4;
                    if (!TextUtils.isEmpty(c10zv2.D.LJIJ)) {
                        str = c10zv2.D.LJIJ;
                    } else {
                        str = "others_homepage";
                    }
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c19326910ca.LIZJ = str;
                    if (TextUtils.equals(str2, "push")) {
                        String str6 = c10zv2.D.LJIJ;
                        if (str6 != null) {
                            str5 = str6;
                        }
                        c19326910ca.LIZLLL = str5;
                    } else {
                        String str7 = c10zv2.D.LJI;
                        if (str7 != null) {
                            str5 = str7;
                        }
                        c19326910ca.LIZLLL = str5;
                    }
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    c19326910ca.LJ = str3;
                    if (aweme2 != null) {
                        c19326910ca.LJI = !aweme2.showAddMateBtn ? 1 : 0;
                    }
                    c19326910ca.LJIIIZ = aweme2;
                    return null;
                }
            };
            User user2 = c10zv.C;
            if (user2 != null) {
                C19326910ca c19326910ca = new C19326910ca(user2);
                function1.invoke(c19326910ca);
                c19357210hT = new C19357210hT(c19326910ca);
            } else {
                C19326910ca c19326910ca2 = new C19326910ca(0);
                function1.invoke(c19326910ca2);
                c19357210hT = new C19357210hT(c19326910ca2);
            }
            C19362310iI.LIZIZ.LJJIFFI().LIZIZ(c19357210hT, new AObjectS516S0100000_38(c10zv, 15));
        }
        RelationService relationService = RelationService.INSTANCE;
        C19348710g6 c19348710g6 = c10zv.D;
        if (!relationService.mobFollowFromCard(new C19423510sA(c19348710g6.LIZIZ, c19348710g6.LJJIII, c19348710g6.LJI, c19348710g6.LJJJZ, c19348710g6.LJJLJLI, c19348710g6.LJJL)) && (user = c10zv.C) != null && user.getFollowStatus() == 0) {
            String strLJIILLIIL2 = c10zv.LJIILLIIL();
            if (!TextUtils.isEmpty(strLJIILLIIL2)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                String str = "";
                if (TextUtils.equals(strLJIILLIIL2, "push")) {
                    String str2 = c10zv.D.LJIJ;
                    if (str2 != null) {
                        str = str2;
                    }
                    eventMapBuilderNewBuilder.appendParam("previous_page", str);
                } else {
                    String str3 = c10zv.D.LJI;
                    if (str3 != null) {
                        str = str3;
                    }
                    eventMapBuilderNewBuilder.appendParam("previous_page", str);
                }
                eventMapBuilderNewBuilder.appendParam("card_type", strLJIILLIIL2);
                eventMapBuilderNewBuilder.appendParam("relation_tag", C10YG.LIZ(c10zv.C));
                eventMapBuilderNewBuilder.appendParam("to_user_id", c10zv.D.LJJIIZI);
                eventMapBuilderNewBuilder.appendParam("rec_uid", c10zv.D.LJJIIZI);
                eventMapBuilderNewBuilder.appendParam("rec_reason", c10zv.D.LJJJZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_from_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "tryToMobFollowFromCard", "()V", "0");
            }
        }
        User user3 = c10zv.C;
        if (user3 != null && user3.getFollowStatus() == 0) {
            C19349010g9 c19349010g9LIZ = C19348910g8.LIZ(c10zv.D);
            c19349010g9LIZ.LIZ = true;
            relationService.mobFollowPushOffLineFriends(c19349010g9LIZ);
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$2(AObjectS516S0100000_38 aObjectS516S0100000_38) {
        String strLJFF;
        final C19317810b7 c19317810b7 = (C19317810b7) aObjectS516S0100000_38.l0;
        T t2 = c19317810b7.c;
        if (t2 != 0 && t2.getUid() != null) {
            if (!NetworkUtils.isNetworkAvailable(c19317810b7.b)) {
                DmtToast.makeNegativeToast(c19317810b7.b, R.string.network_unavailable).show();
            } else if ((c19317810b7.b instanceof LifecycleOwner) && c19317810b7.h != null && c19317810b7.c != 0) {
                C19317110b0.LIZ.getClass();
                if (C19317110b0.LIZ().LIZ()) {
                    strLJFF = "移除成功，将不再推荐该联系人";
                } else {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1184be);
                }
                C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) c19317810b7.b;
                ArrayList arrayList = null;
                C19362210iH c19362210iH = new C19362210iH(strLJFF, null);
                C19440110uq c19440110uq = new C19440110uq(c19317810b7.c.isSecret() ? 1 : 0, -1, "remove_contact_friend_toast", "phone_number", c19317810b7.c.getUid(), (String) null);
                AObjectS327S0100000_38 aObjectS327S0100000_38 = new AObjectS327S0100000_38(c19317810b7, 5);
                Function4<Integer, String, Object, List<String>, Unit> function4 = new Function4<Integer, String, Object, List<String>, Unit>() { // from class: X.10bI
                    @Override // kotlin.jvm.functions.Function4
                    public final Unit invoke(Integer num, String str, Object obj, List<String> list) {
                        List<T> list2;
                        View view;
                        SwipeRefreshLayout swipeRefreshLayout;
                        String str2 = str;
                        List<String> list3 = list;
                        C19317010az<T> c19317010az = c19317810b7.h;
                        if (c19317010az != 0) {
                            User user = (User) obj;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            List<T> list4 = c19317010az.mItems;
                            if (list4 != 0) {
                                int i = 0;
                                for (T t3 : list4) {
                                    if (t3 != null) {
                                        String uid = t3.getUid();
                                        if (uid != null) {
                                            linkedHashMap.put(uid, Integer.valueOf(i));
                                        }
                                    }
                                    i++;
                                }
                            }
                            int iLIZ = C034E.LIZ(str2, list3, linkedHashMap);
                            if (user != null && iLIZ >= 0 && (list2 = c19317010az.mItems) != 0 && iLIZ <= list2.size()) {
                                if (c19317010az.mItems.isEmpty() && c19317010az.C != null && (view = c19317010az.G) != null) {
                                    c19317010az.LLLZ(view);
                                    c19317010az.mItems.add(user);
                                    String strLIZ = C19343610fH.LIZIZ.LIZLLL().LIZLLL().LIZ();
                                    if (strLIZ != null) {
                                        c19317010az.LLLLLIL(strLIZ);
                                    }
                                    c19317010az.notifyDataSetChanged();
                                    C19319010bJ c19319010bJ = (C19319010bJ) c19317010az.C;
                                    if (c19319010bJ.LIZ.isViewValid()) {
                                        ContactsActivity contactsActivity = c19319010bJ.LIZ;
                                        if (contactsActivity.n != null && (swipeRefreshLayout = contactsActivity.l) != null) {
                                            swipeRefreshLayout.setVisibility(0);
                                            ContactsActivity contactsActivity2 = c19319010bJ.LIZ;
                                            contactsActivity2.n.setVisibility(8);
                                            contactsActivity2.f9264t.setVisibility(8);
                                            return null;
                                        }
                                        return null;
                                    }
                                    return null;
                                }
                                if (!c19317010az.mItems.isEmpty() && c19317010az.G != null && (c19317010az.mItems.get(0) instanceof ContactsFollowedHeader)) {
                                    c19317010az.LLLZ(c19317010az.G);
                                }
                                int i2 = 1;
                                if (!c19317010az.mItems.isEmpty()) {
                                    List<T> list5 = c19317010az.mItems;
                                    if (C19315810an.LJFF((User) list5.get(list5.size() - 1)) && C19315810an.LIZIZ(user) && C19317410b3.LIZ() != 1 && C19317410b3.LIZ() != 3) {
                                        c19317010az.mItems.add(new ContactsFollowedHeader());
                                        iLIZ++;
                                    }
                                }
                                if (iLIZ == c19317010az.mItems.size()) {
                                    c19317010az.mItems.add(user);
                                } else {
                                    c19317010az.mItems.add(iLIZ, user);
                                }
                                if (c19317010az.LLLLZIL()) {
                                    int i3 = iLIZ + 1;
                                    c19317010az.notifyItemInserted(i3);
                                    c19317010az.notifyItemRangeChanged(i3, c19317010az.mItems.size());
                                    return null;
                                }
                                c19317010az.notifyItemInserted(iLIZ);
                                if (iLIZ != 0) {
                                    i2 = iLIZ;
                                }
                                c19317010az.notifyItemRangeChanged(i2, c19317010az.mItems.size());
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                };
                AObjectS491S0100000_9 aObjectS491S0100000_9 = new AObjectS491S0100000_9(c19317810b7, 0);
                T t3 = c19317810b7.c;
                String uid = t3.getUid();
                Integer numValueOf = Integer.valueOf(c19317810b7.h.LLLZIL(c19317810b7.c.getUid()));
                C19317010az<T> c19317010az = c19317810b7.h;
                if (c19317010az.mItems != null) {
                    arrayList = new ArrayList();
                    for (T t4 : c19317010az.mItems) {
                        String str = "";
                        if (t4 != null) {
                            String uid2 = t4.getUid();
                            if (uid2 != null) {
                                str = uid2;
                            }
                            arrayList.add(str);
                        } else {
                            arrayList.add("");
                        }
                    }
                }
                c2264311DdC.LJII(new C19362110iG(lifecycleOwner, c19362210iH, c19440110uq, aObjectS327S0100000_38, function4, aObjectS491S0100000_9, new C19320510bY(numValueOf, t3, uid, arrayList), new AObjectS42S0000000_38(5))).LIZ();
            } else {
                c19317810b7.i2();
                ContactApi.CC.instance().removeContactFriend(c19317810b7.c.getUid()).subscribeOn(Schedulers.io()).subscribe();
                C556160Lkp.LIZ.LJIJJLI(c19317810b7.c);
                DmtToast.makeNeutralToast(c19317810b7.b, R.string.__res_0x7f110e20).show();
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS516S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
