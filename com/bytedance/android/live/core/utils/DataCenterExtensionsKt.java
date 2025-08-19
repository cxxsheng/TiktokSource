package com.bytedance.android.live.core.utils;

import X.InterfaceC1692906dI;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.abs.RoomCompatDelegate;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DataCenterExtensionsKt {
    public static final Room LIZ = new Room();
    public static final Episode LIZIZ = new Episode();

    public static final boolean isBroadcastMobileGame(DataCenter dataCenter) {
        return isBroadcastScreenRecord(dataCenter);
    }

    public static final long[] getRoomIds(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        return (long[]) dataCenter.get("data_live_extra_room_ids", (String) null);
    }

    public static final boolean isMergeVSRoom(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        return room(dataCenter).isMergeVSRoom();
    }

    public static final Episode episode(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_vs_episode_data", (String) LIZIZ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Episode) obj;
    }

    public static final String getDrawUrl(DataCenter dataCenter) {
        if (dataCenter == null) {
            return "";
        }
        Object obj = dataCenter.get("data_live_inner_feed_url", "");
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }

    public static final LiveMode getLiveMode(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_live_mode", (String) LiveMode.UNDEFINED);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (LiveMode) obj;
    }

    public static final boolean isFromXTab(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_live_is_from_xtab", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    public static final Room room(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_room", (String) LIZ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Room) obj;
    }

    public static final InterfaceC1692906dI vsCompatRoom(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        InterfaceC1692906dI interfaceC1692906dIVsCompatRoomSafety = vsCompatRoomSafety(dataCenter);
        if (interfaceC1692906dIVsCompatRoomSafety != null) {
            return interfaceC1692906dIVsCompatRoomSafety;
        }
        throw new IllegalStateException("got vs compat room failed");
    }

    public static final DataCenterCommonFields common(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        IRoom iRoom = (IRoom) dataCenter.get("data_room");
        Object obj = dataCenter.get("data_is_portrait");
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_is_anchor");
        if (obj2 == null) {
            obj2 = Boolean.FALSE;
        }
        return new DataCenterCommonFields(iRoom, zBooleanValue, ((Boolean) obj2).booleanValue());
    }

    public static final boolean isBroadcastAudio(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != LiveMode.AUDIO) {
            return false;
        }
        return true;
    }

    public static final boolean isBroadcastMedia(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != LiveMode.MEDIA) {
            return false;
        }
        return true;
    }

    public static final boolean isBroadcastScreenRecord(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != LiveMode.SCREEN_RECORD) {
            return false;
        }
        return true;
    }

    public static final boolean isBroadcastThirdParty(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != LiveMode.THIRD_PARTY) {
            return false;
        }
        return true;
    }

    public static final boolean isBroadcastVideo(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LiveMode liveMode = LiveMode.VIDEO;
        Object obj2 = dataCenter.get("data_live_mode", (String) liveMode);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != liveMode) {
            return false;
        }
        return true;
    }

    public static final InterfaceC1692906dI vsCompatRoomSafety(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        InterfaceC1692906dI roomCompatDelegate = null;
        InterfaceC1692906dI interfaceC1692906dI = (InterfaceC1692906dI) dataCenter.get("data_vs_compat_room", (String) null);
        if (interfaceC1692906dI == null) {
            Room room = (Room) dataCenter.get("data_room", (String) null);
            if (room != null) {
                roomCompatDelegate = new RoomCompatDelegate(room);
            } else {
                final Episode episode = (Episode) dataCenter.get("data_vs_episode_data", (String) null);
                if (episode != null) {
                    roomCompatDelegate = new InterfaceC1692906dI(episode) { // from class: X.06yS
                        public final Episode a;

                        @Override // X.InterfaceC1593910rTG
                        public final boolean isMediaRoom() {
                            return false;
                        }

                        @Override // X.InterfaceC1593910rTG
                        public final boolean isMergeVSRoom() {
                            return true;
                        }

                        @Override // X.InterfaceC1712306gQ
                        public final C17NH getStreamType() {
                            return LiveMode.UNDEFINED;
                        }

                        @Override // X.InterfaceC1712306gQ
                        public final long getId() {
                            return this.a.getIdExt();
                        }

                        @Override // X.InterfaceC1712306gQ
                        public final long getRoomId() {
                            return this.a.roomId;
                        }

                        public final int hashCode() {
                            return this.a.hashCode();
                        }

                        @Override // X.InterfaceC1692906dI
                        public final Long LJIILIIL() {
                            return Long.valueOf(this.a.getIdExt());
                        }

                        @Override // X.InterfaceC1712306gQ
                        public final User getOwner() {
                            return (User) ModelUtilsKt.LIZ(User.class, this.a.getOwner());
                        }

                        @Override // X.InterfaceC1712306gQ
                        public final RoomAuthStatus getRoomAuthStatus() {
                            RoomAuthStatus roomAuthStatus;
                            IRoomAuthStatus roomAuthStatus2 = this.a.getRoomAuthStatus();
                            if (!(roomAuthStatus2 instanceof RoomAuthStatus) || (roomAuthStatus = (RoomAuthStatus) roomAuthStatus2) == null) {
                                return new RoomAuthStatus();
                            }
                            return roomAuthStatus;
                        }

                        @Override // X.InterfaceC1692906dI
                        public final C1695606dj LJIJJ() {
                            long idExt = this.a.getIdExt();
                            Episode episode2 = this.a;
                            String str = episode2.seasonId;
                            boolean z = episode2.collected;
                            long j = episode2.roomId;
                            String str2 = episode2.title;
                            String str3 = "";
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str4 = episode2.currentPeriod;
                            if (str4 == null) {
                                str4 = "";
                            }
                            IImageModel iImageModelCover = episode2.cover();
                            Episode episode3 = this.a;
                            IImageModel iImageModel = episode3.background;
                            String str5 = episode3.selectionUrl;
                            if (str5 != null) {
                                str3 = str5;
                            }
                            IBaseUser owner = episode3.getOwner();
                            Episode episode4 = this.a;
                            return new C1695606dj(idExt, str, z, j, str2, str4, iImageModelCover, iImageModel, str3, owner, episode4.episodeMod, episode4.episodeWatchInfo, episode4.panelIcon, episode4.giftPannel);
                        }

                        public final boolean equals(Object obj) {
                            return Intrinsics.areEqual(this.a, obj);
                        }

                        {
                            Intrinsics.checkNotNullParameter(episode, "episode");
                            this.a = episode;
                        }
                    };
                }
                return roomCompatDelegate;
            }
            dataCenter.lambda$put$1("data_vs_compat_room", roomCompatDelegate);
            return roomCompatDelegate;
        }
        Room room2 = (Room) dataCenter.get("data_room", (String) null);
        if (room2 != null && !Intrinsics.areEqual(interfaceC1692906dI, room2)) {
            RoomCompatDelegate roomCompatDelegate2 = new RoomCompatDelegate(room2);
            dataCenter.lambda$put$1("data_vs_compat_room", roomCompatDelegate2);
            return roomCompatDelegate2;
        }
        final Episode episode2 = (Episode) dataCenter.get("data_vs_episode_data", (String) null);
        if (episode2 == null || Intrinsics.areEqual(interfaceC1692906dI, episode2)) {
            return interfaceC1692906dI;
        }
        InterfaceC1692906dI interfaceC1692906dI2 = new InterfaceC1692906dI(episode2) { // from class: X.06yS
            public final Episode a;

            @Override // X.InterfaceC1593910rTG
            public final boolean isMediaRoom() {
                return false;
            }

            @Override // X.InterfaceC1593910rTG
            public final boolean isMergeVSRoom() {
                return true;
            }

            @Override // X.InterfaceC1712306gQ
            public final C17NH getStreamType() {
                return LiveMode.UNDEFINED;
            }

            @Override // X.InterfaceC1712306gQ
            public final long getId() {
                return this.a.getIdExt();
            }

            @Override // X.InterfaceC1712306gQ
            public final long getRoomId() {
                return this.a.roomId;
            }

            public final int hashCode() {
                return this.a.hashCode();
            }

            @Override // X.InterfaceC1692906dI
            public final Long LJIILIIL() {
                return Long.valueOf(this.a.getIdExt());
            }

            @Override // X.InterfaceC1712306gQ
            public final User getOwner() {
                return (User) ModelUtilsKt.LIZ(User.class, this.a.getOwner());
            }

            @Override // X.InterfaceC1712306gQ
            public final RoomAuthStatus getRoomAuthStatus() {
                RoomAuthStatus roomAuthStatus;
                IRoomAuthStatus roomAuthStatus2 = this.a.getRoomAuthStatus();
                if (!(roomAuthStatus2 instanceof RoomAuthStatus) || (roomAuthStatus = (RoomAuthStatus) roomAuthStatus2) == null) {
                    return new RoomAuthStatus();
                }
                return roomAuthStatus;
            }

            @Override // X.InterfaceC1692906dI
            public final C1695606dj LJIJJ() {
                long idExt = this.a.getIdExt();
                Episode episode22 = this.a;
                String str = episode22.seasonId;
                boolean z = episode22.collected;
                long j = episode22.roomId;
                String str2 = episode22.title;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String str4 = episode22.currentPeriod;
                if (str4 == null) {
                    str4 = "";
                }
                IImageModel iImageModelCover = episode22.cover();
                Episode episode3 = this.a;
                IImageModel iImageModel = episode3.background;
                String str5 = episode3.selectionUrl;
                if (str5 != null) {
                    str3 = str5;
                }
                IBaseUser owner = episode3.getOwner();
                Episode episode4 = this.a;
                return new C1695606dj(idExt, str, z, j, str2, str4, iImageModelCover, iImageModel, str3, owner, episode4.episodeMod, episode4.episodeWatchInfo, episode4.panelIcon, episode4.giftPannel);
            }

            public final boolean equals(Object obj) {
                return Intrinsics.areEqual(this.a, obj);
            }

            {
                Intrinsics.checkNotNullParameter(episode2, "episode");
                this.a = episode2;
            }
        };
        dataCenter.lambda$put$1("data_vs_compat_room", interfaceC1692906dI2);
        return interfaceC1692906dI2;
    }

    public static final boolean isAnchor(DataCenter dataCenter, boolean z) {
        Boolean bool;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.valueOf(z))) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean isPortrait(DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_is_portrait", (String) Boolean.valueOf(z));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    public static final String LIZ(Long l, DataCenter dataCenter) {
        Object obj;
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        long id = room(dataCenter).getId();
        if (id > 0) {
            l = Long.valueOf(id);
        }
        if (((Boolean) dataCenter.get("data_current_is_preview", (String) Boolean.FALSE)).booleanValue()) {
            obj = dataCenter.get("data_current_unique_id_preview", (String) 0);
        } else {
            obj = dataCenter.get("room_controller_unique_key", (String) 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(l);
        sb.append('_');
        sb.append(obj);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdkapi.depend.model.live.Room buildFakeRoom(com.bytedance.ies.sdk.widgets.DataCenter r9, com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r10, java.lang.Long r11) {
        /*
            r0 = 0
            if (r9 == 0) goto L77
            com.bytedance.android.livesdkapi.depend.model.live.Room r9 = room(r9)
        L7:
            com.bytedance.android.livesdkapi.depend.model.live.Room r8 = new com.bytedance.android.livesdkapi.depend.model.live.Room
            r8.<init>()
            if (r9 == 0) goto L36
            if (r10 == 0) goto L37
            boolean r1 = r10 instanceof com.bytedance.android.livesdkapi.depend.model.live.StreamUrl
            if (r1 == 0) goto L17
            r0 = r10
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = (com.bytedance.android.livesdkapi.depend.model.live.StreamUrl) r0
        L17:
            r8.setStreamUrl(r0)
            int r0 = r9.getPlatform()
            r8.setPlatform(r0)
            java.lang.String r0 = r9.getClientVersion()
            r8.setClientVersion(r0)
            long r0 = r9.getId()
            r8.setId(r0)
            java.lang.String r0 = r9.getOwnerUserIdString()
            r8.setOwnerUserIdString(r0)
        L36:
            return r8
        L37:
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r1 = r9.getEpisodeComponentData()
            if (r1 == 0) goto L72
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r1 = r1.cameraInfos
            if (r1 == 0) goto L72
            java.util.Iterator r7 = r1.iterator()
        L45:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L5f
            java.lang.Object r6 = r7.next()
            r1 = r6
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r1
            long r4 = r1.cameraId
            if (r11 == 0) goto L45
            long r2 = r11.longValue()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L45
            r0 = r6
        L5f:
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r0
            if (r0 == 0) goto L72
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r1 = r0.streamUrl
            if (r1 == 0) goto L72
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.StreamUrl> r0 = com.bytedance.android.livesdkapi.depend.model.live.StreamUrl.class
            java.lang.Object r0 = com.bytedance.android.live.base.model.ModelUtilsKt.LIZ(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = (com.bytedance.android.livesdkapi.depend.model.live.StreamUrl) r0
            if (r0 == 0) goto L72
            goto L17
        L72:
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r9.getStreamUrl()
            goto L17
        L77:
            r9 = r0
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.DataCenterExtensionsKt.buildFakeRoom(com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl, java.lang.Long):com.bytedance.android.livesdkapi.depend.model.live.Room");
    }
}
