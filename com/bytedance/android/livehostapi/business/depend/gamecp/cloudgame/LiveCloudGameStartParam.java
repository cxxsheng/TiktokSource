package com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveCloudGameStartParam {
    public final String LIZ;
    public final List<Pair<String, Object>> LIZIZ;
    public final Map<String, String> LIZJ;

    public final List<Pair<String, Object>> getExtra2Game() {
        return this.LIZIZ;
    }

    public final String getGameId() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveCloudGameStartParam(String gameName, String gameIcon, String gameId, String channelId, List<? extends Pair<String, ? extends Object>> list, Map<String, String> map, LiveGameOrientation gameOrientation) {
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
        this.LIZ = gameId;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
