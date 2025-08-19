package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921600Zyt {
    public final Map<String, String> LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;

    public C921600Zyt(Map<String, String> enterRoomCache, Map<String, String> mobParamsCache, Map<String, String> paramsCache, Map<String, String> firstRoomParamsCache, Map<String, String> firstRoomMobParamsCache, Map<String, String> firstShowRoomParamsCache) {
        Intrinsics.checkNotNullParameter(enterRoomCache, "enterRoomCache");
        Intrinsics.checkNotNullParameter(mobParamsCache, "mobParamsCache");
        Intrinsics.checkNotNullParameter(paramsCache, "paramsCache");
        Intrinsics.checkNotNullParameter(firstRoomParamsCache, "firstRoomParamsCache");
        Intrinsics.checkNotNullParameter(firstRoomMobParamsCache, "firstRoomMobParamsCache");
        Intrinsics.checkNotNullParameter(firstShowRoomParamsCache, "firstShowRoomParamsCache");
        this.LIZ = enterRoomCache;
        this.LIZIZ = mobParamsCache;
        this.LIZJ = paramsCache;
        this.LIZLLL = firstRoomParamsCache;
        this.LJ = firstRoomMobParamsCache;
        this.LJFF = firstShowRoomParamsCache;
    }
}
