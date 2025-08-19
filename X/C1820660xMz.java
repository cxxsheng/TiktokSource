package X;

import android.os.SystemClock;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.model.XrGamingData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820660xMz {
    public final XrGamingData LIZ;
    public final XrRoomInfo LIZIZ;
    public final long LIZJ;
    public final CopyOnWriteArrayList<C1820720xN5> LIZLLL;
    public final C1820810xNE LJ;
    public boolean LJFF;
    public volatile boolean LJI;
    public boolean LJII;
    public Long LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final C1820690xN2 LIZ() {
        return (C1820690xN2) this.LJIIIZ.getValue();
    }

    public final void LIZIZ() {
        if (this.LJI) {
            return;
        }
        if (this.LJIIIIZZ != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Long l = this.LJIIIIZZ;
            Intrinsics.checkNotNull(l);
            long jLongValue = jElapsedRealtime - l.longValue();
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release, gameRoomId = ");
            sb.append(this.LIZ.getGame_room_id());
            sb.append(", gameDuration = ");
            sb.append(jLongValue);
            xrRtcLogger.LJI("XrEffectGameLocalInfo_xrgame", StringBuilderCache.release(sb));
            XrEvnModel xrEvnModel = this.LIZIZ.LJI;
            if (xrEvnModel != null) {
                xrEvnModel.updateGameDuration(jLongValue);
            }
        }
        this.LJII = false;
        C1820690xN2 c1820690xN2LIZ = LIZ();
        c1820690xN2LIZ.LIZ = 0;
        IXrAudioPlayerAbility iXrAudioPlayerAbility = c1820690xN2LIZ.LIZJ;
        if (iXrAudioPlayerAbility != null) {
            iXrAudioPlayerAbility.stopAllEffects();
        }
        Collection<C1820770xNA> collectionValues = c1820690xN2LIZ.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C1820770xNA c1820770xNA : collectionValues) {
            IXrAudioPlayerAbility iXrAudioPlayerAbility2 = c1820690xN2LIZ.LIZJ;
            if (iXrAudioPlayerAbility2 != null) {
                iXrAudioPlayerAbility2.unloadEffect(c1820770xNA.LIZ);
            }
        }
        c1820690xN2LIZ.LIZIZ.clear();
        c1820690xN2LIZ.LIZJ = null;
        this.LJI = true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0xNE] */
    public C1820660xMz(XrGamingData roomInfo, XrRoomInfo callInfo) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(callInfo, "callInfo");
        this.LIZ = roomInfo;
        this.LIZIZ = callInfo;
        this.LIZJ = jElapsedRealtime;
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = new Object() { // from class: X.0xNE
        };
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(129));
    }
}
