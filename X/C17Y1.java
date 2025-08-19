package X;

import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Y1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Y1 implements C17Y5 {
    public final C17Y5 LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17Y1) {
            return CheckNpe.checkEqual(((C17Y1) obj).LIZ(), LIZ());
        }
        return false;
    }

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

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Invitation:%s,%s,%s,%s", LIZ());
    }

    public C17Y1(C17Y2 common, boolean z, String authDialogTitle, String authDialogMessage) {
        Intrinsics.checkNotNullParameter(common, "common");
        Intrinsics.checkNotNullParameter(authDialogTitle, "authDialogTitle");
        Intrinsics.checkNotNullParameter(authDialogMessage, "authDialogMessage");
        this.LIZ = common;
        this.LIZIZ = z;
        this.LIZJ = authDialogTitle;
        this.LIZLLL = authDialogMessage;
    }
}
