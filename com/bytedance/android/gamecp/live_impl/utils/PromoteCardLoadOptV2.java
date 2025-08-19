package com.bytedance.android.gamecp.live_impl.utils;

import X.AbstractC1884190z1S;
import X.C1EWE;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PromoteCardLoadOptV2 extends AbstractC1884190z1S {
    public static final ConcurrentHashMap<String, PromoteCardLoadOptV2> LJI = new ConcurrentHashMap<>();
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public CloseableReference<CloseableImage> LJ;
    public volatile Function1<? super CloseableReference<CloseableImage>, Unit> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromoteCardLoadOptV2(String roomId, String uniqueKey, String source) {
        super(GamePromoteIconLocation.GAME_PROMOTE_ICON);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public static Pair LIZLLL(String roomId, String uniqueKey, String source, Function1 callback) {
        String strRelease;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (UtilsKt.LIZIZ(roomId)) {
            if (Intrinsics.areEqual(source, "PREVIEW")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uniqueKey);
                sb.append('-');
                sb.append(source);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(roomId);
                sb2.append('-');
                sb2.append(source);
                strRelease = StringBuilderCache.release(sb2);
            }
            PromoteCardLoadOptV2 promoteCardLoadOptV2 = LJI.get(strRelease);
            if (promoteCardLoadOptV2 != null) {
                if (promoteCardLoadOptV2.LIZIZ) {
                    promoteCardLoadOptV2.LJFF = new ALambdaS916S0100000_32(callback, 5);
                    return new Pair(Boolean.TRUE, "loading");
                }
                if (promoteCardLoadOptV2.LIZJ) {
                    CloseableReference<CloseableImage> closeableReference = promoteCardLoadOptV2.LJ;
                    if (closeableReference != null) {
                        Intrinsics.checkNotNull(closeableReference);
                        callback.invoke(closeableReference);
                        return new Pair(Boolean.TRUE, "cache_valid");
                    }
                    return new Pair(Boolean.FALSE, "cache_invalid");
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("roomId=");
                sb3.append(roomId);
                sb3.append(", loading=false and cache not available.");
                C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb3));
                return new Pair(Boolean.FALSE, "cache_status_exception");
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" not find value for the key,roomId=");
            sb4.append(roomId);
            C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb4));
            return new Pair(Boolean.FALSE, "map_value_empty");
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("roomId=");
        sb5.append(roomId);
        sb5.append("  is empty or null.");
        C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb5));
        return new Pair(Boolean.FALSE, "room_id_empty");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00dd, code lost:
    
        if (r11 != null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r13, java.lang.String r14, final java.lang.String r15, final java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOptV2.LJ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
