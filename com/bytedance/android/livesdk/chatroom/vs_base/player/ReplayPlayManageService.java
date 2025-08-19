package com.bytedance.android.livesdk.chatroom.vs_base.player;

import X.AnonymousClass0701;
import X.AnonymousClass0755;
import X.AnonymousClass0758;
import X.C06JH;
import X.C071I;
import X.C1704906fE;
import X.C1706706fW;
import X.C1706906fY;
import X.C1712206gP;
import X.C1721806hx;
import X.C1819006xd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC1734706k2;
import X.InterfaceC18373071k;
import X.InterfaceC18375071m;
import X.InterfaceC18377071o;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.data.ReplayPlayListProvider;
import com.bytedance.android.livesdk.chatroom.vs_base.toolbar.widget.ReplayScheduleCloseTimeManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowExperienceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS118S0110000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPlayManageService implements InterfaceC1679906bC, InterfaceC18373071k {
    public DataCenter dataCenter;
    public int lastCursor;
    public Context mContext;
    public ReplayDataContext mDataContext;
    public long mEpisodeId;
    public long mRoomId;
    public C071I mVideoSession;
    public ReplayPlayListProvider playListProvider;
    public Set<InterfaceC18375071m> mReplaySwitchListeners = new LinkedHashSet();
    public Set<InterfaceC18375071m> mTempAddSwitchListeners = new LinkedHashSet();
    public Set<InterfaceC18375071m> mTempRemoveSwitchListeners = new LinkedHashSet();
    public Set<InterfaceC18373071k> mPlayListListeners = new LinkedHashSet();

    @Override // X.InterfaceC1679906bC
    public void refreshReplayList() {
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null) {
            replayPlayListProvider.LIZLLL();
        }
    }

    @Override // X.InterfaceC1679906bC
    public NextLiveData<List<EpisodeGroup>> getMoreReplayList() {
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null) {
            return replayPlayListProvider.LIZLLL;
        }
        return null;
    }

    @Override // X.InterfaceC1679906bC
    public Episode nextReplayItem() {
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null) {
            return replayPlayListProvider.LIZ(this.mEpisodeId);
        }
        return null;
    }

    private final void stopCurrentVideo() {
        IMessageManager iMessageManager;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.stopMessage(true);
        }
    }

    private final void updateReplaySwitchListeners() {
        this.mReplaySwitchListeners.addAll(this.mTempAddSwitchListeners);
        this.mTempAddSwitchListeners.clear();
        this.mReplaySwitchListeners.removeAll(this.mTempRemoveSwitchListeners);
        this.mTempRemoveSwitchListeners.clear();
    }

    @Override // X.InterfaceC1679906bC
    public boolean hasMoreData() {
        boolean zBooleanValue;
        NextLiveData<Boolean> nextLiveData;
        Boolean value;
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null && (nextLiveData = replayPlayListProvider.LJIIJ) != null && (value = nextLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return !zBooleanValue;
    }

    @Override // X.InterfaceC1679906bC
    public boolean isLoadingMore() {
        NextLiveData<Boolean> nextLiveData;
        Boolean value;
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null && (nextLiveData = replayPlayListProvider.LJIIIZ) != null && (value = nextLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1679906bC
    public void release() {
        this.mTempRemoveSwitchListeners.clear();
        this.mTempAddSwitchListeners.clear();
        this.mReplaySwitchListeners.clear();
        this.mPlayListListeners.clear();
        this.mContext = null;
        this.mDataContext = null;
        this.mVideoSession = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    @Override // X.InterfaceC1679906bC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.reactivex.Observable<java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup>> getPlayList() {
        /*
            r3 = this;
            com.bytedance.android.livesdk.chatroom.vs_base.data.ReplayPlayListProvider r2 = r3.playListProvider
            if (r2 == 0) goto L27
            boolean r1 = r2.LJFF
            r0 = 1
            if (r1 != r0) goto L21
            java.lang.Throwable r0 = r2.LJI
            if (r0 != 0) goto L1f
            if (r2 == 0) goto L13
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup> r0 = r2.LJII
            if (r0 != 0) goto L17
        L13:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L17:
            io.reactivex.Observable r1 = io.reactivex.Observable.just(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        L1e:
            return r1
        L1f:
            if (r2 == 0) goto L27
        L21:
            io.reactivex.Observable r1 = r2.LIZJ()
            if (r1 != 0) goto L1e
        L27:
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "playListProvider is null"
            r1.<init>(r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
            java.lang.String r0 = "error(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayManageService.getPlayList():io.reactivex.Observable");
    }

    @Override // X.InterfaceC1679906bC
    public List<EpisodeGroup> getAllEpisodeList() {
        NextLiveData<List<EpisodeGroup>> nextLiveData;
        List<EpisodeGroup> value;
        List<EpisodeGroup> list;
        ArrayList arrayList = new ArrayList();
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null && (list = replayPlayListProvider.LJII) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (EpisodeGroup episodeGroup : list) {
                List<Episode> list2 = episodeGroup.episodes;
                if (list2 != null && !list2.isEmpty()) {
                    arrayList2.add(episodeGroup);
                }
            }
            arrayList.addAll(arrayList2);
        }
        ReplayPlayListProvider replayPlayListProvider2 = this.playListProvider;
        if (replayPlayListProvider2 != null && (nextLiveData = replayPlayListProvider2.LIZLLL) != null && (value = nextLiveData.getValue()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : value) {
                List<Episode> list3 = ((EpisodeGroup) obj).episodes;
                if (list3 != null && !list3.isEmpty()) {
                    arrayList3.add(obj);
                }
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1679906bC
    public void tryLoadingMoreReplay(Episode episode) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(episode, "episode");
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null) {
            replayPlayListProvider.LJFF(episode);
        }
    }

    @Override // X.InterfaceC1679906bC
    public void unregisterReplayListListener(InterfaceC18373071k callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mPlayListListeners.remove(callback);
    }

    @Override // X.InterfaceC1679906bC
    public void unregisterReplaySwitchListener(InterfaceC18375071m callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mTempRemoveSwitchListeners.remove(callback);
    }

    private final void refreshRoomLog(Episode episode) {
        ILiveLogFilter iLiveLogFilterLIZJ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(ReplayEpisodeLog.class)) != null) {
            ReplayEpisodeLog replayEpisodeLogLIZ = AnonymousClass0758.LIZ(episode);
            replayEpisodeLogLIZ.LJII = true;
            iLiveLogFilterLIZJ.setData(replayEpisodeLogLIZ);
        }
    }

    @Override // X.InterfaceC18373071k
    public void onListDataChanged(List<? extends EpisodeGroup> list) {
        Iterator<InterfaceC18373071k> it = this.mPlayListListeners.iterator();
        while (it.hasNext()) {
            it.next().onListDataChanged(list);
        }
    }

    @Override // X.InterfaceC18373071k
    public void onPullDataFailed(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Iterator<InterfaceC18373071k> it = this.mPlayListListeners.iterator();
        while (it.hasNext()) {
            it.next().onPullDataFailed(error);
        }
    }

    public ReplayPlayManageService(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    private final void refreshVideoSession(Episode episode) {
        Episode value;
        InterfaceC1162704Zy<Episode> episode2;
        C071I c071i = this.mVideoSession;
        if (c071i != null) {
            c071i.LJIL = episode.getPlayVideoModel();
            c071i.LJJ = episode.getPlayVideoId();
            c071i.LJIILLIIL = false;
            c071i.LIZIZ = episode.getId();
            ReplayDataContext replayDataContext = this.mDataContext;
            if (replayDataContext != null && (episode2 = replayDataContext.getEpisode()) != null) {
                value = episode2.getValue();
            } else {
                value = null;
            }
            c071i.LIZIZ(value);
            c071i.LJIIZILJ = false;
            c071i.LJIJI = false;
            c071i.LJIJJ = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void switchPlayVideo(long j) throws NumberFormatException {
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        Episode episode = null;
        if (replayPlayListProvider != null) {
            Iterator<T> it = replayPlayListProvider.LIZIZ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((Episode) next).getId() == j) {
                    episode = next;
                    break;
                }
            }
            episode = episode;
        }
        switchPlayVideo(episode);
    }

    @Override // X.InterfaceC1679906bC
    public void playNext(boolean z) {
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        Episode episodeLIZ;
        if (ReplayScheduleCloseTimeManager.LIZLLL == 1) {
            if (!z) {
                ReplayScheduleCloseTimeManager.LIZ();
                C1706706fW.LIZ().d("ReplayPlayManageService", "scheduleClose enable, but isNotAutoPlay continue playNext");
            } else {
                C1706706fW.LIZ().d("ReplayPlayManageService", "scheduleClose enable, skip playNext");
                ReplayScheduleCloseTimeManager.LJFF = new ALambdaS118S0110000_3(this, z, 4);
                ReplayScheduleCloseTimeManager.LIZ();
                Iterator it = ((ArrayList) ReplayScheduleCloseTimeManager.LIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1734706k2) it.next()).onPlayEnd();
                }
                return;
            }
        }
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null && (episodeLIZ = replayPlayListProvider.LIZ(this.mEpisodeId)) != null && episodeLIZ.getId() != this.mEpisodeId) {
            switchPlayVideo(episodeLIZ);
            return;
        }
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ == null || (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(this.dataCenter)) == null) {
            return;
        }
        iReplayInnerProgressServiceProvideVSProgressService.resume();
    }

    @Override // X.InterfaceC1679906bC
    public void refreshItem(Episode episode) {
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null) {
            int size = ((ArrayList) replayPlayListProvider.LJII).size();
            for (int i = 0; i < size; i++) {
                List<Episode> list = ((EpisodeGroup) ((ArrayList) replayPlayListProvider.LJII).get(i)).episodes;
                if (list != null) {
                    Iterator<Episode> it = list.iterator();
                    int i2 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Episode next = it.next();
                            if (episode != null && next.getId() == episode.getId()) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    if (numValueOf != null && numValueOf.intValue() > 0 && numValueOf.intValue() < replayPlayListProvider.LIZIZ().size()) {
                        list.set(numValueOf.intValue(), episode);
                    }
                }
            }
        }
    }

    private final void refreshDataContext(Episode episode) throws NumberFormatException {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        InterfaceC1162704Zy<IMessageManager> interfaceC1162704ZyJl1;
        long j;
        long id;
        InterfaceC1162704Zy<Episode> episode2;
        Episode value;
        String str;
        InterfaceC1162704Zy<Episode> episode3;
        Episode value2;
        InterfaceC1162704Zy<Episode> episode4;
        Episode value3;
        InterfaceC1162704Zy<IMessageManager> interfaceC1162704ZyJl12;
        IMessageManager value4;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtMl1;
        Episode episode5;
        InterfaceC1162704Zy<Episode> episode6;
        Episode episode7;
        ReplayDataContext replayDataContext = this.mDataContext;
        IMessageManager iMessageManagerProvideSeekMessageManager = null;
        if (replayDataContext != null && (episode6 = replayDataContext.getEpisode()) != null) {
            C1819006xd c1819006xdLIZ = C06JH.LIZ();
            if (c1819006xdLIZ != null) {
                episode7 = c1819006xdLIZ.a;
            } else {
                episode7 = null;
            }
            episode6.setValue(episode7);
        }
        C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
        if (c1819006xdLIZ2 != null && (episode5 = c1819006xdLIZ2.a) != null) {
            refreshRoomLog(episode5);
        }
        ReplayDataContext replayDataContext2 = this.mDataContext;
        long j2 = 0;
        if (replayDataContext2 != null && (interfaceC1162204ZtMl1 = replayDataContext2.ml1()) != null) {
            interfaceC1162204ZtMl1.setValue(0L);
        }
        ReplayDataContext replayDataContext3 = this.mDataContext;
        if (replayDataContext3 != null && (interfaceC1162704ZyJl12 = replayDataContext3.jl1()) != null && (value4 = interfaceC1162704ZyJl12.getValue()) != null) {
            value4.release();
        }
        ReplayDataContext replayDataContext4 = this.mDataContext;
        if (replayDataContext4 != null && (interfaceC1162704ZyJl1 = replayDataContext4.jl1()) != null) {
            Context context = this.mContext;
            if (context != null) {
                AnonymousClass0755 anonymousClass0755LIZIZ = C1712206gP.LIZIZ();
                DataCenter dataCenter = this.dataCenter;
                ReplayDataContext replayDataContext5 = this.mDataContext;
                if (replayDataContext5 != null && (episode4 = replayDataContext5.getEpisode()) != null && (value3 = episode4.getValue()) != null) {
                    j = value3.roomId;
                } else {
                    j = 0;
                }
                ReplayDataContext replayDataContext6 = this.mDataContext;
                if (replayDataContext6 != null && (episode3 = replayDataContext6.getEpisode()) != null && (value2 = episode3.getValue()) != null) {
                    id = value2.getId();
                } else {
                    id = 0;
                }
                ReplayDataContext replayDataContext7 = this.mDataContext;
                if (replayDataContext7 != null && (episode2 = replayDataContext7.getEpisode()) != null && (value = episode2.getValue()) != null && (str = value.seasonId) != null) {
                    j2 = Long.parseLong(str);
                }
                iMessageManagerProvideSeekMessageManager = anonymousClass0755LIZIZ.provideSeekMessageManager(context, dataCenter, false, j, id, 4, j2);
            }
            interfaceC1162704ZyJl1.setValue(iMessageManagerProvideSeekMessageManager);
        }
        ReplayDataContext replayDataContext8 = this.mDataContext;
        if (replayDataContext8 != null && (interfaceC1162204ZtKl1 = replayDataContext8.kl1()) != null) {
            interfaceC1162204ZtKl1.setValue(-1);
        }
    }

    private final void refreshData(Episode episode) throws NumberFormatException {
        InterfaceC1162704Zy<Episode> episode2;
        Episode episode3;
        int i;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
        IRoomAuthStatusStyle castScreenAuth;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle2;
        int castScreen;
        if (episode == null) {
            return;
        }
        C1819006xd c1819006xdLIZ = C06JH.LIZ();
        Episode value = null;
        if (c1819006xdLIZ != null && (episode3 = c1819006xdLIZ.a) != null) {
            episode3.setId(episode.getId());
            episode3.idStr = episode.idStr;
            episode3.setPlayVideoModel(episode.video);
            episode3.setCover(episode.cover());
            episode3.title = episode.title();
            episode3.share = episode.share;
            episode3.period = episode.period;
            episode3.episodeStatus = episode.episodeStatus;
            episode3.episodeWatchInfo = episode.episodeWatchInfo;
            episode3.background = episode.background;
            episode3.releaseTime = episode.releaseTime;
            episode3.watchPeriodTextV2 = episode.watchPeriodTextV2;
            episode3.currentPeriod = episode.currentPeriod;
            episode3.startHighLight = episode.startHighLight;
            episode3.highLightFirst = episode.highLightFirst;
            episode3.mCommentConfig = episode.mCommentConfig;
            episode3.episodeMod = episode.episodeMod;
            episode3.episodeBasicInfo = episode.episodeBasicInfo;
            episode3.style = episode.style;
            if (!AnonymousClass0701.LIZLLL().isSaas()) {
                ((IMainEpisode) episode3.castTo(IMainEpisode.class)).setReplayPaidInfo(((IMainEpisode) episode.castTo(IMainEpisode.class)).getReplayPaidInfo());
            }
            IRoomAuthStatus roomAuthStatus = episode.getRoomAuthStatus();
            if (roomAuthStatus != null) {
                int downloadVideo = roomAuthStatus.getDownloadVideo();
                IRoomAuthStatus roomAuthStatus2 = episode3.getRoomAuthStatus();
                if (roomAuthStatus2 != null) {
                    roomAuthStatus2.setDownloadVideo(downloadVideo);
                }
            }
            IRoomAuthStatus roomAuthStatus3 = episode3.getRoomAuthStatus();
            int castScreenExplicit = 2;
            if (roomAuthStatus3 != null) {
                IRoomAuthStatus roomAuthStatus4 = episode.getRoomAuthStatus();
                if (roomAuthStatus4 != null) {
                    castScreen = roomAuthStatus4.getCastScreen();
                } else {
                    castScreen = 2;
                }
                roomAuthStatus3.setCastScreen(castScreen);
            }
            IRoomAuthStatus roomAuthStatus5 = episode3.getRoomAuthStatus();
            if (roomAuthStatus5 != null) {
                IRoomAuthStatus roomAuthStatus6 = episode.getRoomAuthStatus();
                if (roomAuthStatus6 != null) {
                    castScreenExplicit = roomAuthStatus6.getCastScreenExplicit();
                }
                roomAuthStatus5.setCastScreenExplicit(castScreenExplicit);
            }
            IRoomAuthStatus roomAuthStatus7 = episode3.getRoomAuthStatus();
            if (roomAuthStatus7 != null && (roomAuthSpecialStyle = roomAuthStatus7.getRoomAuthSpecialStyle()) != null) {
                IRoomAuthStatus roomAuthStatus8 = episode.getRoomAuthStatus();
                if (roomAuthStatus8 != null && (roomAuthSpecialStyle2 = roomAuthStatus8.getRoomAuthSpecialStyle()) != null) {
                    castScreenAuth = roomAuthSpecialStyle2.getCastScreenAuth();
                } else {
                    castScreenAuth = null;
                }
                roomAuthSpecialStyle.setCastScreenAuth(castScreenAuth);
            }
            ShowExperienceInfo showExperienceInfo = episode3.showExperienceInfo;
            if (showExperienceInfo != null) {
                ShowExperienceInfo showExperienceInfo2 = episode.showExperienceInfo;
                if (showExperienceInfo2 != null) {
                    i = showExperienceInfo2.xiGuaTvCastConfig;
                } else {
                    i = 0;
                }
                showExperienceInfo.xiGuaTvCastConfig = i;
            }
        }
        refreshDataContext(episode);
        refreshVideoSession(episode);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            ReplayDataContext replayDataContext = this.mDataContext;
            if (replayDataContext != null && (episode2 = replayDataContext.getEpisode()) != null) {
                value = episode2.getValue();
            }
            dataCenter.lambda$put$1("data_vs_episode_data", value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    @Override // X.InterfaceC1679906bC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void switchPlayVideo(com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r8) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayManageService.switchPlayVideo(com.bytedance.android.livesdkapi.depend.model.live.episode.Episode):void");
    }

    @Override // X.InterfaceC1679906bC
    public void registerReplayListListener(InterfaceC18373071k callback, boolean z) {
        ReplayPlayListProvider replayPlayListProvider;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z && (replayPlayListProvider = this.playListProvider) != null && replayPlayListProvider.LJFF) {
            List<EpisodeGroup> list = null;
            if (replayPlayListProvider != null) {
                Throwable th = replayPlayListProvider.LJI;
                if (th != null) {
                    callback.onPullDataFailed(th);
                } else {
                    if (replayPlayListProvider != null) {
                        list = replayPlayListProvider.LJII;
                    }
                    callback.onListDataChanged(list);
                }
            } else {
                callback.onListDataChanged(list);
            }
        }
        this.mPlayListListeners.add(callback);
    }

    @Override // X.InterfaceC1679906bC
    public void registerReplaySwitchListener(InterfaceC18375071m callback, boolean z) {
        Episode value;
        InterfaceC1162704Zy<Episode> episode;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            ReplayDataContext replayDataContext = this.mDataContext;
            if (replayDataContext != null && (episode = replayDataContext.getEpisode()) != null) {
                value = episode.getValue();
            } else {
                value = null;
            }
            callback.JO(new C1706906fY(value, 0));
        }
        this.mTempAddSwitchListeners.add(callback);
    }

    public void tryLoadSeriesList(long j, long j2, InterfaceC18377071o interfaceC18377071o) {
        ReplayPlayListProvider replayPlayListProvider = this.playListProvider;
        if (replayPlayListProvider != null) {
            replayPlayListProvider.LJ(j, j2, interfaceC18377071o);
        }
    }

    @Override // X.InterfaceC1679906bC
    public void onStartRoom(final Episode episode, Context context, ReplayDataContext replayDataContext, C071I videoSession) throws NumberFormatException {
        long j;
        long j2;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        ReplayPaidInfo replayPaidInfo2;
        TicketData ticketData2;
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(videoSession, "videoSession");
        this.mRoomId = episode.roomId;
        long id = episode.getId();
        this.mEpisodeId = id;
        if (this.mRoomId <= 0 && id <= 0) {
            return;
        }
        this.mContext = context;
        this.playListProvider = new ReplayPlayListProvider(this.mRoomId, this.mEpisodeId, this);
        this.mVideoSession = videoSession;
        this.mDataContext = replayDataContext;
        IMainEpisode iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode != null && (replayPaidInfo2 = iMainEpisode.getReplayPaidInfo()) != null && (ticketData2 = replayPaidInfo2.getTicketData()) != null) {
            j = ticketData2.parentTicketSessionId;
        } else {
            j = 0;
        }
        IMainEpisode iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode2 != null && (replayPaidInfo = iMainEpisode2.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
            j2 = ticketData.ticketId;
        } else {
            j2 = 0;
        }
        if (j != 0) {
            tryLoadSeriesList(j2, j, new InterfaceC18377071o() { // from class: X.071l
                @Override // X.InterfaceC18377071o
                public final void LIZ() throws NumberFormatException {
                    this.LIZ.tryLoadingMoreReplay(episode);
                }
            });
        } else {
            tryLoadingMoreReplay(episode);
        }
    }
}
