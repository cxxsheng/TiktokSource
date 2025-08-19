package com.bytedance.android.livesdk.audiencereceiver.presenter;

import X.C07Y0;
import X.C1713006gX;
import X.C17GE;
import X.C2359291HGy;
import X.C2569409vN;
import X.C274780Aj3;
import X.C941030aUE;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AudiencePresenter {
    public final C07Y0 LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    public AudiencePresenter(C07Y0 c07y0) {
        this.LIZ = c07y0;
    }

    public final void LIZIZ(Room room) {
        if (room == null) {
            return;
        }
        this.LIZIZ.add(((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getAudienceGiftAuthInfo(room.getId(), room.getOwnerUserIdString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 157), 75), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 158), 75)));
    }

    public final void LIZ(final long j, final String audienceId, final String anchorId) {
        Intrinsics.checkNotNullParameter(audienceId, "audienceId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<C2569409vN>> observableSubscribeOn = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).addAudienceGiftReceiver(j, anchorId, audienceId).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        this.LIZIZ.add(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C941030aUE<C2569409vN>, Unit>() { // from class: com.bytedance.android.livesdk.audiencereceiver.presenter.AudiencePresenter$addAudienceReceiver$audienceDisposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C2569409vN> c941030aUE) {
                ArrayList arrayList;
                String str;
                C17GE multiAnchorServiceExternal;
                List<AnchorLinkUser> listLJII;
                String idString;
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                Collection<ILinkPlayerInfoBridge> onlineUserList;
                String idString2;
                IBaseUser user;
                C07Y0 c07y0 = this.this$0.LIZ;
                if (c07y0 != null) {
                    c07y0.LIZJ();
                }
                long j2 = j;
                String anchorId2 = anchorId;
                String addUserId = audienceId;
                Intrinsics.checkNotNullParameter(anchorId2, "anchorId");
                Intrinsics.checkNotNullParameter(addUserId, "addUserId");
                Pair[] pairArr = new Pair[6];
                pairArr[0] = TuplesKt.to("room_id", String.valueOf(j2));
                anchorId2.toString();
                pairArr[1] = TuplesKt.to("anchor_id", anchorId2);
                addUserId.toString();
                pairArr[2] = TuplesKt.to("add_user_id", addUserId);
                pairArr[3] = TuplesKt.to("add_source", "profile_card");
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                List mutableList = null;
                if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(onlineUserList, 10));
                    for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList) {
                        if (iLinkPlayerInfoBridge != null) {
                            user = iLinkPlayerInfoBridge.getUser();
                        } else {
                            user = null;
                        }
                        arrayList2.add(user);
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        IBaseUserBase iBaseUserBase = (IBaseUserBase) it.next();
                        if (iBaseUserBase != null) {
                            idString2 = iBaseUserBase.getIdString();
                        } else {
                            idString2 = null;
                        }
                        arrayList.add(idString2);
                    }
                } else {
                    arrayList = null;
                }
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null && (multiAnchorServiceExternal = iLinkServiceExternal.getMultiAnchorServiceExternal()) != null && (listLJII = multiAnchorServiceExternal.LJII()) != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
                    Iterator<T> it2 = listLJII.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((AnchorLinkUser) it2.next()).getUser());
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        User user2 = (User) it3.next();
                        if (user2 != null) {
                            idString = user2.getIdString();
                        } else {
                            idString = null;
                        }
                        arrayList4.add(idString);
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                }
                User userV2 = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().V2();
                if (userV2 != null && mutableList != null) {
                    mutableList.add(userV2.getIdString());
                }
                if (Intrinsics.areEqual(addUserId, anchorId2)) {
                    str = "2";
                } else if (mutableList != null && mutableList.contains(addUserId)) {
                    str = "3";
                } else if (arrayList != null && arrayList.contains(addUserId)) {
                    str = "4";
                } else {
                    str = ProfileManager.VERSION;
                }
                pairArr[4] = TuplesKt.to("user_type", str);
                pairArr[5] = TuplesKt.to("connection_type", ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlServiceExternal().getConnectionType());
                C2359291HGy.LIZLLL().sendLog("livesdk_shortcut_add_success", MapsKt__MapsKt.mapOf(pairArr), new C274780Aj3(), Room.class);
                return Unit.INSTANCE;
            }
        }, 75), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 156), 75)));
    }
}
