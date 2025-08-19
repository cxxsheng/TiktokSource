package X;

import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.list.model.FamiliarRecommendUserListResponse;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253591D2k implements IAccountService.ILoginOrLogoutListener {
    public static final ConcurrentHashMap<String, FamiliarRecommendUserListResponse> a;
    public static final ConcurrentHashMap<String, C1D3A> b;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "FamiliarRecommendUsersManager";
    }

    static {
        AccountService.LIZLLL().addLoginOrLogoutListener(new C2253591D2k());
        a = new ConcurrentHashMap<>();
        b = new ConcurrentHashMap<>();
    }

    public static void LIZ(String str) {
        ConcurrentHashMap<String, C1D3A> concurrentHashMap = b;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new C1D3A());
        }
    }

    public static boolean LIZIZ(RelationLabelUser relationLabelUser) {
        String secUid;
        if (relationLabelUser == null || relationLabelUser.getUid() == 0 || (secUid = relationLabelUser.getSecUid()) == null || secUid.length() == 0) {
            return false;
        }
        C1D3A c1d3a = b.get(String.valueOf(relationLabelUser.getUid()));
        if (c1d3a == null) {
            return true;
        }
        if (!c1d3a.LIZ || !c1d3a.LIZIZ || !c1d3a.LIZJ) {
            return false;
        }
        return true;
    }

    public static FamiliarRecommendUserListResponse LJFF(String aid) {
        int size;
        int size2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(aid, "aid");
        FamiliarRecommendUserListResponse familiarRecommendUserListResponse = a.get(aid);
        List<FriendRecommendLabelUserStruct> mutableList = null;
        if (familiarRecommendUserListResponse == null) {
            return null;
        }
        FamiliarRecommendUserListResponse familiarRecommendUserListResponse2 = new FamiliarRecommendUserListResponse();
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ = familiarRecommendUserListResponse.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJLIIIJLLLLLLLZ) {
                if (LIZIZ(((FriendRecommendLabelUserStruct) obj).user)) {
                    arrayList.add(obj);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        familiarRecommendUserListResponse2.LJJLJLI(mutableList);
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ2 = familiarRecommendUserListResponse.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ2 != null) {
            size = listLJJLIIIJLLLLLLLZ2.size();
        } else {
            size = 0;
        }
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ3 = familiarRecommendUserListResponse2.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ3 != null) {
            size2 = listLJJLIIIJLLLLLLLZ3.size();
        } else {
            size2 = 0;
        }
        int i = size - size2;
        Integer numLJJLIIIJLJLI = familiarRecommendUserListResponse.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI != null) {
            iIntValue = numLJJLIIIJLJLI.intValue();
        } else {
            iIntValue = 0;
        }
        familiarRecommendUserListResponse2.LJJLIIJ(Integer.valueOf(Math.max(0, iIntValue - i)));
        familiarRecommendUserListResponse2.f = Boolean.TRUE;
        return familiarRecommendUserListResponse2;
    }

    public static void LJ(Aweme aweme, String str) {
        Integer numValueOf;
        RelationLabelExtra extra;
        List<FriendRecommendLabelUserStruct> list;
        if (str == null) {
            return;
        }
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJI(aweme)) {
            if (aweme == null || aweme.friendRecommendInfo == null) {
                return;
            }
        } else if (aweme == null || aweme.getRelationLabel() == null) {
            return;
        }
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = a;
        if (concurrentHashMap.get(str) != null) {
            return;
        }
        FamiliarRecommendUserListResponse familiarRecommendUserListResponse = new FamiliarRecommendUserListResponse();
        int count = 0;
        if (FRPostscriptUtils.LJI(aweme)) {
            FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
            if (friendRecommendInfoStruct != null && (list = friendRecommendInfoStruct.labelUserList) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (LIZIZ(((FriendRecommendLabelUserStruct) obj).user)) {
                        arrayList.add(obj);
                    }
                }
                count = arrayList.size();
            }
            numValueOf = Integer.valueOf(count);
        } else {
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel != null && (extra = relationLabel.getExtra()) != null) {
                count = extra.getCount();
            }
            numValueOf = Integer.valueOf(count);
        }
        familiarRecommendUserListResponse.LJJLIIJ(numValueOf);
        Set<String> set2 = FRPostscriptUtils.LIZ;
        familiarRecommendUserListResponse.LJJLJLI(CollectionsKt___CollectionsKt.toMutableList((Collection) FRPostscriptUtils.LJ(aweme, true)));
        familiarRecommendUserListResponse.LJJLJ(str);
        familiarRecommendUserListResponse.f = Boolean.FALSE;
        concurrentHashMap.put(str, familiarRecommendUserListResponse);
    }

    public static void LIZLLL(Aweme aweme, String uid, boolean z) {
        String aid;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (aweme != null && (aid = aweme.getAid()) != null) {
            EventBusWrapper.post(new C1023840cdn(uid, z, aid));
        }
    }

    public static void LIZJ(String uid, String str, String str2) {
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ;
        Object string;
        RelationLabelUser relationLabelUser;
        Intrinsics.checkNotNullParameter(uid, "uid");
        FamiliarRecommendUserListResponse familiarRecommendUserListResponse = a.get(str);
        if (familiarRecommendUserListResponse != null && (listLJJLIIIJLLLLLLLZ = familiarRecommendUserListResponse.LJJLIIIJLLLLLLLZ()) != null) {
            Iterator<T> it = listLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                string = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                RelationLabelUser relationLabelUser2 = ((FriendRecommendLabelUserStruct) next).user;
                if (relationLabelUser2 != null) {
                    string = Long.valueOf(relationLabelUser2.getUid()).toString();
                }
                if (Intrinsics.areEqual(string, uid)) {
                    string = next;
                    break;
                }
            }
            FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = (FriendRecommendLabelUserStruct) string;
            if (friendRecommendLabelUserStruct != null && (relationLabelUser = friendRecommendLabelUserStruct.user) != null) {
                relationLabelUser.setRemarkName(str2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (!z) {
            return;
        }
        if (i != 1 && i != 2) {
            return;
        }
        a.clear();
        b.clear();
    }
}
