package com.bytedance.android.gamecp.live_impl.utils;

import X.C19698911vU;
import X.C1EWE;
import android.os.SystemClock;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRequestType;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1024S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PromoteCardLoadOpt {
    public static final ConcurrentHashMap<String, PromoteCardLoadOpt> LJIIIIZZ = new ConcurrentHashMap<>();
    public boolean LIZ;
    public volatile boolean LIZIZ;
    public GameIntroduceCardItem LIZLLL;
    public volatile Function3<? super GameIntroduceCardItem, ? super Boolean, ? super Pair<Long, Long>, Unit> LJII;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public Boolean LJ = Boolean.FALSE;
    public long LJFF = -1;
    public long LJI = -1;

    public final Pair<Boolean, String> LIZ(String roomId, Function3<? super GameIntroduceCardItem, ? super Boolean, ? super Pair<Long, Long>, Unit> callback) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (UtilsKt.LIZIZ(roomId)) {
            PromoteCardLoadOpt promoteCardLoadOpt = LJIIIIZZ.get(roomId);
            if (promoteCardLoadOpt != null) {
                if (promoteCardLoadOpt.LIZ) {
                    promoteCardLoadOpt.LJII = new ALambdaS1024S0100000_39(callback, (Function3<? super GameIntroduceCardItem, ? super Boolean, ? super Pair<Long, Long>, Unit>) 1);
                    return new Pair<>(Boolean.TRUE, "loading");
                }
                if (promoteCardLoadOpt.LIZIZ) {
                    GameIntroduceCardItem gameIntroduceCardItem = promoteCardLoadOpt.LIZLLL;
                    if (gameIntroduceCardItem != null) {
                        Intrinsics.checkNotNull(gameIntroduceCardItem);
                        Boolean bool = Boolean.TRUE;
                        callback.invoke(gameIntroduceCardItem, bool, new Pair(Long.valueOf(promoteCardLoadOpt.LJFF), Long.valueOf(promoteCardLoadOpt.LJI)));
                        return new Pair<>(bool, "cache_valid");
                    }
                    Boolean bool2 = this.LJ;
                    Boolean bool3 = Boolean.TRUE;
                    callback.invoke(null, Boolean.valueOf(Intrinsics.areEqual(bool2, bool3)), new Pair(Long.valueOf(promoteCardLoadOpt.LJFF), Long.valueOf(promoteCardLoadOpt.LJI)));
                    return new Pair<>(bool3, "cache_invalid");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomId=");
                sb.append(roomId);
                sb.append(", loading=false and cache not available.");
                C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb));
                return new Pair<>(Boolean.FALSE, "cache_status_exception");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" not find value for the key,roomId=");
            sb2.append(roomId);
            C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb2));
            return new Pair<>(Boolean.FALSE, "map_value_empty");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("roomId=");
        sb3.append(roomId);
        sb3.append("  is empty or null.");
        C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb3));
        return new Pair<>(Boolean.FALSE, "room_id_empty");
    }

    public final void LIZIZ(String roomId, String anchorId, String enterFrom, String gameId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (!this.LIZ && !this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomEnterPreload  start request roomId=");
            sb.append(roomId);
            sb.append(",enterFrom=");
            sb.append(enterFrom);
            C1EWE.LIZIZ(4, "game-promote-backend", StringBuilderCache.release(sb));
            this.LIZ = true;
            this.LJFF = SystemClock.elapsedRealtime();
            C19698911vU.LJ(0L, IntroduceRequestType.MANUAL.getType(), ILiveRoomControllerProvider.ProviderSource.DEFAULT, this.LIZJ, roomId, anchorId, gameId, uniqueKey, new ALambdaS976S0100000_39(this, 33), new ALambdaS976S0100000_39(this, 34), false);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("roomEnterPreload  is loading, return.");
        sb2.append(this.LIZ);
        sb2.append(" and ");
        sb2.append(this.LIZIZ);
        sb2.append(' ');
        C1EWE.LIZIZ(4, "game-promote-backend", StringBuilderCache.release(sb2));
    }
}
