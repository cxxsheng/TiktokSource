package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07WW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07WW {
    public static final boolean LIZIZ(Room room) {
        Long lValueOf;
        InterfaceC1162204Zt<Room> room2;
        Room value;
        Long lValueOf2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value = room2.getValue()) != null) {
            lValueOf = Long.valueOf(value.getId());
        } else {
            lValueOf = null;
        }
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        }
        return Intrinsics.areEqual(lValueOf, lValueOf2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(int r6, com.bytedance.android.livesdkapi.depend.model.live.Room r7, java.util.Map r8) {
        /*
            java.lang.String r0 = "room"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r7.getEpisodeComponentData()
            r1 = 0
            if (r0 == 0) goto L19
            com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo r0 = r0.mainCameraMatchInfo
            if (r0 == 0) goto L19
            com.bytedance.android.livesdkapi.depend.model.live.MatchData r1 = r0.getMatchData()
        L19:
            java.lang.String r0 = "is_game_data"
            java.lang.String r3 = "1"
            java.lang.String r2 = "0"
            if (r1 == 0) goto L96
            r8.put(r0, r3)
        L24:
            java.lang.String r1 = "is_tag"
            r4 = 1
            if (r6 != r4) goto L7a
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r7.episodeExtra
            if (r0 == 0) goto L78
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer r0 = r0.vsConfigDrawer
            if (r0 == 0) goto L78
            com.bytedance.android.live.api.IImageModel r0 = r0.drawerLabel
            if (r0 == 0) goto L78
        L35:
            r8.put(r1, r3)
        L38:
            r5 = 2
            if (r6 == r4) goto L6c
            if (r6 != r5) goto L75
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r7.getEpisodeComponentData()
            if (r0 == 0) goto L75
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r0 = r0.cameraInfos
            if (r0 == 0) goto L75
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r0
            if (r0 == 0) goto L75
            long r2 = r0.cameraId
        L51:
            java.lang.String r1 = "vs_machine_id"
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r8.put(r1, r0)
            if (r6 == r4) goto L69
            if (r6 == r5) goto L66
            java.lang.String r1 = "others"
        L60:
            java.lang.String r0 = "vs_machine_type"
            r8.put(r0, r1)
            return
        L66:
            java.lang.String r1 = "others_game"
            goto L60
        L69:
            java.lang.String r1 = "major"
            goto L60
        L6c:
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r7.getEpisodeComponentData()
            if (r0 == 0) goto L75
            long r2 = r0.defaultCameraId
            goto L51
        L75:
            r2 = 0
            goto L51
        L78:
            r3 = r2
            goto L35
        L7a:
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r7.getEpisodeComponentData()
            if (r0 == 0) goto L94
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r0 = r0.cameraInfos
            if (r0 == 0) goto L94
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r0
            if (r0 == 0) goto L94
            com.bytedance.android.live.api.IImageModel r0 = r0.label
            if (r0 == 0) goto L94
        L90:
            r8.put(r1, r3)
            goto L38
        L94:
            r3 = r2
            goto L90
        L96:
            r8.put(r0, r2)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07WW.LIZ(int, com.bytedance.android.livesdkapi.depend.model.live.Room, java.util.Map):void");
    }
}
