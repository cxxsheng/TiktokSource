package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0y9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851030y9y extends C1851100yA5 {
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserActiveStatusChangeEvent(C0USB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != UserActiveStatusManager.LJIL()) {
            return;
        }
        this.LIZ.handleAction(2, null);
        this.LIZ.refresh(true, "onUserActiveStatusChangeEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1851030y9y(InterfaceC1851070yA2 iListHandler, Context context) {
        super(iListHandler);
        Intrinsics.checkNotNullParameter(iListHandler, "iListHandler");
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C504990JkU.LIZ((FragmentActivity) context);
        }
        EventBusWrapper.register(this);
    }

    public final void LIZIZ(RecommendUserResponse recommendUserResponse, List<RecommendFriendsInfo> list) {
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) it.next();
            String strLJIIL = recommendFriendsInfo.LJIIL();
            if (strLJIIL != null && strLJIIL.length() != 0) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZIZ = strLJIIL;
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "UserActiveStatusController-sortAndUpdate";
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                if (iMUserLJJIFFI == null || iMUserLJJIFFI.getFollowStatus() != 2) {
                    linkedHashSet.add(strLJIIL);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("local user invalid: secUid = ");
                    sb.append(strLJIIL);
                    sb.append(", logId = ");
                    sb.append(recommendFriendsInfo.v);
                    sb.append(", activeTime = ");
                    sb.append(recommendFriendsInfo.LJ());
                    sb.append("currentTime = ");
                    sb.append(System.currentTimeMillis());
                    sb.append(", followStatus = ");
                    if (iMUserLJJIFFI != null) {
                        numValueOf = Integer.valueOf(iMUserLJJIFFI.getFollowStatus());
                    }
                    sb.append(numValueOf);
                    IMLog.i(StringBuilderCache.release(sb));
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LJ = "UserActiveStatusController-fetchUsersSync";
            c0ff82.LIZIZ(UserRequestParam.Scene.NET);
            List<String> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(linkedHashSet);
            UserRequestParam userRequestParam2 = c0ff82.LIZ;
            userRequestParam2.LIZLLL = listFilterNotNull;
            IMUserRepository.LJIILLIIL(userRequestParam2, new Function1<List<? extends IMUser>, Unit>() { // from class: com.ss.android.ugc.aweme.message2.onlinelist.controller.UserActiveStatusController$fetchUsersSync$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMUser> list2) {
                    List<? extends IMUser> it2 = list2;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchUserSync: secUids = ");
                    this.this$0.getClass();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it2, 10));
                    for (IMUser iMUser : it2) {
                        String secUid = iMUser.getSecUid();
                        if (secUid == null) {
                            secUid = "";
                        }
                        arrayList.add(new Pair(secUid, Integer.valueOf(iMUser.getFollowStatus())));
                    }
                    sb2.append(arrayList.toString());
                    sb2.append(", currentTime = ");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(", requestIds = ");
                    sb2.append(linkedHashSet);
                    IMLog.i(StringBuilderCache.release(sb2));
                    return Unit.INSTANCE;
                }
            });
        }
        RecommendFriendsInfo recommendFriendsInfo2 = (RecommendFriendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (recommendFriendsInfo2 != null && recommendFriendsInfo2.f10812t) {
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo3 = (RecommendFriendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (recommendFriendsInfo3 != null && recommendFriendsInfo3.u) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (RecommendFriendsInfo recommendFriendsInfo4 : list) {
            if (recommendUserResponse != null && (serverTimeExtra = recommendUserResponse.extra) != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            recommendFriendsInfo4.v = str;
            if (recommendFriendsInfo4.LJIJJLI()) {
                String strLJII = recommendFriendsInfo4.LJII();
                GroupActiveInfo groupActiveInfoLJIIIZ = recommendFriendsInfo4.LJIIIZ();
                if (strLJII != null && groupActiveInfoLJIIIZ != null) {
                    linkedHashMap2.put(strLJII, groupActiveInfoLJIIIZ);
                }
            } else {
                String strLJIIL2 = recommendFriendsInfo4.LJIIL();
                if (strLJIIL2 != null) {
                    recommendFriendsInfo4.LJJII(recommendFriendsInfo4.LJ() * 1000);
                    recommendFriendsInfo4.x = ((Boolean) UserActiveStatusManager.LJJII(recommendFriendsInfo4.LJ()).getFirst()).booleanValue();
                    linkedHashMap.put(strLJIIL2, new C1853550yE2(recommendFriendsInfo4.LJ(), jCurrentTimeMillis));
                }
            }
        }
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJJIIZ(linkedHashMap, linkedHashMap2, UserActiveFetchScene.SESSION_HEARTBEAT);
    }
}
