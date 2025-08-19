package X;

import com.bytedance.android.livesdk.rank.setting.participate.ParticipateStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636950sag {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public ParticipateStatus LJ;
    public final String LJFF;
    public final String LJI;

    public C1636950sag(String rankId, String rankName, String description, int i, ParticipateStatus status, String rankLevel1, String rankLevel2) {
        Intrinsics.checkNotNullParameter(rankId, "rankId");
        Intrinsics.checkNotNullParameter(rankName, "rankName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(rankLevel1, "rankLevel1");
        Intrinsics.checkNotNullParameter(rankLevel2, "rankLevel2");
        this.LIZ = rankId;
        this.LIZIZ = rankName;
        this.LIZJ = description;
        this.LIZLLL = i;
        this.LJ = status;
        this.LJFF = rankLevel1;
        this.LJI = rankLevel2;
    }
}
