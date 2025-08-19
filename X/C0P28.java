package X;

import com.bytedance.live.livelink.kmp.impl.extend.subroom.RtcBusinessType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.bytertc.engine.type.RoomProfile;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P28, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P28 {
    public final String LIZ;
    public final String LIZIZ;
    public final RoomProfile LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final RtcBusinessType LJIIIIZZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0P28) {
            return CheckNpe.checkEqual(((C0P28) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C0P28 LIZ(C0P28 c0p28, int i) {
        String roomId;
        String token;
        RoomProfile channelProfile;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        RtcBusinessType rtcBusinessType = null;
        if ((i & 1) != 0) {
            roomId = c0p28.LIZ;
        } else {
            roomId = null;
        }
        if ((i & 2) != 0) {
            token = c0p28.LIZIZ;
        } else {
            token = null;
        }
        if ((i & 4) != 0) {
            channelProfile = c0p28.LIZJ;
        } else {
            channelProfile = null;
        }
        if ((i & 8) != 0) {
            z = c0p28.LIZLLL;
        } else {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = c0p28.LJ;
        } else {
            z2 = false;
        }
        if ((i & 32) != 0) {
            z3 = c0p28.LJFF;
        } else {
            z3 = false;
        }
        if ((i & 64) != 0) {
            z4 = c0p28.LJI;
        } else {
            z4 = false;
        }
        if ((i & 128) != 0) {
            z5 = c0p28.LJII;
        } else {
            z5 = false;
        }
        if ((i & 256) != 0) {
            rtcBusinessType = c0p28.LJIIIIZZ;
        }
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(channelProfile, "channelProfile");
        Intrinsics.checkNotNullParameter(rtcBusinessType, "rtcBusinessType");
        return new C0P28(roomId, token, channelProfile, z, z2, z3, z4, z5, rtcBusinessType);
    }

    public C0P28(String roomId, String token, RoomProfile channelProfile, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, RtcBusinessType rtcBusinessType) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(channelProfile, "channelProfile");
        Intrinsics.checkNotNullParameter(rtcBusinessType, "rtcBusinessType");
        this.LIZ = roomId;
        this.LIZIZ = token;
        this.LIZJ = channelProfile;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = rtcBusinessType;
    }
}
