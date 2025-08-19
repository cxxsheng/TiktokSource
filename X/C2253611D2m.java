package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.list.model.FamiliarRecommendUserListResponse;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253611D2m {
    @JvmStatic
    public static boolean LIZ(Context context) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C1220130hkO.LIZ(context);
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("FriendLikeUsersDialog")) != null && fragmentFindFragmentByTag.isAdded()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static void LIZIZ(Context context, Aweme aweme, String enterFrom, String previousPage, String str, String str2) {
        int awemeType;
        String aid;
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ;
        Long lValueOf;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Activity activityLIZ = C1220130hkO.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) activityLIZ).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FamiliarRecommendUsersDialog familiarRecommendUsersDialog = new FamiliarRecommendUsersDialog();
        familiarRecommendUsersDialog.setAweme(aweme);
        Bundle bundle = new Bundle();
        int i = 0;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        bundle.putInt("awemeType", awemeType);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("awemeAid", aid);
        bundle.putString("enterFrom", enterFrom);
        bundle.putString("enterMethod", str2);
        bundle.putString("previousPage", previousPage);
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
        if (aweme != null) {
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            FamiliarRecommendUserListResponse familiarRecommendUserListResponseLJFF = C2253591D2k.LJFF(aid2);
            if (familiarRecommendUserListResponseLJFF != null && (listLJJLIIIJLLLLLLLZ = familiarRecommendUserListResponseLJFF.LJJLIIIJLLLLLLLZ()) != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJJLIIIJLLLLLLLZ) {
                    RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) obj).user;
                    if (relationLabelUser != null) {
                        lValueOf2 = Long.valueOf(relationLabelUser.getUid());
                    } else {
                        lValueOf2 = null;
                    }
                    if (hashSet.add(lValueOf2)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        RelationLabelUser relationLabelUser2 = ((FriendRecommendLabelUserStruct) it.next()).user;
                        if (relationLabelUser2 != null) {
                            lValueOf = Long.valueOf(relationLabelUser2.getUid());
                        } else {
                            lValueOf = null;
                        }
                        if ((!Intrinsics.areEqual(String.valueOf(lValueOf), AccountProxyService.userService().getCurUserId())) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
            Integer numValueOf = Integer.valueOf(C2253641D2p.LIZIZ.LJJIJL(aweme) ? 1 : 0);
            if (numValueOf != null && numValueOf.intValue() == 1) {
                i++;
            }
        }
        bundle.putInt("usersCount", i);
        bundle.putString("tabName", str);
        familiarRecommendUsersDialog.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(familiarRecommendUsersDialog, "FriendLikeUsersDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
