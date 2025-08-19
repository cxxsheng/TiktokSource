package X;

import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Y3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Y3 implements C17Y5 {
    public final C17Y5 LIZ;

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

    public C17Y3(C17Y2 common) {
        Intrinsics.checkNotNullParameter(common, "common");
        this.LIZ = common;
    }
}
