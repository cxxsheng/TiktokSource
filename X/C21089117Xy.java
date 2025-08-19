package X;

import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21089117Xy implements C17Y5 {
    public final C17Y5 LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final List<InterfaceC21087617Xj> LJ;
    public final long LJFF;

    @Override // X.C17Y5
    public final IGameEntranceInfo getEntranceInfo() {
        return this.LIZ.getEntranceInfo();
    }

    @Override // X.C17Y5
    public final C17Y6 getExtra() {
        return this.LIZ.getExtra();
    }

    @Override // X.C17Y5
    public final String getMiniAppId() {
        return this.LIZ.getMiniAppId();
    }

    @Override // X.C17Y5
    public final long getRoundId() {
        return this.LIZ.getRoundId();
    }

    public C21089117Xy(C17Y2 common, long j, long j2, long j3, List players, long j4) {
        Intrinsics.checkNotNullParameter(common, "common");
        Intrinsics.checkNotNullParameter(players, "players");
        this.LIZ = common;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = players;
        this.LJFF = j4;
    }
}
