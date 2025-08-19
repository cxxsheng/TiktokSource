package com.bytedance.android.live.platformplayer;

import X.C0ZOY;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.platformplayer.utils.SafeGetPlayerClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlatformPlayerManager {
    public static long LIZJ;
    public static boolean LIZLLL;
    public static final LivePlatformPlayerManager INSTANCE = new LivePlatformPlayerManager();
    public static final ConcurrentHashMap<String, ILivePlatformPlayer> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, ILivePlayerPosition> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(389));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(388));

    public static final ILivePlayerClient getCurrentClient() {
        return curRoomPlayer(LIZJ, LIZLLL).player();
    }

    public static final PlayerModularizationConfig getModularizationConfig() {
        return (PlayerModularizationConfig) LJFF.getValue();
    }

    public static final PlayerConfig getPlayerConfig() {
        return (PlayerConfig) LJ.getValue();
    }

    public final ILivePlatformPlayer curRoomPlayer() {
        return findRoomPlayer(LIZJ, LIZLLL);
    }

    public final boolean isVideoHorizontal() {
        ILivePlayerClient currentClient = getCurrentClient();
        if (currentClient != null) {
            return currentClient.isVideoHorizontal();
        }
        return false;
    }

    public static final View getCurrentLivePlayerParent() {
        ViewParent parent;
        IRenderView renderView;
        ViewParent parent2;
        ILivePlayerClient currentClient = getCurrentClient();
        if (currentClient != null && (renderView = currentClient.getRenderView()) != null && (parent2 = renderView.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    @JvmStatic
    public static final ILivePlayerClient curPlayer(long j) {
        return curPlayer(j, false);
    }

    @JvmStatic
    public static final ILivePlatformPlayer findRoomPlayer(long j) {
        return findRoomPlayer(j, false);
    }

    @JvmStatic
    public static final void safeCurrentClient(SafeGetPlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        ILivePlayerClient currentClient = getCurrentClient();
        if (currentClient != null) {
            client.onGet(currentClient);
        }
    }

    public final ILivePlayerPosition getRoomPlayerPosition(long j) {
        return LIZIZ.get(Long.valueOf(j));
    }

    public final void removeRoomPlayerPosition(long j) {
        LIZIZ.remove(Long.valueOf(j));
    }

    @JvmStatic
    public static final int getExtraRenderLayout(ILivePlayerClient iLivePlayerClient) {
        boolean z;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        if (iLivePlayerClient != null) {
            C0ZOY c0zoyGameExtraRenderController = iLivePlayerClient.gameExtraRenderController();
            if (c0zoyGameExtraRenderController != null && c0zoyGameExtraRenderController.isEnable()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return 3;
            }
            if (iLivePlayerClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient.extraRenderController()) != null) {
                if (iLivePlayerExtraRenderControllerExtraRenderController.isGameRoom()) {
                    return 3;
                }
                if (iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
                    return 2;
                }
                if (iLivePlayerExtraRenderControllerExtraRenderController.isEnable()) {
                    return 1;
                }
            }
        }
        return 0;
    }

    @JvmStatic
    public static final boolean destroyRoomPlayer(long j, boolean z) {
        return destroyRoomPlayer(j, z, null);
    }

    @JvmStatic
    public static final void setCurInfo(long j, boolean z) {
        LIZJ = j;
        LIZLLL = z;
    }

    @JvmStatic
    public static final ILivePlayerClient curPlayer(long j, boolean z) {
        return curRoomPlayer(j, z).player();
    }

    public final void setRoomPlayerPosition(long j, ILivePlayerPosition livePlayerPosition) {
        Intrinsics.checkNotNullParameter(livePlayerPosition, "livePlayerPosition");
        LIZIZ.put(Long.valueOf(j), livePlayerPosition);
    }

    @JvmStatic
    public static final ILivePlatformPlayer findRoomPlayer(long j, boolean z) {
        ConcurrentHashMap<String, ILivePlatformPlayer> concurrentHashMap = LIZ;
        INSTANCE.getClass();
        return concurrentHashMap.get(LIZ(j, z));
    }

    public static String LIZ(long j, boolean z) {
        String str;
        if (j >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            if (z) {
                str = "shadow_";
            } else {
                str = "";
            }
            sb.append(str);
            sb.append("inner_room:");
            sb.append(j);
            return StringBuilderCache.release(sb);
        }
        return "default_room";
    }

    @JvmStatic
    public static final ILivePlatformPlayer curRoomPlayer(long j, boolean z) {
        INSTANCE.getClass();
        String strLIZ = LIZ(j, z);
        ConcurrentHashMap<String, ILivePlatformPlayer> concurrentHashMap = LIZ;
        ILivePlatformPlayer iLivePlatformPlayer = concurrentHashMap.get(strLIZ);
        if (iLivePlatformPlayer == null) {
            ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
            if (iLivePlatformPlayerService == null) {
                return new ILivePlatformPlayer() { // from class: X.04SJ
                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void LJJLIIIJ() {
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final AbstractC904960ZVj LJJLIIIJILLIZJL() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJJLIIIJJI(Context context, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void LJJLIIIJL() {
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJJLIIIJLJLI() {
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJJLIIIJLLLLLLLZ(EndReason.USER_CLOSE user_close) {
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void LJJLIL(C1122604Kn params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJJLJ(String resolution, RoomSession session) {
                        Intrinsics.checkNotNullParameter(resolution, "resolution");
                        Intrinsics.checkNotNullParameter(session, "session");
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void LJJLJLI(Bundle bundle) {
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJJLL(LiveMode streamType, boolean z2, boolean z3, boolean z4, boolean z5) {
                        Intrinsics.checkNotNullParameter(streamType, "streamType");
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void LJJZ(EndReason endReason, boolean z2) {
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJJZZI() {
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJJZZIII(Context context) {
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final boolean LJL(Bundle bundle) {
                        return false;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void LJLI(Context context) {
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final C903750ZQs LJLIIIL() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final Context LJLIIL() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final LivePlayerView getLivePlayerView() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void log(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer, com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy
                    public final ILivePlayerClient player() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final void setSession(AbstractC904960ZVj session) {
                        Intrinsics.checkNotNullParameter(session, "session");
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final long roomId() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("An operation is not implemented: ");
                        sb.append("Not yet implemented");
                        throw new NotImplementedError(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final ILivePlayerClient LJJLIIIJJIZ(boolean z2) {
                        throw new RuntimeException("use platform player must init live sdk!");
                    }

                    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
                    public final LivePlayerView LJJLIIJ(Context context, long j2, boolean z2, boolean z3, boolean z4, boolean z5) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new LivePlayerView(context, (AttributeSet) null);
                    }
                };
            }
            ILivePlatformPlayer iLivePlatformPlayerCreatePlatformPlayer = iLivePlatformPlayerService.createPlatformPlayer(j);
            concurrentHashMap.put(strLIZ, iLivePlatformPlayerCreatePlatformPlayer);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create room player context, identifier : ");
            sb.append(strLIZ);
            iLivePlatformPlayerCreatePlatformPlayer.log(StringBuilderCache.release(sb));
            return iLivePlatformPlayerCreatePlatformPlayer;
        }
        return iLivePlatformPlayer;
    }

    @JvmStatic
    public static final void releaseOtherRoomPlayer(ILivePlayerClient iLivePlayerClient, Collection<? extends ILivePlatformPlayer> collection) {
        List<ILivePlatformPlayer> listFilterNotNull;
        if (collection != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(collection)) != null) {
            for (ILivePlatformPlayer iLivePlatformPlayer : listFilterNotNull) {
                if (!Intrinsics.areEqual(iLivePlatformPlayer.player(), iLivePlayerClient)) {
                    ILivePlatformPlayer.DefaultImpls.resetPlayer$default(iLivePlatformPlayer, true, false, null, 4, null);
                }
            }
        }
    }

    @JvmStatic
    public static final void stopOtherRoomPlayerClient(ILivePlayerClient iLivePlayerClient, Set<? extends ILivePlayerClient> filterClient) {
        ILivePlayerClient iLivePlayerClientPlayer;
        Intrinsics.checkNotNullParameter(filterClient, "filterClient");
        Collection<ILivePlatformPlayer> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (ILivePlatformPlayer iLivePlatformPlayer : collectionValues) {
            if (!Intrinsics.areEqual(iLivePlatformPlayer.player(), iLivePlayerClient) && !CollectionsKt___CollectionsKt.contains(filterClient, iLivePlatformPlayer.player()) && (iLivePlayerClientPlayer = iLivePlatformPlayer.player()) != null) {
                iLivePlayerClientPlayer.stop();
            }
        }
    }

    @JvmStatic
    public static final void stopOtherRoomPlayerClient(ILivePlayerClient iLivePlayerClient, ILivePlayerClient iLivePlayerClient2) {
        ILivePlayerClient iLivePlayerClientPlayer;
        Collection<ILivePlatformPlayer> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (ILivePlatformPlayer iLivePlatformPlayer : collectionValues) {
            if (!Intrinsics.areEqual(iLivePlatformPlayer.player(), iLivePlayerClient) && !Intrinsics.areEqual(iLivePlatformPlayer.player(), iLivePlayerClient2) && (iLivePlayerClientPlayer = iLivePlatformPlayer.player()) != null) {
                iLivePlayerClientPlayer.stop();
            }
        }
    }

    @JvmStatic
    public static final boolean destroyRoomPlayer(long j, boolean z, Context context) {
        INSTANCE.getClass();
        String strLIZ = LIZ(j, z);
        ConcurrentHashMap<String, ILivePlatformPlayer> concurrentHashMap = LIZ;
        ILivePlatformPlayer iLivePlatformPlayer = concurrentHashMap.get(strLIZ);
        if (iLivePlatformPlayer != null) {
            if (iLivePlatformPlayer.LJJZZIII(context)) {
                iLivePlatformPlayer.log("success remove player context from pool");
                if (concurrentHashMap.remove(strLIZ) != null) {
                    return true;
                }
                return false;
            }
            iLivePlatformPlayer.log("failed remove player context from pool");
        }
        return false;
    }
}
