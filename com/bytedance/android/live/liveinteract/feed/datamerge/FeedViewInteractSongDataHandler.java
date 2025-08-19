package com.bytedance.android.live.liveinteract.feed.datamerge;

import X.C0CI6;
import X.C0Q85;
import X.C0Q89;
import X.C12M5;
import X.C1637570sbg;
import X.C307660Buz;
import X.C664610PvM;
import X.C945080aal;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.MicrophoneType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes8.dex */
public final class FeedViewInteractSongDataHandler extends C0Q89 {
    public static final /* synthetic */ int h = 0;
    public boolean b;
    public List<IUserMicrophoneItem> c;
    public CompositeDisposable d;
    public Integer e;
    public boolean f;
    public Boolean g;

    public FeedViewInteractSongDataHandler() {
        new ALambdaS899S0100000_15(this, 136);
    }

    @Override // X.C0Q8Q
    public final void LIZIZ() {
        this.b = true;
        this.d = new CompositeDisposable();
    }

    @Override // X.C0Q8Q
    public final void detach() {
        this.b = false;
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final void LJII(boolean z) {
        LJ().LJJLL(C664610PvM.LIZ(LJ().LJJLIIJ(), false, null, z, 3));
    }

    @Override // X.C0Q89, X.C0Q8Q
    public final C0Q85 LIZJ(List<C0CI6> oldMergeDataList) {
        String idString;
        Integer numValueOf;
        List list;
        boolean z;
        IMicrophoneItem iMicrophoneItem;
        IMicrophoneItem iMicrophoneItem2;
        IMicrophoneItem iMicrophoneItem3;
        IMicrophoneItem iMicrophoneItem4;
        String idString2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            HashMap map = new HashMap(c0ci62.LIZLLL);
            IBaseUser user = c0ci62.LIZ.getUser();
            if (user == null || (idString = user.getIdString()) == null) {
                idString = "";
            }
            Integer num = this.e;
            if (num != null) {
                map.put("EXT_KEY_UPDATE_FEED_VIEW_INTERACT_SONG_SUB_UI_LAYOUT", Integer.valueOf(num.intValue()));
            }
            List<IUserMicrophoneItem> list2 = this.c;
            if (list2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    IBaseUser orderUser = ((IUserMicrophoneItem) obj).getOrderUser();
                    if (orderUser != null) {
                        idString2 = orderUser.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, idString)) {
                        arrayList2.add(obj);
                    }
                }
                IUserMicrophoneItem iUserMicrophoneItem = (IUserMicrophoneItem) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
                if (iUserMicrophoneItem != null) {
                    List<IMicrophoneItem> microphoneList = iUserMicrophoneItem.getMicrophoneList();
                    if (microphoneList != null && microphoneList.size() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        List<IMicrophoneItem> microphoneList2 = iUserMicrophoneItem.getMicrophoneList();
                        if (microphoneList2 != null && (iMicrophoneItem4 = microphoneList2.get(0)) != null) {
                            map.put("EXT_KEY_UPDATE_FEED_VIEW_INTERACT_SONG_UPDATE", iMicrophoneItem4);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("用户");
                            sb.append(idString);
                            sb.append(" 话筒类型-> ");
                            sb.append(iMicrophoneItem4.getMicrophoneType());
                            sb.append(", 数目 ：");
                            sb.append(iMicrophoneItem4.getMicroPhoneNum());
                            ALogger.i("FeedViewInteractSongDataHandler", StringBuilderCache.release(sb));
                        }
                    } else {
                        List<IMicrophoneItem> microphoneList3 = iUserMicrophoneItem.getMicrophoneList();
                        if (microphoneList3 != null && (iMicrophoneItem2 = microphoneList3.get(0)) != null && iMicrophoneItem2.getMicrophoneType() == MicrophoneType.Golden.ordinal()) {
                            List<IMicrophoneItem> microphoneList4 = iUserMicrophoneItem.getMicrophoneList();
                            if (microphoneList4 != null && (iMicrophoneItem3 = microphoneList4.get(0)) != null) {
                                map.put("EXT_KEY_UPDATE_FEED_VIEW_INTERACT_SONG_UPDATE", iMicrophoneItem3);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("用户");
                                sb2.append(idString);
                                sb2.append(" 话筒类型-> ");
                                sb2.append(iMicrophoneItem3.getMicrophoneType());
                                sb2.append(", 数目 ：");
                                sb2.append(iMicrophoneItem3.getMicroPhoneNum());
                                ALogger.i("FeedViewInteractSongDataHandler", StringBuilderCache.release(sb2));
                            }
                        } else {
                            List<IMicrophoneItem> microphoneList5 = iUserMicrophoneItem.getMicrophoneList();
                            if (microphoneList5 != null && (iMicrophoneItem = microphoneList5.get(1)) != null) {
                                map.put("EXT_KEY_UPDATE_FEED_VIEW_INTERACT_SONG_UPDATE", iMicrophoneItem);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("用户");
                                sb3.append(idString);
                                sb3.append(" 话筒类型-> ");
                                sb3.append(iMicrophoneItem.getMicrophoneType());
                                sb3.append(", 数目 ：");
                                sb3.append(iMicrophoneItem.getMicroPhoneNum());
                                ALogger.i("FeedViewInteractSongDataHandler", StringBuilderCache.release(sb3));
                            }
                        }
                    }
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("micInfo = ");
            sb4.append((Object) null);
            sb4.append(", currentUserId == micInfo?.userId = ");
            sb4.append(Intrinsics.areEqual(idString, (Object) null));
            sb4.append(" micInfo?.action: ");
            sb4.append((Object) null);
            sb4.append("  update list size: ");
            Object obj2 = map.get("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO_LIST");
            if (TypeIntrinsics.isMutableList(obj2) && (list = (List) obj2) != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb4.append(numValueOf);
            ALogger.d("FeedViewInteractSongDataHandler", StringBuilderCache.release(sb4));
            String idString3 = null;
            map.put("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO", null);
            if (map.get("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO_LIST") == null) {
                map.put("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO_LIST", new ArrayList());
            }
            C0CI6 c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
            IBaseUser user2 = c0ci6LIZ.LIZ.getUser();
            if (user2 != null) {
                idString3 = user2.getIdString();
            }
            if (Intrinsics.areEqual(idString3, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C0Q85(true, arrayList, c0ci6);
    }

    public final void LJI(int i, IRoom room) {
        CompositeDisposable compositeDisposable;
        Intrinsics.checkNotNullParameter(room, "room");
        Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = ((LinkApi) LiveClient.get().getService(LinkApi.class)).fetchPlayModeInfo(room.getId(), true);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS119S0101000_15(this, i, 5), 69), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(48), 69));
        if (disposableSubscribe != null && (compositeDisposable = this.d) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }
}
