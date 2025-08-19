package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCGetResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowIdlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379400EnP {
    public static final AbstractC380560EpH LIZ(UCRowStruct uCRowStruct, UCTable table) {
        Intrinsics.checkNotNullParameter(uCRowStruct, "<this>");
        Intrinsics.checkNotNullParameter(table, "table");
        switch (C379900EoD.LIZ[table.ordinal()]) {
            case 1:
                FriendIdlModel friend = uCRowStruct.getFriend();
                if (friend == null) {
                    return null;
                }
                C380470Ep8 c380470Ep8 = new C380470Ep8();
                C380450Ep6.LJI(friend, c380470Ep8);
                return c380470Ep8;
            case 2:
                FollowIdlModel follow = uCRowStruct.getFollow();
                if (follow == null) {
                    return null;
                }
                C380520EpD c380520EpD = new C380520EpD();
                C380510EpC.LJI(follow, c380520EpD);
                return c380520EpD;
            case 3:
                FamiliarIdlModel familiar = uCRowStruct.getFamiliar();
                if (familiar == null) {
                    return null;
                }
                C381450Eqi c381450Eqi = new C381450Eqi();
                C381520Eqp.LJII(familiar, c381450Eqi);
                return c381450Eqi;
            case 4:
                BasicUserIdlModel basicUser = uCRowStruct.getBasicUser();
                if (basicUser == null) {
                    return null;
                }
                C381400Eqd c381400Eqd = new C381400Eqd();
                C381540Eqr.LJI(basicUser, c381400Eqd);
                return c381400Eqd;
            case 5:
                ColorRingIdlModel colorRing = uCRowStruct.getColorRing();
                if (colorRing == null) {
                    return null;
                }
                C381460Eqj c381460Eqj = new C381460Eqj();
                C381490Eqm.LJI(colorRing, c381460Eqj);
                return c381460Eqj;
            case 6:
                CloseFriendIdlModel closeFriend = uCRowStruct.getCloseFriend();
                if (closeFriend == null) {
                    return null;
                }
                C381420Eqf c381420Eqf = new C381420Eqf();
                C381430Eqg.LJI(closeFriend, c381420Eqf);
                return c381420Eqf;
            default:
                return null;
        }
    }

    public static final List<AbstractC380560EpH> LIZIZ(UCGetResponse uCGetResponse, UCTable table) {
        Intrinsics.checkNotNullParameter(uCGetResponse, "<this>");
        Intrinsics.checkNotNullParameter(table, "table");
        switch (C379900EoD.LIZ[table.ordinal()]) {
            case 1:
                List<FriendIdlModel> friends = uCGetResponse.getFriends();
                if (friends != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(friends, 10));
                    for (FriendIdlModel friendIdlModel : friends) {
                        C380470Ep8 c380470Ep8 = new C380470Ep8();
                        C380450Ep6.LJI(friendIdlModel, c380470Ep8);
                        arrayList.add(c380470Ep8);
                    }
                    return arrayList;
                }
                return null;
            case 2:
                List<FollowIdlModel> follows = uCGetResponse.getFollows();
                if (follows != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(follows, 10));
                    for (FollowIdlModel followIdlModel : follows) {
                        C380520EpD c380520EpD = new C380520EpD();
                        C380510EpC.LJI(followIdlModel, c380520EpD);
                        arrayList2.add(c380520EpD);
                    }
                    return arrayList2;
                }
                return null;
            case 3:
                List<FamiliarIdlModel> familiars = uCGetResponse.getFamiliars();
                if (familiars != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(familiars, 10));
                    for (FamiliarIdlModel familiarIdlModel : familiars) {
                        C381450Eqi c381450Eqi = new C381450Eqi();
                        C381520Eqp.LJII(familiarIdlModel, c381450Eqi);
                        arrayList3.add(c381450Eqi);
                    }
                    return arrayList3;
                }
                return null;
            case 4:
                List<BasicUserIdlModel> basicUsers = uCGetResponse.getBasicUsers();
                if (basicUsers != null) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(basicUsers, 10));
                    for (BasicUserIdlModel basicUserIdlModel : basicUsers) {
                        C381400Eqd c381400Eqd = new C381400Eqd();
                        C381540Eqr.LJI(basicUserIdlModel, c381400Eqd);
                        arrayList4.add(c381400Eqd);
                    }
                    return arrayList4;
                }
                return null;
            case 5:
                List<ColorRingIdlModel> colorRings = uCGetResponse.getColorRings();
                if (colorRings != null) {
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(colorRings, 10));
                    for (ColorRingIdlModel colorRingIdlModel : colorRings) {
                        C381460Eqj c381460Eqj = new C381460Eqj();
                        C381490Eqm.LJI(colorRingIdlModel, c381460Eqj);
                        arrayList5.add(c381460Eqj);
                    }
                    return arrayList5;
                }
                return null;
            case 6:
                List<CloseFriendIdlModel> closeFriends = uCGetResponse.getCloseFriends();
                if (closeFriends != null) {
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(closeFriends, 10));
                    for (CloseFriendIdlModel closeFriendIdlModel : closeFriends) {
                        C381420Eqf c381420Eqf = new C381420Eqf();
                        C381430Eqg.LJI(closeFriendIdlModel, c381420Eqf);
                        arrayList6.add(c381420Eqf);
                    }
                    return arrayList6;
                }
                return null;
            default:
                return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
