package X;

import Y.AConsumerS97S0100000_9;
import Y.AObjectS135S0000000_44;
import Y.ARunnableS153S0000000_23;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFmpThreadSwitchOptExperiment;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFmpVideoPreloadSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedRxApi;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyLifeCardExpType;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyLifeExp;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.present.experiment.NearbyLiveAdAddAuthorSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ad.AdNearbyCardStruct;
import com.ss.android.ugc.aweme.feed.model.ad.NearbyRawAdData;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPoiThemeRankCardData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.monitor.PreviewScene;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.api.FeedRefreshEndException;
import com.ss.android.ugc.aweme.poi.model.NearbyPoiLynxCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.poi.model.PoiOpCardStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.ChallengeCardStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008340cEn extends AbstractC1023460cdB<Aweme, FeedItemList> implements Cloneable {
    public static boolean r = true;
    public static boolean s = true;
    public int a;
    public int b;
    public boolean c;
    public FeedItemList d;
    public int e;
    public List<PoiOpCardStruct> f;
    public List<NearbyPoiLynxCardStruct> g;
    public List<String> h;
    public int i;
    public String k;
    public boolean l;
    public Disposable q;
    public int j = -1;

    /* renamed from: m, reason: collision with root package name */
    public final C999780c0z f2787m = new C999780c0z();
    public boolean n = true;
    public int o = 0;
    public boolean p = false;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((FeedItemList) t2).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean needInterceptHandleData() {
        AutoRefreshType type = AutoRefreshType.TAB_NEARBY;
        Intrinsics.checkNotNullParameter(type, "type");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJ() {
        if (CollectionUtils.isEmpty(this.f)) {
            return;
        }
        Iterator<PoiOpCardStruct> it = this.f.iterator();
        while (it.hasNext()) {
            PoiOpCardStruct next = it.next();
            if (next.getLocationIndex() <= ((FeedItemList) this.mData).size()) {
                Aweme aweme = new Aweme();
                aweme.setAid("");
                aweme.setAwemeType(3002);
                aweme.setPoiOpCardStruct(next);
                if (((FeedItemList) this.mData).getItems() != null) {
                    ((FeedItemList) this.mData).getItems().add((int) next.getLocationIndex(), aweme);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJII() {
        if (!Boolean.TRUE.equals(AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(19)))) {
            return;
        }
        T t2 = this.mData;
        if (!(t2 instanceof NearbyFeedItemList)) {
            return;
        }
        List<NearbyPoiLynxCardStruct> poiLynxCard = ((NearbyFeedItemList) t2).getPoiLynxCard();
        this.g = poiLynxCard;
        if (CollectionUtils.isEmpty(poiLynxCard)) {
            return;
        }
        Iterator<NearbyPoiLynxCardStruct> it = this.g.iterator();
        while (it.hasNext()) {
            NearbyPoiLynxCardStruct next = it.next();
            if (next != null && next.getLocationIndex() <= ((FeedItemList) this.mData).size()) {
                Aweme aweme = new Aweme();
                aweme.setAid("");
                aweme.setAwemeType(105);
                PoiLynxStruct lynxData = next.getLynxData();
                if (lynxData != null) {
                    lynxData.setCardType(next.getCardType());
                }
                PoiBizStruct poiBizStruct = new PoiBizStruct();
                poiBizStruct.setPoiLynxStruct(lynxData);
                aweme.setPoiBizStruct(poiBizStruct);
                if (((FeedItemList) this.mData).getItems() != null) {
                    ((FeedItemList) this.mData).getItems().add((int) next.getLocationIndex(), aweme);
                }
                it.remove();
            }
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        T t2 = this.mData;
        if (t2 != 0) {
            ((FeedItemList) t2).setItems(list);
        }
    }

    public C1008340cEn(int i) {
        this.mCount = i;
    }

    public static void LJJIIZ(Aweme aweme) {
        boolean z;
        if (NearbyFmpVideoPreloadSetting.LIZ && ((Number) NearbyFmpVideoPreloadSetting.LIZIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        NearbyFmpVideoPreloadSetting.LIZ = false;
        if (z) {
            C13S7.LJIIJ(((Number) NearbyFmpVideoPreloadSetting.LIZIZ.getValue()).intValue(), aweme);
        }
    }

    public final void LJJIJL(FeedItemList feedItemList) {
        FeedItemList feedItemList2 = this.d;
        if (feedItemList2 != null && feedItemList2.getItems() != null && feedItemList != null && feedItemList.getItems() != null && feedItemList.isForceAppend()) {
            this.d.setNetworkInfoKey(feedItemList.getNetworkInfoKey());
            this.d.getItems().addAll(feedItemList.getItems());
        } else {
            this.d = feedItemList;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... objArr) {
        long j;
        C1004280c8F c1004280c8F = (C1004280c8F) objArr[1];
        this.a = c1004280c8F.LIZIZ;
        this.b = c1004280c8F.LIZJ;
        if (CollectionUtils.isEmpty(getItems())) {
            j = 0;
        } else {
            j = -1;
        }
        LJIJJ(j, ((FeedItemList) this.mData).getMinCursor(), this.mCount, c1004280c8F);
        EventBusWrapper.post(new C1008430cEw());
    }

    public final ArrayList<Aweme> LJIILIIL(ArrayList<Aweme> arrayList) {
        HashSet hashSet = new HashSet();
        Iterator<Aweme> it = arrayList.iterator();
        while (it.hasNext()) {
            String aid = it.next().getAid();
            if (aid != null) {
                hashSet.add(aid);
            }
        }
        ArrayList<Aweme> arrayList2 = new ArrayList<>();
        Iterator<Aweme> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Aweme next = it2.next();
            String aid2 = next.getAid();
            if (aid2 != null && hashSet.remove(aid2)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJI(List<ChallengeCardStruct> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        Iterator<ChallengeCardStruct> it = list.iterator();
        while (it.hasNext()) {
            ChallengeCardStruct next = it.next();
            Long l = next.locationIndex;
            if (l != null && l.longValue() <= ((FeedItemList) this.mData).size()) {
                Aweme aweme = new Aweme();
                aweme.setAid("");
                aweme.setChallengeCardStruct(next);
                if (((FeedItemList) this.mData).getItems() != null) {
                    ((FeedItemList) this.mData).getItems().add(next.locationIndex.intValue(), aweme);
                }
                it.remove();
            }
        }
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj = message.obj;
        if (obj instanceof Exception) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed((Exception) message.obj);
                }
            }
            resetLoadingStatus(message);
            return;
        }
        needInterceptHandleData();
        handleData((FeedItemList) message.obj);
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            Iterator<InterfaceC410620Fwf> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().onSuccess();
            }
        }
        resetLoadingStatus(message);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        ArrayList arrayList;
        C1004280c8F c1004280c8F = (C1004280c8F) objArr[1];
        this.a = c1004280c8F.LIZIZ;
        this.b = c1004280c8F.LIZJ;
        String str = c1004280c8F.LJII;
        if (TextUtils.isEmpty(str)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)));
        }
        this.h = arrayList;
        if (arrayList != null && arrayList.size() > 0) {
            this.j = c1004280c8F.LJIIIIZZ;
            if (C1003150c6Q.LIZ) {
                LJIL(0L, 0L, this.mCount, (String) ((ArrayList) this.h).get(0), this.j, c1004280c8F);
            } else {
                LJIIZILJ(0L, 0L, this.mCount, (String) ((ArrayList) this.h).get(0), this.j, c1004280c8F);
            }
        } else {
            this.h = null;
            this.i = 0;
            LJIJJ(0L, 0L, this.mCount, c1004280c8F);
        }
        EventBusWrapper.post(new C1008430cEw());
    }

    @Override // X.AbstractC1023460cdB
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final boolean deleteItem(Aweme aweme) {
        List<Aweme> items = getItems();
        if (aweme != null && aweme.getAid() != null && items != null && !items.isEmpty()) {
            String aid = aweme.getAid();
            Iterator<Aweme> it = items.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Aweme next = it.next();
                    if (next != null && aid.equals(next.getAid())) {
                        it.remove();
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete aweme : ");
            sb.append(aid);
            sb.append(", index is ");
            sb.append(i);
            CrashlyticsWrapper.log(6, "DeleteAweme", StringBuilderCache.release(sb));
            if (i >= 0) {
                if (CollectionUtils.isEmpty(this.mNotifyListeners)) {
                    return true;
                }
                for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                    if (interfaceC410620Fwf instanceof InterfaceC1023640cdT) {
                        ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemDeletedNew(i, aid);
                    }
                }
                return true;
            }
            return false;
        }
        CrashlyticsWrapper.log(6, "DeleteAweme", "aweme is null or items is null, delete failed");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        ArrayList arrayList;
        C1004280c8F c1004280c8F = (C1004280c8F) objArr[1];
        this.a = c1004280c8F.LIZIZ;
        this.b = c1004280c8F.LIZJ;
        String str = c1004280c8F.LJII;
        if (TextUtils.isEmpty(str)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)));
        }
        this.h = arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreList call,type:");
        sb.append(this.a);
        sb.append(",pullType:");
        sb.append(this.b);
        CrashlyticsWrapper.log(4, "NearbyFeedModel", StringBuilderCache.release(sb));
        List<String> list = this.h;
        long maxCursor = 0;
        if (list != null && ((ArrayList) list).size() > this.i && this.j != -1) {
            if (C1003150c6Q.LIZ) {
                if (!CollectionUtils.isEmpty(getItems())) {
                    maxCursor = ((FeedItemList) this.mData).getMaxCursor();
                }
                LJIL(maxCursor, -1L, this.mCount, (String) ((ArrayList) this.h).get(this.i), this.j, c1004280c8F);
                return;
            }
            if (!CollectionUtils.isEmpty(getItems())) {
                maxCursor = ((FeedItemList) this.mData).getMaxCursor();
            }
            LJIIZILJ(maxCursor, -1L, this.mCount, (String) ((ArrayList) this.h).get(this.i), this.j, c1004280c8F);
            return;
        }
        if (!CollectionUtils.isEmpty(getItems())) {
            maxCursor = ((FeedItemList) this.mData).getMaxCursor();
        }
        LJIJJ(maxCursor, -1L, this.mCount, c1004280c8F);
    }

    public static void LJJIIZI(FeedItemList feedItemList) {
        RoomFeedCellStruct roomFeedCellStruct;
        User user;
        User user2;
        User user3;
        String uid;
        String secUid;
        String nickname;
        String shortId;
        String uniqueId;
        String signature;
        UrlModel avatarThumb;
        UrlModel avatarLarger;
        UrlModel avatarMedium;
        if (((Boolean) NearbyLiveAdAddAuthorSettings.LIZ.getValue()).booleanValue() && feedItemList != null && feedItemList.size() > 0 && feedItemList.getItems() != null) {
            List<Aweme> items = feedItemList.getItems();
            Intrinsics.checkNotNull(items);
            for (Aweme aweme : items) {
                if (aweme != null && aweme.isAd() && aweme.isLive() && (roomFeedCellStruct = aweme.getRoomFeedCellStruct()) != null) {
                    LiveRoomStruct newLiveRoomData = roomFeedCellStruct.getNewLiveRoomData();
                    Integer numValueOf = null;
                    if (newLiveRoomData != null) {
                        user = newLiveRoomData.owner;
                    } else {
                        user = null;
                    }
                    Intrinsics.checkNotNull(user);
                    if (!TextUtils.isEmpty(user.getUid())) {
                        if (newLiveRoomData != null) {
                            user2 = newLiveRoomData.owner;
                        } else {
                            user2 = null;
                        }
                        Intrinsics.checkNotNull(user2);
                        if (!TextUtils.isEmpty(user2.getSecUid())) {
                            if (newLiveRoomData != null) {
                                user3 = newLiveRoomData.owner;
                            } else {
                                user3 = null;
                            }
                            User user4 = new User();
                            if (user3 != null) {
                                uid = user3.getUid();
                            } else {
                                uid = null;
                            }
                            user4.setUid(uid);
                            if (user3 != null) {
                                secUid = user3.getSecUid();
                            } else {
                                secUid = null;
                            }
                            user4.setSecUid(secUid);
                            if (user3 != null) {
                                nickname = user3.getNickname();
                            } else {
                                nickname = null;
                            }
                            user4.setNickname(nickname);
                            if (user3 != null) {
                                shortId = user3.getShortId();
                            } else {
                                shortId = null;
                            }
                            user4.setShortId(shortId);
                            if (user3 != null) {
                                uniqueId = user3.getUniqueId();
                            } else {
                                uniqueId = null;
                            }
                            user4.setUniqueId(uniqueId);
                            if (user3 != null) {
                                signature = user3.getSignature();
                            } else {
                                signature = null;
                            }
                            user4.setSignature(signature);
                            if (user3 != null) {
                                avatarThumb = user3.getAvatarThumb();
                            } else {
                                avatarThumb = null;
                            }
                            user4.setAvatarThumb(avatarThumb);
                            if (user3 != null) {
                                avatarLarger = user3.getAvatarLarger();
                            } else {
                                avatarLarger = null;
                            }
                            user4.setAvatarLarger(avatarLarger);
                            if (user3 != null) {
                                avatarMedium = user3.getAvatarMedium();
                            } else {
                                avatarMedium = null;
                            }
                            user4.setAvatarMedium(avatarMedium);
                            if (user3 != null) {
                                numValueOf = Integer.valueOf(user3.getFollowStatus());
                            }
                            user4.setFollowStatus(C0G0D.LJI(numValueOf));
                            RoomFeedCellStruct roomFeedCellStruct2 = aweme.getRoomFeedCellStruct();
                            if (roomFeedCellStruct2 != null) {
                                roomFeedCellStruct2.room = newLiveRoomData;
                            }
                            aweme.setRoomFeedCellStruct(roomFeedCellStruct2);
                            aweme.setAuthor(user4);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final void handleData(FeedItemList feedItemList) {
        long jCurrentTimeMillis;
        boolean z;
        NearbyLifeExp mNearbyLifeExp;
        List<NearbyLifeCardStruct> lifeCardList;
        String cardJson;
        Object objCreateFailure;
        int expType;
        List<NearbyLifeCardStruct> lifeCardList2;
        AdNearbyCardStruct adNearbyCardStruct;
        if (C1004140c81.LIZLLL != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        C1004140c81.LJ = jCurrentTimeMillis;
        List<String> list = this.h;
        if (list != null && ((ArrayList) list).size() > 0) {
            ((ArrayList) this.h).remove(0);
        }
        if (feedItemList != 0 && !CollectionUtils.isEmpty(feedItemList.getItems())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (feedItemList != 0 && feedItemList.getItems() != null) {
            this.o = feedItemList.getItems().size();
        }
        try {
            if ((feedItemList instanceof NearbyFeedItemList) && !TextUtils.isEmpty(((NearbyFeedItemList) feedItemList).getMobData())) {
                C01HA c01ha = (C01HA) GsonUtil.fromJson(((NearbyFeedItemList) feedItemList).getMobData(), C01HA.class);
                NewNearbyUndertakeManager newNearbyUndertakeManager = NewNearbyUndertakeManager.getInstance(NearbyPageType.TAB_NEARBY);
                if (newNearbyUndertakeManager != null) {
                    newNearbyUndertakeManager.tryInsertLandingVideos(c01ha);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.pre6.nea2", "han1dfound", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJJIJL(feedItemList);
        Object obj = null;
        if (!this.mIsNewDataEmpty) {
            if (this.c && this.mListQueryType == 2 && feedItemList.isRefreshClear() && !isDataEmpty()) {
                ((FeedItemList) this.mData).getItems().clear();
            }
            if (!C01VC.LIZIZ() && (feedItemList instanceof NearbyFeedItemList) && (adNearbyCardStruct = ((NearbyFeedItemList) feedItemList).getAdNearbyCardStruct()) != null) {
                adNearbyCardStruct.setNearbyRawAdData((NearbyRawAdData) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), adNearbyCardStruct.getStringRawAdData(), NearbyRawAdData.class));
                Aweme aweme = new Aweme();
                aweme.setAid("");
                aweme.setAdNearbyCardStruct(adNearbyCardStruct);
                if (feedItemList.getItems() != null) {
                    if (adNearbyCardStruct.getLocationIndex() <= feedItemList.getItems().size()) {
                        feedItemList.getItems().add((int) adNearbyCardStruct.getLocationIndex(), aweme);
                    } else {
                        feedItemList.getItems().add(aweme);
                    }
                }
            }
            LiveOuterService.LLLLLLIL().LLIILZL();
            if (!C2329561G0p.LIZ.hasPluginInstalled()) {
                Iterator<Aweme> it = feedItemList.getItems().iterator();
                while (it.hasNext()) {
                    Aweme next = it.next();
                    if (next != null && (next.isLive() || next.isVS())) {
                        LiveOuterService.LLLLLLIL().LJJIII();
                        C904940ZVh c904940ZVh = C904940ZVh.LIZ;
                        LiveOuterService.LLLLLLIL().LJJIII();
                        c904940ZVh.LIZLLL(PreviewScene.NEARBY_FEED, "plugin_not_installed", null);
                        it.remove();
                    }
                }
            }
            if (this.mListQueryType != 1) {
                Iterator<Aweme> it2 = feedItemList.getItems().iterator();
                ArrayList arrayList = new ArrayList();
                while (it2.hasNext()) {
                    Aweme next2 = it2.next();
                    if (!TextUtils.equals(next2.getAid(), "") && !isDataEmpty() && C21629519e6.LJIIL(next2, ((FeedItemList) this.mData).getItems()) >= 0) {
                        it2.remove();
                        arrayList.add(next2.getAid());
                    }
                }
            }
            if (feedItemList.getExtra() != null && feedItemList.getExtra().LIZ() != null && !feedItemList.getExtra().LIZ().isEmpty()) {
                for (String str : feedItemList.getExtra().LIZ()) {
                    T t2 = this.mData;
                    if (t2 != 0 && ((FeedItemList) t2).getItems() != null && !((FeedItemList) this.mData).getItems().isEmpty()) {
                        Iterator<Aweme> it3 = ((FeedItemList) this.mData).getItems().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Aweme next3 = it3.next();
                                if (!TextUtils.isEmpty(next3.getAid()) && next3.getAid().equals(str)) {
                                    it3.remove();
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            int i = this.mListQueryType;
            if (i != 1) {
                if (i != 2) {
                    if (i == 4) {
                        LJJIIZI(feedItemList);
                        LJJIJIIJIL(feedItemList, this.mListQueryType);
                        LJJI(feedItemList.challengeCardStructList);
                        if (!C01VC.LIZIZ()) {
                            LJJIIJ();
                            LJJII();
                        }
                        T t3 = this.mData;
                        if (t3 == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("data error:");
                            sb.append(Log.getStackTraceString(new Throwable()));
                            CrashlyticsWrapper.log(6, "NearbyFeedModel", StringBuilderCache.release(sb));
                            this.mData = feedItemList;
                        } else {
                            ((FeedItemList) t3).getItems().addAll(feedItemList.getItems());
                            FeedItemList feedItemList2 = (FeedItemList) this.mData;
                            feedItemList2.setHasMore(feedItemList2.getHasMore() & feedItemList.getHasMore());
                        }
                    }
                } else {
                    feedItemList.getItems().addAll(getItems());
                    ((FeedItemList) this.mData).setItems(feedItemList.getItems());
                }
            } else {
                this.mData = feedItemList;
                if (feedItemList instanceof NearbyFeedItemList) {
                    C999780c0z c999780c0z = this.f2787m;
                    c999780c0z.getClass();
                    NearbyLifeExp mNearbyLifeExp2 = ((NearbyFeedItemList) feedItemList).getMNearbyLifeExp();
                    c999780c0z.LIZ.clear();
                    if (mNearbyLifeExp2 != null) {
                        expType = mNearbyLifeExp2.getExpType();
                    } else {
                        expType = 0;
                    }
                    c999780c0z.LIZIZ = expType;
                    if (mNearbyLifeExp2 != null && (lifeCardList2 = mNearbyLifeExp2.getLifeCardList()) != null) {
                        for (NearbyLifeCardStruct nearbyLifeCardStruct : lifeCardList2) {
                            HashMap<String, NearbyLifeCardStruct> map = c999780c0z.LIZ;
                            String relatedId = nearbyLifeCardStruct.getRelatedId();
                            if (relatedId == null) {
                                relatedId = "";
                            }
                            map.put(relatedId, nearbyLifeCardStruct);
                        }
                    }
                }
                LJJIIZI(feedItemList);
                LJJIJIIJIL(feedItemList, this.mListQueryType);
                if (this.n && this.f2787m.LIZIZ == NearbyLifeCardExpType.LIFECARD_EXP_FORCE_INSERT.getType()) {
                    T t4 = this.mData;
                    if ((t4 instanceof NearbyFeedItemList) && (mNearbyLifeExp = ((NearbyFeedItemList) t4).getMNearbyLifeExp()) != null && C1003920c7f.LJIIJ() && (lifeCardList = mNearbyLifeExp.getLifeCardList()) != null && lifeCardList.size() > 0 && ((FeedItemList) this.mData).getItems() != null) {
                        NearbyLifeCardStruct nearbyLifeCardStruct2 = lifeCardList.get(0);
                        nearbyLifeCardStruct2.setReqId(mNearbyLifeExp.getReqId());
                        if (nearbyLifeCardStruct2.getCardType() == NearbyLifeCardType.LIFE_CARD_POI_RANK.getType()) {
                            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
                            int length = nearbyLifeCardTypeArrValues.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i2];
                                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct2.getCardType()) {
                                    if (nearbyLifeCardType != NearbyLifeCardType.NOTHING && (cardJson = nearbyLifeCardStruct2.getCardJson()) != null && cardJson.length() != 0) {
                                        Object obj2 = (Serializable) nearbyLifeCardStruct2.getCardDataMap().get(nearbyLifeCardType);
                                        if (obj2 != null) {
                                            if (obj2 instanceof NearbyPoiThemeRankCardData) {
                                                obj = obj2;
                                            }
                                            obj = (NearbyPoiThemeRankCardData) obj;
                                        } else {
                                            try {
                                                objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct2.getCardJson(), NearbyPoiThemeRankCardData.class);
                                                if (objCreateFailure != null) {
                                                    nearbyLifeCardStruct2.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                                                } else {
                                                    objCreateFailure = null;
                                                }
                                                Result.m1866constructorimpl(objCreateFailure);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.nea35", "gnearan1card", "java/lang/Throwable", ProfileManager.VERSION);
                                                objCreateFailure = ResultKt.createFailure(th);
                                                Result.m1866constructorimpl(objCreateFailure);
                                            }
                                            Result.m1869exceptionOrNullimpl(objCreateFailure);
                                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                                obj = objCreateFailure;
                                            }
                                            obj = (Serializable) obj;
                                        }
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            NearbyPoiThemeRankCardData nearbyPoiThemeRankCardData = (NearbyPoiThemeRankCardData) obj;
                            if (nearbyPoiThemeRankCardData != null) {
                                String rankCode = nearbyPoiThemeRankCardData.getRankCode();
                                if (!TextUtils.isEmpty(rankCode) && C1003920c7f.LJFF(rankCode)) {
                                    Aweme aweme2 = new Aweme();
                                    aweme2.setAwemeType(BuildConfig.VERSION_CODE);
                                    aweme2.setNearbyLifeCardStruct(nearbyLifeCardStruct2);
                                    aweme2.setAid(rankCode);
                                    int insertIndex = nearbyLifeCardStruct2.getInsertIndex();
                                    if (insertIndex > ((FeedItemList) this.mData).getItems().size()) {
                                        insertIndex = ((FeedItemList) this.mData).getItems().size();
                                    } else if (insertIndex < 0) {
                                        insertIndex = 0;
                                    }
                                    ((FeedItemList) this.mData).getItems().add(insertIndex, aweme2);
                                }
                            }
                        }
                    }
                }
                LJJI(feedItemList.challengeCardStructList);
                if (!C01VC.LIZIZ()) {
                    this.f = feedItemList.poiOpCardStructs;
                    LJJIIJ();
                    LJJII();
                }
                this.n = false;
            }
            ((FeedItemList) this.mData).setCursor(feedItemList.getCursor());
            if (((FeedItemList) this.mData).getMaxCursor() != 0) {
                FeedItemList feedItemList3 = (FeedItemList) this.mData;
                feedItemList3.setMaxCursor(Math.min(feedItemList3.getMaxCursor(), feedItemList.getMaxCursor()));
            }
            if (((FeedItemList) this.mData).getMinCursor() != 0) {
                FeedItemList feedItemList4 = (FeedItemList) this.mData;
                feedItemList4.setMinCursor(Math.max(feedItemList4.getMinCursor(), feedItemList.getMinCursor()));
            }
            for (int i3 = 0; i3 < ((FeedItemList) this.mData).getItems().size(); i3++) {
                ((FeedItemList) this.mData).getItems().get(i3).setAwemePosition(i3);
            }
            return;
        }
        int i4 = this.mListQueryType;
        if (i4 == 1) {
            this.mData = null;
        }
        T t5 = this.mData;
        if (t5 != 0 && i4 != 2) {
            ((FeedItemList) t5).setHasMore(0);
        }
    }

    public final void LJIIJJI(FeedItemList feedItemList, int i) throws FeedRefreshEndException {
        if (!(feedItemList instanceof NearbyFeedItemList)) {
            this.k = null;
            return;
        }
        if (feedItemList.status_code == 0) {
            String feedEndToast = ((NearbyFeedItemList) feedItemList).getFeedEndToast();
            if (i != 1) {
                if (i != 2) {
                    this.k = null;
                    return;
                } else {
                    if (TextUtils.isEmpty(feedEndToast)) {
                        return;
                    }
                    this.k = feedEndToast;
                    return;
                }
            }
            this.k = feedEndToast;
            if (TextUtils.isEmpty(feedEndToast)) {
                return;
            } else {
                throw new FeedRefreshEndException(feedEndToast);
            }
        }
        this.k = null;
        ApiServerException apiServerException = new ApiServerException(feedItemList.status_code);
        apiServerException.setErrorMsg(feedItemList.status_msg);
        throw apiServerException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x044d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0494 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.FeedItemList r33, int r34) {
        /*
            Method dump skipped, instructions count: 1527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008340cEn.LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.FeedItemList, int):void");
    }

    public final void LJJIJIL(int i, String str, List list) {
        if (list.size() != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Aweme awemeLLIIIZ = (Aweme) list.get(i2);
                if (awemeLLIIIZ != null) {
                    awemeLLIIIZ.setRequestId(str);
                    if ((awemeLLIIIZ.isLive() && !awemeLLIIIZ.isAd()) || (awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ)) != null) {
                        awemeLLIIIZ.nearbyVideoRequestTime = Long.valueOf(jElapsedRealtime);
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLLIIIZ.getAid());
                        sb.append(i);
                        iRequestIdServiceLJ.LIZJ(i2, StringBuilderCache.release(sb), str);
                        list.set(i2, awemeLLIIIZ);
                    }
                }
            }
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C1BTA.LIZIZ.LJFF("homepage_nearby", false, true);
            } else {
                ThreadUtils.runOnUiThread(new ARunnableS153S0000000_23(1));
            }
        }
    }

    public final void LJIJJ(long j, long j2, int i, C1004280c8F c1004280c8F) {
        if (C1003150c6Q.LIZ) {
            LJIL(j, j2, i, "", 0, c1004280c8F);
        } else {
            LJIIZILJ(j, j2, i, "", 0, c1004280c8F);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0cEx] */
    public final void LJIIZILJ(final long j, final long j2, final int i, final String str, final int i2, final C1004280c8F c1004280c8F) {
        final int i3 = c1004280c8F.LIZIZ;
        final int i4 = c1004280c8F.LIZJ;
        String str2 = c1004280c8F.LJIILJJIL;
        this.i++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to fetchList,type:");
        sb.append(i3);
        sb.append(",pullType:");
        sb.append(i4);
        CrashlyticsWrapper.log(4, "NearbyFeedModel", StringBuilderCache.release(sb));
        this.p = !TextUtils.isEmpty(str2);
        final ?? r6 = new Callable<FeedItemList>() { // from class: X.0cEx
            /* JADX WARN: Code restructure failed: missing block: B:41:0x013c, code lost:
            
                r2 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL();
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x0140, code lost:
            
                if (r2 == null) goto L46;
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x0142, code lost:
            
                r4 = r2.LJIILIIL();
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0146, code lost:
            
                if (r4 == null) goto L46;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x0148, code lost:
            
                r4.LIZJ("ttlive_nearby_all", 0, new org.json.JSONObject());
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.feed.model.FeedItemList call() throws com.ss.android.ugc.aweme.notmaintenance.staggered.feed.api.FeedRefreshEndException, java.util.concurrent.ExecutionException, java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 418
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1008440cEx.call():java.lang.Object");
            }
        };
        if (((Number) NearbyFmpThreadSwitchOptExperiment.LIZ.getValue()).intValue() == 1) {
            C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
            WeakHandler weakHandler = this.mHandler;
            Callable<FeedItemList> callable = new Callable<FeedItemList>(r6, i3) { // from class: X.0cEp
                public final Callable<FeedItemList> a;
                public final int b;

                @Override // java.util.concurrent.Callable
                public final FeedItemList call() throws Exception {
                    FeedItemList feedItemListCall = this.a.call();
                    if (feedItemListCall != null) {
                        System.currentTimeMillis();
                        List<Aweme> items = feedItemListCall.getItems();
                        if (items != null && items.size() > 0) {
                            this.c.LJJIJIL(this.b, feedItemListCall.getRequestId(), items);
                            C410240Fw3.LIZ(new ArrayList(items));
                            C1008340cEn c1008340cEn = this.c;
                            Aweme aweme = items.get(0);
                            c1008340cEn.getClass();
                            C1008340cEn.LJJIIZ(aweme);
                        }
                    }
                    C1004140c81.LIZLLL = System.currentTimeMillis();
                    return feedItemListCall;
                }

                {
                    this.a = r6;
                    this.b = i3;
                }
            };
            if (!c1008460cEzLIZIZ.LIZ) {
                synchronized (c1008460cEzLIZIZ) {
                    if (c1008460cEzLIZIZ.LIZIZ == null) {
                        c1008460cEzLIZIZ.LIZIZ = ThreadPoolHelper.getIOExecutor();
                        c1008460cEzLIZIZ.LIZ = true;
                    }
                }
            }
            if (c1008460cEzLIZIZ.LIZIZ != null) {
                c1008460cEzLIZIZ.LIZIZ.execute(new RunnableC284840AzH(callable, weakHandler));
                return;
            }
            return;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable<FeedItemList>(r6, i3) { // from class: X.0cEp
            public final Callable<FeedItemList> a;
            public final int b;

            @Override // java.util.concurrent.Callable
            public final FeedItemList call() throws Exception {
                FeedItemList feedItemListCall = this.a.call();
                if (feedItemListCall != null) {
                    System.currentTimeMillis();
                    List<Aweme> items = feedItemListCall.getItems();
                    if (items != null && items.size() > 0) {
                        this.c.LJJIJIL(this.b, feedItemListCall.getRequestId(), items);
                        C410240Fw3.LIZ(new ArrayList(items));
                        C1008340cEn c1008340cEn = this.c;
                        Aweme aweme = items.get(0);
                        c1008340cEn.getClass();
                        C1008340cEn.LJJIIZ(aweme);
                    }
                }
                C1004140c81.LIZLLL = System.currentTimeMillis();
                return feedItemListCall;
            }

            {
                this.a = r6;
                this.b = i3;
            }
        }, 0);
    }

    public final void LJIL(final long j, final long j2, final int i, final String str, final int i2, final C1004280c8F c1004280c8F) {
        final int i3 = c1004280c8F.LIZIZ;
        final int i4 = c1004280c8F.LIZJ;
        String str2 = c1004280c8F.LJIILJJIL;
        this.i++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to fetchList,type:");
        sb.append(i3);
        sb.append(",pullType:");
        sb.append(i4);
        CrashlyticsWrapper.log(4, "NearbyFeedModel", StringBuilderCache.release(sb));
        this.p = !TextUtils.isEmpty(str2);
        Disposable disposable = this.q;
        if (disposable != null && !disposable.isDisposed()) {
            this.q.dispose();
        }
        this.q = Observable.just(1).flatMap(new Function() { // from class: X.0c8H
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                C1008340cEn c1008340cEn = this.a;
                int i5 = i3;
                int i6 = i4;
                long j3 = j;
                long j4 = j2;
                int i7 = i;
                String str3 = str;
                int i8 = i2;
                C1004280c8F c1004280c8F2 = c1004280c8F;
                c1008340cEn.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start commit to fetchList,type:");
                sb2.append(i5);
                sb2.append(",pullType:");
                sb2.append(i6);
                CrashlyticsWrapper.log(4, "NearbyFeedModel", StringBuilderCache.release(sb2));
                c1008340cEn.e++;
                NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
                C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
                NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(nearbyPageType);
                if (nearbyFeedColdCacheManagerLIZ != null) {
                    NearbyFeedStyle nearbyFeedStyle = NearbyFeedStyle.FULL;
                    if (nearbyFeedColdCacheManagerLIZ.LJII(nearbyFeedStyle, C1006140cBF.LJII(nearbyPageType), false)) {
                        return nearbyFeedColdCacheManagerLIZ.LIZLLL(nearbyFeedStyle);
                    }
                }
                return NearbyFeedRxApi.LIZ(j3, j4, i7, str3, i8, c1008340cEn.l, c1008340cEn.e, c1004280c8F2);
            }
        }).map(new Function() { // from class: X.0cEy
            /* JADX WARN: Code restructure failed: missing block: B:34:0x00d4, code lost:
            
                r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL();
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00d8, code lost:
            
                if (r0 == null) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
            
                r1 = r0.LJIILIIL();
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00de, code lost:
            
                if (r1 == null) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00e0, code lost:
            
                r1.LIZJ("ttlive_nearby_all", 0, new org.json.JSONObject());
             */
            @Override // io.reactivex.functions.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r17) throws com.ss.android.ugc.aweme.notmaintenance.staggered.feed.api.FeedRefreshEndException {
                /*
                    Method dump skipped, instructions count: 312
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1008450cEy.apply(java.lang.Object):java.lang.Object");
            }
        }).doOnNext(new Consumer() { // from class: X.0cEq
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C1008340cEn c1008340cEn = this.a;
                int i5 = i3;
                FeedItemList feedItemList = (FeedItemList) obj;
                c1008340cEn.getClass();
                if (feedItemList != null) {
                    System.currentTimeMillis();
                    List<Aweme> items = feedItemList.getItems();
                    if (items != null && items.size() > 0) {
                        c1008340cEn.LJJIJIL(i5, feedItemList.getRequestId(), items);
                        C410240Fw3.LIZ(new ArrayList(items));
                        C1008340cEn.LJJIIZ(items.get(0));
                    }
                }
                C1004140c81.LIZLLL = System.currentTimeMillis();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(this, 112), new AConsumerS97S0100000_9(this, 113));
    }
}
